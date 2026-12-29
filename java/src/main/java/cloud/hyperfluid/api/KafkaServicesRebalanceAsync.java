// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ApproveKafkaRebalanceRequest;
import cloud.hyperfluid.models.KafkaRebalanceResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_services.rebalance} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaServicesRebalanceAsync {
    private final KafkaServicesRebalance sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaServicesRebalanceAsync(KafkaServicesRebalance sync) {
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
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/rebalance}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaRebalanceResponse> retrieve(final UUID kafkaServiceId) {
        return retrieve(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/rebalance}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaRebalanceResponse> retrieve(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(kafkaServiceId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaRebalanceResponse> create(final UUID kafkaServiceId) {
        return create(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaRebalanceResponse> create(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return sync.exchangeCreate(kafkaServiceId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param approveKafkaRebalanceRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaRebalanceResponse> approve(
            final UUID kafkaServiceId,
            final ApproveKafkaRebalanceRequest approveKafkaRebalanceRequest) {
        return approve(kafkaServiceId, approveKafkaRebalanceRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param approveKafkaRebalanceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaRebalanceResponse> approve(
            final UUID kafkaServiceId,
            final ApproveKafkaRebalanceRequest approveKafkaRebalanceRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeApprove(kafkaServiceId, approveKafkaRebalanceRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/rebalance}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaRebalanceResponse>> retrieve(
                final UUID kafkaServiceId) {
            return retrieve(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/rebalance}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaRebalanceResponse>> retrieve(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(kafkaServiceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaRebalanceResponse>> create(
                final UUID kafkaServiceId) {
            return create(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaRebalanceResponse>> create(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return sync.exchangeCreate(kafkaServiceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param approveKafkaRebalanceRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaRebalanceResponse>> approve(
                final UUID kafkaServiceId,
                final ApproveKafkaRebalanceRequest approveKafkaRebalanceRequest) {
            return approve(kafkaServiceId, approveKafkaRebalanceRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param approveKafkaRebalanceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaRebalanceResponse>> approve(
                final UUID kafkaServiceId,
                final ApproveKafkaRebalanceRequest approveKafkaRebalanceRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeApprove(
                            kafkaServiceId, approveKafkaRebalanceRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
