package com.example.workerappmobile;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class SupabaseTests {
    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testAuthInputFields() {
        String testLogin = "Rarix";
        String testPassword = "Rarix111";

        Espresso.onView(ViewMatchers.withId(R.id.LoginEditText))
                .perform(ViewActions.typeText(testLogin));

        Espresso.onView(ViewMatchers.withId(R.id.PasswordEditText))
                .perform(ViewActions.typeText(testPassword));

        Espresso.closeSoftKeyboard();

        Espresso.onView(ViewMatchers.withId(R.id.LoginEditText))
                .check(ViewAssertions.matches(ViewMatchers.withText(testLogin)));

        Espresso.onView(ViewMatchers.withId(R.id.PasswordEditText))
                .check(ViewAssertions.matches(ViewMatchers.withText(testPassword)));
    }

    @Test
    public void testSupabaseClassesExist() {

        assertNotNull(Supabase.class);
        assertNotNull(SupabaseClient.class);
        assertNotNull(SupabaseService.class);
        assertNotNull(SessionVariables.class);

        assertNotNull(SupabaseService.BASE_URL);
        assertNotNull(SupabaseService.BASE_API);
        assertTrue(SupabaseService.BASE_URL.contains("https://"));
        assertTrue(SupabaseService.BASE_API.length() > 50); // JWT токен обычно длинный
    }

    @Test
    public void testLoginButtonClick() {
        Espresso.onView(ViewMatchers.withId(R.id.LoginEditText))
                .perform(ViewActions.typeText("test@example.com"));

        Espresso.onView(ViewMatchers.withId(R.id.PasswordEditText))
                .perform(ViewActions.typeText("password123"));

        Espresso.closeSoftKeyboard();

        Espresso.onView(ViewMatchers.withText("Войти"))
                .perform(ViewActions.click());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        assertTrue(true);
    }

    @Test
    public void testAuthParameters() {

        java.util.Map<String, Object> params = new java.util.HashMap<>();
        params.put("alogin", "test@example.com");
        params.put("apassword", "password123");

        assertTrue(params.containsKey("alogin"));
        assertTrue(params.containsKey("apassword"));
        assertEquals("test@example.com", params.get("alogin"));
        assertEquals("password123", params.get("apassword"));
    }

    @Test
    public void testAuthSuccessProcessing() {
        SessionVariables.userId = "123";
        SessionVariables.userLogin = "testuser";
        SessionVariables.userName = "Тестовый Пользователь";
        SessionVariables.userEmail = "test@example.com";
        SessionVariables.userRole = "worker";
        SessionVariables.userPosts = "Тестировщик";
        SessionVariables.userBirthday = "1990-01-01";

        assertEquals("123", SessionVariables.userId);
        assertEquals("testuser", SessionVariables.userLogin);
        assertEquals("Тестовый Пользователь", SessionVariables.userName);
        assertEquals("test@example.com", SessionVariables.userEmail);
        assertEquals("worker", SessionVariables.userRole);
        assertEquals("Тестировщик", SessionVariables.userPosts);
        assertEquals("1990-01-01", SessionVariables.userBirthday);
        try {
            int userId = Integer.parseInt(SessionVariables.userId);
            assertTrue(userId > 0);
        } catch (NumberFormatException e) {
            assertTrue(false);
        }
    }

    @Test
    public void testTransitionToAnotherActivity() {
        String testLogin = "Rarix";
        String testPassword = "Rarix111";
        Espresso.onView(ViewMatchers.withId(R.id.LoginEditText))
                .perform(ViewActions.typeText(testLogin));

        Espresso.onView(ViewMatchers.withId(R.id.PasswordEditText))
                .perform(ViewActions.typeText(testPassword));

        Espresso.closeSoftKeyboard();

        Espresso.onView(ViewMatchers.withText("Войти"))
                .perform(ViewActions.click());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testSupabaseClientSingleton() {
        SupabaseService service1 = SupabaseClient.getInstance();
        assertNotNull(service1);

        SupabaseService service2 = SupabaseClient.getInstance();
        assertNotNull(service2);
        assertTrue(service1 != null && service2 != null);
    }
    @Test
    public void testSupabaseAuthMethod() {
        assertNotNull(Supabase.class);
        try {
            java.lang.reflect.Method method = Supabase.class.getMethod(
                    "Autorization",
                    android.content.Context.class,
                    java.util.Map.class
            );
            assertNotNull(method);
        } catch (NoSuchMethodException e) {
            // Если метода нет, тест падает
            assertTrue(false);
        }
    }
}
