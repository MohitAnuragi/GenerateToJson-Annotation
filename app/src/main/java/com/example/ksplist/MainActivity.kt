package com.example.ksplist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ksplist.ui.theme.KSPListTheme
import com.example.newksp.GenerateToJson

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val user = User(1,"mohit")
        println(user.toJson())
        val book = Book(4,"Rohit")
        println(book.toJson())
        val person = Person(5,"Bhawna")
        println(person.toJson())
        setContent {

            KSPListTheme {

            }
        }
    }
}

@GenerateToJson
data class User(
    val id : Int,
    val name : String
)

@GenerateToJson
data class Book(
    val id : Int,
    val name : String
)

@GenerateToJson
data class Person(
    val id : Int,
    val name : String
)
