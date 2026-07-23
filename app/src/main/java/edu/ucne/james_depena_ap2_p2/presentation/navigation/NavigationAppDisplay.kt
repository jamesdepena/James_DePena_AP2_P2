package edu.ucne.james_depena_ap2_p2.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import edu.ucne.james_depena_ap2_p2.presentation.model.edit.EditGastoScreen
import edu.ucne.james_depena_ap2_p2.presentation.model.list.ListGastoScreen

@Composable
fun NavigationAppDisplay() {
    val backStack = rememberNavBackStack(Screen.GastoList)

    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider {

            entry<Screen.GastoList> {
                ListGastoScreen(
                    onAddGasto = { backStack.add(Screen.GastoEdit(id = null)) },
                    onGastoClick = { id -> backStack.add(Screen.GastoEdit(id = id)) }
                )
            }

            entry<Screen.GastoEdit> { key ->
                EditGastoScreen(
                    gastoId = key.id,
                    onBack = { backStack.removeAt(backStack.size - 1) }
                )
            }
        }
    )
}