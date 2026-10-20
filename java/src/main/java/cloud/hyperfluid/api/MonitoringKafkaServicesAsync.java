// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.kafka_services} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringKafkaServicesAsync {
    private final MonitoringKafkaServices sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringKafkaServicesAsync(MonitoringKafkaServices sync) {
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
     * Get historical logs for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID kafkaServiceId) {
        return listLogs(
                organizationId,
                kafkaServiceId,
                MonitoringKafkaServicesListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringKafkaServicesListLogsOptions options) {
        return listLogs(organizationId, kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                kafkaServiceId,
                MonitoringKafkaServicesListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringKafkaServicesListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, kafkaServiceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID kafkaServiceId) {
        return listMetrics(
                organizationId,
                kafkaServiceId,
                MonitoringKafkaServicesListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringKafkaServicesListMetricsOptions options) {
        return listMetrics(organizationId, kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                kafkaServiceId,
                MonitoringKafkaServicesListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringKafkaServicesListMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMetrics(organizationId, kafkaServiceId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get historical logs for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID kafkaServiceId) {
            return listLogs(
                    organizationId,
                    kafkaServiceId,
                    MonitoringKafkaServicesListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringKafkaServicesListLogsOptions options) {
            return listLogs(organizationId, kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    kafkaServiceId,
                    MonitoringKafkaServicesListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringKafkaServicesListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, kafkaServiceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final UUID kafkaServiceId) {
            return listMetrics(
                    organizationId,
                    kafkaServiceId,
                    MonitoringKafkaServicesListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringKafkaServicesListMetricsOptions options) {
            return listMetrics(organizationId, kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    kafkaServiceId,
                    MonitoringKafkaServicesListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringKafkaServicesListMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMetrics(organizationId, kafkaServiceId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
