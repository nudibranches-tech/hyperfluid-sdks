// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BifrostEventDto;
import cloud.hyperfluid.models.BifrostEventStatus;
import cloud.hyperfluid.models.BifrostEventsResponse;
import cloud.hyperfluid.models.BifrostOverviewResponse;
import cloud.hyperfluid.models.BifrostProtocol;
import cloud.hyperfluid.models.BifrostTimeseriesResponse;
import cloud.hyperfluid.models.BifrostTopResponse;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.TimeseriesMetric;
import cloud.hyperfluid.models.TopDimension;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code monitoring.bifrost} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class MonitoringBifrost {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public MonitoringBifrost(HyperfluidHttpClient client) {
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
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public MonitoringBifrostListEventsPage listEvents(final UUID organizationId) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public MonitoringBifrostListEventsPage listEvents(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public MonitoringBifrostListEventsPage listEvents(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public MonitoringBifrostListEventsPage listEvents(
            final UUID organizationId,
            final MonitoringBifrostListEventsOptions options,
            final RequestOptions requestOptions) {
        return pageOfListEvents(
                exchangeListEvents(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<BifrostEventsResponse> exchangeListEvents(
            final UUID organizationId,
            final MonitoringBifrostListEventsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("monitoring/bifrost/events");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        String value4 = options.search().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("search", value4);
        }
        BifrostProtocol value5 = options.protocol().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("protocol", Utils.serializeQueryParam(value5));
        }
        BifrostEventStatus value6 = options.status().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("status", Utils.serializeQueryParam(value6));
        }
        String value7 = options.cursor().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("cursor", value7);
        }
        Integer value8 = options.limit().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value8));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "401",
                        "403",
                        "404",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(BifrostEventsResponse.class);
    }

    private MonitoringBifrostListEventsPage pageOfListEvents(
            BifrostEventsResponse response,
            final UUID organizationId,
            final MonitoringBifrostListEventsOptions options,
            final RequestOptions requestOptions) {
        List<BifrostEventDto> items = itemsOfListEvents(response);
        String next = nextOfListEvents(response, items, options.cursor().orElse(null));
        return new MonitoringBifrostListEventsPage(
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

    static List<BifrostEventDto> itemsOfListEvents(BifrostEventsResponse response) {
        return Utils.optional(response.events()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListEvents(
            BifrostEventsResponse response, List<BifrostEventDto> items, String current) {
        if (items.isEmpty()) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public BifrostOverviewResponse retrieveOverview(final UUID organizationId) {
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
     * @return the response body
     */
    public BifrostOverviewResponse retrieveOverview(
            final UUID organizationId, final MonitoringBifrostRetrieveOverviewOptions options) {
        return retrieveOverview(organizationId, options, RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostOverviewResponse retrieveOverview(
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
     * @return the response body
     */
    public BifrostOverviewResponse retrieveOverview(
            final UUID organizationId,
            final MonitoringBifrostRetrieveOverviewOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOverview(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BifrostOverviewResponse> exchangeRetrieveOverview(
            final UUID organizationId,
            final MonitoringBifrostRetrieveOverviewOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("monitoring/bifrost/overview");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "401",
                        "403",
                        "404",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(BifrostOverviewResponse.class);
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @return the response body
     */
    public BifrostTimeseriesResponse listTimeseries(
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
     * @return the response body
     */
    public BifrostTimeseriesResponse listTimeseries(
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
     * @return the response body
     */
    public BifrostTimeseriesResponse listTimeseries(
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
     * @return the response body
     */
    public BifrostTimeseriesResponse listTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final MonitoringBifrostListTimeseriesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListTimeseries(organizationId, metric, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BifrostTimeseriesResponse> exchangeListTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final MonitoringBifrostListTimeseriesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(metric, "metric");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("monitoring/bifrost/timeseries");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        url.addQueryParameter("metric", Utils.serializeQueryParam(metric));
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "401",
                        "403",
                        "404",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(BifrostTimeseriesResponse.class);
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
     * @return the response body
     */
    public BifrostTopResponse retrieveTop(final UUID organizationId, final TopDimension dimension) {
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
     * @return the response body
     */
    public BifrostTopResponse retrieveTop(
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
     * @return the response body
     */
    public BifrostTopResponse retrieveTop(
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
     * @return the response body
     */
    public BifrostTopResponse retrieveTop(
            final UUID organizationId,
            final TopDimension dimension,
            final MonitoringBifrostRetrieveTopOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveTop(organizationId, dimension, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BifrostTopResponse> exchangeRetrieveTop(
            final UUID organizationId,
            final TopDimension dimension,
            final MonitoringBifrostRetrieveTopOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(dimension, "dimension");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("monitoring/bifrost/top");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        url.addQueryParameter("dimension", Utils.serializeQueryParam(dimension));
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "401",
                        "403",
                        "404",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(BifrostTopResponse.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<MonitoringBifrostListEventsPage> listEvents(final UUID organizationId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<MonitoringBifrostListEventsPage> listEvents(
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
         * @return the status, headers and page
         */
        public ApiResponse<MonitoringBifrostListEventsPage> listEvents(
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
         * @return the status, headers and page
         */
        public ApiResponse<MonitoringBifrostListEventsPage> listEvents(
                final UUID organizationId,
                final MonitoringBifrostListEventsOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<BifrostEventsResponse> response =
                    exchangeListEvents(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListEvents(response.body(), organizationId, options, requestOptions));
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BifrostOverviewResponse> retrieveOverview(final UUID organizationId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<BifrostOverviewResponse> retrieveOverview(
                final UUID organizationId, final MonitoringBifrostRetrieveOverviewOptions options) {
            return retrieveOverview(organizationId, options, RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostOverviewResponse> retrieveOverview(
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
         * @return the status, headers and body
         */
        public ApiResponse<BifrostOverviewResponse> retrieveOverview(
                final UUID organizationId,
                final MonitoringBifrostRetrieveOverviewOptions options,
                final RequestOptions requestOptions) {
            return MonitoringBifrost.this
                    .exchangeRetrieveOverview(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTimeseriesResponse> listTimeseries(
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
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTimeseriesResponse> listTimeseries(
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
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTimeseriesResponse> listTimeseries(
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
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTimeseriesResponse> listTimeseries(
                final UUID organizationId,
                final TimeseriesMetric metric,
                final MonitoringBifrostListTimeseriesOptions options,
                final RequestOptions requestOptions) {
            return MonitoringBifrost.this
                    .exchangeListTimeseries(organizationId, metric, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTopResponse> retrieveTop(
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
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTopResponse> retrieveTop(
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
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTopResponse> retrieveTop(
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
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTopResponse> retrieveTop(
                final UUID organizationId,
                final TopDimension dimension,
                final MonitoringBifrostRetrieveTopOptions options,
                final RequestOptions requestOptions) {
            return MonitoringBifrost.this
                    .exchangeRetrieveTop(organizationId, dimension, options, requestOptions)
                    .sendRaw();
        }
    }
}
