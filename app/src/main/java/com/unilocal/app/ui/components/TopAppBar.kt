package com.unilocal.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.unilocal.app.data.models.User
import com.unilocal.app.data.models.UserRole

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(
    currentUser: User?,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    TopAppBar(
        title = {
            Text(
                text = "uniLocal",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        },
        actions = {
            if (currentUser != null) {
                // User is logged in
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Favorites button
                    IconButton(onClick = { onNavigate("favorites") }) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Favoritos"
                        )
                    }
                    
                    // Dashboard button
                    IconButton(
                        onClick = {
                            when (currentUser.role) {
                                UserRole.MODERATOR -> onNavigate("moderator_dashboard")
                                UserRole.USER -> onNavigate("user_dashboard")
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Dashboard,
                            contentDescription = "Panel"
                        )
                    }
                    
                    // User menu
                    Box {
                        IconButton(onClick = { showMenu = true }) {
                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = "Usuario"
                            )
                        }
                        
                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Perfil") },
                                onClick = {
                                    showMenu = false
                                    onNavigate("user_dashboard")
                                },
                                leadingIcon = {
                                    Icon(Icons.Default.Person, contentDescription = null)
                                }
                            )
                            
                            if (currentUser.role == UserRole.USER) {
                                DropdownMenuItem(
                                    text = { Text("Crear Lugar") },
                                    onClick = {
                                        showMenu = false
                                        onNavigate("create_place")
                                    },
                                    leadingIcon = {
                                        Icon(Icons.Default.Add, contentDescription = null)
                                    }
                                )
                            }
                            
                            Divider()
                            
                            DropdownMenuItem(
                                text = { Text("Cerrar Sesión") },
                                onClick = {
                                    showMenu = false
                                    onLogout()
                                },
                                leadingIcon = {
                                    Icon(Icons.Default.ExitToApp, contentDescription = null)
                                }
                            )
                        }
                    }
                }
            } else {
                // User is not logged in
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TextButton(onClick = { onNavigate("login") }) {
                        Text("Iniciar Sesión")
                    }
                    
                    Button(onClick = { onNavigate("register") }) {
                        Text("Registrarse")
                    }
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.primary
        )
    )
}