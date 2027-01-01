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

// Das ViewModel hält die Liste, die aktuelle Auswahl und die Dialogzustände. [Kommentar KI-generiert]
// [BAS2.6] Öffne beim Bearbeiten den Dialog für den ausgewählten Eintrag.
class MediaItemSharedViewModel(
    val crudRepository: MediaItemCRUDRepository,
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

    // loadingStarted verhindert doppelte Abfragen. mainHandler aktualisiert die UI. [Kommentar KI-generiert]
    // [BAS1.3] Lade die gespeicherten Einträge beim Öffnen der Übersicht und zeige sie an.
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

    // updateItem ersetzt das Listenobjekt, damit Compose die Änderung erkennt. [Kommentar KI-generiert]
    // [BAS3.8] Zeige die Änderungen nach dem Speichern in der Liste an.
    fun updateItem(item: MediaItem) {
        crudRepository.updateItem(item)

        val indexOfUpdatedItem = mediaItemStateList.indexOfFirst {
            it.id == item.id
        }

        if (indexOfUpdatedItem == -1) return

        mediaItemStateList[indexOfUpdatedItem] =
            MediaItem(item.title, item.src)

        mediaItemStateList[indexOfUpdatedItem].added = item.added
        mediaItemStateList[indexOfUpdatedItem].id = item.id
    }

    companion object {
        // Die Factory übergibt dem ViewModel das Repository der Activity. [Kommentar KI-generiert]
        // [BAS1.3] Verwende die lokale Datenbank für alle Änderungen an den Einträgen.
        fun factory(repository: MediaItemCRUDRepository) =
            viewModelFactory {
                initializer {
                    MediaItemSharedViewModel(
                        crudRepository = repository,
                    )
                }
            }
    }
}
