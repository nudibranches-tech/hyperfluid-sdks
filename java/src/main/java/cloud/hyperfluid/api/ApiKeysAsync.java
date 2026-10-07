// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ApiKeyResponse;
import cloud.hyperfluid.models.CreateApiKeyRequest;
import cloud.hyperfluid.models.CreateApiKeyResponse;
import cloud.hyperfluid.models.SetApiKeyRateLimitsRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code api_keys} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ApiKeysAsync {
    private final ApiKeys sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ApiKeysAsync(ApiKeys sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/api-keys}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ApiKeyResponse>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/api-keys}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ApiKeyResponse>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/api-keys}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createApiKeyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CreateApiKeyResponse> create(
            final UUID organizationId, final CreateApiKeyRequest createApiKeyRequest) {
        return create(organizationId, createApiKeyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/api-keys}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createApiKeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreateApiKeyResponse> create(
            final UUID organizationId,
            final CreateApiKeyRequest createApiKeyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createApiKeyRequest, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> revoke(final UUID organizationId, final UUID keyId) {
        return revoke(organizationId, keyId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> revoke(
            final UUID organizationId, final UUID keyId, final RequestOptions requestOptions) {
        return sync.exchangeRevoke(organizationId, keyId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param setApiKeyRateLimitsRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ApiKeyResponse> updateRateLimits(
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
     * @return the response body, once received
     */
    public CompletableFuture<ApiKeyResponse> updateRateLimits(
            final UUID organizationId,
            final UUID keyId,
            final SetApiKeyRateLimitsRequest setApiKeyRateLimitsRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateRateLimits(
                        organizationId, keyId, setApiKeyRateLimitsRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/api-keys}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ApiKeyResponse>>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/api-keys}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ApiKeyResponse>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/api-keys}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createApiKeyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateApiKeyResponse>> create(
                final UUID organizationId, final CreateApiKeyRequest createApiKeyRequest) {
            return create(organizationId, createApiKeyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/api-keys}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createApiKeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateApiKeyResponse>> create(
                final UUID organizationId,
                final CreateApiKeyRequest createApiKeyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createApiKeyRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revoke(
                final UUID organizationId, final UUID keyId) {
            return revoke(organizationId, keyId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> revoke(
                final UUID organizationId, final UUID keyId, final RequestOptions requestOptions) {
            return sync.exchangeRevoke(organizationId, keyId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param setApiKeyRateLimitsRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApiKeyResponse>> updateRateLimits(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApiKeyResponse>> updateRateLimits(
                final UUID organizationId,
                final UUID keyId,
                final SetApiKeyRateLimitsRequest setApiKeyRateLimitsRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateRateLimits(
                            organizationId, keyId, setApiKeyRateLimitsRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
