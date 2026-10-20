// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BifrostEventDto;
import cloud.hyperfluid.models.BifrostEventsResponse;
import cloud.hyperfluid.models.BifrostOverviewResponse;
import cloud.hyperfluid.models.BifrostTimeseriesResponse;
import cloud.hyperfluid.models.BifrostTopResponse;
import cloud.hyperfluid.models.TimeseriesMetric;
import cloud.hyperfluid.models.TopDimension;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.bifrost} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringBifrostAsync {
    private final MonitoringBifrost sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringBifrostAsync(MonitoringBifrost sync) {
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
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<MonitoringBifrostListEventsAsyncPage> listEvents(
            final UUID organizationId) {
        return listEvents(
                organizationId, MonitoringBifrostListEventsOptions.none(), RequestOptions.none());
    }

    /**
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<MonitoringBifrostListEventsAsyncPage> listEvents(
            final UUID organizationId, final MonitoringBifrostListEventsOptions options) {
        return listEvents(organizationId, options, RequestOptions.none());
    }

    /**
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<MonitoringBifrostListEventsAsyncPage> listEvents(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listEvents(
                organizationId, MonitoringBifrostListEventsOptions.none(), requestOptions);
    }

    /**
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<MonitoringBifrostListEventsAsyncPage> listEvents(
            final UUID organizationId,
            final MonitoringBifrostListEventsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListEvents(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListEvents(
                                        response, organizationId, options, requestOptions));
    }

    private MonitoringBifrostListEventsAsyncPage pageOfListEvents(
            BifrostEventsResponse response,
            final UUID organizationId,
            final MonitoringBifrostListEventsOptions options,
            final RequestOptions requestOptions) {
        List<BifrostEventDto> items = MonitoringBifrost.itemsOfListEvents(response);
        String next =
                MonitoringBifrost.nextOfListEvents(response, items, options.cursor().orElse(null));
        return new MonitoringBifrostListEventsAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listEvents(
                                        organizationId,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BifrostOverviewResponse> retrieveOverview(final UUID organizationId) {
        return retrieveOverview(
                organizationId,
                MonitoringBifrostRetrieveOverviewOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<BifrostOverviewResponse> retrieveOverview(
            final UUID organizationId, final MonitoringBifrostRetrieveOverviewOptions options) {
        return retrieveOverview(organizationId, options, RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BifrostOverviewResponse> retrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOverview(
                organizationId, MonitoringBifrostRetrieveOverviewOptions.none(), requestOptions);
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BifrostOverviewResponse> retrieveOverview(
            final UUID organizationId,
            final MonitoringBifrostRetrieveOverviewOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOverview(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTimeseriesResponse> listTimeseries(
            final UUID organizationId, final TimeseriesMetric metric) {
        return listTimeseries(
                organizationId,
                metric,
                MonitoringBifrostListTimeseriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTimeseriesResponse> listTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final MonitoringBifrostListTimeseriesOptions options) {
        return listTimeseries(organizationId, metric, options, RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTimeseriesResponse> listTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final RequestOptions requestOptions) {
        return listTimeseries(
                organizationId,
                metric,
                MonitoringBifrostListTimeseriesOptions.none(),
                requestOptions);
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTimeseriesResponse> listTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final MonitoringBifrostListTimeseriesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListTimeseries(organizationId, metric, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or sensitivity
     * tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events carry no
     * sensitivity tier — classification lives in Console/Vauban, not Bifrost): this handler runs
     * the <code>table</code> grouping and joins each table's tier from <code>
     * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
     * classification row as <code>"unclassified"</code> — never fabricated.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dimension the {@code dimension} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTopResponse> retrieveTop(
            final UUID organizationId, final TopDimension dimension) {
        return retrieveTop(
                organizationId,
                dimension,
                MonitoringBifrostRetrieveTopOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or sensitivity
     * tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events carry no
     * sensitivity tier — classification lives in Console/Vauban, not Bifrost): this handler runs
     * the <code>table</code> grouping and joins each table's tier from <code>
     * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
     * classification row as <code>"unclassified"</code> — never fabricated.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dimension the {@code dimension} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTopResponse> retrieveTop(
            final UUID organizationId,
            final TopDimension dimension,
            final MonitoringBifrostRetrieveTopOptions options) {
        return retrieveTop(organizationId, dimension, options, RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or sensitivity
     * tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events carry no
     * sensitivity tier — classification lives in Console/Vauban, not Bifrost): this handler runs
     * the <code>table</code> grouping and joins each table's tier from <code>
     * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
     * classification row as <code>"unclassified"</code> — never fabricated.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dimension the {@code dimension} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTopResponse> retrieveTop(
            final UUID organizationId,
            final TopDimension dimension,
            final RequestOptions requestOptions) {
        return retrieveTop(
                organizationId,
                dimension,
                MonitoringBifrostRetrieveTopOptions.none(),
                requestOptions);
    }

    /**
     * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or sensitivity
     * tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events carry no
     * sensitivity tier — classification lives in Console/Vauban, not Bifrost): this handler runs
     * the <code>table</code> grouping and joins each table's tier from <code>
     * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
     * classification row as <code>"unclassified"</code> — never fabricated.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dimension the {@code dimension} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTopResponse> retrieveTop(
            final UUID organizationId,
            final TopDimension dimension,
            final MonitoringBifrostRetrieveTopOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTop(organizationId, dimension, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted
         * to organization editors/admins — the per-event feed names who touched sensitive data
         * (mirrors <code>get_monitoring_logs</code>'s gate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<MonitoringBifrostListEventsAsyncPage>> listEvents(
                final UUID organizationId) {
            return listEvents(
                    organizationId,
                    MonitoringBifrostListEventsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted
         * to organization editors/admins — the per-event feed names who touched sensitive data
         * (mirrors <code>get_monitoring_logs</code>'s gate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<MonitoringBifrostListEventsAsyncPage>> listEvents(
                final UUID organizationId, final MonitoringBifrostListEventsOptions options) {
            return listEvents(organizationId, options, RequestOptions.none());
        }

        /**
         * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted
         * to organization editors/admins — the per-event feed names who touched sensitive data
         * (mirrors <code>get_monitoring_logs</code>'s gate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<MonitoringBifrostListEventsAsyncPage>> listEvents(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listEvents(
                    organizationId, MonitoringBifrostListEventsOptions.none(), requestOptions);
        }

        /**
         * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted
         * to organization editors/admins — the per-event feed names who touched sensitive data
         * (mirrors <code>get_monitoring_logs</code>'s gate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<MonitoringBifrostListEventsAsyncPage>> listEvents(
                final UUID organizationId,
                final MonitoringBifrostListEventsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListEvents(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListEvents(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostOverviewResponse>> retrieveOverview(
                final UUID organizationId) {
            return retrieveOverview(
                    organizationId,
                    MonitoringBifrostRetrieveOverviewOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostOverviewResponse>> retrieveOverview(
                final UUID organizationId, final MonitoringBifrostRetrieveOverviewOptions options) {
            return retrieveOverview(organizationId, options, RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostOverviewResponse>> retrieveOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveOverview(
                    organizationId,
                    MonitoringBifrostRetrieveOverviewOptions.none(),
                    requestOptions);
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostOverviewResponse>> retrieveOverview(
                final UUID organizationId,
                final MonitoringBifrostRetrieveOverviewOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOverview(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTimeseriesResponse>> listTimeseries(
                final UUID organizationId, final TimeseriesMetric metric) {
            return listTimeseries(
                    organizationId,
                    metric,
                    MonitoringBifrostListTimeseriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTimeseriesResponse>> listTimeseries(
                final UUID organizationId,
                final TimeseriesMetric metric,
                final MonitoringBifrostListTimeseriesOptions options) {
            return listTimeseries(organizationId, metric, options, RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTimeseriesResponse>> listTimeseries(
                final UUID organizationId,
                final TimeseriesMetric metric,
                final RequestOptions requestOptions) {
            return listTimeseries(
                    organizationId,
                    metric,
                    MonitoringBifrostListTimeseriesOptions.none(),
                    requestOptions);
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTimeseriesResponse>> listTimeseries(
                final UUID organizationId,
                final TimeseriesMetric metric,
                final MonitoringBifrostListTimeseriesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListTimeseries(organizationId, metric, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or
         * sensitivity tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events
         * carry no sensitivity tier — classification lives in Console/Vauban, not Bifrost): this
         * handler runs the <code>table</code> grouping and joins each table's tier from <code>
         * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
         * classification row as <code>"unclassified"</code> — never fabricated.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dimension the {@code dimension} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTopResponse>> retrieveTop(
                final UUID organizationId, final TopDimension dimension) {
            return retrieveTop(
                    organizationId,
                    dimension,
                    MonitoringBifrostRetrieveTopOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or
         * sensitivity tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events
         * carry no sensitivity tier — classification lives in Console/Vauban, not Bifrost): this
         * handler runs the <code>table</code> grouping and joins each table's tier from <code>
         * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
         * classification row as <code>"unclassified"</code> — never fabricated.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dimension the {@code dimension} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTopResponse>> retrieveTop(
                final UUID organizationId,
                final TopDimension dimension,
                final MonitoringBifrostRetrieveTopOptions options) {
            return retrieveTop(organizationId, dimension, options, RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or
         * sensitivity tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events
         * carry no sensitivity tier — classification lives in Console/Vauban, not Bifrost): this
         * handler runs the <code>table</code> grouping and joins each table's tier from <code>
         * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
         * classification row as <code>"unclassified"</code> — never fabricated.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dimension the {@code dimension} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTopResponse>> retrieveTop(
                final UUID organizationId,
                final TopDimension dimension,
                final RequestOptions requestOptions) {
            return retrieveTop(
                    organizationId,
                    dimension,
                    MonitoringBifrostRetrieveTopOptions.none(),
                    requestOptions);
        }

        /**
         * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or
         * sensitivity tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events
         * carry no sensitivity tier — classification lives in Console/Vauban, not Bifrost): this
         * handler runs the <code>table</code> grouping and joins each table's tier from <code>
         * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
         * classification row as <code>"unclassified"</code> — never fabricated.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dimension the {@code dimension} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTopResponse>> retrieveTop(
                final UUID organizationId,
                final TopDimension dimension,
                final MonitoringBifrostRetrieveTopOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTop(organizationId, dimension, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
