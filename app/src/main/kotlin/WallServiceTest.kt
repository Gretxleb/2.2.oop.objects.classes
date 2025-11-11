package ru.example

import org.junit.Test
import org.junit.Assert.*
import org.junit.Before

class WallServiceTest {

    @Before
    fun clearBeforeTest() {
        WallService.clear()
    }

    @Test
    fun add_shouldHaveNonZeroId() {
        val testPost = Post(
            ownerId = 1,
            fromId = 1,
            date = 1678880000,
            text = "Test post text"
        )

        val result = WallService.add(testPost)

        assertNotEquals(0, result.id)
    }

    @Test
    fun update_existingId_shouldReturnTrue() {
        WallService.add(Post(ownerId = 1, fromId = 1, date = 1, text = "Post 1"))
        WallService.add(Post(ownerId = 2, fromId = 2, date = 2, text = "Post 2"))
        val post3 = WallService.add(Post(ownerId = 3, fromId = 3, date = 3, text = "Post 3"))

        val update = Post(
            id = post3.id,
            ownerId = 3,
            fromId = 3,
            date = 4,
            text = "UPDATED Post 3"
        )

        val result = WallService.update(update)

        assertTrue(result)
    }

    @Test
    fun update_nonExistingId_shouldReturnFalse() {
        WallService.add(Post(ownerId = 1, fromId = 1, date = 1, text = "Post 1"))
        WallService.add(Post(ownerId = 2, fromId = 2, date = 2, text = "Post 2"))

        val update = Post(
            id = 999,
            ownerId = 9,
            fromId = 9,
            date = 9,
            text = "Non-existing post"
        )

        val result = WallService.update(update)

        assertFalse(result)
    }
}