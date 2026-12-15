package uz.kutubxona

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import uz.kutubxona.ui.theme.KutubxonaTheme

/** 1-qadam: Skelet — Scaffold + TopAppBar + FAB. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeningKutubxonamScreen() {
    val kitoblar = remember { mutableStateListOf<Kitob>().apply { addAll(namunaKitoblar) } }
    // Yurakcha holati: sevimli kitob nomlari (burilishda saqlanadi)
    var sevimlilar by rememberSaveable { mutableStateOf(setOf<String>()) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Mening kutubxonam") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                val n = kitoblar.size + 1
                kitoblar.add(Kitob("Yangi kitob $n", "Noma’lum muallif", R.drawable.muqova1))
            }) {
                Icon(Icons.Filled.Add, contentDescription = "Kitob qo‘shish")
            }
        },
    ) { padding ->
        // 3-qadam: LazyColumn + ElevatedCard
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(kitoblar, key = { it.nomi }) { kitob ->
                val sevimli = kitob.nomi in sevimlilar
                KitobKartochka(
                    kitob = kitob,
                    sevimli = sevimli,
                    onYurakcha = {
                        sevimlilar = if (sevimli) sevimlilar - kitob.nomi else sevimlilar + kitob.nomi
                    },
                )
            }
        }
    }
}

@Composable
fun KitobKartochka(kitob: Kitob, sevimli: Boolean, onYurakcha: () -> Unit) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(kitob.muqova),
                contentDescription = kitob.nomi,
                contentScale = ContentScale.Crop, // Crop
                modifier = Modifier
                    .size(width = 72.dp, height = 96.dp)
                    .clip(RoundedCornerShape(12.dp)), // yumaloq burchak
            )
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    kitob.nomi,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    kitob.muallif,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            // Bonus: yurakcha
            IconButton(onClick = onYurakcha) {
                Icon(
                    imageVector = if (sevimli) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Sevimli",
                    tint = if (sevimli) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewLight() = KutubxonaTheme(darkTheme = false) { MeningKutubxonamScreen() }

@Preview(showBackground = true)
@Composable
private fun PreviewDark() = KutubxonaTheme(darkTheme = true) { MeningKutubxonamScreen() }
