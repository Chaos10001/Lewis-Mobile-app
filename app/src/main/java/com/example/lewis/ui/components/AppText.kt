package com.example.lewis.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign

// ---------- MAIN REUSABLE COMPONENT ----------
@Composable
fun AppText(
    text: String,
    fontSize: Int,
    fontWeight: FontWeight,
    color: Color = MaterialTheme.colorScheme.onBackground,
    maxLines: Int = Int.MAX_VALUE,
    textAlign: TextAlign? = null,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        fontSize = fontSize.sp,
        fontWeight = fontWeight,
        color = color,
        maxLines = maxLines,
        textAlign = textAlign,
        modifier= modifier
    )
}

// ---------- PRESET STYLES ----------
@Composable
fun TitleText(
    text: String,
    color: Color = MaterialTheme.colorScheme.onBackground,
    textAlign: TextAlign? = null,
    modifier: Modifier = Modifier


) {
    AppText(
        text = text,
        fontSize = 24,
        fontWeight = FontWeight.Bold,
        color = color,
        textAlign = textAlign,
        modifier= modifier
    )
}

@Composable
fun SubtitleText(
    text: String,
    color: Color = MaterialTheme.colorScheme.onBackground,
    textAlign: TextAlign? = null,
    modifier: Modifier = Modifier
) {
    AppText(
        text = text,
        fontSize = 18,
        fontWeight = FontWeight.Medium,
        color = color,
        textAlign = textAlign,
        modifier= modifier

    )
}

@Composable
fun BodyText(
    text: String,
    color: Color = MaterialTheme.colorScheme.onBackground,
    textAlign: TextAlign? = null,
    modifier: Modifier = Modifier

) {
    AppText(
        text = text,
        fontSize = 16,
        fontWeight = FontWeight.Normal,
        color = color,
        textAlign = textAlign,
        modifier= modifier
    )
}

@Composable
fun CaptionText(
    text: String,
    color: Color = MaterialTheme.colorScheme.onBackground,
    textAlign: TextAlign? = null,
    modifier: Modifier = Modifier

) {
    AppText(
        text = text,
        fontSize = 13,
        fontWeight = FontWeight.Light,
        color = color,
        textAlign = textAlign,
        modifier= modifier
    )
}
