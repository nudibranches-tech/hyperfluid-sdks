// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DevWorkstationResponse;
import cloud.hyperfluid.models.RefreshWorkstationScmCredentialRequest;
import cloud.hyperfluid.models.ReplaceWorkstationScmCredentialRequest;
import cloud.hyperfluid.models.ScmTokenVerification;
import cloud.hyperfluid.models.VerifyScmTokenRequest;
import cloud.hyperfluid.models.WorkstationScmCredentialHealth;
import cloud.hyperfluid.models.WorkstationScmCredentialRefreshResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_scm_credential} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsScmCredentialAsync {
    private final DevWorkstationsScmCredential sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsScmCredentialAsync(DevWorkstationsScmCredential sync) {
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
     * {@code PUT /api/dev/workstations/{id}/scm-credential}.
     *
     * @param id the {@code id} path parameter
     * @param replaceWorkstationScmCredentialRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationResponse> updateDevWorkstationScmCredential(
            final UUID id,
            final ReplaceWorkstationScmCredentialRequest replaceWorkstationScmCredentialRequest) {
        return updateDevWorkstationScmCredential(
                id, replaceWorkstationScmCredentialRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/scm-credential}.
     *
     * @param id the {@code id} path parameter
     * @param replaceWorkstationScmCredentialRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationResponse> updateDevWorkstationScmCredential(
            final UUID id,
            final ReplaceWorkstationScmCredentialRequest replaceWorkstationScmCredentialRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevWorkstationScmCredential(
                        id, replaceWorkstationScmCredentialRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationScmCredentialHealth> checkHealth(final UUID id) {
        return checkHealth(
                id, DevWorkstationsScmCredentialCheckHealthOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationScmCredentialHealth> checkHealth(
            final UUID id, final DevWorkstationsScmCredentialCheckHealthOptions options) {
        return checkHealth(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationScmCredentialHealth> checkHealth(
            final UUID id, final RequestOptions requestOptions) {
        return checkHealth(
                id, DevWorkstationsScmCredentialCheckHealthOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationScmCredentialHealth> checkHealth(
            final UUID id,
            final DevWorkstationsScmCredentialCheckHealthOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCheckHealth(id, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/refresh}.
     *
     * @param id the {@code id} path parameter
     * @param refreshWorkstationScmCredentialRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationScmCredentialRefreshResponse> refreshScmCredential(
            final UUID id,
            final RefreshWorkstationScmCredentialRequest refreshWorkstationScmCredentialRequest) {
        return refreshScmCredential(
                id, refreshWorkstationScmCredentialRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/refresh}.
     *
     * @param id the {@code id} path parameter
     * @param refreshWorkstationScmCredentialRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationScmCredentialRefreshResponse> refreshScmCredential(
            final UUID id,
            final RefreshWorkstationScmCredentialRequest refreshWorkstationScmCredentialRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeRefreshScmCredential(
                        id, refreshWorkstationScmCredentialRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/restart}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationScmCredentialRefreshResponse>
            scmCredentialRestartDevWorkstation(final UUID id) {
        return scmCredentialRestartDevWorkstation(id, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/restart}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WorkstationScmCredentialRefreshResponse>
            scmCredentialRestartDevWorkstation(final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeScmCredentialRestartDevWorkstation(id, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/verify}.
     *
     * @param id the {@code id} path parameter
     * @param verifyScmTokenRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ScmTokenVerification> verifyScmToken(
            final UUID id, final VerifyScmTokenRequest verifyScmTokenRequest) {
        return verifyScmToken(id, verifyScmTokenRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/verify}.
     *
     * @param id the {@code id} path parameter
     * @param verifyScmTokenRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ScmTokenVerification> verifyScmToken(
            final UUID id,
            final VerifyScmTokenRequest verifyScmTokenRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeVerifyScmToken(id, verifyScmTokenRequest, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code PUT /api/dev/workstations/{id}/scm-credential}.
         *
         * @param id the {@code id} path parameter
         * @param replaceWorkstationScmCredentialRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationResponse>>
                updateDevWorkstationScmCredential(
                        final UUID id,
                        final ReplaceWorkstationScmCredentialRequest
                                replaceWorkstationScmCredentialRequest) {
            return updateDevWorkstationScmCredential(
                    id, replaceWorkstationScmCredentialRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/scm-credential}.
         *
         * @param id the {@code id} path parameter
         * @param replaceWorkstationScmCredentialRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationResponse>>
                updateDevWorkstationScmCredential(
                        final UUID id,
                        final ReplaceWorkstationScmCredentialRequest
                                replaceWorkstationScmCredentialRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevWorkstationScmCredential(
                            id, replaceWorkstationScmCredentialRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationScmCredentialHealth>> checkHealth(
                final UUID id) {
            return checkHealth(
                    id,
                    DevWorkstationsScmCredentialCheckHealthOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationScmCredentialHealth>> checkHealth(
                final UUID id, final DevWorkstationsScmCredentialCheckHealthOptions options) {
            return checkHealth(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationScmCredentialHealth>> checkHealth(
                final UUID id, final RequestOptions requestOptions) {
            return checkHealth(
                    id, DevWorkstationsScmCredentialCheckHealthOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationScmCredentialHealth>> checkHealth(
                final UUID id,
                final DevWorkstationsScmCredentialCheckHealthOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCheckHealth(id, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/refresh}.
         *
         * @param id the {@code id} path parameter
         * @param refreshWorkstationScmCredentialRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationScmCredentialRefreshResponse>>
                refreshScmCredential(
                        final UUID id,
                        final RefreshWorkstationScmCredentialRequest
                                refreshWorkstationScmCredentialRequest) {
            return refreshScmCredential(
                    id, refreshWorkstationScmCredentialRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/refresh}.
         *
         * @param id the {@code id} path parameter
         * @param refreshWorkstationScmCredentialRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationScmCredentialRefreshResponse>>
                refreshScmCredential(
                        final UUID id,
                        final RefreshWorkstationScmCredentialRequest
                                refreshWorkstationScmCredentialRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeRefreshScmCredential(
                            id, refreshWorkstationScmCredentialRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/restart}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationScmCredentialRefreshResponse>>
                scmCredentialRestartDevWorkstation(final UUID id) {
            return scmCredentialRestartDevWorkstation(id, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/restart}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WorkstationScmCredentialRefreshResponse>>
                scmCredentialRestartDevWorkstation(
                        final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeScmCredentialRestartDevWorkstation(id, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/verify}.
         *
         * @param id the {@code id} path parameter
         * @param verifyScmTokenRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ScmTokenVerification>> verifyScmToken(
                final UUID id, final VerifyScmTokenRequest verifyScmTokenRequest) {
            return verifyScmToken(id, verifyScmTokenRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/verify}.
         *
         * @param id the {@code id} path parameter
         * @param verifyScmTokenRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ScmTokenVerification>> verifyScmToken(
                final UUID id,
                final VerifyScmTokenRequest verifyScmTokenRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeVerifyScmToken(id, verifyScmTokenRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
