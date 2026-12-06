// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ApiKeyResponse;
import cloud.hyperfluid.models.CreateApiKeyRequest;
import cloud.hyperfluid.models.CreateApiKeyResponse;
import cloud.hyperfluid.models.SetApiKeyRateLimitsRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code api_keys} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ApiKeys {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ApiKeys(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/api-keys}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<ApiKeyResponse> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/api-keys}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ApiKeyResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ApiKeyResponse>> exchangeList(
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
                        .addPathSegments("api-keys")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ApiKeyResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/api-keys}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createApiKeyRequest the request body
     * @return the response body
     */
    public CreateApiKeyResponse create(
            final UUID organizationId, final CreateApiKeyRequest createApiKeyRequest) {
        return create(organizationId, createApiKeyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/api-keys}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createApiKeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreateApiKeyResponse create(
            final UUID organizationId,
            final CreateApiKeyRequest createApiKeyRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createApiKeyRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CreateApiKeyResponse> exchangeCreate(
            final UUID organizationId,
            final CreateApiKeyRequest createApiKeyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createApiKeyRequest, "body");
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
                        .addPathSegments("api-keys")
                        .build();
        return client.call("POST", url)
                .json(createApiKeyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(CreateApiKeyResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param keyId the {@code key_id} path parameter
     */
    public void revoke(final UUID organizationId, final UUID keyId) {
        revoke(organizationId, keyId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void revoke(
            final UUID organizationId, final UUID keyId, final RequestOptions requestOptions) {
        exchangeRevoke(organizationId, keyId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRevoke(
            final UUID organizationId, final UUID keyId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(keyId, "key_id");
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
                        .addPathSegments("api-keys")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "key_id",
                                        Utils.encodePathParam("key_id", keyId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param setApiKeyRateLimitsRequest the request body
     * @return the response body
     */
    public ApiKeyResponse updateRateLimits(
            final UUID organizationId,
            final UUID keyId,
            final SetApiKeyRateLimitsRequest setApiKeyRateLimitsRequest) {
        return updateRateLimits(
                organizationId, keyId, setApiKeyRateLimitsRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param setApiKeyRateLimitsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ApiKeyResponse updateRateLimits(
            final UUID organizationId,
            final UUID keyId,
            final SetApiKeyRateLimitsRequest setApiKeyRateLimitsRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateRateLimits(
                        organizationId, keyId, setApiKeyRateLimitsRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ApiKeyResponse> exchangeUpdateRateLimits(
            final UUID organizationId,
            final UUID keyId,
            final SetApiKeyRateLimitsRequest setApiKeyRateLimitsRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(keyId, "key_id");
        Objects.requireNonNull(setApiKeyRateLimitsRequest, "body");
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
                        .addPathSegments("api-keys")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "key_id",
                                        Utils.encodePathParam("key_id", keyId, "simple", false)))
                        .addPathSegments("rate-limits")
                        .build();
        return client.call("PUT", url)
                .json(setApiKeyRateLimitsRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(ApiKeyResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/api-keys}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ApiKeyResponse>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/api-keys}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ApiKeyResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return ApiKeys.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/api-keys}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createApiKeyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreateApiKeyResponse> create(
                final UUID organizationId, final CreateApiKeyRequest createApiKeyRequest) {
            return create(organizationId, createApiKeyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/api-keys}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createApiKeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreateApiKeyResponse> create(
                final UUID organizationId,
                final CreateApiKeyRequest createApiKeyRequest,
                final RequestOptions requestOptions) {
            return ApiKeys.this
                    .exchangeCreate(organizationId, createApiKeyRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> revoke(final UUID organizationId, final UUID keyId) {
            return revoke(organizationId, keyId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> revoke(
                final UUID organizationId, final UUID keyId, final RequestOptions requestOptions) {
            return ApiKeys.this.exchangeRevoke(organizationId, keyId, requestOptions).sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param setApiKeyRateLimitsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ApiKeyResponse> updateRateLimits(
                final UUID organizationId,
                final UUID keyId,
                final SetApiKeyRateLimitsRequest setApiKeyRateLimitsRequest) {
            return updateRateLimits(
                    organizationId, keyId, setApiKeyRateLimitsRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param setApiKeyRateLimitsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ApiKeyResponse> updateRateLimits(
                final UUID organizationId,
                final UUID keyId,
                final SetApiKeyRateLimitsRequest setApiKeyRateLimitsRequest,
                final RequestOptions requestOptions) {
            return ApiKeys.this
                    .exchangeUpdateRateLimits(
                            organizationId, keyId, setApiKeyRateLimitsRequest, requestOptions)
                    .sendRaw();
        }
    }
}
