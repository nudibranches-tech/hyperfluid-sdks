// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IcebergHealthReport;
import cloud.hyperfluid.models.IcebergHealthScan;
import cloud.hyperfluid.models.IcebergTableHealth;
import cloud.hyperfluid.models.StartHealthScanResponse;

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

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergHealthAsync(IcebergHealth sync) {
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
     * Measure every table in the catalog, now.
     *
     * <p>Returns as soon as the scan row exists rather than when the walk finishes, because a
     * catalog of a few thousand tables takes minutes and a request that blocks for minutes reads as
     * a hung page. Poll <code>GET …/health/scan</code> for progress.
     *
     * <p>The sweep runs with the DATA DOCK's introspection service account, not the caller's token.
     * Who may ask for a sweep is settled by the route guard above; what a sweep may then read is a
     * separate question, and the caller's bearer is the wrong answer to it — it expires in minutes
     * while a sweep is budgeted for twenty, so a sweep of any catalog slow enough to matter would
     * lose its credentials halfway and report the remainder as unmeasurable. It is also the
     * identity the maintenance runner already writes health rows with, so the two now describe one
     * catalog instead of two overlapping subsets of it.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<StartHealthScanResponse> healthScanDataContainer(
            final UUID dataContainerId) {
        return healthScanDataContainer(dataContainerId, RequestOptions.none());
    }

    /**
     * Measure every table in the catalog, now.
     *
     * <p>Returns as soon as the scan row exists rather than when the walk finishes, because a
     * catalog of a few thousand tables takes minutes and a request that blocks for minutes reads as
     * a hung page. Poll <code>GET …/health/scan</code> for progress.
     *
     * <p>The sweep runs with the DATA DOCK's introspection service account, not the caller's token.
     * Who may ask for a sweep is settled by the route guard above; what a sweep may then read is a
     * separate question, and the caller's bearer is the wrong answer to it — it expires in minutes
     * while a sweep is budgeted for twenty, so a sweep of any catalog slow enough to matter would
     * lose its credentials halfway and report the remainder as unmeasurable. It is also the
     * identity the maintenance runner already writes health rows with, so the two now describe one
     * catalog instead of two overlapping subsets of it.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<StartHealthScanResponse> healthScanDataContainer(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeHealthScanDataContainer(dataContainerId, requestOptions).sendAsync();
    }

    /**
     * The catalog's most recent sweep, running or finished.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, empty when the response has none, once received
     */
    public CompletableFuture<Optional<IcebergHealthScan>> retrieveDataContainerHealthScanLatest(
            final UUID dataContainerId) {
        return retrieveDataContainerHealthScanLatest(dataContainerId, RequestOptions.none());
    }

    /**
     * The catalog's most recent sweep, running or finished.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, empty when the response has none, once received
     */
    public CompletableFuture<Optional<IcebergHealthScan>> retrieveDataContainerHealthScanLatest(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataContainerHealthScanLatest(dataContainerId, requestOptions)
                .sendAsync();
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
         * Measure every table in the catalog, now.
         *
         * <p>Returns as soon as the scan row exists rather than when the walk finishes, because a
         * catalog of a few thousand tables takes minutes and a request that blocks for minutes
         * reads as a hung page. Poll <code>GET …/health/scan</code> for progress.
         *
         * <p>The sweep runs with the DATA DOCK's introspection service account, not the caller's
         * token. Who may ask for a sweep is settled by the route guard above; what a sweep may then
         * read is a separate question, and the caller's bearer is the wrong answer to it — it
         * expires in minutes while a sweep is budgeted for twenty, so a sweep of any catalog slow
         * enough to matter would lose its credentials halfway and report the remainder as
         * unmeasurable. It is also the identity the maintenance runner already writes health rows
         * with, so the two now describe one catalog instead of two overlapping subsets of it.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StartHealthScanResponse>> healthScanDataContainer(
                final UUID dataContainerId) {
            return healthScanDataContainer(dataContainerId, RequestOptions.none());
        }

        /**
         * Measure every table in the catalog, now.
         *
         * <p>Returns as soon as the scan row exists rather than when the walk finishes, because a
         * catalog of a few thousand tables takes minutes and a request that blocks for minutes
         * reads as a hung page. Poll <code>GET …/health/scan</code> for progress.
         *
         * <p>The sweep runs with the DATA DOCK's introspection service account, not the caller's
         * token. Who may ask for a sweep is settled by the route guard above; what a sweep may then
         * read is a separate question, and the caller's bearer is the wrong answer to it — it
         * expires in minutes while a sweep is budgeted for twenty, so a sweep of any catalog slow
         * enough to matter would lose its credentials halfway and report the remainder as
         * unmeasurable. It is also the identity the maintenance runner already writes health rows
         * with, so the two now describe one catalog instead of two overlapping subsets of it.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StartHealthScanResponse>> healthScanDataContainer(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeHealthScanDataContainer(dataContainerId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The catalog's most recent sweep, running or finished.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Optional<IcebergHealthScan>>>
                retrieveDataContainerHealthScanLatest(final UUID dataContainerId) {
            return retrieveDataContainerHealthScanLatest(dataContainerId, RequestOptions.none());
        }

        /**
         * The catalog's most recent sweep, running or finished.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Optional<IcebergHealthScan>>>
                retrieveDataContainerHealthScanLatest(
                        final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataContainerHealthScanLatest(
                            dataContainerId, requestOptions)
                    .sendRawAsync();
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
