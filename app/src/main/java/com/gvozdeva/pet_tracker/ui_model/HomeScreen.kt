package com.gvozdeva.pet_tracker.ui_model

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gvozdeva.pet_tracker.data.ActionType
import com.gvozdeva.pet_tracker.data.PetAction
import com.gvozdeva.pet_tracker.data.PetDataStore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onProfileClick: () -> Unit,
    onHistoryClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var refresh by remember { mutableStateOf(0) }
    val todayActions = remember(refresh) { PetDataStore.getTodayActions() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Дневник питомца") },
                actions = {
                    IconButton(onClick = onProfileClick) {
                        Icon(Icons.Default.Pets, contentDescription = "Профиль")
                    }

                    IconButton(onClick = onHistoryClick) {
                        Icon(Icons.Default.History, contentDescription = "История")
                    }

                    IconButton(onClick = onSettingsClick) {
                        Icon(Icons.Default.Settings, contentDescription = "Настройки")
                    }
                }

            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "\uD83D\uDC15\u200D\uD83E\uDDBA",
                        fontSize = MaterialTheme.typography.displayMedium.fontSize
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column{
                        Text(
                            text = PetDataStore.pet.name,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${PetDataStore.pet.breed}, ${PetDataStore.pet.age} года",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ActionButton(
                    icon = Icons.Default.Restaurant,
                    label = "Кормить",
                    color = MaterialTheme.colorScheme.primary,
                    onClick = {
                        val newAction = PetAction(
                            id = System.currentTimeMillis().toString(),
                            type = ActionType.FEED,
                            timestamp = System.currentTimeMillis()
                        )
                        PetDataStore.addAction(newAction)
                        refresh++
                    },
                    modifier = Modifier.weight(1f)
                )

                ActionButton(
                    icon = Icons.Default.DirectionsWalk,
                    label = "Гулять",
                    color = MaterialTheme.colorScheme.secondary,
                    onClick = {
                        val newAction = PetAction(
                            id = System.currentTimeMillis().toString(),
                            type = ActionType.WALK,
                            timestamp = System.currentTimeMillis()
                        )
                        PetDataStore.addAction(newAction)
                        refresh++
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ActionButton(
                    icon = Icons.Default.MedicalServices,
                    label = "Лечить",
                    color = MaterialTheme.colorScheme.tertiary,
                    onClick = {
                        val newAction = PetAction(
                            id = System.currentTimeMillis().toString(),
                            type = ActionType.MEDICINE,
                            timestamp = System.currentTimeMillis()
                        )
                        PetDataStore.addAction(newAction)
                        refresh++
                    },
                    modifier = Modifier.weight(1f)
                )

                ActionButton(
                    icon = Icons.Default.Star,
                    label = "Играть",
                    color = MaterialTheme.colorScheme.primary,
                    onClick = {
                        val newAction = PetAction(
                            id = System.currentTimeMillis().toString(),
                            type = ActionType.PLAY,
                            timestamp = System.currentTimeMillis()
                        )
                        PetDataStore.addAction(newAction)
                        refresh++
                    },
                    modifier = Modifier.weight(1f)
                )
            }


            Text(
                text = "Сегодняшние действия",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            if (todayActions.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Text(
                        text = "Нет действий за сегодня",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(todayActions) { action ->
                        TodayActionCard(action)
                    }
                }
            }
        }
    }
}

@Composable
fun ActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(80.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.size(36.dp),
                tint = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = label,
                fontSize = 14.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TodayActionCard(action: PetAction) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = when (action.type) {
                        ActionType.FEED -> Icons.Default.Restaurant
                        ActionType.WALK -> Icons.Default.DirectionsWalk
                        ActionType.MEDICINE -> Icons.Default.MedicalServices
                        ActionType.PLAY -> Icons.Default.Star
                    },
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = when (action.type) {
                        ActionType.FEED -> "Кормление"
                        ActionType.WALK -> "Прогулка"
                        ActionType.MEDICINE -> "Лекарство"
                        ActionType.PLAY -> "Игра"
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
            }

            Text(
                text = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(action.timestamp)),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}