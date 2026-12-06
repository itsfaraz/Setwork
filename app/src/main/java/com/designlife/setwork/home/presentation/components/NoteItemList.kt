package com.designlife.setwork.home.presentation.components

import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.designlife.setwork.common.domain.entities.Note
import com.designlife.setwork.ui.theme.ColorPaletteItem11
import com.designlife.setwork.ui.theme.ColorPaletteItem5
import com.designlife.setwork.ui.theme.ColorPaletteItem7
import com.designlife.setwork.ui.theme.TaskItemLabelColor
import java.util.Date

@Composable
fun NoteItemList(
    listState: LazyStaggeredGridState,
    noteList: List<Note>,
    colorMap: Map<Long, Color>,
    onSwipeRightEvent : () -> Unit,
    onSwipeLeftEvent : () -> Unit,
    onNoteClickEvent: (index: Int) -> Unit,
) {
    LazyVerticalStaggeredGrid(
        modifier = Modifier
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        // gesture finished
                    },
                    onHorizontalDrag = { _, dragAmount ->
                        if (dragAmount > 0) {
                            onSwipeLeftEvent()
                        } else {
                            onSwipeRightEvent()
                        }
                    }
                )
            }
            .padding(horizontal = 2.dp)
            .fillMaxSize(),
        verticalItemSpacing = 2.dp,
        columns = StaggeredGridCells.Fixed(2),
        state = listState
    ) {
        itemsIndexed(
            items = noteList.filter { !it.isArchive },
            contentType = { _, note -> note.noteId },
            key = { _, note -> note.noteId },
        ) { index, note ->
            if (colorMap.containsKey(note.categoryId)) {
                val color: Color = colorMap.get(note.categoryId) ?: TaskItemLabelColor.value
                NoteItem(
                    note = note,
                    noteTheme = color,
                    onClick = { onNoteClickEvent(index) }
                )
            }

        }
        item {
            Spacer(modifier = Modifier.height(350.dp))
        }
    }
}

@Preview
@Composable
fun NoteItemListPreview(){
    val noteList = listOf<Note>(
        Note(noteId = 1, title = "Hello", content = "Common mushaida", emoji = "😍", categoryId = 1L,coverImage = null,isArchive = false, createdTime = Date(
            System.currentTimeMillis()), lastModified = Date(System.currentTimeMillis())),
        Note(noteId = 2, title = "Genie", content = "Note genie items", emoji = "😍", categoryId = 1L,coverImage = null,isArchive = false, createdTime = Date(
            System.currentTimeMillis()), lastModified = Date(System.currentTimeMillis())),
        Note(noteId = 3, title = "LLM", content = "Large Common Language MOdels are the modern receptors", emoji = "😍", categoryId = 1L,coverImage = null,isArchive = false, createdTime = Date(
            System.currentTimeMillis()), lastModified = Date(System.currentTimeMillis()))
    )

    val colorMap = mapOf<Long, Color>(
        Pair(1, ColorPaletteItem11),
        Pair(2, ColorPaletteItem5),
        Pair(3, ColorPaletteItem7)

    )
    NoteItemList(
        listState = rememberLazyStaggeredGridState(),
        noteList= noteList,
        colorMap = colorMap,
        onSwipeRightEvent = {},
        onSwipeLeftEvent = {},
        onNoteClickEvent = {},
    )
}