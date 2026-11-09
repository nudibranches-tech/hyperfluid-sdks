// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.hf_rabbitmqs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringHfRabbitmqsAsync {
    private final MonitoringHfRabbitmqs sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringHfRabbitmqsAsync(MonitoringHfRabbitmqs sync) {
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
     * Get historical logs for a RabbitMQ broker (HfRabbitMq).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID rabbitmqId) {
        return listLogs(
                organizationId,
                rabbitmqId,
                MonitoringHfRabbitmqsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a RabbitMQ broker (HfRabbitMq).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID rabbitmqId,
            final MonitoringHfRabbitmqsListLogsOptions options) {
        return listLogs(organizationId, rabbitmqId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a RabbitMQ broker (HfRabbitMq).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                rabbitmqId,
                MonitoringHfRabbitmqsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a RabbitMQ broker (HfRabbitMq).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID rabbitmqId,
            final MonitoringHfRabbitmqsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, rabbitmqId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a RabbitMQ broker (HfRabbitMq).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID rabbitmqId) {
        return listMetrics(
                organizationId,
                rabbitmqId,
                MonitoringHfRabbitmqsListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a RabbitMQ broker (HfRabbitMq).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID rabbitmqId,
            final MonitoringHfRabbitmqsListMetricsOptions options) {
        return listMetrics(organizationId, rabbitmqId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a RabbitMQ broker (HfRabbitMq).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                rabbitmqId,
                MonitoringHfRabbitmqsListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a RabbitMQ broker (HfRabbitMq).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID rabbitmqId,
            final MonitoringHfRabbitmqsListMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMetrics(organizationId, rabbitmqId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get historical logs for a RabbitMQ broker (HfRabbitMq).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID rabbitmqId) {
            return listLogs(
                    organizationId,
                    rabbitmqId,
                    MonitoringHfRabbitmqsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a RabbitMQ broker (HfRabbitMq).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID rabbitmqId,
                final MonitoringHfRabbitmqsListLogsOptions options) {
            return listLogs(organizationId, rabbitmqId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a RabbitMQ broker (HfRabbitMq).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    rabbitmqId,
                    MonitoringHfRabbitmqsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a RabbitMQ broker (HfRabbitMq).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID rabbitmqId,
                final MonitoringHfRabbitmqsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, rabbitmqId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a RabbitMQ broker (HfRabbitMq).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final UUID rabbitmqId) {
            return listMetrics(
                    organizationId,
                    rabbitmqId,
                    MonitoringHfRabbitmqsListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a RabbitMQ broker (HfRabbitMq).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID rabbitmqId,
                final MonitoringHfRabbitmqsListMetricsOptions options) {
            return listMetrics(organizationId, rabbitmqId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a RabbitMQ broker (HfRabbitMq).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    rabbitmqId,
                    MonitoringHfRabbitmqsListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a RabbitMQ broker (HfRabbitMq).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID rabbitmqId,
                final MonitoringHfRabbitmqsListMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMetrics(organizationId, rabbitmqId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
