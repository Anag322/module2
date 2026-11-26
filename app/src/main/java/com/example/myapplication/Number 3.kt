package com.example.myapplication

import android.text.style.UnderlineSpan
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Preview(name = "Вариант 1", showBackground = true)
@Composable
fun TextVar1(){
    Text(
        text = stringResource(id=R.string.compose_description ),
        color=Color.Green,
        fontSize=16.sp,
        fontStyle=FontStyle.Italic,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}
@Preview(name = "Вариант 2", showBackground = true)
@Composable
fun TextVar2(){
    Text(
        text= stringResource(id =R.string.compose_description ),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

@Preview(name = "Вариант 3", showBackground = true)
@Composable
fun TextVar3(){
    Text(
        text=stringResource(id=R.string.compose_description),
        fontSize = 24.sp,
        color = Color.Black,
        textDecoration = TextDecoration.Underline,
        style = TextStyle(
            textIndent = TextIndent(firstLine = 48.sp)
        ),
        modifier = Modifier.background(Color.Green)
    )
}