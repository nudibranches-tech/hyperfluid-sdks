// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.KafkaHfTopicResponse;
import cloud.hyperfluid.models.KafkaLiveTopic;
import cloud.hyperfluid.models.KafkaLiveTopicsPage;
import cloud.hyperfluid.models.KafkaTopicConfigsResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_topics.live_topics} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaTopicsLiveTopicsAsync {
    private final KafkaTopicsLiveTopics sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaTopicsLiveTopicsAsync(KafkaTopicsLiveTopics sync) {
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
     * The topics on the broker merged with the console's records, with their drift. Reserved topics
     * are listed only with <code>include_internal</code>. A broker that is stopped or sleeping
     * gives the console's rows only, <code>drift: unknown</code>.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<KafkaTopicsLiveTopicsListAsyncPage> list(final UUID kafkaServiceId) {
        return list(kafkaServiceId, KafkaTopicsLiveTopicsListOptions.none(), RequestOptions.none());
    }

    /**
     * The topics on the broker merged with the console's records, with their drift. Reserved topics
     * are listed only with <code>include_internal</code>. A broker that is stopped or sleeping
     * gives the console's rows only, <code>drift: unknown</code>.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<KafkaTopicsLiveTopicsListAsyncPage> list(
            final UUID kafkaServiceId, final KafkaTopicsLiveTopicsListOptions options) {
        return list(kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * The topics on the broker merged with the console's records, with their drift. Reserved topics
     * are listed only with <code>include_internal</code>. A broker that is stopped or sleeping
     * gives the console's rows only, <code>drift: unknown</code>.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaTopicsLiveTopicsListAsyncPage> list(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return list(kafkaServiceId, KafkaTopicsLiveTopicsListOptions.none(), requestOptions);
    }

    /**
     * The topics on the broker merged with the console's records, with their drift. Reserved topics
     * are listed only with <code>include_internal</code>. A broker that is stopped or sleeping
     * gives the console's rows only, <code>drift: unknown</code>.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaTopicsLiveTopicsListAsyncPage> list(
            final UUID kafkaServiceId,
            final KafkaTopicsLiveTopicsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(kafkaServiceId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, kafkaServiceId, options, requestOptions));
    }

    private KafkaTopicsLiveTopicsListAsyncPage pageOfList(
            KafkaLiveTopicsPage response,
            final UUID kafkaServiceId,
            final KafkaTopicsLiveTopicsListOptions options,
            final RequestOptions requestOptions) {
        List<KafkaLiveTopic> items = KafkaTopicsLiveTopics.itemsOfList(response);
        Long next = KafkaTopicsLiveTopics.nextOfList(response, items, options.page().orElse(0L));
        return new KafkaTopicsLiveTopicsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        kafkaServiceId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    /**
     * Puts an unmanaged topic of the broker under management, with the partitions, replication
     * factor and dynamic configs it has now. The topic is never reverted and never deleted with its
     * record (<code>deletionPolicy: unmanage</code>).
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfTopicResponse> adopt(
            final UUID kafkaServiceId, final String topicName) {
        return adopt(kafkaServiceId, topicName, RequestOptions.none());
    }

    /**
     * Puts an unmanaged topic of the broker under management, with the partitions, replication
     * factor and dynamic configs it has now. The topic is never reverted and never deleted with its
     * record (<code>deletionPolicy: unmanage</code>).
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfTopicResponse> adopt(
            final UUID kafkaServiceId,
            final String topicName,
            final RequestOptions requestOptions) {
        return sync.exchangeAdopt(kafkaServiceId, topicName, requestOptions).sendAsync();
    }

    /**
     * Every config of a live topic, defaults included. Sensitive values are never returned.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaTopicConfigsResponse> listConfigs(
            final UUID kafkaServiceId, final String topicName) {
        return listConfigs(kafkaServiceId, topicName, RequestOptions.none());
    }

    /**
     * Every config of a live topic, defaults included. Sensitive values are never returned.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaTopicConfigsResponse> listConfigs(
            final UUID kafkaServiceId,
            final String topicName,
            final RequestOptions requestOptions) {
        return sync.exchangeListConfigs(kafkaServiceId, topicName, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The topics on the broker merged with the console's records, with their drift. Reserved
         * topics are listed only with <code>include_internal</code>. A broker that is stopped or
         * sleeping gives the console's rows only, <code>drift: unknown</code>.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaTopicsLiveTopicsListAsyncPage>> list(
                final UUID kafkaServiceId) {
            return list(
                    kafkaServiceId, KafkaTopicsLiveTopicsListOptions.none(), RequestOptions.none());
        }

        /**
         * The topics on the broker merged with the console's records, with their drift. Reserved
         * topics are listed only with <code>include_internal</code>. A broker that is stopped or
         * sleeping gives the console's rows only, <code>drift: unknown</code>.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaTopicsLiveTopicsListAsyncPage>> list(
                final UUID kafkaServiceId, final KafkaTopicsLiveTopicsListOptions options) {
            return list(kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * The topics on the broker merged with the console's records, with their drift. Reserved
         * topics are listed only with <code>include_internal</code>. A broker that is stopped or
         * sleeping gives the console's rows only, <code>drift: unknown</code>.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaTopicsLiveTopicsListAsyncPage>> list(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return list(kafkaServiceId, KafkaTopicsLiveTopicsListOptions.none(), requestOptions);
        }

        /**
         * The topics on the broker merged with the console's records, with their drift. Reserved
         * topics are listed only with <code>include_internal</code>. A broker that is stopped or
         * sleeping gives the console's rows only, <code>drift: unknown</code>.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaTopicsLiveTopicsListAsyncPage>> list(
                final UUID kafkaServiceId,
                final KafkaTopicsLiveTopicsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(kafkaServiceId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    kafkaServiceId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Puts an unmanaged topic of the broker under management, with the partitions, replication
         * factor and dynamic configs it has now. The topic is never reverted and never deleted with
         * its record (<code>deletionPolicy: unmanage</code>).
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfTopicResponse>> adopt(
                final UUID kafkaServiceId, final String topicName) {
            return adopt(kafkaServiceId, topicName, RequestOptions.none());
        }

        /**
         * Puts an unmanaged topic of the broker under management, with the partitions, replication
         * factor and dynamic configs it has now. The topic is never reverted and never deleted with
         * its record (<code>deletionPolicy: unmanage</code>).
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfTopicResponse>> adopt(
                final UUID kafkaServiceId,
                final String topicName,
                final RequestOptions requestOptions) {
            return sync.exchangeAdopt(kafkaServiceId, topicName, requestOptions).sendRawAsync();
        }

        /**
         * Every config of a live topic, defaults included. Sensitive values are never returned.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaTopicConfigsResponse>> listConfigs(
                final UUID kafkaServiceId, final String topicName) {
            return listConfigs(kafkaServiceId, topicName, RequestOptions.none());
        }

        /**
         * Every config of a live topic, defaults included. Sensitive values are never returned.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaTopicConfigsResponse>> listConfigs(
                final UUID kafkaServiceId,
                final String topicName,
                final RequestOptions requestOptions) {
            return sync.exchangeListConfigs(kafkaServiceId, topicName, requestOptions)
                    .sendRawAsync();
        }
    }
}
