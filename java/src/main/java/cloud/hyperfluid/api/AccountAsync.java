// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AccountOverview;
import cloud.hyperfluid.models.AccountSession;
import cloud.hyperfluid.models.ConnectedApp;
import cloud.hyperfluid.models.RevokeSessionsResponse;
import cloud.hyperfluid.models.UpdateAccountProfile;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code account} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AccountAsync {
    private final Account sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AccountAsync(Account sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<AccountOverview> retrieve() {
        return retrieve(RequestOptions.none());
    }

    /**
     * Get the caller's account: profile, sign-in methods and linked identity providers.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccountOverview> retrieve(final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(requestOptions).sendAsync();
    }

    /**
     * List the apps signed in as the caller or approved by them: <code>hfctl</code> and AI agents.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<ConnectedApp>> listUsersConnectedApps() {
        return listUsersConnectedApps(RequestOptions.none());
    }

    /**
     * List the apps signed in as the caller or approved by them: <code>hfctl</code> and AI agents.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ConnectedApp>> listUsersConnectedApps(
            final RequestOptions requestOptions) {
        return sync.exchangeListUsersConnectedApps(requestOptions).sendAsync();
    }

    /**
     * Disconnect an app everywhere it is signed in as the caller. Browsers stay signed in, and the
     * app has to be approved again at its next sign-in.
     *
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> disconnectMyApp(final String appId) {
        return disconnectMyApp(appId, RequestOptions.none());
    }

    /**
     * Disconnect an app everywhere it is signed in as the caller. Browsers stay signed in, and the
     * app has to be approved again at its next sign-in.
     *
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> disconnectMyApp(
            final String appId, final RequestOptions requestOptions) {
        return sync.exchangeDisconnectMyApp(appId, requestOptions).sendAsync();
    }

    /**
     * Sign an app out of one of the caller's sessions, unless something else is signed in through
     * that session.
     *
     * @param appId the {@code app_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteUserConnectedAppSession(
            final String appId, final String sessionId) {
        return deleteUserConnectedAppSession(appId, sessionId, RequestOptions.none());
    }

    /**
     * Sign an app out of one of the caller's sessions, unless something else is signed in through
     * that session.
     *
     * @param appId the {@code app_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteUserConnectedAppSession(
            final String appId, final String sessionId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteUserConnectedAppSession(appId, sessionId, requestOptions)
                .sendAsync();
    }

    /**
     * Unlink one of the caller's identity providers.
     *
     * @param alias the {@code alias} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> unlinkMyIdentityProvider(final String alias) {
        return unlinkMyIdentityProvider(alias, RequestOptions.none());
    }

    /**
     * Unlink one of the caller's identity providers.
     *
     * @param alias the {@code alias} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> unlinkMyIdentityProvider(
            final String alias, final RequestOptions requestOptions) {
        return sync.exchangeUnlinkMyIdentityProvider(alias, requestOptions).sendAsync();
    }

    /**
     * Update the caller's first and last name.
     *
     * <p>The console picks the new name up from the next token the user is issued.
     *
     * @param updateAccountProfile the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateUsersProfile(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateUsersProfile(
            final UpdateAccountProfile updateAccountProfile, final RequestOptions requestOptions) {
        return sync.exchangeUpdateUsersProfile(updateAccountProfile, requestOptions).sendAsync();
    }

    /**
     * List the caller's signed-in sessions, most recently used first.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<AccountSession>> listUsersSessions() {
        return listUsersSessions(RequestOptions.none());
    }

    /**
     * List the caller's signed-in sessions, most recently used first.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AccountSession>> listUsersSessions(
            final RequestOptions requestOptions) {
        return sync.exchangeListUsersSessions(requestOptions).sendAsync();
    }

    /**
     * Sign out every session of the caller except the current one.
     *
     * @return the response body, once received
     */
    public CompletableFuture<RevokeSessionsResponse> revokeMyOtherSessions() {
        return revokeMyOtherSessions(RequestOptions.none());
    }

    /**
     * Sign out every session of the caller except the current one.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RevokeSessionsResponse> revokeMyOtherSessions(
            final RequestOptions requestOptions) {
        return sync.exchangeRevokeMyOtherSessions(requestOptions).sendAsync();
    }

    /**
     * Sign out one of the caller's other sessions.
     *
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> revokeMySession(final String sessionId) {
        return revokeMySession(sessionId, RequestOptions.none());
    }

    /**
     * Sign out one of the caller's other sessions.
     *
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> revokeMySession(
            final String sessionId, final RequestOptions requestOptions) {
        return sync.exchangeRevokeMySession(sessionId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get the caller's account: profile, sign-in methods and linked identity providers.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccountOverview>> retrieve() {
            return retrieve(RequestOptions.none());
        }

        /**
         * Get the caller's account: profile, sign-in methods and linked identity providers.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccountOverview>> retrieve(
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(requestOptions).sendRawAsync();
        }

        /**
         * List the apps signed in as the caller or approved by them: <code>hfctl</code> and AI
         * agents.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ConnectedApp>>> listUsersConnectedApps() {
            return listUsersConnectedApps(RequestOptions.none());
        }

        /**
         * List the apps signed in as the caller or approved by them: <code>hfctl</code> and AI
         * agents.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ConnectedApp>>> listUsersConnectedApps(
                final RequestOptions requestOptions) {
            return sync.exchangeListUsersConnectedApps(requestOptions).sendRawAsync();
        }

        /**
         * Disconnect an app everywhere it is signed in as the caller. Browsers stay signed in, and
         * the app has to be approved again at its next sign-in.
         *
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> disconnectMyApp(final String appId) {
            return disconnectMyApp(appId, RequestOptions.none());
        }

        /**
         * Disconnect an app everywhere it is signed in as the caller. Browsers stay signed in, and
         * the app has to be approved again at its next sign-in.
         *
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> disconnectMyApp(
                final String appId, final RequestOptions requestOptions) {
            return sync.exchangeDisconnectMyApp(appId, requestOptions).sendRawAsync();
        }

        /**
         * Sign an app out of one of the caller's sessions, unless something else is signed in
         * through that session.
         *
         * @param appId the {@code app_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteUserConnectedAppSession(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteUserConnectedAppSession(
                final String appId, final String sessionId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteUserConnectedAppSession(appId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Unlink one of the caller's identity providers.
         *
         * @param alias the {@code alias} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> unlinkMyIdentityProvider(final String alias) {
            return unlinkMyIdentityProvider(alias, RequestOptions.none());
        }

        /**
         * Unlink one of the caller's identity providers.
         *
         * @param alias the {@code alias} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> unlinkMyIdentityProvider(
                final String alias, final RequestOptions requestOptions) {
            return sync.exchangeUnlinkMyIdentityProvider(alias, requestOptions).sendRawAsync();
        }

        /**
         * Update the caller's first and last name.
         *
         * <p>The console picks the new name up from the next token the user is issued.
         *
         * @param updateAccountProfile the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateUsersProfile(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateUsersProfile(
                final UpdateAccountProfile updateAccountProfile,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateUsersProfile(updateAccountProfile, requestOptions)
                    .sendRawAsync();
        }

        /**
         * List the caller's signed-in sessions, most recently used first.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccountSession>>> listUsersSessions() {
            return listUsersSessions(RequestOptions.none());
        }

        /**
         * List the caller's signed-in sessions, most recently used first.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccountSession>>> listUsersSessions(
                final RequestOptions requestOptions) {
            return sync.exchangeListUsersSessions(requestOptions).sendRawAsync();
        }

        /**
         * Sign out every session of the caller except the current one.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RevokeSessionsResponse>> revokeMyOtherSessions() {
            return revokeMyOtherSessions(RequestOptions.none());
        }

        /**
         * Sign out every session of the caller except the current one.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RevokeSessionsResponse>> revokeMyOtherSessions(
                final RequestOptions requestOptions) {
            return sync.exchangeRevokeMyOtherSessions(requestOptions).sendRawAsync();
        }

        /**
         * Sign out one of the caller's other sessions.
         *
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revokeMySession(final String sessionId) {
            return revokeMySession(sessionId, RequestOptions.none());
        }

        /**
         * Sign out one of the caller's other sessions.
         *
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revokeMySession(
                final String sessionId, final RequestOptions requestOptions) {
            return sync.exchangeRevokeMySession(sessionId, requestOptions).sendRawAsync();
        }
    }
}
