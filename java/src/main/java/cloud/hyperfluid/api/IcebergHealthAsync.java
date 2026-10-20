// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IcebergHealthReport;
import cloud.hyperfluid.models.IcebergTableHealth;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_health} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergHealthAsync {
    private final IcebergHealth sync;
    private final WithRawResponse withRawResponse;

    private final IcebergHealthScanApiAsync scan;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergHealthAsync(IcebergHealth sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.scan = new IcebergHealthScanApiAsync(sync.scan());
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
    public IcebergHealthScanApiAsync scan() {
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
     * @return the response body, once received
     */
    public CompletableFuture<IcebergHealthReport> checkHealth(final UUID dataContainerId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<IcebergHealthReport> checkHealth(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeCheckHealth(dataContainerId, requestOptions).sendAsync();
    }

    /**
     * One table's layout and grade, for its detail page. <code>null</code> for a table nobody has
     * measured — which is a different answer from "this table is fine", and the page says so.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @return the response body, empty when the response has none, once received
     */
    public CompletableFuture<Optional<IcebergTableHealth>> retrieveDataContainerHealthTable(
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
     * @return the response body, empty when the response has none, once received
     */
    public CompletableFuture<Optional<IcebergTableHealth>> retrieveDataContainerHealthTable(
            final UUID dataContainerId,
            final String schemaName,
            final String tableName,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataContainerHealthTable(
                        dataContainerId, schemaName, tableName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code scan} operations.
         *
         * @return the operations
         */
        public IcebergHealthScanApiAsync.WithRawResponse scan() {
            return IcebergHealthAsync.this.scan.withRawResponse();
        }

        /**
         * Every measured table in the catalog, graded, worst first.
         *
         * <p>Returns an empty report rather than a 404 for a catalog nobody has scanned: "no table
         * has been measured yet" is a state the UI has a screen for, and it is the state every
         * catalog starts in.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergHealthReport>> checkHealth(
                final UUID dataContainerId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergHealthReport>> checkHealth(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeCheckHealth(dataContainerId, requestOptions).sendRawAsync();
        }

        /**
         * One table's layout and grade, for its detail page. <code>null</code> for a table nobody
         * has measured — which is a different answer from "this table is fine", and the page says
         * so.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param tableName the {@code table_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Optional<IcebergTableHealth>>>
                retrieveDataContainerHealthTable(
                        final UUID dataContainerId,
                        final String schemaName,
                        final String tableName) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Optional<IcebergTableHealth>>>
                retrieveDataContainerHealthTable(
                        final UUID dataContainerId,
                        final String schemaName,
                        final String tableName,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataContainerHealthTable(
                            dataContainerId, schemaName, tableName, requestOptions)
                    .sendRawAsync();
        }
    }
}
