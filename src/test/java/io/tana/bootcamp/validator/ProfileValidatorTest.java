package io.tana.bootcamp.validator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProfileValidatorTest {

    private final User withNotifications = new User("Amina", new Settings(true));
    private final User withoutSettings = new User("Brian", null);
    private final User withoutNotifications = new User("Chebet", new Settings(null));
    private final User notificationsOff = new User("Dennis", new Settings(false));

    @Test
    public void isNotified_returnsTrueWhenNotificationsAreOn() {
        assertTrue(ProfileValidator.isNotified(withNotifications));
    }

    @Test
    public void isNotified_returnsFalseWhenSettingsAreMissing() {
        assertFalse(ProfileValidator.isNotified(withoutSettings));
    }

    @Test
    public void isNotified_returnsFalseWhenNotificationsAreMissing() {
        assertFalse(ProfileValidator.isNotified(withoutNotifications));
    }

    @Test
    public void isNotified_returnsFalseWhenNotificationsAreOff() {
        assertFalse(ProfileValidator.isNotified(notificationsOff));
    }

    @Test
    public void notificationLabel_returnsOnWhenNotificationsAreTrue() {
        assertEquals("on", ProfileValidator.notificationLabel(withNotifications));
    }

    @Test
    public void notificationLabel_returnsOffWhenNotificationsAreFalse() {
        assertEquals("off", ProfileValidator.notificationLabel(notificationsOff));
    }

    @Test
    public void notificationLabel_returnsNotSetWhenSettingsAreMissing() {
        assertEquals("not set", ProfileValidator.notificationLabel(withoutSettings));
    }

    @Test
    public void notificationLabel_returnsNotSetWhenNotificationsAreMissing() {
        assertEquals("not set", ProfileValidator.notificationLabel(withoutNotifications));
    }
}
