package com.example.gamedj.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamedj.data.dao.GameWithStats
import com.example.gamedj.data.model.ReviewEntity
import com.example.gamedj.ui.controller.MainViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen(
    vm: MainViewModel,
    userId: Long,
    onLogout: () -> Unit,
    onOpenCamera: () -> Unit,
    onOpenGallery: () -> Unit
) {
    val items by vm.games.collectAsState()
    var editing: GameWithStats? by remember { mutableStateOf(null) }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val showScrollToTop = remember { derivedStateOf { listState.firstVisibleItemIndex > 0 } }

    var menuOpen by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val uiMsg by vm.uiMsg.collectAsState()

    LaunchedEffect(uiMsg) {
        uiMsg?.let {
            snackbarHostState.showSnackbar(it)
            vm.clearUiMsg()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "GameRateDj",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = { menuOpen = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Más")
                    }
                    DropdownMenu(
                        expanded = menuOpen,
                        onDismissRequest = { menuOpen = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Tomar foto") },
                            onClick = {
                                menuOpen = false
                                onOpenCamera()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Ver fotos tomadas") },
                            onClick = {
                                menuOpen = false
                                onOpenGallery()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Cerrar sesión") },
                            onClick = {
                                menuOpen = false
                                onLogout()
                            }
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            if (showScrollToTop.value) {
                FloatingActionButton(
                    onClick = {
                        scope.launch(Dispatchers.Main) {
                            listState.animateScrollToItem(0)
                        }
                    }
                ) {
                    Text("Arriba")
                }
            }
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(items) { g ->
                GameCard(
                    g = g,
                    vm = vm,
                    onReviewClick = { editing = g }
                )
            }
        }
    }

    editing?.let { g ->
        ReviewEditorDialog(
            gameTitle = g.title,
            onDismiss = { editing = null },
            onSave = { stars, comment ->
                vm.upsertReview(
                    userId = userId,
                    gameId = g.gameId,
                    stars = stars,
                    comment = comment
                )
            },
            onDelete = { vm.deleteReview(userId, g.gameId) }
        )
    }
}

@Composable
private fun GameCard(
    g: GameWithStats,
    vm: MainViewModel,
    onReviewClick: () -> Unit
) {
    var expanded by rememberSaveable(g.gameId) { mutableStateOf(false) }

    Card {
        Column(Modifier.padding(16.dp)) {

            val imageRes = remember(g.title) { GameArt.imageForTitle(g.title) }
            Image(
                painter = painterResource(imageRes),
                contentDescription = "Portada de ${g.title}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                g.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                "${g.platform} • ${g.releaseYear}",
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 14.sp
            )

            val avg = g.avgStars?.let { String.format(Locale.getDefault(), "%.1f", it) } ?: "—"

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "⭐",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(end = 4.dp)
                )
                Text(
                    text = "Promedio: $avg  (${g.reviewsCount} reseñas)",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onReviewClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Opinar", fontSize = 16.sp)
                }

                Button(
                    onClick = { expanded = !expanded },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = if (expanded) "Ocultar reseñas" else "Ver reseñas",
                        fontSize = 16.sp
                    )
                }
            }

            if (expanded) {
                ReviewsList(
                    gameId = g.gameId,
                    vm = vm,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun ReviewsList(
    gameId: Long,
    vm: MainViewModel,
    modifier: Modifier = Modifier
) {
    val reviews: List<ReviewEntity> by vm.reviewsFor(gameId)
        .collectAsState(initial = emptyList())
    val fmt = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()) }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (reviews.isEmpty()) {
            Text("No hay reseñas todavía.", style = MaterialTheme.typography.bodyMedium)
        } else {
            reviews.forEach { r ->
                Card {
                    Column(Modifier.padding(12.dp)) {
                        val starsText =
                            String.format(Locale.getDefault(), "%.1f", r.stars)
                        Text(
                            "⭐ $starsText  —  ${fmt.format(r.createdAt)}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (r.comment.isNotBlank()) {
                            Text(
                                r.comment,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}





