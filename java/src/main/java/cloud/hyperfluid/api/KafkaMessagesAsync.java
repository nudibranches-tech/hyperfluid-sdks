// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.KafkaMessage;
import cloud.hyperfluid.models.KafkaMessagesPage;
import cloud.hyperfluid.models.KafkaReadFrom;
import cloud.hyperfluid.models.ProduceKafkaMessageRequest;
import cloud.hyperfluid.models.ProduceKafkaMessageResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_messages} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaMessagesAsync {
    private final KafkaMessages sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaMessagesAsync(KafkaMessages sync) {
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
     * Reads records of a topic without joining a consumer group and without committing.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param from the {@code from} required parameter
     * @return the page, once received
     */
    public CompletableFuture<KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage>
            listKafkaServiceLiveTopicMessages(
                    final UUID kafkaServiceId, final String topicName, final KafkaReadFrom from) {
        return listKafkaServiceLiveTopicMessages(
                kafkaServiceId,
                topicName,
                from,
                KafkaMessagesListKafkaServiceLiveTopicMessagesOptions.none(),
                RequestOptions.none());
    }

    /**
     * Reads records of a topic without joining a consumer group and without committing.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param from the {@code from} required parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage>
            listKafkaServiceLiveTopicMessages(
                    final UUID kafkaServiceId,
                    final String topicName,
                    final KafkaReadFrom from,
                    final KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options) {
        return listKafkaServiceLiveTopicMessages(
                kafkaServiceId, topicName, from, options, RequestOptions.none());
    }

    /**
     * Reads records of a topic without joining a consumer group and without committing.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param from the {@code from} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage>
            listKafkaServiceLiveTopicMessages(
                    final UUID kafkaServiceId,
                    final String topicName,
                    final KafkaReadFrom from,
                    final RequestOptions requestOptions) {
        return listKafkaServiceLiveTopicMessages(
                kafkaServiceId,
                topicName,
                from,
                KafkaMessagesListKafkaServiceLiveTopicMessagesOptions.none(),
                requestOptions);
    }

    /**
     * Reads records of a topic without joining a consumer group and without committing.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param from the {@code from} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage>
            listKafkaServiceLiveTopicMessages(
                    final UUID kafkaServiceId,
                    final String topicName,
                    final KafkaReadFrom from,
                    final KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListKafkaServiceLiveTopicMessages(
                        kafkaServiceId, topicName, from, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListKafkaServiceLiveTopicMessages(
                                        response,
                                        kafkaServiceId,
                                        topicName,
                                        from,
                                        options,
                                        requestOptions));
    }

    private KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage
            pageOfListKafkaServiceLiveTopicMessages(
                    KafkaMessagesPage response,
                    final UUID kafkaServiceId,
                    final String topicName,
                    final KafkaReadFrom from,
                    final KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
                    final RequestOptions requestOptions) {
        List<KafkaMessage> items = KafkaMessages.itemsOfListKafkaServiceLiveTopicMessages(response);
        Long next =
                KafkaMessages.nextOfListKafkaServiceLiveTopicMessages(
                        response, items, options.offset().orElse(0L));
        return new KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listKafkaServiceLiveTopicMessages(
                                        kafkaServiceId,
                                        topicName,
                                        from,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    /**
     * Produces one test record to a topic.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param produceKafkaMessageRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ProduceKafkaMessageResponse> createKafkaServiceLiveTopicMessage(
            final UUID kafkaServiceId,
            final String topicName,
            final ProduceKafkaMessageRequest produceKafkaMessageRequest) {
        return createKafkaServiceLiveTopicMessage(
                kafkaServiceId, topicName, produceKafkaMessageRequest, RequestOptions.none());
    }

    /**
     * Produces one test record to a topic.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param produceKafkaMessageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ProduceKafkaMessageResponse> createKafkaServiceLiveTopicMessage(
            final UUID kafkaServiceId,
            final String topicName,
            final ProduceKafkaMessageRequest produceKafkaMessageRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateKafkaServiceLiveTopicMessage(
                        kafkaServiceId, topicName, produceKafkaMessageRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Reads records of a topic without joining a consumer group and without committing.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param from the {@code from} required parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage>>
                listKafkaServiceLiveTopicMessages(
                        final UUID kafkaServiceId,
                        final String topicName,
                        final KafkaReadFrom from) {
            return listKafkaServiceLiveTopicMessages(
                    kafkaServiceId,
                    topicName,
                    from,
                    KafkaMessagesListKafkaServiceLiveTopicMessagesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Reads records of a topic without joining a consumer group and without committing.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param from the {@code from} required parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage>>
                listKafkaServiceLiveTopicMessages(
                        final UUID kafkaServiceId,
                        final String topicName,
                        final KafkaReadFrom from,
                        final KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options) {
            return listKafkaServiceLiveTopicMessages(
                    kafkaServiceId, topicName, from, options, RequestOptions.none());
        }

        /**
         * Reads records of a topic without joining a consumer group and without committing.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param from the {@code from} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage>>
                listKafkaServiceLiveTopicMessages(
                        final UUID kafkaServiceId,
                        final String topicName,
                        final KafkaReadFrom from,
                        final RequestOptions requestOptions) {
            return listKafkaServiceLiveTopicMessages(
                    kafkaServiceId,
                    topicName,
                    from,
                    KafkaMessagesListKafkaServiceLiveTopicMessagesOptions.none(),
                    requestOptions);
        }

        /**
         * Reads records of a topic without joining a consumer group and without committing.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param from the {@code from} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<KafkaMessagesListKafkaServiceLiveTopicMessagesAsyncPage>>
                listKafkaServiceLiveTopicMessages(
                        final UUID kafkaServiceId,
                        final String topicName,
                        final KafkaReadFrom from,
                        final KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListKafkaServiceLiveTopicMessages(
                            kafkaServiceId, topicName, from, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListKafkaServiceLiveTopicMessages(
                                                    response.body(),
                                                    kafkaServiceId,
                                                    topicName,
                                                    from,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Produces one test record to a topic.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param produceKafkaMessageRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProduceKafkaMessageResponse>>
                createKafkaServiceLiveTopicMessage(
                        final UUID kafkaServiceId,
                        final String topicName,
                        final ProduceKafkaMessageRequest produceKafkaMessageRequest) {
            return createKafkaServiceLiveTopicMessage(
                    kafkaServiceId, topicName, produceKafkaMessageRequest, RequestOptions.none());
        }

        /**
         * Produces one test record to a topic.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param produceKafkaMessageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProduceKafkaMessageResponse>>
                createKafkaServiceLiveTopicMessage(
                        final UUID kafkaServiceId,
                        final String topicName,
                        final ProduceKafkaMessageRequest produceKafkaMessageRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateKafkaServiceLiveTopicMessage(
                            kafkaServiceId, topicName, produceKafkaMessageRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
