package org.dieschnittstelle.mobile.android.kotlin.skeleton.viewmodel

import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItem
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.MediaItemCRUDRepository
import org.dieschnittstelle.mobile.android.kotlin.skeleton.model.generateRandomItem
import java.util.concurrent.atomic.AtomicBoolean

class MediaItemSharedViewModel(
    val crudRepository: MediaItemCRUDRepository
) : ViewModel() {

    val mediaItemStateList = mutableStateListOf<MediaItem>()

    val showActionDialog = mutableStateOf(false)
    val showEditDialog = mutableStateOf(false)
    val selectedItemForEdit = mutableStateOf(generateRandomItem())
    val showProgressDialog = mutableStateOf(true)

    private val mainHandler = Handler(Looper.getMainLooper())
    private val loadingStarted = AtomicBoolean(false)

    fun createItem(item: MediaItem) {
        val created = crudRepository.createItem(item)

        mainHandler.post {
            mediaItemStateList.add(created)
        }
    }

    fun deleteItem(item: MediaItem) {
        crudRepository.deleteItem(item)

        mainHandler.post {
            mediaItemStateList.removeAll {
                it.id == item.id
            }
        }
    }

    fun readAllItems() {
        if (!loadingStarted.compareAndSet(false, true)) {
            return
        }

        try {
            val items = crudRepository.readAllItems()

            mainHandler.post {
                mediaItemStateList.clear()
                mediaItemStateList.addAll(items)
            }
        } catch (e: Exception) {
            loadingStarted.set(false)
            android.util.Log.e("MediaItemSharedViewModel", "Loading failed", e)
        } finally {
            mainHandler.post {
                showProgressDialog.value = false
            }
        }
    }

    fun updateItem(item: MediaItem) {
        crudRepository.updateItem(item)

        mainHandler.post {
            val indexOfUpdatedItem = mediaItemStateList.indexOfFirst {
                it.id == item.id
            }

            if (indexOfUpdatedItem >= 0) {
                val updatedItem = MediaItem(item.title, item.src)
                updatedItem.id = item.id
                updatedItem.added = item.added

                mediaItemStateList[indexOfUpdatedItem] = updatedItem
            }
        }
    }

    companion object {
        fun factory(repository: MediaItemCRUDRepository) =
            viewModelFactory {
                initializer {
                    MediaItemSharedViewModel(
                        crudRepository = repository
                    )
                }
            }
    }
}
