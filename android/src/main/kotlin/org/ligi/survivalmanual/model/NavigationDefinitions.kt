package org.ligi.survivalmanual.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import org.ligi.survivalmanual.R


data class NavigationEntry(val url: String,
                           @StringRes val titleRes: Int,
                           @DrawableRes val iconRes: Int? = null,
                           val isAppendix: Boolean = false,
                           val isListed: Boolean = true)

data class NavigationEntryWithId(val id: Int,
                            val entry: NavigationEntry)

val navigationEntryMap = arrayOf(
        NavigationEntry("Introduction", R.string.introduction, R.drawable.ic_info_outline),
        NavigationEntry("First60", R.string.first60, R.drawable.ic_flash_on),
        NavigationEntry("Ares", R.string.ares, R.drawable.ic_people),
        NavigationEntry("Medicine", R.string.basic_medicine, R.drawable.ic_healing),
        NavigationEntry("Drones", R.string.drones, R.drawable.ic_remove_red_eye),
        NavigationEntry("CBRN", R.string.cbrn, R.drawable.ic_warning),
        NavigationEntry("DigitalSecurity", R.string.digital_security, R.drawable.ic_security),
        NavigationEntry("Evacuation", R.string.evacuation, R.drawable.ic_directions_boat),
        NavigationEntry("CommsDiscipline", R.string.comms_discipline, R.drawable.ic_phone_android),
        NavigationEntry("Heat", R.string.heat, R.drawable.ic_wb_sunny),
        NavigationEntry("Weather", R.string.weather, R.drawable.ic_wb_sunny),
        NavigationEntry("Mines", R.string.mines, R.drawable.ic_warning),
        NavigationEntry("Shelter", R.string.shelter, R.drawable.ic_store),
        NavigationEntry("AirRaid", R.string.air_raid, R.drawable.ic_security),
        NavigationEntry("Cold", R.string.cold, R.drawable.ic_ac_unit),
        NavigationEntry("Water", R.string.water, R.drawable.ic_local_drink),
        NavigationEntry("Fire", R.string.fire, R.drawable.ic_whatshot),
        NavigationEntry("DirectionFinding", R.string.directionfinding, R.drawable.ic_explore),
        NavigationEntry("Signaling", R.string.signaling, R.drawable.ic_flag),
        NavigationEntry("Psychology", R.string.psychology, R.drawable.ic_psychology),
        NavigationEntry("Blackout", R.string.blackout, R.drawable.ic_power),
        NavigationEntry("Kits", R.string.kits, R.drawable.ic_business_center),
        NavigationEntry("Credits", R.string.credits, R.drawable.ic_star)
).mapIndexed(::NavigationEntryWithId)

val titleResByURLMap = navigationEntryMap.associate { it.entry.url to it.entry.titleRes }
fun getTitleResByURL(url: String) = titleResByURLMap[url.split("#").first()]

