package com.yakubishka.randomUser.presenter.feature.list.model

import com.yakubishka.randomUser.data.model.UserDto

internal data class UserItemModel(
    val fullName: String,
    val address: String,
    val image: String,
)

internal fun UserDto.toListUI() = UserItemModel(
    fullName = "${this.name.title}. ${this.name.first} ${this.name.last}",
    address = "${this.location.country}, ${this.location.city}",
    image = this.picture.medium,
)

