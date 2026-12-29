// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.KafkaTopicSchemasResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_schemas} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaSchemasAsync {
    private final KafkaSchemas sync;
    private final WithRawResponse withRawResponse;

    private final KafkaSchemasSchemasAsync schemas;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaSchemasAsync(KafkaSchemas sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.schemas = new KafkaSchemasSchemasAsync(sync.schemas());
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
     * The {@code schemas} operations.
     *
     * @return the operations
     */
    public KafkaSchemasSchemasAsync schemas() {
        return schemas;
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaTopicSchemasResponse> listKafkaServiceLiveTopicSchemas(
            final UUID kafkaServiceId, final String topicName) {
        return listKafkaServiceLiveTopicSchemas(kafkaServiceId, topicName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaTopicSchemasResponse> listKafkaServiceLiveTopicSchemas(
            final UUID kafkaServiceId,
            final String topicName,
            final RequestOptions requestOptions) {
        return sync.exchangeListKafkaServiceLiveTopicSchemas(
                        kafkaServiceId, topicName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code schemas} operations.
         *
         * @return the operations
         */
        public KafkaSchemasSchemasAsync.WithRawResponse schemas() {
            return KafkaSchemasAsync.this.schemas.withRawResponse();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaTopicSchemasResponse>>
                listKafkaServiceLiveTopicSchemas(
                        final UUID kafkaServiceId, final String topicName) {
            return listKafkaServiceLiveTopicSchemas(
                    kafkaServiceId, topicName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaTopicSchemasResponse>>
                listKafkaServiceLiveTopicSchemas(
                        final UUID kafkaServiceId,
                        final String topicName,
                        final RequestOptions requestOptions) {
            return sync.exchangeListKafkaServiceLiveTopicSchemas(
                            kafkaServiceId, topicName, requestOptions)
                    .sendRawAsync();
        }
    }
}
