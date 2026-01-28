package com.yayarh.aventiquenotes.ui.theme

import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val DarkBlue = Color(0xFF0F1923)
val LightBlue = Color(0xFF2C78D9)
val TextFieldBackgroundBlue = Color(0xFF181E2D)
val SubtextGrey = Color(0xFF9099A6)
val MainTextWhite = Color.White
val ErrorColor = Color(0xFFBA1A1A)

val transparentListItemColors = ListItemColors(
    Color.Transparent,
    Color.Transparent,
    Color.Transparent,
    Color.Transparent,
    Color.Transparent,
    Color.Transparent,
    Color.Transparent,
    Color.Transparent,
    Color.Transparent,
)

@Composable
fun AddNoteTextFieldColors() = TextFieldDefaults.colors(
    focusedContainerColor = TextFieldBackgroundBlue,
    unfocusedContainerColor = TextFieldBackgroundBlue,
    cursorColor = Color.White,
    focusedTextColor = MainTextWhite,
    unfocusedTextColor = MainTextWhite,
    focusedIndicatorColor = Color.Transparent,
    unfocusedIndicatorColor = Color.Transparent
)

@Composable
fun AddNoteButtonColors() = ButtonDefaults.buttonColors(
    containerColor = LightBlue,
    contentColor = LightBlue,
    disabledContentColor = Color.Transparent,
    disabledContainerColor = Color.Transparent
)