package com.project26

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.project26.ui.theme.Project26Theme

@Composable
fun Tela3Screen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF5E8790))
    ) {
        Tela3TopBar()

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Tela3CategoryCard(
                    icon = "👠",
                    title = "Woman",
                    backgroundColor = Color(0xFFA1BABA),
                    modifier = Modifier.weight(1f)
                )
                Tela3CategoryCard(
                    icon = "👔",
                    title = "Man",
                    backgroundColor = Color(0xFF9AB7B2),
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Tela3CategoryCard(
                    icon = "🍼",
                    title = "Baby",
                    backgroundColor = Color(0xFF6E949C),
                    modifier = Modifier.weight(1f)
                )
                Tela3CategoryCard(
                    icon = "✈",
                    title = "Travel",
                    backgroundColor = Color(0xFF5B858D),
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Tela3CategoryCard(
                    icon = "📱",
                    title = "Tech",
                    backgroundColor = Color(0xFF426E79),
                    modifier = Modifier.weight(1f)
                )
                Tela3CategoryCard(
                    icon = "☕",
                    title = "Food&Drink",
                    backgroundColor = Color(0xFF2F5E69),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun Tela3TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF8DB6B8))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "◈",
            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier.padding(end = 8.dp)
        )

        Text(
            text = "Categories",
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp
        )
    }
}

@Composable
fun Tela3CategoryCard(
    icon: String,
    title: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .border(1.dp, Color(0x22000000))
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = icon,
                fontSize = 42.sp,
                color = Color.White
            )

            Text(
                text = title,
                fontSize = 22.sp,
                color = Color.White,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Tela3Preview() {
    Project26Theme {
        Tela3Screen()
    }
}