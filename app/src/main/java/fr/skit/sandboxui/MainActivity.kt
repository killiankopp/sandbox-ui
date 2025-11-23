package fr.skit.sandboxui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import fr.skit.sandboxui.ui.theme.Purple40
import fr.skit.sandboxui.ui.theme.SandboxUiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SandboxUiTheme {
                var currentScreen by remember { mutableStateOf("home") }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (currentScreen == "home") {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                                .padding(innerPadding)
                        ) {
                            Button(onClick = { currentScreen = "second" }, modifier = Modifier.padding(16.dp)) {
                                Text(text = "Aller à la deuxième page")
                            }

                            Button(onClick = { currentScreen = "third" }, modifier = Modifier.padding(16.dp)) {
                                Text(text = "Aller à la troisième page")
                            }

                            Text("horizontalArrangement = Arrangement.SpaceBetween", modifier = AppStyles.title)
                            StyledRowExample()

                            Text("horizontalArrangement = Arrangement.Center", modifier = AppStyles.title)
                            StyledRowExample2()

                            Text("horizontalArrangement = Arrangement.SpaceAround", modifier = AppStyles.title)
                            StyledRowExample3()

                            Text("horizontalArrangement = Arrangement.SpaceEvenly", modifier = AppStyles.title)
                            StyledRowExample4()

                            StyledBoxExample()

                            Column {
                                VerticalStack(
                                    text1 = "Android",
                                    text2 = "IOS",
                                    text3 = "Kotlin",
                                    modifier = Modifier.padding(innerPadding)
                                )
                                HorizontalStack(
                                    text1 = "Toto",
                                    text2 = "Titi",
                                    text3 = "Tutu",
                                    modifier = Modifier.padding(innerPadding)
                                )
                            }
                        }
                    } else if (currentScreen == "second") {
                        SecondScreen(onBack = { currentScreen = "home" })
                    } else if (currentScreen == "third") {
                        ThirdScreen(onBack = { currentScreen = "home" })
                    }
                }
            }
        }
    }
}

object AppStyles {
    val title = Modifier
        .padding(top = 30.dp)

}

@Composable
fun VerticalStack(text1: String, text2: String, text3: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = text1,
            modifier = Modifier.padding(16.dp),
            fontSize = 24.sp,
            color = Purple40,
        )
        Text(
            text = "Hello Kotlin $text2",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF673AB7)
        )
        Text(
            "Stylé $text3",
            modifier = Modifier
                .padding(16.dp)
                .background(Color(0xFF673AB7)),
            color = Color(0xAF673AB7)
        )
    }
}

@Composable
fun HorizontalStack(text1: String, text2: String, text3: String, modifier: Modifier = Modifier) {
    Row {
        Text(
            text = text1,
            modifier = modifier
        )
        Text(
            text = text2,
            modifier = modifier
        )
        Text(
            text = text3,
            modifier = modifier
        )
    }
}

@Composable
fun StyledRowExample() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 0.dp)
            .background(Color(0xFFE0E0E0))
            .padding(top = 25.dp, start = 12.dp, end = 12.dp, bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Start",
            modifier = Modifier
                .background(Color(0xFFBBDEFB))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            color = Color(0xFF0D47A1)
        )
        Text(
            text = "Center",
            modifier = Modifier
                .background(Color(0xFFC8E6C9))
                .padding(8.dp),
            color = Color(0xFF1B5E20)
        )
        Text(
            text = "End",
            modifier = Modifier
                .background(Color(0xFFFFCDD2))
                .padding(8.dp),
            color = Color(0xFFB71C1C)
        )
    }
}

@Composable
fun StyledRowExample2() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFE0E0E0)),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "Start",
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFBBDEFB))
                .padding(8.dp)
        )
        Text(
            "Center",
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFC8E6C9))
                .padding(8.dp)
        )
        Text(
            "End",
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFFFCDD2))
                .padding(8.dp)
        )
    }
}

@Composable
fun Text1() {
    return Text(
        "Start",
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFBBDEFB))
            .padding(8.dp)
    )
}

@Composable
fun Text2() {
    return Text(
        "Center",
        modifier = Modifier
            .clip(RoundedCornerShape(1.dp))
            .background(Color(0xFFC8E6C9))
            .padding(8.dp)
    )
}

@Composable
fun Text3() {
    return Text(
        "End",
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFFFCDD2))
            .padding(8.dp)
    )
}

@Composable
fun StyledRowExample3() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(1.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFE0E0E0))
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text1()
        Text2()
        Text3()
    }
}

@Composable
fun StyledRowExample4() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFE0E0E0))
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text1()
        Text2()
        Text3()
    }
}

@Composable
fun StyledBoxExample() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .padding(16.dp)
            .background(Color(0xFFE0E0E0))
            .padding(12.dp)
    ) {
        Text(
            text = "Centré",
            modifier = Modifier
                .align(Alignment.Center)
                .background(Color(0xFFBBDEFB))
                .padding(8.dp),
            color = Color(0xFF0D47A1)
        )
        Text(
            text = "Haut gauche",
            modifier = Modifier
                .align(Alignment.TopStart)
                .background(Color(0xFFC8E6C9))
                .padding(8.dp),
            color = Color(0xFF1B5E20)
        )
        Text(
            text = "Bas droite",
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset((-8).dp, (-8).dp)
                .background(Color(0xFFFFCDD2))
                .padding(8.dp),
            color = Color(0xFFB71C1C)
        )
    }
}