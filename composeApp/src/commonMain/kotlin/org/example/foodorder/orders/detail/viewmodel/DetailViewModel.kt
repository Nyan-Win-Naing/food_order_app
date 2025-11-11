package org.example.foodorder.orders.detail.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.foodorder.orders.data.OrderRepository
import org.example.foodorder.orders.data.vos.FoodCategoryVO
import org.example.foodorder.orders.data.vos.FoodItemVO
import org.example.foodorder.orders.data.vos.RestaurantVO
import org.example.foodorder.orders.detail.state.DetailState
import org.example.foodorder.orders.detail.state.DetailStatus

class DetailViewModel(val restaurantId: Int) : ViewModel() {
    // Repository
    private val orderRepository = OrderRepository

    // State
    private val _state = MutableStateFlow(DetailState())
    val state = _state.asStateFlow().onStart {
        println("On Start Block is working.....")
        val restaurantDetail = setCartQuantityFromDb(restaurantDetail = _state.value.restaurantDetail)
        _state.update {
            it.copy(
                detailStatus = DetailStatus.SUCCESS,
                restaurantDetail = restaurantDetail,
            )
        }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(100L),
        _state.value

    )

//    val restaurantDetailState = _state

    init {
        // Network
        viewModelScope.launch {
            _state.update {
                it.copy(detailStatus = DetailStatus.LOADING)
            }
            try {
                val restaurantDetail = orderRepository.getRestaurantDetail(restaurantId)
                val syncedRestaurantDetail = setCartQuantityFromDb(restaurantDetail)
                _state.update {
                    it.copy(
                        detailStatus = DetailStatus.SUCCESS,
                        restaurantDetail = syncedRestaurantDetail,
                        isShowCart = getCartListFromDb().count() > 0
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(detailStatus = DetailStatus.ERROR, error = e.message ?: "")
                }
            }
        }
    }

    private suspend fun getCartListFromDb(): List<FoodItemVO> {
        val foodItemsFromDb: List<FoodItemVO> = orderRepository.getAllFoodItemsFromDb();
        return foodItemsFromDb
    }

    private suspend fun setCartQuantityFromDb(
        restaurantDetail: RestaurantVO?,
    ): RestaurantVO? {
        val foodCategories: List<FoodCategoryVO> =
            restaurantDetail?.foodCategories?.map { foodCategory ->
                val foodItems = foodCategory.foodItems.map { foodItem ->
                    val foodItemFromDb = getCartListFromDb().firstOrNull(
                        predicate = {
                            it.id == foodItem.id
                        }
                    )
                    return@map foodItem.copy(
                        quantity = foodItemFromDb?.quantity ?: 0
                    )
                }

                return@map foodCategory.copy(
                    foodItems = foodItems
                )
            } ?: listOf()
        return restaurantDetail?.copy(foodCategories = foodCategories);
    }

    fun addToCart(foodItemVO: FoodItemVO) {
        viewModelScope.launch {
            orderRepository.saveSingleFoodItemToDb(foodItemVO.copy(quantity = 1))
            val restaurantDetail = _state.value.restaurantDetail
            val syncedRestaurantDetail = setCartQuantityFromDb(restaurantDetail = restaurantDetail)
            _state.update {
                it.copy(
                    detailStatus = DetailStatus.SUCCESS,
                    restaurantDetail = syncedRestaurantDetail,
                    isShowCart = getCartListFromDb().count() > 0
                )
            }
        }
    }

    fun removeFromCart(foodItemVO: FoodItemVO) {
        viewModelScope.launch {
            orderRepository.removeFoodItemFromDb(foodItemVO.id)
            val restaurantDetail = _state.value.restaurantDetail
            val syncedRestaurantDetail = setCartQuantityFromDb(restaurantDetail = restaurantDetail)
            _state.update {
                it.copy(
                    detailStatus = DetailStatus.SUCCESS,
                    restaurantDetail = syncedRestaurantDetail,
                    isShowCart = getCartListFromDb().count() > 0
                )
            }
        }
    }
}