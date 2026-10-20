// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.Dashboard;
import cloud.hyperfluid.models.DashboardVersionSummary;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dashboards.versions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DashboardsVersionsAsync {
    private final DashboardsVersions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DashboardsVersionsAsync(DashboardsVersions sync) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardVersionSummary>> list(
            final UUID harborId, final UUID dashboardId) {
        return list(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardVersionSummary>> list(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return sync.exchangeList(harborId, dashboardId, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param versionNo the {@code version_no} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> restore(
            final UUID harborId, final UUID dashboardId, final Integer versionNo) {
        return restore(harborId, dashboardId, versionNo, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param versionNo the {@code version_no} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> restore(
            final UUID harborId,
            final UUID dashboardId,
            final Integer versionNo,
            final RequestOptions requestOptions) {
        return sync.exchangeRestore(harborId, dashboardId, versionNo, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardVersionSummary>>> list(
                final UUID harborId, final UUID dashboardId) {
            return list(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardVersionSummary>>> list(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return sync.exchangeList(harborId, dashboardId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param versionNo the {@code version_no} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> restore(
                final UUID harborId, final UUID dashboardId, final Integer versionNo) {
            return restore(harborId, dashboardId, versionNo, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param versionNo the {@code version_no} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> restore(
                final UUID harborId,
                final UUID dashboardId,
                final Integer versionNo,
                final RequestOptions requestOptions) {
            return sync.exchangeRestore(harborId, dashboardId, versionNo, requestOptions)
                    .sendRawAsync();
        }
    }
}
