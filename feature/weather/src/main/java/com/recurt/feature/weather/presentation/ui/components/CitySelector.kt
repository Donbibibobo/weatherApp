package com.recurt.feature.weather.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.recurt.feature.weather.domain.model.City
import com.recurt.feature.weather.presentation.WeatherState

@Composable
fun CitySelector(
    state: WeatherState,
    onCitySelected: (City) -> Unit,
    onToggleDropdown: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Card(
            shape = RoundedCornerShape(8.dp),
            backgroundColor = Color(0xFF2A3B50),
            elevation = 4.dp,
            modifier = Modifier
                .clickable { onToggleDropdown() }
        ) {
            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (state.selectedCity is City.CurrentLocation) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Current Location",
                        tint = Color.White,
                        modifier = Modifier
                            .size(20.dp)
                            .padding(end = 8.dp)
                    )
                }

                Text(
                    text = state.selectedCity?.name.orEmpty(),
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.width(8.dp))

                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Dropdown",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        DropdownMenu(
            expanded = state.isCityDropdownExpanded,
            onDismissRequest = { onToggleDropdown() },
            modifier = Modifier
                .background(Color(0xFF2A3B50))
                .widthIn(min = 150.dp)
        ) {
            state.availableCities.forEach { city ->
                DropdownMenuItem(
                    onClick = { onCitySelected(city) },
                    modifier = Modifier
                        .background(
                            if (city == state.selectedCity)
                                Color(0xFF1E5A8E).copy(alpha = 0.3f)
                            else
                                Color.Transparent
                        )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (city is City.CurrentLocation) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier
                                    .size(18.dp)
                                    .padding(end = 8.dp)
                            )
                        }
                        Text(
                            text = city.name,
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}