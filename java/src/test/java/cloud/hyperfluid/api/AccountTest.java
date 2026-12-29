// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AccountTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"identity_providers\":[{\"alias\":\"sample\",\"display_name\":\"sample\",\"enforced_by_platform\":true,\"linked\":true,\"suspended_by_platform\":false}],\"mfa_required\":true,\"otp_authenticators\":[{\"id\":\"sample\"}],\"username\":\"sample\"}");
        mock.client.account().retrieve();
        assertEquals(List.of("GET /api/v1/users/me/account"), mock.requests);
    }

    @Test
    void listUsersConnectedApps() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"id\":\"hfctl\",\"sessions\":[{\"current\":true,\"id\":\"sample\",\"last_access_at\":\"2023-12-31T23:59:59.999-05:30\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\"}]}]");
        mock.client.account().listUsersConnectedApps();
        assertEquals(List.of("GET /api/v1/users/me/connected-apps"), mock.requests);
    }

    @Test
    void disconnectMyApp() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.account().disconnectMyApp("app_id");
        assertEquals(List.of("DELETE /api/v1/users/me/connected-apps/app_id"), mock.requests);
    }

    @Test
    void deleteUserConnectedAppSession() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.account().deleteUserConnectedAppSession("app_id", "session_id");
        assertEquals(
                List.of("DELETE /api/v1/users/me/connected-apps/app_id/sessions/session_id"),
                mock.requests);
    }

    @Test
    void unlinkMyIdentityProvider() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.account().unlinkMyIdentityProvider("alias");
        assertEquals(List.of("DELETE /api/v1/users/me/identity-providers/alias"), mock.requests);
    }

    @Test
    void updateUsersProfile() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .account()
                .updateUsersProfile(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateAccountProfile.class,
                                "{\"first_name\":\"sample\",\"last_name\":\"sample\"}"));
        assertEquals(List.of("PUT /api/v1/users/me/profile"), mock.requests);
    }

    @Test
    void listUsersSessions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"clients\":[\"sample\"],\"current\":true,\"id\":\"sample\",\"last_access_at\":\"2023-12-31T23:59:59.999-05:30\",\"started_at\":\"2024-03-15T10:30:45.123+02:00\"}]");
        mock.client.account().listUsersSessions();
        assertEquals(List.of("GET /api/v1/users/me/sessions"), mock.requests);
    }

    @Test
    void revokeMyOtherSessions() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"revoked\":-9007199254740993}");
        mock.client.account().revokeMyOtherSessions();
        assertEquals(List.of("DELETE /api/v1/users/me/sessions"), mock.requests);
    }

    @Test
    void revokeMySession() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.account().revokeMySession("session_id");
        assertEquals(List.of("DELETE /api/v1/users/me/sessions/session_id"), mock.requests);
    }
}
