package com.example.counterapp

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun startsAtZero() {
        onView(withId(R.id.countText)).check(matches(withText("0")))
    }

    @Test
    fun increase_twice_showsTwo() {
        onView(withId(R.id.incrementButton)).perform(click())
        onView(withId(R.id.incrementButton)).perform(click())
        onView(withId(R.id.countText)).check(matches(withText("2")))
    }

    @Test
    fun reset_showsZero() {
        onView(withId(R.id.incrementButton)).perform(click())
        onView(withId(R.id.resetButton)).perform(click())
        onView(withId(R.id.countText)).check(matches(withText("0")))
    }
}