// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateKafkaHfTopicRequest;
import cloud.hyperfluid.models.KafkaHfTopicResponse;
import cloud.hyperfluid.models.UpdateKafkaHfTopicRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_topics} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaTopicsAsync {
    private final KafkaTopics sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaTopicsAsync(KafkaTopics sync) {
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
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<KafkaHfTopicResponse>> listKafkaServiceTopics(
            final UUID kafkaServiceId) {
        return listKafkaServiceTopics(
                kafkaServiceId,
                KafkaTopicsListKafkaServiceTopicsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<KafkaHfTopicResponse>> listKafkaServiceTopics(
            final UUID kafkaServiceId, final KafkaTopicsListKafkaServiceTopicsOptions options) {
        return listKafkaServiceTopics(kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<KafkaHfTopicResponse>> listKafkaServiceTopics(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return listKafkaServiceTopics(
                kafkaServiceId, KafkaTopicsListKafkaServiceTopicsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<KafkaHfTopicResponse>> listKafkaServiceTopics(
            final UUID kafkaServiceId,
            final KafkaTopicsListKafkaServiceTopicsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListKafkaServiceTopics(kafkaServiceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfTopicRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfTopicResponse> createKafkaServiceTopic(
            final UUID kafkaServiceId, final CreateKafkaHfTopicRequest createKafkaHfTopicRequest) {
        return createKafkaServiceTopic(
                kafkaServiceId, createKafkaHfTopicRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfTopicRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfTopicResponse> createKafkaServiceTopic(
            final UUID kafkaServiceId,
            final CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateKafkaServiceTopic(
                        kafkaServiceId, createKafkaHfTopicRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfTopicResponse> retrieveKafkaServiceTopic(
            final UUID kafkaServiceId, final UUID topicId) {
        return retrieveKafkaServiceTopic(kafkaServiceId, topicId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfTopicResponse> retrieveKafkaServiceTopic(
            final UUID kafkaServiceId, final UUID topicId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveKafkaServiceTopic(kafkaServiceId, topicId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteKafkaServiceTopic(
            final UUID kafkaServiceId, final UUID topicId) {
        return deleteKafkaServiceTopic(kafkaServiceId, topicId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteKafkaServiceTopic(
            final UUID kafkaServiceId, final UUID topicId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteKafkaServiceTopic(kafkaServiceId, topicId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @param updateKafkaHfTopicRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfTopicResponse> updateKafkaServiceTopic(
            final UUID kafkaServiceId,
            final UUID topicId,
            final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest) {
        return updateKafkaServiceTopic(
                kafkaServiceId, topicId, updateKafkaHfTopicRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @param updateKafkaHfTopicRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfTopicResponse> updateKafkaServiceTopic(
            final UUID kafkaServiceId,
            final UUID topicId,
            final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateKafkaServiceTopic(
                        kafkaServiceId, topicId, updateKafkaHfTopicRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<KafkaHfTopicResponse>>> listKafkaServiceTopics(
                final UUID kafkaServiceId) {
            return listKafkaServiceTopics(
                    kafkaServiceId,
                    KafkaTopicsListKafkaServiceTopicsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<KafkaHfTopicResponse>>> listKafkaServiceTopics(
                final UUID kafkaServiceId, final KafkaTopicsListKafkaServiceTopicsOptions options) {
            return listKafkaServiceTopics(kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<KafkaHfTopicResponse>>> listKafkaServiceTopics(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return listKafkaServiceTopics(
                    kafkaServiceId,
                    KafkaTopicsListKafkaServiceTopicsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<KafkaHfTopicResponse>>> listKafkaServiceTopics(
                final UUID kafkaServiceId,
                final KafkaTopicsListKafkaServiceTopicsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListKafkaServiceTopics(kafkaServiceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfTopicRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfTopicResponse>> createKafkaServiceTopic(
                final UUID kafkaServiceId,
                final CreateKafkaHfTopicRequest createKafkaHfTopicRequest) {
            return createKafkaServiceTopic(
                    kafkaServiceId, createKafkaHfTopicRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfTopicRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfTopicResponse>> createKafkaServiceTopic(
                final UUID kafkaServiceId,
                final CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateKafkaServiceTopic(
                            kafkaServiceId, createKafkaHfTopicRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfTopicResponse>> retrieveKafkaServiceTopic(
                final UUID kafkaServiceId, final UUID topicId) {
            return retrieveKafkaServiceTopic(kafkaServiceId, topicId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfTopicResponse>> retrieveKafkaServiceTopic(
                final UUID kafkaServiceId,
                final UUID topicId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveKafkaServiceTopic(kafkaServiceId, topicId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteKafkaServiceTopic(
                final UUID kafkaServiceId, final UUID topicId) {
            return deleteKafkaServiceTopic(kafkaServiceId, topicId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteKafkaServiceTopic(
                final UUID kafkaServiceId,
                final UUID topicId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteKafkaServiceTopic(kafkaServiceId, topicId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @param updateKafkaHfTopicRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfTopicResponse>> updateKafkaServiceTopic(
                final UUID kafkaServiceId,
                final UUID topicId,
                final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest) {
            return updateKafkaServiceTopic(
                    kafkaServiceId, topicId, updateKafkaHfTopicRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @param updateKafkaHfTopicRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfTopicResponse>> updateKafkaServiceTopic(
                final UUID kafkaServiceId,
                final UUID topicId,
                final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateKafkaServiceTopic(
                            kafkaServiceId, topicId, updateKafkaHfTopicRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
