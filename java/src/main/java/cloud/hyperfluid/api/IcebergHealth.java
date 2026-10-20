// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IcebergHealthReport;
import cloud.hyperfluid.models.IcebergTableHealth;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The {@code iceberg_health} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class IcebergHealth {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final IcebergHealthScanApi scan;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergHealth(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.scan = new IcebergHealthScanApi(client);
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
     * The {@code scan} operations.
     *
     * @return the operations
     */
    public IcebergHealthScanApi scan() {
        return scan;
    }

    /**
     * Every measured table in the catalog, graded, worst first.
     *
     * <p>Returns an empty report rather than a 404 for a catalog nobody has scanned: "no table has
     * been measured yet" is a state the UI has a screen for, and it is the state every catalog
     * starts in.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public IcebergHealthReport checkHealth(final UUID dataContainerId) {
        return checkHealth(dataContainerId, RequestOptions.none());
    }

    /**
     * Every measured table in the catalog, graded, worst first.
     *
     * <p>Returns an empty report rather than a 404 for a catalog nobody has scanned: "no table has
     * been measured yet" is a state the UI has a screen for, and it is the state every catalog
     * starts in.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergHealthReport checkHealth(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeCheckHealth(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IcebergHealthReport> exchangeCheckHealth(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("health")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(IcebergHealthReport.class);
    }

    /**
     * One table's layout and grade, for its detail page. <code>null</code> for a table nobody has
     * measured — which is a different answer from "this table is fine", and the page says so.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @return the response body, empty when the response has none
     */
    public Optional<IcebergTableHealth> retrieveDataContainerHealthTable(
            final UUID dataContainerId, final String schemaName, final String tableName) {
        return retrieveDataContainerHealthTable(
                dataContainerId, schemaName, tableName, RequestOptions.none());
    }

    /**
     * One table's layout and grade, for its detail page. <code>null</code> for a table nobody has
     * measured — which is a different answer from "this table is fine", and the page says so.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, empty when the response has none
     */
    public Optional<IcebergTableHealth> retrieveDataContainerHealthTable(
            final UUID dataContainerId,
            final String schemaName,
            final String tableName,
            final RequestOptions requestOptions) {
        return exchangeRetrieveDataContainerHealthTable(
                        dataContainerId, schemaName, tableName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Optional<IcebergTableHealth>>
            exchangeRetrieveDataContainerHealthTable(
                    final UUID dataContainerId,
                    final String schemaName,
                    final String tableName,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(schemaName, "schema_name");
        Objects.requireNonNull(tableName, "table_name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("health/tables")
                        .addPathSegment(Utils.pathSegment("schema_name", schemaName))
                        .addPathSegment(Utils.pathSegment("table_name", tableName))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningOptional(IcebergTableHealth.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code scan} operations.
         *
         * @return the operations
         */
        public IcebergHealthScanApi.WithRawResponse scan() {
            return IcebergHealth.this.scan.withRawResponse();
        }

        /**
         * Every measured table in the catalog, graded, worst first.
         *
         * <p>Returns an empty report rather than a 404 for a catalog nobody has scanned: "no table
         * has been measured yet" is a state the UI has a screen for, and it is the state every
         * catalog starts in.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergHealthReport> checkHealth(final UUID dataContainerId) {
            return checkHealth(dataContainerId, RequestOptions.none());
        }

        /**
         * Every measured table in the catalog, graded, worst first.
         *
         * <p>Returns an empty report rather than a 404 for a catalog nobody has scanned: "no table
         * has been measured yet" is a state the UI has a screen for, and it is the state every
         * catalog starts in.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergHealthReport> checkHealth(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergHealth.this
                    .exchangeCheckHealth(dataContainerId, requestOptions)
                    .sendRaw();
        }

        /**
         * One table's layout and grade, for its detail page. <code>null</code> for a table nobody
         * has measured — which is a different answer from "this table is fine", and the page says
         * so.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param tableName the {@code table_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Optional<IcebergTableHealth>> retrieveDataContainerHealthTable(
                final UUID dataContainerId, final String schemaName, final String tableName) {
            return retrieveDataContainerHealthTable(
                    dataContainerId, schemaName, tableName, RequestOptions.none());
        }

        /**
         * One table's layout and grade, for its detail page. <code>null</code> for a table nobody
         * has measured — which is a different answer from "this table is fine", and the page says
         * so.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param tableName the {@code table_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Optional<IcebergTableHealth>> retrieveDataContainerHealthTable(
                final UUID dataContainerId,
                final String schemaName,
                final String tableName,
                final RequestOptions requestOptions) {
            return IcebergHealth.this
                    .exchangeRetrieveDataContainerHealthTable(
                            dataContainerId, schemaName, tableName, requestOptions)
                    .sendRaw();
        }
    }
}
