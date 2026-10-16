package ru.larp.warp

import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.larp.warp.data.Roles

class RolesTest {

    @Test
    fun rolesCollectionIsRichAndDistinct() {
        assertTrue("Ролей должно быть более 100", Roles.ALL.size >= 100)
        val duplicates = Roles.ALL.groupingBy { it }.eachCount().filter { it.value > 1 }
        assertTrue("Дубликатов быть не должно: $duplicates", duplicates.isEmpty())
    }

    @Test
    fun originalRolesFromLarpHtmlPreserved() {
        val original = listOf(
            "Подписчик дзен.ру",
            "Покупатель на Авито",
            "Пользователь мессенджера скаМ",
            "Участник движухи",
            "Ватный Рутубер",
            "Голосовавший за «Единую Россию»",
            "Зритель федерального ТВ",
            "Пенсионер в Одноклассниках",
            "Последний выживший в VK",
            "Беженец из Instagram",
        )
        for (role in original) {
            assertTrue("Роль '$role' должна быть в базе", Roles.ALL.contains(role))
        }
    }

    @Test
    fun randomRoleReturnsNonEmpty() {
        val r = Roles.random()
        assertNotNull(r)
        assertFalse(r.trim().isEmpty())
    }
}
