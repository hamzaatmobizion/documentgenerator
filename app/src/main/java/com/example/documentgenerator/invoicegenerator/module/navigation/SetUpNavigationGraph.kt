package com.example.documentgenerator.invoicegenerator.module.navigation

import android.transition.Slide
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.screens.AddCompanyScreen
import com.example.documentgenerator.invoicegenerator.module.screens.AddCustomerScreen
import com.example.documentgenerator.invoicegenerator.module.screens.AddNewOrderScreen
import com.example.documentgenerator.invoicegenerator.module.screens.AddOrderScreen
import com.example.documentgenerator.invoicegenerator.module.screens.AddProductScreen
import com.example.documentgenerator.invoicegenerator.module.screens.CompanyScreen
import com.example.documentgenerator.invoicegenerator.module.screens.CustomerScreen
import com.example.documentgenerator.invoicegenerator.module.screens.HomeScreen
import com.example.documentgenerator.invoicegenerator.module.screens.OrderScreen
import com.example.documentgenerator.invoicegenerator.module.screens.ProductScreen
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.OrderDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.OrderItemsDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel


@Composable
fun MainScreensNavigation(
    navHostController: NavHostController,
    modifier: Modifier = Modifier,
    customerDataViewModel: CustomerDataViewModel = viewModel(),
    companyDataViewModel: CompanyDataViewModel = viewModel(),
    productDataViewModel: ProductDataViewModel = viewModel(),
    orderDataViewModel: OrderDataViewModel = viewModel()
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
//            .background(colorResource(R.color.background_color))
    ) {
        NavHost(navHostController, startDestination = NavigationRoutes.homeScreen) {
            composable(NavigationRoutes.homeScreen) {
                HomeScreen(navHostController)
            }
            composable(
                route = NavigationRoutes.homeScreen + "/{tabIndex}",
                arguments = listOf(navArgument("tabIndex") { type = NavType.IntType })
            ) { backStackEntry ->
                val tabIndex = backStackEntry.arguments?.getInt("tabIndex") ?: 0
                HomeScreen(navHostController, defaultTabIndex = tabIndex)
            }

//        composable(NavigationRoutes.AddCompanyScreen) {
//            AddCompanyScreen(navHostController, companyDataViewModel)
//        }
            composable(
                route = NavigationRoutes.AddCompanyScreen + "/{companyId}",

                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { fullWidth -> fullWidth },
                        animationSpec = tween(450, )

                    )
                },
//                exitTransition = { fadeOut(animationSpec = tween(600)) },
                arguments = listOf(navArgument("companyId") {
                    type = NavType.IntType
//                defaultValue = -1
                })
            ) { backStackEntry ->

                val companyIdArg = backStackEntry.arguments?.getInt("companyId")
                val companyId = if (companyIdArg == -1) null else companyIdArg
                AddCompanyScreen(
                    navController = navHostController,
                    companyId = companyId,
                    companyDataViewModel = companyDataViewModel
                )
            }
            composable(
                route = NavigationRoutes.AddCustomerScreen + "/{customerId}", enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { fullWidth -> fullWidth },
                        animationSpec = tween(450)
                    )
                },
//            exitTransition = { fadeOut(animationSpec = tween(600)) },
                arguments = listOf(
                    navArgument("customerId") {
                        type = NavType.IntType
//                defaultValue = -1
                    })
            ) { backStackEntry ->
                val customerIdArg = backStackEntry.arguments?.getInt("customerId")
                val customerId = if (customerIdArg == -1) null else customerIdArg
                AddCustomerScreen(
                    navController = navHostController,
                    customerId = customerId,
                    customerDataViewModel = customerDataViewModel
                )
            }
//        composable(NavigationRoutes.AddProductScreen) {
//            AddProductScreen(navHostController, productDataViewModel)
//        }
            composable(
                NavigationRoutes.AddProductScreen + "/{productId}", enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { fullWidth -> fullWidth },
                        animationSpec = tween(450)
                    )
                },
//            exitTransition = { fadeOut(animationSpec = tween(600)) },
                arguments = listOf(
                    navArgument("productId") {
                        type = NavType.IntType
//                defaultValue = -1
                    })
            ) { backStackEntry ->
                val productIdArg = backStackEntry.arguments?.getInt("productId")
                val productId = if (productIdArg == -1) null else productIdArg
                AddProductScreen(
                    navController = navHostController,
                    productId = productId,
                    productDataViewModel = productDataViewModel
                )
            }
            composable(NavigationRoutes.AddOrderScreen+ "/{orderId}",
                enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(450, )

                )
            }, arguments = listOf(navArgument("orderId"){
                type = NavType.IntType
            })
            ){backstackEntry->
                val orderIdArg = backstackEntry.arguments?.getInt("orderId")
                val orderId = if(orderIdArg == -1) null else orderIdArg
//                AddOrderScreen()
                AddNewOrderScreen(navHostController,orderId = orderId)
            }

        }
    }
}

@Composable
fun ContentBottomScreens(
    navHostController: NavHostController,
    parentNavHostController: NavHostController, // <-- Add this
    modifier: Modifier = Modifier,
    selectedIndex: Int,
    customerDataViewModel: CustomerDataViewModel = viewModel(),
    companyDataViewModel: CompanyDataViewModel = viewModel(),
    productDataViewModel: ProductDataViewModel = viewModel(),
    orderDataViewModel: OrderDataViewModel = viewModel(),
    orderItemDataViewModel: OrderItemsDataViewModel= viewModel()
) {
    NavHost(navHostController, startDestination = NavigationRoutes.ordersScreen) {


        when (selectedIndex) {
            0 -> {
                composable(NavigationRoutes.ordersScreen) {

//                    OrderScreen(
//                        navHostController,
//                        modifier,
//                        customerDataViewModel,
//                        companyDataViewModel,
//                        productDataViewModel,
//                        orderDataViewModel
//                    )
                    OrderScreen(navHostController, parentNavHostController,modifier, orderItemDataViewModel)
                }
            }

            1 -> {
                composable(NavigationRoutes.productsScreen) {
                    ProductScreen(
                        navHostController,
                        parentNavHostController,
                        modifier,
                        productDataViewModel
                    )
                }
            }

            2 -> {
                composable(NavigationRoutes.customersScreen) {
                    CustomerScreen(
                        navHostController,
                        parentNavHostController,
                        modifier,
                        customerDataViewModel
                    )
                }
            }

            3 -> {
                composable(NavigationRoutes.companiesScreen) {
                    CompanyScreen(
                        navHostController,
                        parentNavHostController,
                        modifier,
                        companyDataViewModel
                    )
                }
            }
        }
//        composable(NavigationRoutes.AddCompanyScreen) {
//            AddCompanyScreen(navHostController, companyDataViewModel)
//        }
//        composable(NavigationRoutes.AddCustomerScreen) {
//            AddCustomerScreen(navHostController, customerDataViewModel)
//        }
//        composable(NavigationRoutes.AddProductScreen) {
//            AddProductScreen(navHostController, productDataViewModel)
//        }
    }
}

@Composable
fun ContentScreens(
    navHostController: NavHostController,
    modifier: Modifier = Modifier,
    selectedIndex: Int,
    customerDataViewModel: CustomerDataViewModel = viewModel(),
    companyDataViewModel: CompanyDataViewModel = viewModel(),
    productDataViewModel: ProductDataViewModel = viewModel(),
    orderDataViewModel: OrderDataViewModel = viewModel()
) {
    NavHost(navHostController, startDestination = NavigationRoutes.ordersScreen) {


        when (selectedIndex) {
            0 -> {
                composable(NavigationRoutes.ordersScreen) {

//                    OrderScreen(
//                        navHostController,
//                        modifier,
//                        customerDataViewModel,
//                        companyDataViewModel,
//                        productDataViewModel,
//                        orderDataViewModel
//                    )
//                    OrderScreen()
                }
            }

            1 -> {
                composable(NavigationRoutes.productsScreen) {
//                    ProductScreen(navHostController, modifier, productDataViewModel)
                }
            }

            2 -> {
                composable(NavigationRoutes.customersScreen) {
//                    CustomerScreen(navHostController, modifier, customerDataViewModel)
                }
            }

            3 -> {
                composable(NavigationRoutes.companiesScreen) {
//                    CompanyScreen(navHostController, modifier, companyDataViewModel)
                }
            }
        }
//        composable(NavigationRoutes.AddCompanyScreen) {
//            AddCompanyScreen(navHostController, companyDataViewModel)
//        }
//        composable(NavigationRoutes.AddCustomerScreen) {
//            AddCustomerScreen(navHostController, customerDataViewModel)
//        }
//        composable(NavigationRoutes.AddProductScreen) {
//            AddProductScreen(navHostController, productDataViewModel)
//        }
    }
}



