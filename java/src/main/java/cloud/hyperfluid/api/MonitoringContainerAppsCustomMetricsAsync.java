// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CustomMetricNamesResponse;
import cloud.hyperfluid.models.CustomMetricsQueryRequest;
import cloud.hyperfluid.models.CustomMetricsQueryResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.container_apps.custom_metrics} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringContainerAppsCustomMetricsAsync {
    private final MonitoringContainerAppsCustomMetrics sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringContainerAppsCustomMetricsAsync(MonitoringContainerAppsCustomMetrics sync) {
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
     * List the metric names a container app exposes.
     *
     * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricNamesResponse> listNames(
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
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricNamesResponse> listNames(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricNamesResponse> listNames(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricNamesResponse> listNames(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsCustomMetricsListNamesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListNames(organizationId, appId, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricsQueryResponse> query(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricsQueryResponse> query(
            final UUID organizationId,
            final UUID appId,
            final CustomMetricsQueryRequest customMetricsQueryRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeQuery(organizationId, appId, customMetricsQueryRequest, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricNamesResponse>> listNames(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricNamesResponse>> listNames(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricNamesResponse>> listNames(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricNamesResponse>> listNames(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsCustomMetricsListNamesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListNames(organizationId, appId, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricsQueryResponse>> query(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricsQueryResponse>> query(
                final UUID organizationId,
                final UUID appId,
                final CustomMetricsQueryRequest customMetricsQueryRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeQuery(
                            organizationId, appId, customMetricsQueryRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
