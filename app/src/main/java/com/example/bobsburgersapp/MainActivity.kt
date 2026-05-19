package com.example.bobsburgersapp
import androidx.compose.ui.tooling.preview.Preview
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CharacterScreen()
                }
            }
        }
    }
}

@Composable
fun CharacterScreen(viewModel: CharacterViewModel = viewModel()) {
    // Esto hace que la app pida los personajes apenas carga la pantalla
    LaunchedEffect(Unit) {
        viewModel.getCharacters()
    }

    if (viewModel.errorMessage.isNotEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "Error al conectar: ${viewModel.errorMessage}")
        }
    } else {
        // Lista de personajes
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(viewModel.characterListResponse) { character ->
                CharacterItem(character)
            }
        }
    }
}

@Composable
fun CharacterItem(character: Character) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Coil cargando la imagen
            AsyncImage(
                model = character.image,
                contentDescription = "Imagen de ${character.name}",
                modifier = Modifier
                    .size(100.dp)
                    .padding(end = 16.dp),
                contentScale = ContentScale.Crop
            )
            // Textos solicitados: Nombre, Sexo y Primer Episodio
            Column {
                Text(text = character.name, style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Sexo: ${character.gender ?: "No especificado"}")
                Text(text = "1er Episodio: ${character.firstEpisode ?: "No especificado"}")
            }
        }
    }
}

// Importación necesaria para la vista previa


@Preview(showBackground = true)
@Composable
fun PreviewCharacterItem() {
    MaterialTheme {
        // Creamos un personaje de prueba para visualizarlo
        val personajeDePrueba = Character(
            id = 1,
            name = "Bob Belcher",
            gender = "Hombre",
            image = "", // En la vista previa no se cargará la imagen de internet, se verá el espacio
            firstEpisode = "Human Flesh"
        )

        CharacterItem(character = personajeDePrueba)
    }
}