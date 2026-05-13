package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// -------------------- DATA MODEL --------------------
data class ArtItem(
    val imageRes: Int,
    val title: String,
    val subtitle: String,
    val description: String
)

// -------------------- MAIN ACTIVITY --------------------
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceApp()
        }
    }
}

// -------------------- APP ROOT --------------------
@Composable
fun ArtSpaceApp() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        ArtSpaceScreen()
    }
}

// -------------------- UI SCREEN --------------------
@Composable
fun ArtSpaceScreen() {

    val artworks = listOf(
        ArtItem(
            R.drawable.krs,
            "Krishna Raja Sagar Dam (1932)",
            "Mandya, Karnataka",
            "Built across the Cauvery River in Mandya, Karnataka. Designed under Sir M. Visvesvaraya, it is a major source of irrigation and drinking water and is famous for Brindavan Gardens."
        ),
        ArtItem(
            R.drawable.download,
            "Mysore Palace (1912)",
            "Royal Heritage of Karnataka",
            "A historic royal residence in Mysuru designed by Henry Irwin. The palace reflects Indo-Saracenic architecture and is the cultural symbol of the Wodeyar dynasty."
        ),
        ArtItem(
            R.drawable.art2,
            "Gol Gumbaz (1656)",
            "Vijayapura – Whispering Gallery",
            "A 17th-century monument in Vijayapura, Karnataka. It is the mausoleum of Mohammed Adil Shah and is famous for its massive dome and Whispering Gallery."
        )
    )

    var currentIndex by remember { mutableStateOf(0) }
    val currentArt = artworks[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // -------- IMAGE --------
        Image(
            painter = painterResource(currentArt.imageRes),
            contentDescription = currentArt.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // -------- TITLE --------
        Text(
            text = currentArt.title,
            fontSize = 22.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        // -------- SUBTITLE --------
        Text(
            text = currentArt.subtitle,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(10.dp))

        // -------- DESCRIPTION --------
        Text(
            text = currentArt.description,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(250.dp))

        // -------- PREVIOUS / NEXT BUTTONS --------
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(
                onClick = {
                    currentIndex =
                        if (currentIndex == 0) artworks.lastIndex
                        else currentIndex - 1
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Previous")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {
                    currentIndex = (currentIndex + 1) % artworks.size
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Next")
            }
        }
    }
}

// -------------------- PREVIEW --------------------
@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceApp()
}