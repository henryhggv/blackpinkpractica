package com.example.blackpink

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.blackpink.ui.theme.BlackpinkTheme

data class BpDay(
    val day: Int,
    val title: String,
    val description: String,
    val imageRes: Int
)

val bpDays = listOf(
    BpDay(1, "Jennie Day", "Jennie nos enseña a brillar con confianza y estilo. Frase: 'You know you love me!'", R.drawable.jennie),
    BpDay(2, "Lisa Dance", "Lisa muestra cómo la pasión convierte cada paso en arte.", R.drawable.lisa),
    BpDay(3, "Jisoo Style", "Jisoo representa elegancia y dulzura, un ícono de moda.", R.drawable.jisoo),
    BpDay(4, "Rosé Voice", "Rosé nos inspira con su voz única y su autenticidad.", R.drawable.rose),
    BpDay(5, "BLACKPINK Debut", "Recuerda el debut del grupo con 'Boombayah' (2016).", R.drawable.blackpink1),
    BpDay(6, "BLINK Love", "Agradecimiento a los fans BLINK por su apoyo incondicional.", R.drawable.blink),
    BpDay(7, "Jennie Solo", "El tema 'SOLO' marcó la independencia y poder femenino.", R.drawable.solo),
    BpDay(8, "Lisa Money", "‘Money’ rompió récords y mostró la energía pura de Lisa.", R.drawable.money),
    BpDay(9, "Jisoo Flower", "‘Flower’ brilla con la elegancia y carisma de Jisoo.", R.drawable.flower),
    BpDay(10, "Rosé Gone", "‘Gone’ expresa emociones profundas con belleza y melancolía.", R.drawable.gone),
    BpDay(11, "Born Pink", "El álbum ‘Born Pink’ redefine la era del grupo.", R.drawable.bornpink),
    BpDay(12, "World Tour", "BLACKPINK conquistó escenarios en todo el mundo.", R.drawable.tour),
    BpDay(13, "Jennie Calvin Klein", "Icono de moda global y embajadora de estilo.", R.drawable.jennie_ck),
    BpDay(14, "Lisa Celine", "Lisa brilla como embajadora de Celine y Bulgari.", R.drawable.lisa_celine),
    BpDay(15, "Jisoo Dior", "Jisoo deslumbra como musa de Dior.", R.drawable.jisoo_dior),
    BpDay(16, "Rosé Yves Saint Laurent", "Rosé muestra elegancia y sencillez como rostro de YSL.", R.drawable.rose_ysl),
    BpDay(17, "BLACKPINK Coachella", "Hicieron historia al ser el primer grupo femenino de K-pop en Coachella.", R.drawable.coachella),
    BpDay(18, "Dance Practice", "Cada coreografía demuestra su sincronía y energía.", R.drawable.practice),
    BpDay(19, "Behind The Scenes", "Momentos divertidos y naturales entre las integrantes.", R.drawable.bts),
    BpDay(20, "Friendship", "Su unión y cariño las hacen aún más especiales.", R.drawable.friendship),
    BpDay(21, "Makeup Style", "Looks icónicos que marcan tendencia mundial.", R.drawable.makeup),
    BpDay(22, "Fashion Icons", "Cada integrante tiene un estilo único e inspirador.", R.drawable.fashion),
    BpDay(23, "BLINK Art", "Arte hecho por fans para celebrar a BLACKPINK.", R.drawable.fanart),
    BpDay(24, "Music Videos", "Videoclips visualmente impactantes y llenos de poder.", R.drawable.mv),
    BpDay(25, "Lightstick", "El martillo rosa, símbolo del fandom.", R.drawable.lightstick),
    BpDay(26, "Concert Energy", "Sus presentaciones en vivo son pura adrenalina.", R.drawable.concert),
    BpDay(27, "Awards", "BLACKPINK ha recibido premios internacionales por su talento.", R.drawable.awards),
    BpDay(28, "K-pop Queens", "El grupo femenino más influyente del K-pop.", R.drawable.queens),
    BpDay(29, "Future", "El futuro de BLACKPINK brilla con nuevas oportunidades.", R.drawable.future),
    BpDay(30, "Thank You, BLINK", "Un agradecimiento por acompañarlas en cada paso.", R.drawable.thankyou)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BlackpinkTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BpList(bpDays)
                }
            }
        }
    }
}

@Composable
fun BpList(days: List<BpDay>) {
    LazyColumn(
        modifier = Modifier.padding(8.dp)
    ) {
        items(days) { day ->
            BpCard(day)
        }
    }
}

@Composable
fun BpCard(day: BpDay) {
    var expanded by remember { mutableStateOf(false) }


    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = day.imageRes),
                contentDescription = day.title,
                modifier = Modifier
                    .height(200.dp)
                    .fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Día ${day.day}: ${day.title}",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Text(
                    text = day.description,
                    modifier = Modifier.padding(top = 8.dp),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }


}