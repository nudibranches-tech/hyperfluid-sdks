// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_delete_table} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergDeleteTableAsync {
    private final IcebergDeleteTable sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergDeleteTableAsync(IcebergDeleteTable sync) {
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
     * Drops an Iceberg table and its declaration.
     *
     * <p>Runs with the caller's own privileges: a refused drop changes nothing.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerIcebergSchemaTable(
            final UUID dataContainerId, final String schemaName, final String tableName) {
        return deleteDataContainerIcebergSchemaTable(
                dataContainerId, schemaName, tableName, RequestOptions.none());
    }

    /**
     * Drops an Iceberg table and its declaration.
     *
     * <p>Runs with the caller's own privileges: a refused drop changes nothing.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerIcebergSchemaTable(
            final UUID dataContainerId,
            final String schemaName,
            final String tableName,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteDataContainerIcebergSchemaTable(
                        dataContainerId, schemaName, tableName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Drops an Iceberg table and its declaration.
         *
         * <p>Runs with the caller's own privileges: a refused drop changes nothing.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param tableName the {@code table_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerIcebergSchemaTable(
                final UUID dataContainerId, final String schemaName, final String tableName) {
            return deleteDataContainerIcebergSchemaTable(
                    dataContainerId, schemaName, tableName, RequestOptions.none());
        }

        /**
         * Drops an Iceberg table and its declaration.
         *
         * <p>Runs with the caller's own privileges: a refused drop changes nothing.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param tableName the {@code table_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerIcebergSchemaTable(
                final UUID dataContainerId,
                final String schemaName,
                final String tableName,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteDataContainerIcebergSchemaTable(
                            dataContainerId, schemaName, tableName, requestOptions)
                    .sendRawAsync();
        }
    }
}
