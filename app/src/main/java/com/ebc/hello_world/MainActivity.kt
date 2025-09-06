package com.ebc.hello_world

import android.R
import android.R.attr.value
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.ebc.hello_world.ui.theme.HelloworldTheme
import org.w3c.dom.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDark by rememberSaveable { mutableStateOf( false) }
            HelloworldTheme(darkTheme = isDark) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MiPrimerComponente(
                        modifier = Modifier.padding(innerPadding),
                        isDark = isDark,
                        changeVisualMode = {isDark = it}
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MiPrimerComponente(
    modifier: Modifier = Modifier, //Parámetro
    isDark: Boolean = false, //Parámetro
    changeVisualMode: (Boolean) -> Unit = {} //Parámetro
) {


    val meGusta = remember { mutableIntStateOf(0) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(text = "Tiger")
        Text(text = "Scrappy")
        Text(text = "Panfilo")
        Encabezado()
        Encabezado(texto = "Sergio",
            color = Color.Blue, colorFondo = Color.Yellow)
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {
                meGusta.value++
            }
        ) {

            Text(text="Me gustaaaa! ${meGusta.value}")
        }
        Spacer(modifier = Modifier.height(20.dp))
        Switch(
            checked = isDark,
            onCheckedChange = {
                changeVisualMode(it)

            }
        )

    }


}



@Composable
fun Encabezado(
    texto: String = "Dummy", color: Color = Color.Red
    ,
    colorFondo: Color = Color.Cyan,
    modifier: Modifier = Modifier) {
    Text(
        text = texto, color = color,
        modifier = Modifier
            .background(colorFondo)
            .clickable{
                println("Hiciste click")
            }
    )

}

