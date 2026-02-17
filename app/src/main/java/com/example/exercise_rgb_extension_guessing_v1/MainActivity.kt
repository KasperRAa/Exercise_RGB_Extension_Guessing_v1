package com.example.exercise_rgb_extension_guessing_v1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderColors
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exercise_rgb_extension_guessing_v1.ui.theme.Exercise_RGB_Extension_Guessing_v1Theme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Exercise_RGB_Extension_Guessing_v1Theme {
                var display: Int by remember { mutableIntStateOf(0) }
                Scaffold(
                    topBar = {
                        TopAppBar(
                            colors = topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.primary,
                            ),
                            title = {
                                Row{
                                    Text("Options")
                                    if (display == 0) Icon(imageVector = Icons.Filled.QuestionMark, contentDescription = "null")
                                    if (display == 1) Icon(imageVector = Icons.Filled.Palette, contentDescription = "RGB")
                                    if (display == 2) Icon(imageVector = Icons.Filled.Abc, contentDescription = "Extensions")
                                    if (display == 3) Icon(imageVector = Icons.Filled.VideogameAsset, contentDescription = "Guess")
                                }
                            },
                            actions = {
                                IconButton(onClick = {display = 1}) {
                                    Icon(imageVector = Icons.Filled.Palette, contentDescription = "RGB")
                                }
                                IconButton(onClick = {display = 2}) {
                                    Icon(imageVector = Icons.Filled.Abc, contentDescription = "Extensions")
                                }
                                IconButton(onClick = {display = 3}) {
                                    Icon(imageVector = Icons.Filled.VideogameAsset, contentDescription = "Guess")
                                }
                            }
                        )
                    }
                )
                { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)){
                        if (display == 0) Text("You most choose from the top bar.")
                        if (display == 1) Display("RGB:", { RGB() })
                        if (display == 2) Display("Extensions:", { Extensions() })
                        if (display == 3) Display("Guess:", { Guess() })
                    }
                }
            }
        }
    }
}

@Composable
fun Display(label: String, func: @Composable () -> Unit){
    Column{
        Text(
            text = label,
            fontSize = 32.sp,
        )
        func()
    }
}

@Composable
fun RGB() {
    Column {
        var Red by remember { mutableFloatStateOf(0f) }
        val R = Red.toInt()

        var Green by remember { mutableFloatStateOf(0f) }
        val G = Green.toInt()

        var Blue by remember { mutableFloatStateOf(0f) }
        val B = Blue.toInt()
        Column(Modifier.padding(16.dp, 0.dp)){
            Slider(
                value = Red,
                onValueChange = { Red = it },
                valueRange = 0f..255f,
                colors = GetSliderColors(
                    thumbColor = Color(R, 0, 0),
                    activeTrackColor = Color(255, 0, 0),
                    inactiveTrackColor = Color(64, 0, 0, 64),
                ),
            )
            Slider(
                value = Green,
                onValueChange = { Green = it },
                valueRange = 0f..255f,
                colors = GetSliderColors(
                    thumbColor = Color(0, G, 0),
                    activeTrackColor = Color(0, 255, 0),
                    inactiveTrackColor = Color(0, 64, 0, 64),
                ),
            )
            Slider(
                value = Blue,
                onValueChange = { Blue = it },
                valueRange = 0f..255f,
                colors = GetSliderColors(
                    thumbColor = Color(0, 0, B),
                    activeTrackColor = Color(0, 0, 255),
                    inactiveTrackColor = Color(0, 0, 64, 64),
                ),
            )
        }
        DisplayRGB(R, G, B)
    }
}

fun GetSliderColors(thumbColor: Color, activeTrackColor: Color, inactiveTrackColor: Color) : SliderColors{
    return SliderColors(
        thumbColor = thumbColor,
        activeTrackColor = activeTrackColor,
        inactiveTrackColor = inactiveTrackColor,
        activeTickColor = Color(0),
        inactiveTickColor = Color(0),
        disabledThumbColor = Color(0),
        disabledActiveTrackColor = Color(0),
        disabledActiveTickColor = Color(0),
        disabledInactiveTrackColor = Color(0),
        disabledInactiveTickColor = Color(0),
    )
}

@Composable
fun DisplayRGB(R: Int, G: Int, B: Int){
    val color = Color(R, G, B)
    Row{
        Text(
            text = "Selected Color\n($R, $G, $B)",
            modifier = Modifier
                .size(200.dp)
                .fillMaxWidth()
                .background(color = color)
        )
        Column(modifier = Modifier.padding(10.dp)){
            RGBText("R = $R", Color(R, 0, 0))
            RGBText("G = $G", Color(0, G, 0))
            RGBText("B = $B", Color(0, 0, B))
        }
    }
}

@Composable
fun RGBText(text: String, color: Color){
    Text(
        text = text,
        color = Color(255, 255, 255),
        textAlign = TextAlign.Center,
        modifier = Modifier
            .size(180.dp, 60.dp)
            .fillMaxWidth()
            .background(color = color)
    )
}

@Composable
fun Extensions(){
    var count by remember { mutableIntStateOf(0) }
    Row{
        IconButton(onClick = {count++}) {
            Icon(imageVector = Icons.Filled.Add, contentDescription = "add")
        }
        IconButton(onClick = {count = 0}) {
            Icon(imageVector = Icons.Filled.Cancel, contentDescription = "reset")
        }
        IconButton(onClick = {if (count > 1) count--}) {
            Icon(imageVector = Icons.Filled.Remove, contentDescription = "subtract")
        }
    }
    Column{
        var value by remember { mutableStateOf("") }
        TextField(
            value = value,
            onValueChange = { value = it },
            singleLine = true,
        )
        val modifier = Modifier.padding(32.dp, 0.dp)
        Text("Functions:")
        Text(modifier = modifier, text = "double(): ${value.double()}")
        Text(modifier = modifier, text = "isPalindrome(): ${value.isPalindrome()}")
        Text(modifier = modifier, text = "firstWord(): ${value.firstWord()}")
        Text(modifier = modifier, text = "lastWord(): ${value.lastWord()}")
        Text(modifier = modifier, text = "first($count): ${value.first(count)}")
        Text(modifier = modifier, text = "wordCount(): ${value.wordCount()}")
    }
}

fun String.double(): String{
    return this + this
}

fun String.isPalindrome(): Boolean{
    return this.reversed() == this
}

fun String.firstWord(): String{
    return this.split(' ').first()
}

fun String.lastWord(): String{
    return this.split(' ').last()
}

fun String.first(howMany: Int): String{
    return this.take(howMany)
}

fun String.wordCount(): Int{
    return this.split(' ').count()
}

@Composable
fun Guess(){
    var number by remember { mutableIntStateOf(Random.nextInt(1, 101)) }
    var input by remember { mutableStateOf("0") }
    var outcome by remember { mutableStateOf("") }
    Column{
        Row{
            TextField(
                value = input,
                onValueChange = {
                    input = it
                    input = input.filter{ it.isDigit()};
                    if (input.isEmpty())
                        input = "0"
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                label = {Text("Enter a number")},
            )
            Button(
                onClick = {
                    val inputInt: Int = input.toInt()
                    if (inputInt == number) outcome = "Correct!"
                    else if (inputInt < number) outcome = "The number is bigger than that."
                    else outcome = "The number is smaller than that."
                }
            ){
                Text("Submit Guess")
            }
        }
    }
    if (!outcome.isEmpty()){
        Text(text = outcome)
    }
    Button(
        onClick = {
            number = Random.nextInt(1, 101)
            input = "0"
            outcome = ""
        }
    ){
        Text("Reset")
    }
}