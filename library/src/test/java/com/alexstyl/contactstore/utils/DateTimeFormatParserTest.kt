package com.alexstyl.contactstore.utils

import com.alexstyl.contactstore.EventDate
import org.assertj.core.api.Assertions.assertThat
import org.junit.Test

internal class DateTimeFormatParserTest {

    private val parser = DateTimeFormatParser()

    @Test
    fun `parses full date including year`() {
        val date = parser.parse("1990-07-14")

        assertThat(date).isEqualTo(EventDate(dayOfMonth = 14, month = 7, year = 1990))
    }

    @Test
    fun `parses date without year and preserves missing year`() {
        val date = parser.parse("--05-09")

        assertThat(date).isEqualTo(EventDate(dayOfMonth = 9, month = 5, year = null))
    }
}
