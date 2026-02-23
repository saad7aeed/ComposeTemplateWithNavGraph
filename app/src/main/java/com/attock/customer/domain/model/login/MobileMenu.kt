package com.attock.customer.domain.model.login


import com.google.gson.annotations.SerializedName

data class MobileMenu(
    @SerializedName("ID")
    var iD: String?,
    @SerializedName("MenuLabel")
    var menuLabel: List<String?>?,
    @SerializedName("Module_label")
    var moduleLabel: String?
)