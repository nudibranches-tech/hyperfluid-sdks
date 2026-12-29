// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateIcebergDataContainerRequestBody;
import cloud.hyperfluid.models.DataContainerOverview;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_create_iceberg_data_container} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergCreateIcebergDataContainerAsync {
    private final IcebergCreateIcebergDataContainer sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergCreateIcebergDataContainerAsync(IcebergCreateIcebergDataContainer sync) {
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
     * Create an Iceberg data container, and wait for its catalog to be ready.
     *
     * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the same
     * catalog without blocking.
     *
     * @param createIcebergDataContainerRequestBody the request body
     * @return the response body, once received
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public CompletableFuture<DataContainerOverview> createIcebergDataContainer(
            final CreateIcebergDataContainerRequestBody createIcebergDataContainerRequestBody) {
        return createIcebergDataContainer(
                createIcebergDataContainerRequestBody, RequestOptions.none());
    }

    /**
     * Create an Iceberg data container, and wait for its catalog to be ready.
     *
     * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the same
     * catalog without blocking.
     *
     * @param createIcebergDataContainerRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public CompletableFuture<DataContainerOverview> createIcebergDataContainer(
            final CreateIcebergDataContainerRequestBody createIcebergDataContainerRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateIcebergDataContainer(
                        createIcebergDataContainerRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Create an Iceberg data container, and wait for its catalog to be ready.
         *
         * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the
         * same catalog without blocking.
         *
         * @param createIcebergDataContainerRequestBody the request body
         * @return the status, headers and body, once received
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public CompletableFuture<ApiResponse<DataContainerOverview>> createIcebergDataContainer(
                final CreateIcebergDataContainerRequestBody createIcebergDataContainerRequestBody) {
            return createIcebergDataContainer(
                    createIcebergDataContainerRequestBody, RequestOptions.none());
        }

        /**
         * Create an Iceberg data container, and wait for its catalog to be ready.
         *
         * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the
         * same catalog without blocking.
         *
         * @param createIcebergDataContainerRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public CompletableFuture<ApiResponse<DataContainerOverview>> createIcebergDataContainer(
                final CreateIcebergDataContainerRequestBody createIcebergDataContainerRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateIcebergDataContainer(
                            createIcebergDataContainerRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
