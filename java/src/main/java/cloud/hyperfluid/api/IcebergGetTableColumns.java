// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IcebergColumnDefinition;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_get_table_columns} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class IcebergGetTableColumns {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergGetTableColumns(HyperfluidHttpClient client) {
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
     * Returns the live column definitions for a Trino table, formatted so the "Adopt as CRD" UI
     * flow can prefill its editor and POST straight into the structured <code>create_table</code>
     * endpoint. Lives separately from <code>get_tables</code> so the expensive per-column
     * introspection isn't paid on every list refresh.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @return the response body
     */
    public List<IcebergColumnDefinition> listDataContainerIcebergSchemaTableColumns(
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
     * @return the response body
     */
    public List<IcebergColumnDefinition> listDataContainerIcebergSchemaTableColumns(
            final UUID dataContainerId,
            final String schemaName,
            final String tableName,
            final RequestOptions requestOptions) {
        return exchangeListDataContainerIcebergSchemaTableColumns(
                        dataContainerId, schemaName, tableName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<IcebergColumnDefinition>>
            exchangeListDataContainerIcebergSchemaTableColumns(
                    final UUID dataContainerId,
                    final String schemaName,
                    final String tableName,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(schemaName, "schema_name");
        Objects.requireNonNull(tableName, "table_name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers/iceberg")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("schemas")
                        .addPathSegment(Utils.pathSegment("schema_name", schemaName))
                        .addPathSegments("tables")
                        .addPathSegment(Utils.pathSegment("table_name", tableName))
                        .addPathSegments("columns")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<IcebergColumnDefinition>>() {});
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
         * @return the status, headers and body
         */
        public ApiResponse<List<IcebergColumnDefinition>>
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
         * @return the status, headers and body
         */
        public ApiResponse<List<IcebergColumnDefinition>>
                listDataContainerIcebergSchemaTableColumns(
                        final UUID dataContainerId,
                        final String schemaName,
                        final String tableName,
                        final RequestOptions requestOptions) {
            return IcebergGetTableColumns.this
                    .exchangeListDataContainerIcebergSchemaTableColumns(
                            dataContainerId, schemaName, tableName, requestOptions)
                    .sendRaw();
        }
    }
}
