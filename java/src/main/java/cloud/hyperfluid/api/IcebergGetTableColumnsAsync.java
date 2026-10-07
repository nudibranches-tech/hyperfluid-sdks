// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IcebergColumnDefinition;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_get_table_columns} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergGetTableColumnsAsync {
    private final IcebergGetTableColumns sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergGetTableColumnsAsync(IcebergGetTableColumns sync) {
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
     * Returns the live column definitions for a Trino table, formatted so the "Adopt as CRD" UI
     * flow can prefill its editor and POST straight into the structured <code>create_table</code>
     * endpoint. Lives separately from <code>get_tables</code> so the expensive per-column
     * introspection isn't paid on every list refresh.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<IcebergColumnDefinition>>
            listDataContainerIcebergSchemaTableColumns(
                    final UUID dataContainerId, final String schemaName, final String tableName) {
        return listDataContainerIcebergSchemaTableColumns(
                dataContainerId, schemaName, tableName, RequestOptions.none());
    }

    /**
     * Returns the live column definitions for a Trino table, formatted so the "Adopt as CRD" UI
     * flow can prefill its editor and POST straight into the structured <code>create_table</code>
     * endpoint. Lives separately from <code>get_tables</code> so the expensive per-column
     * introspection isn't paid on every list refresh.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<IcebergColumnDefinition>>
            listDataContainerIcebergSchemaTableColumns(
                    final UUID dataContainerId,
                    final String schemaName,
                    final String tableName,
                    final RequestOptions requestOptions) {
        return sync.exchangeListDataContainerIcebergSchemaTableColumns(
                        dataContainerId, schemaName, tableName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Returns the live column definitions for a Trino table, formatted so the "Adopt as CRD" UI
         * flow can prefill its editor and POST straight into the structured <code>create_table
         * </code> endpoint. Lives separately from <code>get_tables</code> so the expensive
         * per-column introspection isn't paid on every list refresh.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param tableName the {@code table_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<IcebergColumnDefinition>>>
                listDataContainerIcebergSchemaTableColumns(
                        final UUID dataContainerId,
                        final String schemaName,
                        final String tableName) {
            return listDataContainerIcebergSchemaTableColumns(
                    dataContainerId, schemaName, tableName, RequestOptions.none());
        }

        /**
         * Returns the live column definitions for a Trino table, formatted so the "Adopt as CRD" UI
         * flow can prefill its editor and POST straight into the structured <code>create_table
         * </code> endpoint. Lives separately from <code>get_tables</code> so the expensive
         * per-column introspection isn't paid on every list refresh.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param tableName the {@code table_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<IcebergColumnDefinition>>>
                listDataContainerIcebergSchemaTableColumns(
                        final UUID dataContainerId,
                        final String schemaName,
                        final String tableName,
                        final RequestOptions requestOptions) {
            return sync.exchangeListDataContainerIcebergSchemaTableColumns(
                            dataContainerId, schemaName, tableName, requestOptions)
                    .sendRawAsync();
        }
    }
}
