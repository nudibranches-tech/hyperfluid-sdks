// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ArgocdConnectionResponse;
import cloud.hyperfluid.models.ArgocdConnectionTestResponse;
import cloud.hyperfluid.models.PutArgocdConnectionRequest;
import cloud.hyperfluid.models.TestArgocdConnectionRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code argo_cd.connection} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ArgoCdConnection {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ArgoCdConnection(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ArgocdConnectionResponse retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ArgocdConnectionResponse retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ArgocdConnectionResponse> exchangeRetrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("argocd/connection")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ArgocdConnectionResponse.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putArgocdConnectionRequest the request body
     * @return the response body
     */
    public ArgocdConnectionResponse update(
            final UUID organizationId,
            final PutArgocdConnectionRequest putArgocdConnectionRequest) {
        return update(
                organizationId,
                putArgocdConnectionRequest,
                ArgoCdConnectionUpdateOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putArgocdConnectionRequest the request body
     * @param options the optional parameters
     * @return the response body
     */
    public ArgocdConnectionResponse update(
            final UUID organizationId,
            final PutArgocdConnectionRequest putArgocdConnectionRequest,
            final ArgoCdConnectionUpdateOptions options) {
        return update(organizationId, putArgocdConnectionRequest, options, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putArgocdConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ArgocdConnectionResponse update(
            final UUID organizationId,
            final PutArgocdConnectionRequest putArgocdConnectionRequest,
            final RequestOptions requestOptions) {
        return update(
                organizationId,
                putArgocdConnectionRequest,
                ArgoCdConnectionUpdateOptions.none(),
                requestOptions);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putArgocdConnectionRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ArgocdConnectionResponse update(
            final UUID organizationId,
            final PutArgocdConnectionRequest putArgocdConnectionRequest,
            final ArgoCdConnectionUpdateOptions options,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, putArgocdConnectionRequest, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ArgocdConnectionResponse> exchangeUpdate(
            final UUID organizationId,
            final PutArgocdConnectionRequest putArgocdConnectionRequest,
            final ArgoCdConnectionUpdateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(putArgocdConnectionRequest, "body");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("argocd/connection");
        Boolean value1 = options.abandonOpenRecords().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("abandon_open_records", Utils.serializeQueryParam(value1));
        }
        return client.call("PUT", url.build())
                .json(putArgocdConnectionRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "409",
                        "422",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(ArgocdConnectionResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     */
    public void delete(final UUID organizationId) {
        delete(organizationId, ArgoCdConnectionDeleteOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     */
    public void delete(final UUID organizationId, final ArgoCdConnectionDeleteOptions options) {
        delete(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID organizationId, final RequestOptions requestOptions) {
        delete(organizationId, ArgoCdConnectionDeleteOptions.none(), requestOptions);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final ArgoCdConnectionDeleteOptions options,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final ArgoCdConnectionDeleteOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("argocd/connection");
        Boolean value1 = options.abandonOpenRecords().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("abandon_open_records", Utils.serializeQueryParam(value1));
        }
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/argocd/connection/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testArgocdConnectionRequest the request body
     * @return the response body
     */
    public ArgocdConnectionTestResponse test(
            final UUID organizationId,
            final TestArgocdConnectionRequest testArgocdConnectionRequest) {
        return test(organizationId, testArgocdConnectionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/argocd/connection/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testArgocdConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ArgocdConnectionTestResponse test(
            final UUID organizationId,
            final TestArgocdConnectionRequest testArgocdConnectionRequest,
            final RequestOptions requestOptions) {
        return exchangeTest(organizationId, testArgocdConnectionRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ArgocdConnectionTestResponse> exchangeTest(
            final UUID organizationId,
            final TestArgocdConnectionRequest testArgocdConnectionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(testArgocdConnectionRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("argocd/connection/test")
                        .build();
        return client.call("POST", url)
                .json(testArgocdConnectionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "422")
                .options(requestOptions)
                .returning(ArgocdConnectionTestResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdConnectionResponse> retrieve(final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdConnectionResponse> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return ArgoCdConnection.this.exchangeRetrieve(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putArgocdConnectionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdConnectionResponse> update(
                final UUID organizationId,
                final PutArgocdConnectionRequest putArgocdConnectionRequest) {
            return update(
                    organizationId,
                    putArgocdConnectionRequest,
                    ArgoCdConnectionUpdateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putArgocdConnectionRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdConnectionResponse> update(
                final UUID organizationId,
                final PutArgocdConnectionRequest putArgocdConnectionRequest,
                final ArgoCdConnectionUpdateOptions options) {
            return update(
                    organizationId, putArgocdConnectionRequest, options, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putArgocdConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdConnectionResponse> update(
                final UUID organizationId,
                final PutArgocdConnectionRequest putArgocdConnectionRequest,
                final RequestOptions requestOptions) {
            return update(
                    organizationId,
                    putArgocdConnectionRequest,
                    ArgoCdConnectionUpdateOptions.none(),
                    requestOptions);
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putArgocdConnectionRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdConnectionResponse> update(
                final UUID organizationId,
                final PutArgocdConnectionRequest putArgocdConnectionRequest,
                final ArgoCdConnectionUpdateOptions options,
                final RequestOptions requestOptions) {
            return ArgoCdConnection.this
                    .exchangeUpdate(
                            organizationId, putArgocdConnectionRequest, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId) {
            return delete(
                    organizationId, ArgoCdConnectionDeleteOptions.none(), RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final ArgoCdConnectionDeleteOptions options) {
            return delete(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final RequestOptions requestOptions) {
            return delete(organizationId, ArgoCdConnectionDeleteOptions.none(), requestOptions);
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final ArgoCdConnectionDeleteOptions options,
                final RequestOptions requestOptions) {
            return ArgoCdConnection.this
                    .exchangeDelete(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/argocd/connection/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testArgocdConnectionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdConnectionTestResponse> test(
                final UUID organizationId,
                final TestArgocdConnectionRequest testArgocdConnectionRequest) {
            return test(organizationId, testArgocdConnectionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/argocd/connection/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testArgocdConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ArgocdConnectionTestResponse> test(
                final UUID organizationId,
                final TestArgocdConnectionRequest testArgocdConnectionRequest,
                final RequestOptions requestOptions) {
            return ArgoCdConnection.this
                    .exchangeTest(organizationId, testArgocdConnectionRequest, requestOptions)
                    .sendRaw();
        }
    }
}
