package com.yayarh.aventiquenotes.ui.screens.home

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.yayarh.aventiquenotes.HomeVm
import com.yayarh.aventiquenotes.HomeVm.FilterType
import com.yayarh.aventiquenotes.HomeVm.HomeState
import com.yayarh.aventiquenotes.R
import com.yayarh.aventiquenotes.domain.models.NoteModel
import com.yayarh.aventiquenotes.mocks.FakeNotesRepo
import com.yayarh.aventiquenotes.ui.theme.AddNoteButtonColors
import com.yayarh.aventiquenotes.ui.theme.AddNoteTextFieldColors
import com.yayarh.aventiquenotes.ui.theme.DarkBlue
import com.yayarh.aventiquenotes.ui.theme.LightBlue
import com.yayarh.aventiquenotes.ui.theme.AventiqueNotesTheme
import com.yayarh.aventiquenotes.ui.theme.MainTextWhite
import com.yayarh.aventiquenotes.ui.theme.SubtextGrey
import com.yayarh.aventiquenotes.ui.theme.landscapeDevice
import com.yayarh.aventiquenotes.ui.theme.transparentListItemColors
import com.yayarh.aventiquenotes.utils.UiText.Companion.getText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalDateTime

private val dividerThickness = 0.5.dp

@Composable
fun HomeScreen(vm: HomeVm = hiltViewModel()) {
    val state = vm.state.collectAsState().value
    val notesList = vm.notesList.collectAsState().value
    val title = vm.title.collectAsState().value
    val titleIsValid = vm.titleIsValid.collectAsState().value.isValid

    val ctx = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBlue)
            .padding(horizontal = 16.dp)
    ) {

        Spacer(Modifier.height(16.dp))

        Text(text = stringResource(R.string.task_management), color = MainTextWhite, fontSize = 18.sp)
        Text(text = stringResource(R.string.minimalist_v1).uppercase(), color = SubtextGrey, fontSize = 16.sp)

        Spacer(Modifier.height(16.dp))

        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SubtextGrey, RoundedCornerShape(12.dp)),
            value = title,
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions = KeyboardActions(onSend = { vm.createNewNote() }),
            onValueChange = { vm.title.value = it },
            colors = AddNoteTextFieldColors(),
            placeholder = {
                Text(text = stringResource(R.string.new_task_ellipsis), color = SubtextGrey)
            },
        )
        Spacer(Modifier.height(8.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { vm.createNewNote() },
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, if (titleIsValid) LightBlue else SubtextGrey),
            colors = AddNoteButtonColors(),
            enabled = titleIsValid,
            content = {
                Text(text = stringResource(R.string.add), color = if (titleIsValid) MainTextWhite else SubtextGrey)
            })

        Spacer(Modifier.height(16.dp))


        Row {
            val filter = vm.filter.collectAsState().value

            Text(
                text = stringResource(R.string.all).uppercase(),
                color = if (filter is FilterType.All) LightBlue else SubtextGrey,
                fontSize = 14.sp,
                modifier = Modifier.clickable {
                    vm.filter.value = FilterType.All
                }
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.active).uppercase(),
                color = if (filter is FilterType.Active) LightBlue else SubtextGrey,
                fontSize = 14.sp,
                modifier = Modifier.clickable {
                    vm.filter.value = FilterType.Active
                }
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.completed).uppercase(),
                color = if (filter is FilterType.Completed) LightBlue else SubtextGrey,
                fontSize = 14.sp,
                modifier = Modifier.clickable {
                    vm.filter.value = FilterType.Completed
                }
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp), thickness = dividerThickness, color = SubtextGrey)

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

            if (state is HomeState.Failure) {
                Toast.makeText(ctx, state.errorMsg.getText(ctx), Toast.LENGTH_SHORT).show()
                /** Reset the state after showing the error, since we don't want to keep showing it every time a recomposition happens */
                vm.setIdleState()
            }

            if (state is HomeState.Loading) CircularProgressIndicator(Modifier.align(Alignment.Center))

            /** Don't show the "no notes" text while loading */
            if (notesList.isEmpty() && state !is HomeState.Loading) {
                Text(text = stringResource(R.string.so_empty), color = Color.White, modifier = Modifier.align(Alignment.Center))
            }

            LazyColumn(Modifier.align(Alignment.TopCenter)) {

                items(notesList) { note ->
                    NoteListItem(note, vm::deleteNote, vm::toggleNoteCompleteness)
                }

            }
        }
    }
}

@Composable
fun NoteListItem(
    note: NoteModel,
    onDeleteClicked: (noteId: Long) -> Unit,
    onToggleCompletenessClicked: (noteId: Long) -> Unit
) {
    Column {
        ListItem(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    onClick = { onToggleCompletenessClicked(note.id) },
                    interactionSource = null,
                    indication = null
                ),
            colors = transparentListItemColors,

            leadingContent = {
                Box(Modifier.width(24.dp), contentAlignment = Alignment.Center) {
                    Text(
                        text = stringResource(if (note.isCompleted) R.string.checkedBracket else R.string.emptyBracket),
                        color = SubtextGrey,
                    )
                }
            },

            headlineContent = {
                Text(
                    text = note.title,
                    color = if (note.isCompleted) SubtextGrey else MainTextWhite,
                    textDecoration = if (note.isCompleted) TextDecoration.LineThrough else null,
                )
            },

            trailingContent = {
                Text(
                    text = stringResource(R.string.delete).uppercase(),
                    color = SubtextGrey,
                    modifier = Modifier.clickable { onDeleteClicked(note.id) }
                )
            },
        )
    }

    HorizontalDivider(thickness = dividerThickness, color = SubtextGrey)

}

@Preview
@Composable
fun HomeScreenPreviewLight() {
    val fakeVm = HomeVm(FakeNotesRepo())
    AventiqueNotesTheme {
        HomeScreen(fakeVm)
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES)
@Composable
fun HomeScreenPreviewDark() {
    val fakeVm = HomeVm(FakeNotesRepo())
    AventiqueNotesTheme {
        HomeScreen(fakeVm)
    }
}

@Preview
@Composable
fun HomeScreenPreviewTitleAndNoItems() {
    val fakeNotesRepo = object : FakeNotesRepo() {
        override fun getNotesList(isCompletedFilter : Boolean?): Flow<Result<List<NoteModel>>> = flowOf(Result.success(emptyList()))
    }
    val fakeVm = HomeVm(fakeNotesRepo).apply {
        title.value = "Super title here"
    }

    AventiqueNotesTheme {
        HomeScreen(fakeVm)
    }
}

@Preview
@Composable
fun NoteListItemPreview() {
    AventiqueNotesTheme {
        NoteListItem(NoteModel(1L, "Super Title", false, LocalDateTime.now()), {}) { }
    }
}

@Preview(device = landscapeDevice)
@Composable
fun HomeScreenPreviewLandscape() {
    val fakeVm = HomeVm(FakeNotesRepo())
    AventiqueNotesTheme {
        HomeScreen(fakeVm)
    }
}