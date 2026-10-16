package ru.larp.warp

import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.larp.warp.data.Roles

class RolesTest {

    @Test
    fun rolesCollectionIsRichAndDistinct() {
        // Список сокращён до тематики блокировок/политики, но не пустой
        assertTrue("Ролей должно быть не менее 50", Roles.ALL.size >= 50)
        val duplicates = Roles.ALL.groupingBy { it }.eachCount().filter { it.value > 1 }
        assertTrue("Дубликатов быть не должно: $duplicates", duplicates.isEmpty())
    }

    @Test
    fun keyRolesPreserved() {
        val key = listOf(
            "Пользователь мессенджера скаМ",
            "Последний выживший в VK",
            "Беженец из Instagram",
            "Школьник в Сферуме под строгим надзором",
            "Специалист по обходу ТСПУ 6-го разряда",
        )
        for (role in key) {
            assertTrue("Роль '$role' должна быть в базе", Roles.ALL.contains(role))
        }
    }

    @Test
    fun unrelatedThemesRemoved() {
        val removed = listOf(
            "Подписчик дзен.ру",
            "Покупатель на Авито",
            "Тапальщик хомяка в метро на трёх телефонах",
            "Релокант в пробке на Верхний Ларс",
        )
        for (role in removed) {
            assertFalse("Роль '$role' должна быть удалена", Roles.ALL.contains(role))
        }
    }

    @Test
    fun randomRoleReturnsNonEmpty() {
        val r = Roles.random()
        assertNotNull(r)
        assertFalse(r.trim().isEmpty())
    }
}
