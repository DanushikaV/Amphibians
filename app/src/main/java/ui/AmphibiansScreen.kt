package ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import data.Amphibian

private val AccentBlue = Color(0xFF0066CC)
private val DarkBlue = Color(0xFF002244)
private val LightBlue = Color(0xFFE6F0FA)
private val DescriptionColor = Color(0xFF475569)
private val BorderBlue = Color(0xFFE2E8F0)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmphibiansScreen(
    amphibiansViewModel: AmphibiansViewModel =
        viewModel(factory = AmphibiansViewModel.Factory)
) {
    val uiState by amphibiansViewModel.uiState
        .collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Amphibians")
                }
            )
        }
    ) { paddingValues ->
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.errorMessage != null -> {
                Column(
                    modifier = Modifier.fillMaxSize().padding(paddingValues),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(uiState.errorMessage!!)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            amphibiansViewModel.getAmphibians()
                        }
                    ) {
                        Text("Retry")
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(paddingValues),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    itemsIndexed(items = uiState.amphibians, key = { _, amphibian -> amphibian.name }
                    ) { index, amphibian ->
                        AmphibianEntry(
                            amphibian = amphibian,
                            number = index + 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AmphibianEntry(
    amphibian: Amphibian,
    number: Int
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = "NO. %02d".format(number),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
            color = AccentBlue
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = amphibian.name,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = DarkBlue
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = amphibian.type.uppercase(),
            modifier = Modifier.clip(RoundedCornerShape(50)).background(LightBlue).padding(
                    horizontal = 12.dp,
                    vertical = 5.dp
                ),
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
            color = DarkBlue
        )

        Spacer(modifier = Modifier.height(14.dp))

        AsyncImage(
            model = amphibian.imageUrl,
            contentDescription = amphibian.name,
            modifier = Modifier.fillMaxWidth().height(220.dp).clip(RoundedCornerShape(15.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = amphibian.description,
            fontSize = 13.sp,
            lineHeight = 21.sp,
            color = DescriptionColor
        )

        Spacer(modifier = Modifier.height(17.dp))

        Box(
            modifier = Modifier.fillMaxWidth().height(1.dp).background(BorderBlue)
        )
    }
}
