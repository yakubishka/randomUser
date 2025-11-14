package com.yakubishka.randomUser.presenter.feature.detail.model

import com.yakubishka.randomUser.data.model.UserDto

internal data class DetailModel(
    val email: String,
    val image: String,
    val name: String,
    val phone: String,
    val city: String,
    val country: String,
)

internal fun UserDto.toDetailUI() = DetailModel(
    email = this.email,
    image = this.picture.large,
    name = "${this.name.title}. ${this.name.first} ${this.name.last}",
    phone = this.phone,
    city = this.location.city,
    country = this.location.country
)