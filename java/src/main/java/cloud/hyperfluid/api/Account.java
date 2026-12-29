// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AccountOverview;
import cloud.hyperfluid.models.AccountSession;
import cloud.hyperfluid.models.ConnectedApp;
import cloud.hyperfluid.models.RevokeSessionsResponse;
import cloud.hyperfluid.models.UpdateAccountProfile;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code account} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Account {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Account(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * Get the caller's account: profile, sign-in methods and linked identity providers.
     *
     * @return the response body
     */
    public AccountOverview retrieve() {
        return retrieve(RequestOptions.none());
    }

    /**
     * Get the caller's account: profile, sign-in methods and linked identity providers.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AccountOverview retrieve(final RequestOptions requestOptions) {
        return exchangeRetrieve(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AccountOverview> exchangeRetrieve(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/users/me/account").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "503")
                .options(requestOptions)
                .returning(AccountOverview.class);
    }

    /**
     * List the apps signed in as the caller or approved by them: <code>hfctl</code> and AI agents.
     *
     * @return the response body
     */
    public List<ConnectedApp> listUsersConnectedApps() {
        return listUsersConnectedApps(RequestOptions.none());
    }

    /**
     * List the apps signed in as the caller or approved by them: <code>hfctl</code> and AI agents.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ConnectedApp> listUsersConnectedApps(final RequestOptions requestOptions) {
        return exchangeListUsersConnectedApps(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ConnectedApp>> exchangeListUsersConnectedApps(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("api/v1/users/me/connected-apps").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "503")
                .options(requestOptions)
                .returning(new TypeReference<List<ConnectedApp>>() {});
    }

    /**
     * Disconnect an app everywhere it is signed in as the caller. Browsers stay signed in, and the
     * app has to be approved again at its next sign-in.
     *
     * @param appId the {@code app_id} path parameter
     */
    public void disconnectMyApp(final String appId) {
        disconnectMyApp(appId, RequestOptions.none());
    }

    /**
     * Disconnect an app everywhere it is signed in as the caller. Browsers stay signed in, and the
     * app has to be approved again at its next sign-in.
     *
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void disconnectMyApp(final String appId, final RequestOptions requestOptions) {
        exchangeDisconnectMyApp(appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDisconnectMyApp(
            final String appId, final RequestOptions requestOptions) {
        Objects.requireNonNull(appId, "app_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/users/me/connected-apps")
                        .addPathSegment(Utils.pathSegment("app_id", appId))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Sign an app out of one of the caller's sessions, unless something else is signed in through
     * that session.
     *
     * @param appId the {@code app_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     */
    public void deleteUserConnectedAppSession(final String appId, final String sessionId) {
        deleteUserConnectedAppSession(appId, sessionId, RequestOptions.none());
    }

    /**
     * Sign an app out of one of the caller's sessions, unless something else is signed in through
     * that session.
     *
     * @param appId the {@code app_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteUserConnectedAppSession(
            final String appId, final String sessionId, final RequestOptions requestOptions) {
        exchangeDeleteUserConnectedAppSession(appId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteUserConnectedAppSession(
            final String appId, final String sessionId, final RequestOptions requestOptions) {
        Objects.requireNonNull(appId, "app_id");
        Objects.requireNonNull(sessionId, "session_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/users/me/connected-apps")
                        .addPathSegment(Utils.pathSegment("app_id", appId))
                        .addPathSegments("sessions")
                        .addPathSegment(Utils.pathSegment("session_id", sessionId))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Unlink one of the caller's identity providers.
     *
     * @param alias the {@code alias} path parameter
     */
    public void unlinkMyIdentityProvider(final String alias) {
        unlinkMyIdentityProvider(alias, RequestOptions.none());
    }

    /**
     * Unlink one of the caller's identity providers.
     *
     * @param alias the {@code alias} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void unlinkMyIdentityProvider(final String alias, final RequestOptions requestOptions) {
        exchangeUnlinkMyIdentityProvider(alias, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUnlinkMyIdentityProvider(
            final String alias, final RequestOptions requestOptions) {
        Objects.requireNonNull(alias, "alias");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/users/me/identity-providers")
                        .addPathSegment(Utils.pathSegment("alias", alias))
                        .build();
        return client.call("DELETE", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Update the caller's first and last name.
     *
     * <p>The console picks the new name up from the next token the user is issued.
     *
     * @param updateAccountProfile the request body
     */
    public void updateUsersProfile(final UpdateAccountProfile updateAccountProfile) {
        updateUsersProfile(updateAccountProfile, RequestOptions.none());
    }

    /**
     * Update the caller's first and last name.
     *
     * <p>The console picks the new name up from the next token the user is issued.
     *
     * @param updateAccountProfile the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateUsersProfile(
            final UpdateAccountProfile updateAccountProfile, final RequestOptions requestOptions) {
        exchangeUpdateUsersProfile(updateAccountProfile, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateUsersProfile(
            final UpdateAccountProfile updateAccountProfile, final RequestOptions requestOptions) {
        Objects.requireNonNull(updateAccountProfile, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/users/me/profile").build();
        return client.call("PUT", url)
                .json(updateAccountProfile)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "422", "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * List the caller's signed-in sessions, most recently used first.
     *
     * @return the response body
     */
    public List<AccountSession> listUsersSessions() {
        return listUsersSessions(RequestOptions.none());
    }

    /**
     * List the caller's signed-in sessions, most recently used first.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AccountSession> listUsersSessions(final RequestOptions requestOptions) {
        return exchangeListUsersSessions(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AccountSession>> exchangeListUsersSessions(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/users/me/sessions").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "503")
                .options(requestOptions)
                .returning(new TypeReference<List<AccountSession>>() {});
    }

    /**
     * Sign out every session of the caller except the current one.
     *
     * @return the response body
     */
    public RevokeSessionsResponse revokeMyOtherSessions() {
        return revokeMyOtherSessions(RequestOptions.none());
    }

    /**
     * Sign out every session of the caller except the current one.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RevokeSessionsResponse revokeMyOtherSessions(final RequestOptions requestOptions) {
        return exchangeRevokeMyOtherSessions(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RevokeSessionsResponse> exchangeRevokeMyOtherSessions(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/users/me/sessions").build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "503")
                .options(requestOptions)
                .returning(RevokeSessionsResponse.class);
    }

    /**
     * Sign out one of the caller's other sessions.
     *
     * @param sessionId the {@code session_id} path parameter
     */
    public void revokeMySession(final String sessionId) {
        revokeMySession(sessionId, RequestOptions.none());
    }

    /**
     * Sign out one of the caller's other sessions.
     *
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void revokeMySession(final String sessionId, final RequestOptions requestOptions) {
        exchangeRevokeMySession(sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRevokeMySession(
            final String sessionId, final RequestOptions requestOptions) {
        Objects.requireNonNull(sessionId, "session_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/users/me/sessions")
                        .addPathSegment(Utils.pathSegment("session_id", sessionId))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "503")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get the caller's account: profile, sign-in methods and linked identity providers.
         *
         * @return the status, headers and body
         */
        public ApiResponse<AccountOverview> retrieve() {
            return retrieve(RequestOptions.none());
        }

        /**
         * Get the caller's account: profile, sign-in methods and linked identity providers.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AccountOverview> retrieve(final RequestOptions requestOptions) {
            return Account.this.exchangeRetrieve(requestOptions).sendRaw();
        }

        /**
         * List the apps signed in as the caller or approved by them: <code>hfctl</code> and AI
         * agents.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<ConnectedApp>> listUsersConnectedApps() {
            return listUsersConnectedApps(RequestOptions.none());
        }

        /**
         * List the apps signed in as the caller or approved by them: <code>hfctl</code> and AI
         * agents.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ConnectedApp>> listUsersConnectedApps(
                final RequestOptions requestOptions) {
            return Account.this.exchangeListUsersConnectedApps(requestOptions).sendRaw();
        }

        /**
         * Disconnect an app everywhere it is signed in as the caller. Browsers stay signed in, and
         * the app has to be approved again at its next sign-in.
         *
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> disconnectMyApp(final String appId) {
            return disconnectMyApp(appId, RequestOptions.none());
        }

        /**
         * Disconnect an app everywhere it is signed in as the caller. Browsers stay signed in, and
         * the app has to be approved again at its next sign-in.
         *
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> disconnectMyApp(
                final String appId, final RequestOptions requestOptions) {
            return Account.this.exchangeDisconnectMyApp(appId, requestOptions).sendRaw();
        }

        /**
         * Sign an app out of one of the caller's sessions, unless something else is signed in
         * through that session.
         *
         * @param appId the {@code app_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteUserConnectedAppSession(
                final String appId, final String sessionId) {
            return deleteUserConnectedAppSession(appId, sessionId, RequestOptions.none());
        }

        /**
         * Sign an app out of one of the caller's sessions, unless something else is signed in
         * through that session.
         *
         * @param appId the {@code app_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteUserConnectedAppSession(
                final String appId, final String sessionId, final RequestOptions requestOptions) {
            return Account.this
                    .exchangeDeleteUserConnectedAppSession(appId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * Unlink one of the caller's identity providers.
         *
         * @param alias the {@code alias} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> unlinkMyIdentityProvider(final String alias) {
            return unlinkMyIdentityProvider(alias, RequestOptions.none());
        }

        /**
         * Unlink one of the caller's identity providers.
         *
         * @param alias the {@code alias} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> unlinkMyIdentityProvider(
                final String alias, final RequestOptions requestOptions) {
            return Account.this.exchangeUnlinkMyIdentityProvider(alias, requestOptions).sendRaw();
        }

        /**
         * Update the caller's first and last name.
         *
         * <p>The console picks the new name up from the next token the user is issued.
         *
         * @param updateAccountProfile the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateUsersProfile(
                final UpdateAccountProfile updateAccountProfile) {
            return updateUsersProfile(updateAccountProfile, RequestOptions.none());
        }

        /**
         * Update the caller's first and last name.
         *
         * <p>The console picks the new name up from the next token the user is issued.
         *
         * @param updateAccountProfile the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateUsersProfile(
                final UpdateAccountProfile updateAccountProfile,
                final RequestOptions requestOptions) {
            return Account.this
                    .exchangeUpdateUsersProfile(updateAccountProfile, requestOptions)
                    .sendRaw();
        }

        /**
         * List the caller's signed-in sessions, most recently used first.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<AccountSession>> listUsersSessions() {
            return listUsersSessions(RequestOptions.none());
        }

        /**
         * List the caller's signed-in sessions, most recently used first.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AccountSession>> listUsersSessions(
                final RequestOptions requestOptions) {
            return Account.this.exchangeListUsersSessions(requestOptions).sendRaw();
        }

        /**
         * Sign out every session of the caller except the current one.
         *
         * @return the status, headers and body
         */
        public ApiResponse<RevokeSessionsResponse> revokeMyOtherSessions() {
            return revokeMyOtherSessions(RequestOptions.none());
        }

        /**
         * Sign out every session of the caller except the current one.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RevokeSessionsResponse> revokeMyOtherSessions(
                final RequestOptions requestOptions) {
            return Account.this.exchangeRevokeMyOtherSessions(requestOptions).sendRaw();
        }

        /**
         * Sign out one of the caller's other sessions.
         *
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> revokeMySession(final String sessionId) {
            return revokeMySession(sessionId, RequestOptions.none());
        }

        /**
         * Sign out one of the caller's other sessions.
         *
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> revokeMySession(
                final String sessionId, final RequestOptions requestOptions) {
            return Account.this.exchangeRevokeMySession(sessionId, requestOptions).sendRaw();
        }
    }
}
