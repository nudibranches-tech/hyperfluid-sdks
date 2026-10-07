// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CopilotGenerateRequest;
import cloud.hyperfluid.models.CopilotGenerateResponse;
import cloud.hyperfluid.models.CreateDashboardRequest;
import cloud.hyperfluid.models.Dashboard;
import cloud.hyperfluid.models.DashboardSummary;
import cloud.hyperfluid.models.DashboardVersionSummary;
import cloud.hyperfluid.models.DuplicateDashboardRequest;
import cloud.hyperfluid.models.TransferDashboardRequest;
import cloud.hyperfluid.models.UpdateDashboardRequest;
import cloud.hyperfluid.models.WidgetHealth;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dashboards} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DashboardsAsync {
    private final Dashboards sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DashboardsAsync(Dashboards sync) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardSummary>> list(final UUID harborId) {
        return list(harborId, DashboardsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardSummary>> list(
            final UUID harborId, final DashboardsListOptions options) {
        return list(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardSummary>> list(
            final UUID harborId, final RequestOptions requestOptions) {
        return list(harborId, DashboardsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardSummary>> list(
            final UUID harborId,
            final DashboardsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createDashboardRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> create(
            final UUID harborId, final CreateDashboardRequest createDashboardRequest) {
        return create(harborId, createDashboardRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createDashboardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> create(
            final UUID harborId,
            final CreateDashboardRequest createDashboardRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(harborId, createDashboardRequest, requestOptions).sendAsync();
    }

    /**
     * NL → widget spec. The schema grounding is fetched with the *author's* JWT (same trust
     * boundary as the SQL editor); proposals are validated SELECT-only before they ever reach the
     * client.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param copilotGenerateRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CopilotGenerateResponse> copilot(
            final UUID harborId, final CopilotGenerateRequest copilotGenerateRequest) {
        return copilot(harborId, copilotGenerateRequest, RequestOptions.none());
    }

    /**
     * NL → widget spec. The schema grounding is fetched with the *author's* JWT (same trust
     * boundary as the SQL editor); proposals are validated SELECT-only before they ever reach the
     * client.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param copilotGenerateRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CopilotGenerateResponse> copilot(
            final UUID harborId,
            final CopilotGenerateRequest copilotGenerateRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCopilot(harborId, copilotGenerateRequest, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/trash}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardSummary>> listTrash(final UUID harborId) {
        return listTrash(harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/trash}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardSummary>> listTrash(
            final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListTrash(harborId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> retrieve(final UUID harborId, final UUID dashboardId) {
        return retrieve(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> retrieve(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(harborId, dashboardId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param updateDashboardRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> update(
            final UUID harborId,
            final UUID dashboardId,
            final UpdateDashboardRequest updateDashboardRequest) {
        return update(harborId, dashboardId, updateDashboardRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param updateDashboardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> update(
            final UUID harborId,
            final UUID dashboardId,
            final UpdateDashboardRequest updateDashboardRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(harborId, dashboardId, updateDashboardRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID harborId, final UUID dashboardId) {
        return delete(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(harborId, dashboardId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param duplicateDashboardRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> duplicate(
            final UUID harborId,
            final UUID dashboardId,
            final DuplicateDashboardRequest duplicateDashboardRequest) {
        return duplicate(harborId, dashboardId, duplicateDashboardRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param duplicateDashboardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> duplicate(
            final UUID harborId,
            final UUID dashboardId,
            final DuplicateDashboardRequest duplicateDashboardRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDuplicate(
                        harborId, dashboardId, duplicateDashboardRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<WidgetHealth>> checkHealth(
            final UUID harborId, final UUID dashboardId) {
        return checkHealth(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<WidgetHealth>> checkHealth(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return sync.exchangeCheckHealth(harborId, dashboardId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> restore(final UUID harborId, final UUID dashboardId) {
        return restore(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> restore(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return sync.exchangeRestore(harborId, dashboardId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param transferDashboardRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> transfer(
            final UUID harborId,
            final UUID dashboardId,
            final TransferDashboardRequest transferDashboardRequest) {
        return transfer(harborId, dashboardId, transferDashboardRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param transferDashboardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Dashboard> transfer(
            final UUID harborId,
            final UUID dashboardId,
            final TransferDashboardRequest transferDashboardRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeTransfer(
                        harborId, dashboardId, transferDashboardRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardVersionSummary>> listVersions(
            final UUID harborId, final UUID dashboardId) {
        return listVersions(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DashboardVersionSummary>> listVersions(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return sync.exchangeListVersions(harborId, dashboardId, requestOptions).sendAsync();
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
    public CompletableFuture<Dashboard> restoreVersion(
            final UUID harborId, final UUID dashboardId, final Integer versionNo) {
        return restoreVersion(harborId, dashboardId, versionNo, RequestOptions.none());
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
    public CompletableFuture<Dashboard> restoreVersion(
            final UUID harborId,
            final UUID dashboardId,
            final Integer versionNo,
            final RequestOptions requestOptions) {
        return sync.exchangeRestoreVersion(harborId, dashboardId, versionNo, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardSummary>>> list(final UUID harborId) {
            return list(harborId, DashboardsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardSummary>>> list(
                final UUID harborId, final DashboardsListOptions options) {
            return list(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardSummary>>> list(
                final UUID harborId, final RequestOptions requestOptions) {
            return list(harborId, DashboardsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardSummary>>> list(
                final UUID harborId,
                final DashboardsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(harborId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createDashboardRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> create(
                final UUID harborId, final CreateDashboardRequest createDashboardRequest) {
            return create(harborId, createDashboardRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createDashboardRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> create(
                final UUID harborId,
                final CreateDashboardRequest createDashboardRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(harborId, createDashboardRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * NL → widget spec. The schema grounding is fetched with the *author's* JWT (same trust
         * boundary as the SQL editor); proposals are validated SELECT-only before they ever reach
         * the client.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param copilotGenerateRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CopilotGenerateResponse>> copilot(
                final UUID harborId, final CopilotGenerateRequest copilotGenerateRequest) {
            return copilot(harborId, copilotGenerateRequest, RequestOptions.none());
        }

        /**
         * NL → widget spec. The schema grounding is fetched with the *author's* JWT (same trust
         * boundary as the SQL editor); proposals are validated SELECT-only before they ever reach
         * the client.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param copilotGenerateRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CopilotGenerateResponse>> copilot(
                final UUID harborId,
                final CopilotGenerateRequest copilotGenerateRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCopilot(harborId, copilotGenerateRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/trash}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardSummary>>> listTrash(
                final UUID harborId) {
            return listTrash(harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/trash}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardSummary>>> listTrash(
                final UUID harborId, final RequestOptions requestOptions) {
            return sync.exchangeListTrash(harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> retrieve(
                final UUID harborId, final UUID dashboardId) {
            return retrieve(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> retrieve(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(harborId, dashboardId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param updateDashboardRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> update(
                final UUID harborId,
                final UUID dashboardId,
                final UpdateDashboardRequest updateDashboardRequest) {
            return update(harborId, dashboardId, updateDashboardRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param updateDashboardRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> update(
                final UUID harborId,
                final UUID dashboardId,
                final UpdateDashboardRequest updateDashboardRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            harborId, dashboardId, updateDashboardRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId, final UUID dashboardId) {
            return delete(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(harborId, dashboardId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param duplicateDashboardRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> duplicate(
                final UUID harborId,
                final UUID dashboardId,
                final DuplicateDashboardRequest duplicateDashboardRequest) {
            return duplicate(
                    harborId, dashboardId, duplicateDashboardRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param duplicateDashboardRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> duplicate(
                final UUID harborId,
                final UUID dashboardId,
                final DuplicateDashboardRequest duplicateDashboardRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDuplicate(
                            harborId, dashboardId, duplicateDashboardRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WidgetHealth>>> checkHealth(
                final UUID harborId, final UUID dashboardId) {
            return checkHealth(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WidgetHealth>>> checkHealth(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return sync.exchangeCheckHealth(harborId, dashboardId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> restore(
                final UUID harborId, final UUID dashboardId) {
            return restore(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> restore(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return sync.exchangeRestore(harborId, dashboardId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param transferDashboardRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> transfer(
                final UUID harborId,
                final UUID dashboardId,
                final TransferDashboardRequest transferDashboardRequest) {
            return transfer(harborId, dashboardId, transferDashboardRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param transferDashboardRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Dashboard>> transfer(
                final UUID harborId,
                final UUID dashboardId,
                final TransferDashboardRequest transferDashboardRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeTransfer(
                            harborId, dashboardId, transferDashboardRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardVersionSummary>>> listVersions(
                final UUID harborId, final UUID dashboardId) {
            return listVersions(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DashboardVersionSummary>>> listVersions(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return sync.exchangeListVersions(harborId, dashboardId, requestOptions).sendRawAsync();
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
        public CompletableFuture<ApiResponse<Dashboard>> restoreVersion(
                final UUID harborId, final UUID dashboardId, final Integer versionNo) {
            return restoreVersion(harborId, dashboardId, versionNo, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<Dashboard>> restoreVersion(
                final UUID harborId,
                final UUID dashboardId,
                final Integer versionNo,
                final RequestOptions requestOptions) {
            return sync.exchangeRestoreVersion(harborId, dashboardId, versionNo, requestOptions)
                    .sendRawAsync();
        }
    }
}
