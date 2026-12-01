package com.example.greetingcard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.greetingcard.ui.theme.GreetingCardTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlexAlignSelf
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonGroupDefaults.HorizontalArrangement



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize().padding(0.dp)) { innerPadding ->
                    Column(
                        modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(0.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                    Btn() }
                }
            }
        }
    }
}



@Preview
@Composable
fun Btn(){
    val something = remember {mutableStateListOf("")}
    val something1 = remember {mutableStateListOf("")}
    var Showtext by remember { mutableStateOf(false) }
    var Showtext1 by remember { mutableStateOf(false) }
    var Showtext3 by remember { mutableStateOf(false) }
    var Showtext2 by remember { mutableStateOf(false) }
    Text(text = something.joinToString(""))
    Column(verticalArrangement = Arrangement.spacedBy(8.dp) ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
            onClick = {something.add("1")}, modifier = Modifier.width(60.dp).height(60.dp)) {
            Text(text = "1")
        }
        OutlinedButton(
            onClick = {something.add("2") }, modifier = Modifier.width(60.dp).height(60.dp)) {
            Text(text = "2")
        }
        OutlinedButton(
            onClick = {something.add("3")  }, modifier = Modifier.width(60.dp).height(60.dp)) {
            Text(text = "3")
        }}
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = {something.add("4")  }, modifier = Modifier.width(60.dp).height(60.dp)) {
                Text(text = "4")
            }
            OutlinedButton(
                onClick = {something.add("5")  }, modifier = Modifier.width(60.dp).height(60.dp)) {
                Text(text = "5")
            }

            OutlinedButton(
                onClick = {something.add("6")  }, modifier = Modifier.width(60.dp).height(60.dp)) {
                Text(text = "6")
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(
            onClick = {something.add("7")  }, modifier = Modifier.width(60.dp).height(60.dp)) {
            Text(text = "7")
        }
        OutlinedButton(
            onClick = {something.add("8")  }, modifier = Modifier.width(60.dp).height(60.dp)) {
            Text(text = "8")
        }
        OutlinedButton(
            onClick = {something.add("9")  }, modifier = Modifier.width(60.dp).height(60.dp)) {
            Text(text = "9")
        }
        }
        OutlinedButton(
            onClick = {something.add("0")  }, modifier = Modifier.width(60.dp).height(60.dp).align(
                Alignment.CenterHorizontally)) {
            Text(text = "0")
        }

    }
    OutlinedButton(onClick = ({something1.addAll(something);something.clear()})) {
    Text(text="Enter another number")
    }


    val firstvalue = something.joinToString("").toIntOrNull()?:0
    val secondvalue = something1.joinToString ("").toIntOrNull()?:0
    val add = firstvalue+secondvalue
    val mul = firstvalue*secondvalue
    val div = if (firstvalue!=0 )
    {secondvalue/firstvalue}
    else (println("Cannot divide"))
    val sub = secondvalue-firstvalue
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
    OutlinedButton(onClick = {Showtext=true;Showtext1=false;Showtext2=false;Showtext3=false}) {
        Text(text="Add")
    }
    OutlinedButton(onClick = ({Showtext1=true;Showtext2=false;Showtext=false;Showtext3=false})) {
        Text(text="Sub")
    }
    OutlinedButton(onClick = ({Showtext2=true;Showtext1=false;Showtext=false;Showtext3=false})) {
        Text(text="Mul")
    }
    OutlinedButton(onClick = ({Showtext3=true;Showtext1=false;Showtext2=false;Showtext=false})) {
        Text(text="Div")
    } }
    OutlinedButton(onClick = ({something.clear();something1.clear();Showtext=false;Showtext1 = false;Showtext2 = false;Showtext3 = false})) {
        Text(text="Clear")
    }
    if (Showtext == true){
        Text(text="Result for addition = $add")}
    if (Showtext1 == true){
        Text(text="Result for subtraction = $sub")}
    if (Showtext2 == true){
        Text(text="Result for multiplication = $mul")}
    if (Showtext3 == true){
        Text(text="Result for divison = $div")}


}


