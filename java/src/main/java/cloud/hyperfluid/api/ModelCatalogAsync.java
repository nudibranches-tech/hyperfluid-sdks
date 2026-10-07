// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ModelCatalogResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code model_catalog} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ModelCatalogAsync {
    private final ModelCatalog sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ModelCatalogAsync(ModelCatalog sync) {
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
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ModelCatalogResponse> retrieve(final UUID organizationId) {
        return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ModelCatalogResponse> retrieve(
            final UUID organizationId, final ModelCatalogRetrieveOptions options) {
        return retrieve(organizationId, options, RequestOptions.none());
    }

    /**
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ModelCatalogResponse> retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), requestOptions);
    }

    /**
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ModelCatalogResponse> retrieve(
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelCatalogResponse>> retrieve(
                final UUID organizationId) {
            return retrieve(
                    organizationId, ModelCatalogRetrieveOptions.none(), RequestOptions.none());
        }

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelCatalogResponse>> retrieve(
                final UUID organizationId, final ModelCatalogRetrieveOptions options) {
            return retrieve(organizationId, options, RequestOptions.none());
        }

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelCatalogResponse>> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), requestOptions);
        }

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelCatalogResponse>> retrieve(
                final UUID organizationId,
                final ModelCatalogRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, options, requestOptions).sendRawAsync();
        }
    }
}
