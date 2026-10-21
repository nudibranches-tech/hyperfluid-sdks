// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.VersionsResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code terraform_registry} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class TerraformRegistryAsync {
    private final TerraformRegistry sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public TerraformRegistryAsync(TerraformRegistry sync) {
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
     * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
     *
     * @param namespace the {@code namespace} path parameter
     * @param providerType the {@code provider_type} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VersionsResponse> listProviderVersions(
            final String namespace, final String providerType) {
        return listProviderVersions(namespace, providerType, RequestOptions.none());
    }

    /**
     * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
     *
     * @param namespace the {@code namespace} path parameter
     * @param providerType the {@code provider_type} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VersionsResponse> listProviderVersions(
            final String namespace,
            final String providerType,
            final RequestOptions requestOptions) {
        return sync.exchangeListProviderVersions(namespace, providerType, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
         *
         * @param namespace the {@code namespace} path parameter
         * @param providerType the {@code provider_type} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VersionsResponse>> listProviderVersions(
                final String namespace, final String providerType) {
            return listProviderVersions(namespace, providerType, RequestOptions.none());
        }

        /**
         * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
         *
         * @param namespace the {@code namespace} path parameter
         * @param providerType the {@code provider_type} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VersionsResponse>> listProviderVersions(
                final String namespace,
                final String providerType,
                final RequestOptions requestOptions) {
            return sync.exchangeListProviderVersions(namespace, providerType, requestOptions)
                    .sendRawAsync();
        }
    }
}
