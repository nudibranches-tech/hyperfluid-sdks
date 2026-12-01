// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CustomMetricNamesResponse;
import cloud.hyperfluid.models.CustomMetricsQueryRequest;
import cloud.hyperfluid.models.CustomMetricsQueryResponse;
import cloud.hyperfluid.models.MetricsRange;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code monitoring.container_apps.custom_metrics} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class MonitoringContainerAppsCustomMetrics {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public MonitoringContainerAppsCustomMetrics(HyperfluidHttpClient client) {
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
     * List the metric names a container app exposes.
     *
     * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public CustomMetricNamesResponse listNames(final UUID organizationId, final UUID appId) {
        return listNames(
                organizationId,
                appId,
                MonitoringContainerAppsCustomMetricsListNamesOptions.none(),
                RequestOptions.none());
    }

    /**
     * List the metric names a container app exposes.
     *
     * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CustomMetricNamesResponse listNames(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsCustomMetricsListNamesOptions options) {
        return listNames(organizationId, appId, options, RequestOptions.none());
    }

    /**
     * List the metric names a container app exposes.
     *
     * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomMetricNamesResponse listNames(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return listNames(
                organizationId,
                appId,
                MonitoringContainerAppsCustomMetricsListNamesOptions.none(),
                requestOptions);
    }

    /**
     * List the metric names a container app exposes.
     *
     * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomMetricNamesResponse listNames(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsCustomMetricsListNamesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListNames(organizationId, appId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CustomMetricNamesResponse> exchangeListNames(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsCustomMetricsListNamesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("custom-metrics/names");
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(CustomMetricNamesResponse.class);
    }

    /**
     * Run a PromQL query over a container app's own custom metrics.
     *
     * <p>This is the one place a caller-written PromQL expression reaches the metrics store
     * (ADR-0051). It cannot read anything but this app's series: the store applies <code>
     * {job="tenant-apps",namespace=…,container_app=…}</code> to every selector of the query.
     * Malformed PromQL is a 400 carrying the store's message.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param customMetricsQueryRequest the request body
     * @return the response body
     */
    public CustomMetricsQueryResponse query(
            final UUID organizationId,
            final UUID appId,
            final CustomMetricsQueryRequest customMetricsQueryRequest) {
        return query(organizationId, appId, customMetricsQueryRequest, RequestOptions.none());
    }

    /**
     * Run a PromQL query over a container app's own custom metrics.
     *
     * <p>This is the one place a caller-written PromQL expression reaches the metrics store
     * (ADR-0051). It cannot read anything but this app's series: the store applies <code>
     * {job="tenant-apps",namespace=…,container_app=…}</code> to every selector of the query.
     * Malformed PromQL is a 400 carrying the store's message.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param customMetricsQueryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomMetricsQueryResponse query(
            final UUID organizationId,
            final UUID appId,
            final CustomMetricsQueryRequest customMetricsQueryRequest,
            final RequestOptions requestOptions) {
        return exchangeQuery(organizationId, appId, customMetricsQueryRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CustomMetricsQueryResponse> exchangeQuery(
            final UUID organizationId,
            final UUID appId,
            final CustomMetricsQueryRequest customMetricsQueryRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
        Objects.requireNonNull(customMetricsQueryRequest, "body");
        HttpUrl url =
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("custom-metrics/query")
                        .build();
        return client.call("POST", url)
                .json(customMetricsQueryRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "401", "403", "404")
                .options(requestOptions)
                .returning(CustomMetricsQueryResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List the metric names a container app exposes.
         *
         * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
         * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or
         * has not been scraped in the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricNamesResponse> listNames(
                final UUID organizationId, final UUID appId) {
            return listNames(
                    organizationId,
                    appId,
                    MonitoringContainerAppsCustomMetricsListNamesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List the metric names a container app exposes.
         *
         * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
         * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or
         * has not been scraped in the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricNamesResponse> listNames(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsCustomMetricsListNamesOptions options) {
            return listNames(organizationId, appId, options, RequestOptions.none());
        }

        /**
         * List the metric names a container app exposes.
         *
         * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
         * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or
         * has not been scraped in the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricNamesResponse> listNames(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return listNames(
                    organizationId,
                    appId,
                    MonitoringContainerAppsCustomMetricsListNamesOptions.none(),
                    requestOptions);
        }

        /**
         * List the metric names a container app exposes.
         *
         * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
         * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or
         * has not been scraped in the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricNamesResponse> listNames(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsCustomMetricsListNamesOptions options,
                final RequestOptions requestOptions) {
            return MonitoringContainerAppsCustomMetrics.this
                    .exchangeListNames(organizationId, appId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Run a PromQL query over a container app's own custom metrics.
         *
         * <p>This is the one place a caller-written PromQL expression reaches the metrics store
         * (ADR-0051). It cannot read anything but this app's series: the store applies <code>
         * {job="tenant-apps",namespace=…,container_app=…}</code> to every selector of the query.
         * Malformed PromQL is a 400 carrying the store's message.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param customMetricsQueryRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricsQueryResponse> query(
                final UUID organizationId,
                final UUID appId,
                final CustomMetricsQueryRequest customMetricsQueryRequest) {
            return query(organizationId, appId, customMetricsQueryRequest, RequestOptions.none());
        }

        /**
         * Run a PromQL query over a container app's own custom metrics.
         *
         * <p>This is the one place a caller-written PromQL expression reaches the metrics store
         * (ADR-0051). It cannot read anything but this app's series: the store applies <code>
         * {job="tenant-apps",namespace=…,container_app=…}</code> to every selector of the query.
         * Malformed PromQL is a 400 carrying the store's message.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param customMetricsQueryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricsQueryResponse> query(
                final UUID organizationId,
                final UUID appId,
                final CustomMetricsQueryRequest customMetricsQueryRequest,
                final RequestOptions requestOptions) {
            return MonitoringContainerAppsCustomMetrics.this
                    .exchangeQuery(organizationId, appId, customMetricsQueryRequest, requestOptions)
                    .sendRaw();
        }
    }
}
