// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IcebergHealthScan;
import cloud.hyperfluid.models.StartHealthScanResponse;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_health.scan} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergHealthScanApiAsync {
    private final IcebergHealthScanApi sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergHealthScanApiAsync(IcebergHealthScanApi sync) {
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
    public CompletableFuture<StartHealthScanResponse> create(final UUID dataContainerId) {
        return create(dataContainerId, RequestOptions.none());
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
    public CompletableFuture<StartHealthScanResponse> create(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeCreate(dataContainerId, requestOptions).sendAsync();
    }

    /**
     * The catalog's most recent sweep, running or finished.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, empty when the response has none, once received
     */
    public CompletableFuture<Optional<IcebergHealthScan>> retrieveLatest(
            final UUID dataContainerId) {
        return retrieveLatest(dataContainerId, RequestOptions.none());
    }

    /**
     * The catalog's most recent sweep, running or finished.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, empty when the response has none, once received
     */
    public CompletableFuture<Optional<IcebergHealthScan>> retrieveLatest(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveLatest(dataContainerId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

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
        public CompletableFuture<ApiResponse<StartHealthScanResponse>> create(
                final UUID dataContainerId) {
            return create(dataContainerId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<StartHealthScanResponse>> create(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeCreate(dataContainerId, requestOptions).sendRawAsync();
        }

        /**
         * The catalog's most recent sweep, running or finished.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Optional<IcebergHealthScan>>> retrieveLatest(
                final UUID dataContainerId) {
            return retrieveLatest(dataContainerId, RequestOptions.none());
        }

        /**
         * The catalog's most recent sweep, running or finished.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Optional<IcebergHealthScan>>> retrieveLatest(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveLatest(dataContainerId, requestOptions).sendRawAsync();
        }
    }
}
