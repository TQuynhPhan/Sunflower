package com.example.sunflower.garden

import androidx.activity.compose.ReportDrawn
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.model.Plant
import com.example.model.PlantAndGardenPlantings
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun GardenScreen(
    addPlantClick: () -> Unit,
    onPlantClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: GardenViewModel = hiltViewModel()
) {
    val gardenPlantingList by viewModel.gardenPlantingList.collectAsStateWithLifecycle()
    if (gardenPlantingList.isEmpty())
        EmptyGarden(addPlantClick, modifier)
    else
        GardenList(gardenPlantingList, onPlantClick, modifier)
}

@Composable
fun EmptyGarden(addPlantClick: () -> Unit, modifier: Modifier) {
    ReportDrawn() //related to App startup, check more in the Android documents
    Column(
        modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Your garden is empty")
        Spacer(Modifier.height(20.dp))
        Button(onClick = addPlantClick) {
            Text(text = "Add plant")
        }
    }
}

@Composable
fun GardenList(
    gardenPlantingList: List<PlantAndGardenPlantings>,
    onPlantClick: (String) -> Unit,
    modifier: Modifier
) {
    LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = modifier) {
        items(items = gardenPlantingList, key = { it.plant.plantId }) { plantAndGardenPlantings ->
            GardenListItem(plantAndGardenPlantings, onPlantClick, modifier = Modifier.padding(8.dp))
        }
    }
}

@Composable
fun GardenListItem(
    plantAndGardenPlantings: PlantAndGardenPlantings,
    onPlantClick: (String) -> Unit,
    modifier: Modifier
) {
    val gardenPlanting = plantAndGardenPlantings.gardenPlantings.firstOrNull()
    Card(
        modifier = modifier.clickable(onClick = { onPlantClick(plantAndGardenPlantings.plant.plantId) }),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("https://mars.nasa.gov/msl-raw-images/msss/01000/mcam/1000MR0044631300503690E01_DXXX.jpg")
                    .crossfade(true)
                    .build(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(95.dp),
                contentDescription = "",
                contentScale = ContentScale.Crop
            )
            Text(
                text = plantAndGardenPlantings.plant.name,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .padding(top = 16.dp, start = 8.dp, end = 8.dp)
            )
            Text(
                text = SimpleDateFormat(
                    "MMM d, yyyy",
                    Locale.US
                ).format(gardenPlanting?.plantDate?.time ?: Calendar.getInstance().time),
                modifier = Modifier
                    .padding(top = 8.dp, bottom = 16.dp, start = 8.dp, end = 8.dp)
            )
        }
    }
}