// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_delete_schema} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergDeleteSchemaAsync {
    private final IcebergDeleteSchema sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergDeleteSchemaAsync(IcebergDeleteSchema sync) {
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
     * {@code DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerIcebergSchema(
            final UUID dataContainerId, final String schemaName) {
        return deleteDataContainerIcebergSchema(dataContainerId, schemaName, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerIcebergSchema(
            final UUID dataContainerId,
            final String schemaName,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteDataContainerIcebergSchema(
                        dataContainerId, schemaName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerIcebergSchema(
                final UUID dataContainerId, final String schemaName) {
            return deleteDataContainerIcebergSchema(
                    dataContainerId, schemaName, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerIcebergSchema(
                final UUID dataContainerId,
                final String schemaName,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteDataContainerIcebergSchema(
                            dataContainerId, schemaName, requestOptions)
                    .sendRawAsync();
        }
    }
}
