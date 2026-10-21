// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.model_servings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringModelServingsAsync {
    private final MonitoringModelServings sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringModelServingsAsync(MonitoringModelServings sync) {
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
     * Get historical logs for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final String name) {
        return listLogs(
                organizationId,
                name,
                MonitoringModelServingsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final String name,
            final MonitoringModelServingsListLogsOptions options) {
        return listLogs(organizationId, name, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                name,
                MonitoringModelServingsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final String name,
            final MonitoringModelServingsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, name, options, requestOptions).sendAsync();
    }

    /**
     * Get metrics for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final String name) {
        return listMetrics(
                organizationId,
                name,
                MonitoringModelServingsListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final String name,
            final MonitoringModelServingsListMetricsOptions options) {
        return listMetrics(organizationId, name, options, RequestOptions.none());
    }

    /**
     * Get metrics for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                name,
                MonitoringModelServingsListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final String name,
            final MonitoringModelServingsListMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMetrics(organizationId, name, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get historical logs for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final String name) {
            return listLogs(
                    organizationId,
                    name,
                    MonitoringModelServingsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final String name,
                final MonitoringModelServingsListLogsOptions options) {
            return listLogs(organizationId, name, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    name,
                    MonitoringModelServingsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final String name,
                final MonitoringModelServingsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, name, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final String name) {
            return listMetrics(
                    organizationId,
                    name,
                    MonitoringModelServingsListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final String name,
                final MonitoringModelServingsListMetricsOptions options) {
            return listMetrics(organizationId, name, options, RequestOptions.none());
        }

        /**
         * Get metrics for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    name,
                    MonitoringModelServingsListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final String name,
                final MonitoringModelServingsListMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMetrics(organizationId, name, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
