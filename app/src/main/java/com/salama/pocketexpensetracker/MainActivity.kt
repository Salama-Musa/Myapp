package com.salama.pocketexpensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.salama.pocketexpensetracker.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PocketExpenseTrackerTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf("expenses") }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = DarkPink) {
                NavigationBarItem(
                    icon = { Icon(painterResource(R.drawable.ic_expenses), "Expenses") },
                    label = { Text("Expenses") },
                    selected = selectedTab == "expenses",
                    onClick = { selectedTab = "expenses" },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = DarkPink,
                        selectedTextColor = DarkPink,
                        unselectedIconColor = BabyPink,
                        unselectedTextColor = BabyPink
                    )
                )
                NavigationBarItem(
                    icon = { Icon(painterResource(R.drawable.ic_savings), "Savings") },
                    label = { Text("Savings") },
                    selected = selectedTab == "savings",
                    onClick = { selectedTab = "savings" },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = DarkPink,
                        selectedTextColor = DarkPink,
                        unselectedIconColor = BabyPink,
                        unselectedTextColor = BabyPink
                    )
                )
                NavigationBarItem(
                    icon = { Icon(painterResource(R.drawable.ic_reports), "Reports") },
                    label = { Text("Reports") },
                    selected = selectedTab == "reports",
                    onClick = { selectedTab = "reports" },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = DarkPink,
                        selectedTextColor = DarkPink,
                        unselectedIconColor = BabyPink,
                        unselectedTextColor = BabyPink
                    )
                )
            }
        },
        floatingActionButton = {
            if (selectedTab == "expenses") {
                FloatingActionButton(
                    onClick = { ExpenseDialogState.show = true },
                    containerColor = DarkPink,
                    contentColor = BlackText
                ) {
                    Text("+", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                "expenses" -> ExpensesScreen()
                "savings" -> SavingsScreen()
                "reports" -> ReportsScreen()
            }
        }
    }

    if (ExpenseDialogState.show) AddExpenseDialog()
}

object ExpenseDialogState {
    var show by mutableStateOf(false)
}

@Composable
fun ExpensesScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkPink)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Expenses", style = MaterialTheme.typography.titleLarge, color = BlackText)
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BabyPink)
                .padding(16.dp)
        ) {
            Text("Track your daily expenses here 💸", color = BlackText)
        }
    }
}

@Composable
fun SavingsScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkPink)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Savings", style = MaterialTheme.typography.titleLarge, color = BlackText)
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BabyPink)
                .padding(16.dp)
        ) {
            Text("Manage your savings goals 🏦", color = BlackText)
        }
    }
}

@Composable
fun ReportsScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkPink)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Reports", style = MaterialTheme.typography.titleLarge, color = BlackText)
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BabyPink)
                .padding(16.dp)
        ) {
            Text("View reports and charts 📊", color = BlackText)
        }
    }
}

@Composable
fun AddExpenseDialog() {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = { ExpenseDialogState.show = false },
        confirmButton = {
            TextButton(onClick = { ExpenseDialogState.show = false }) {
                Text("Save", color = DarkPink)
            }
        },
        dismissButton = {
            TextButton(onClick = { ExpenseDialogState.show = false }) {
                Text("Cancel", color = BlackText)
            }
        },
        title = { Text("Add Expense", color = BlackText) },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") }
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") }
                )
            }
        },
        containerColor = BabyPink
    )
}