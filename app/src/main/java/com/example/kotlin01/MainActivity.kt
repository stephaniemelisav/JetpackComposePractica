package com.example.kotlin01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlin01.ui.theme.Kotlin01Theme
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            MyComponent()
        }

    }
}

@Composable
fun MyImage(){
    Image(
        painterResource(R.drawable.ic_launcher_foreground),"Mi image de prueba"
    )
}
@Composable
fun MyComponent(){
    Row() {
        MyImage()
        MyTexts()
    }
}

@Composable
fun MyTexts(){
    Column(){
        MyText("Hola soy 1")
        MyText("soy 2")
    }
}
@Composable
fun MyText(text: String){
    Text(text)
}


@Preview
@Composable
fun PreviewTexts() {
    MyComponent()
}