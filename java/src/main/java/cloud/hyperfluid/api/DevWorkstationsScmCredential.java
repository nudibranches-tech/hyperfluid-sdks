// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DevWorkstationResponse;
import cloud.hyperfluid.models.RefreshWorkstationScmCredentialRequest;
import cloud.hyperfluid.models.ReplaceWorkstationScmCredentialRequest;
import cloud.hyperfluid.models.ScmTokenVerification;
import cloud.hyperfluid.models.VerifyScmTokenRequest;
import cloud.hyperfluid.models.WorkstationScmCredentialHealth;
import cloud.hyperfluid.models.WorkstationScmCredentialRefreshResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_scm_credential} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsScmCredential {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsScmCredential(HyperfluidHttpClient client) {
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
     * {@code PUT /api/dev/workstations/{id}/scm-credential}.
     *
     * @param id the {@code id} path parameter
     * @param replaceWorkstationScmCredentialRequest the request body
     * @return the response body
     */
    public DevWorkstationResponse updateDevWorkstationScmCredential(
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
     * @return the response body
     */
    public DevWorkstationResponse updateDevWorkstationScmCredential(
            final UUID id,
            final ReplaceWorkstationScmCredentialRequest replaceWorkstationScmCredentialRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDevWorkstationScmCredential(
                        id, replaceWorkstationScmCredentialRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationResponse> exchangeUpdateDevWorkstationScmCredential(
            final UUID id,
            final ReplaceWorkstationScmCredentialRequest replaceWorkstationScmCredentialRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(replaceWorkstationScmCredentialRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("scm-credential")
                        .build();
        return client.call("PUT", url)
                .json(replaceWorkstationScmCredentialRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "502")
                .options(requestOptions)
                .returning(DevWorkstationResponse.class);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public WorkstationScmCredentialHealth checkHealth(final UUID id) {
        return checkHealth(
                id, DevWorkstationsScmCredentialCheckHealthOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public WorkstationScmCredentialHealth checkHealth(
            final UUID id, final DevWorkstationsScmCredentialCheckHealthOptions options) {
        return checkHealth(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationScmCredentialHealth checkHealth(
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
     * @return the response body
     */
    public WorkstationScmCredentialHealth checkHealth(
            final UUID id,
            final DevWorkstationsScmCredentialCheckHealthOptions options,
            final RequestOptions requestOptions) {
        return exchangeCheckHealth(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WorkstationScmCredentialHealth> exchangeCheckHealth(
            final UUID id,
            final DevWorkstationsScmCredentialCheckHealthOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("scm-credential/health");
        Boolean value1 = options.refresh().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("refresh", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(WorkstationScmCredentialHealth.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/refresh}.
     *
     * @param id the {@code id} path parameter
     * @param refreshWorkstationScmCredentialRequest the request body
     * @return the response body
     */
    public WorkstationScmCredentialRefreshResponse refreshScmCredential(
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
     * @return the response body
     */
    public WorkstationScmCredentialRefreshResponse refreshScmCredential(
            final UUID id,
            final RefreshWorkstationScmCredentialRequest refreshWorkstationScmCredentialRequest,
            final RequestOptions requestOptions) {
        return exchangeRefreshScmCredential(
                        id, refreshWorkstationScmCredentialRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<WorkstationScmCredentialRefreshResponse>
            exchangeRefreshScmCredential(
                    final UUID id,
                    final RefreshWorkstationScmCredentialRequest
                            refreshWorkstationScmCredentialRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(refreshWorkstationScmCredentialRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("scm-credential/refresh")
                        .build();
        return client.call("POST", url)
                .json(refreshWorkstationScmCredentialRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "429")
                .options(requestOptions)
                .returning(WorkstationScmCredentialRefreshResponse.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/restart}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public WorkstationScmCredentialRefreshResponse scmCredentialRestartDevWorkstation(
            final UUID id) {
        return scmCredentialRestartDevWorkstation(id, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/restart}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WorkstationScmCredentialRefreshResponse scmCredentialRestartDevWorkstation(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeScmCredentialRestartDevWorkstation(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<WorkstationScmCredentialRefreshResponse>
            exchangeScmCredentialRestartDevWorkstation(
                    final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("scm-credential/restart")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "429")
                .options(requestOptions)
                .returning(WorkstationScmCredentialRefreshResponse.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/verify}.
     *
     * @param id the {@code id} path parameter
     * @param verifyScmTokenRequest the request body
     * @return the response body
     */
    public ScmTokenVerification verifyScmToken(
            final UUID id, final VerifyScmTokenRequest verifyScmTokenRequest) {
        return verifyScmToken(id, verifyScmTokenRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/scm-credential/verify}.
     *
     * @param id the {@code id} path parameter
     * @param verifyScmTokenRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ScmTokenVerification verifyScmToken(
            final UUID id,
            final VerifyScmTokenRequest verifyScmTokenRequest,
            final RequestOptions requestOptions) {
        return exchangeVerifyScmToken(id, verifyScmTokenRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ScmTokenVerification> exchangeVerifyScmToken(
            final UUID id,
            final VerifyScmTokenRequest verifyScmTokenRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(verifyScmTokenRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("scm-credential/verify")
                        .build();
        return client.call("POST", url)
                .json(verifyScmTokenRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "429")
                .options(requestOptions)
                .returning(ScmTokenVerification.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code PUT /api/dev/workstations/{id}/scm-credential}.
         *
         * @param id the {@code id} path parameter
         * @param replaceWorkstationScmCredentialRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationResponse> updateDevWorkstationScmCredential(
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
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationResponse> updateDevWorkstationScmCredential(
                final UUID id,
                final ReplaceWorkstationScmCredentialRequest replaceWorkstationScmCredentialRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsScmCredential.this
                    .exchangeUpdateDevWorkstationScmCredential(
                            id, replaceWorkstationScmCredentialRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationScmCredentialHealth> checkHealth(final UUID id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationScmCredentialHealth> checkHealth(
                final UUID id, final DevWorkstationsScmCredentialCheckHealthOptions options) {
            return checkHealth(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/scm-credential/health}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationScmCredentialHealth> checkHealth(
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
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationScmCredentialHealth> checkHealth(
                final UUID id,
                final DevWorkstationsScmCredentialCheckHealthOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsScmCredential.this
                    .exchangeCheckHealth(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/refresh}.
         *
         * @param id the {@code id} path parameter
         * @param refreshWorkstationScmCredentialRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationScmCredentialRefreshResponse> refreshScmCredential(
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
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationScmCredentialRefreshResponse> refreshScmCredential(
                final UUID id,
                final RefreshWorkstationScmCredentialRequest refreshWorkstationScmCredentialRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsScmCredential.this
                    .exchangeRefreshScmCredential(
                            id, refreshWorkstationScmCredentialRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/restart}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationScmCredentialRefreshResponse>
                scmCredentialRestartDevWorkstation(final UUID id) {
            return scmCredentialRestartDevWorkstation(id, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/restart}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WorkstationScmCredentialRefreshResponse>
                scmCredentialRestartDevWorkstation(
                        final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsScmCredential.this
                    .exchangeScmCredentialRestartDevWorkstation(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/verify}.
         *
         * @param id the {@code id} path parameter
         * @param verifyScmTokenRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ScmTokenVerification> verifyScmToken(
                final UUID id, final VerifyScmTokenRequest verifyScmTokenRequest) {
            return verifyScmToken(id, verifyScmTokenRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/scm-credential/verify}.
         *
         * @param id the {@code id} path parameter
         * @param verifyScmTokenRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ScmTokenVerification> verifyScmToken(
                final UUID id,
                final VerifyScmTokenRequest verifyScmTokenRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsScmCredential.this
                    .exchangeVerifyScmToken(id, verifyScmTokenRequest, requestOptions)
                    .sendRaw();
        }
    }
}
