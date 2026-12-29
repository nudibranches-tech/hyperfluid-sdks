// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_delete_table} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergDeleteTable {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergDeleteTable(HyperfluidHttpClient client) {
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
     * Drops an Iceberg table and its declaration.
     *
     * <p>Runs with the caller's own privileges: a refused drop changes nothing.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     */
    public void deleteDataContainerIcebergSchemaTable(
            final UUID dataContainerId, final String schemaName, final String tableName) {
        deleteDataContainerIcebergSchemaTable(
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
     */
    public void deleteDataContainerIcebergSchemaTable(
            final UUID dataContainerId,
            final String schemaName,
            final String tableName,
            final RequestOptions requestOptions) {
        exchangeDeleteDataContainerIcebergSchemaTable(
                        dataContainerId, schemaName, tableName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDataContainerIcebergSchemaTable(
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
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerIcebergSchemaTable(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerIcebergSchemaTable(
                final UUID dataContainerId,
                final String schemaName,
                final String tableName,
                final RequestOptions requestOptions) {
            return IcebergDeleteTable.this
                    .exchangeDeleteDataContainerIcebergSchemaTable(
                            dataContainerId, schemaName, tableName, requestOptions)
                    .sendRaw();
        }
    }
}
