// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IcebergConnectorDataContainer;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_get_iceberg_data_container} operations, without blocking: each method returns
 * a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergGetIcebergDataContainerAsync {
    private final IcebergGetIcebergDataContainer sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergGetIcebergDataContainerAsync(IcebergGetIcebergDataContainer sync) {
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
     * {@code GET /api/v1/data-containers/iceberg/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IcebergConnectorDataContainer> retrieveDataContainerIceberg(
            final UUID dataContainerId) {
        return retrieveDataContainerIceberg(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/iceberg/{data_container_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergConnectorDataContainer> retrieveDataContainerIceberg(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataContainerIceberg(dataContainerId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-containers/iceberg/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergConnectorDataContainer>>
                retrieveDataContainerIceberg(final UUID dataContainerId) {
            return retrieveDataContainerIceberg(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/iceberg/{data_container_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergConnectorDataContainer>>
                retrieveDataContainerIceberg(
                        final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataContainerIceberg(dataContainerId, requestOptions)
                    .sendRawAsync();
        }
    }
}
