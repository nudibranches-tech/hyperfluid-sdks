// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.KafkaBrokerOverview;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_topics} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaTopicsAsync {
    private final KafkaTopics sync;
    private final WithRawResponse withRawResponse;

    private final KafkaTopicsLiveTopicsAsync liveTopics;

    private final KafkaTopicsTopicsAsync topics;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaTopicsAsync(KafkaTopics sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.liveTopics = new KafkaTopicsLiveTopicsAsync(sync.liveTopics());

        this.topics = new KafkaTopicsTopicsAsync(sync.topics());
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
     * The {@code live_topics} operations.
     *
     * @return the operations
     */
    public KafkaTopicsLiveTopicsAsync liveTopics() {
        return liveTopics;
    }

    /**
     * The {@code topics} operations.
     *
     * @return the operations
     */
    public KafkaTopicsTopicsAsync topics() {
        return topics;
    }

    /**
     * The cluster as the broker reports it. A broker that is stopped or sleeping answers 200 with
     * <code>reachability</code> set and the console's own counts.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaBrokerOverview> retrieveKafkaServiceBroker(
            final UUID kafkaServiceId) {
        return retrieveKafkaServiceBroker(kafkaServiceId, RequestOptions.none());
    }

    /**
     * The cluster as the broker reports it. A broker that is stopped or sleeping answers 200 with
     * <code>reachability</code> set and the console's own counts.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaBrokerOverview> retrieveKafkaServiceBroker(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveKafkaServiceBroker(kafkaServiceId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code live_topics} operations.
         *
         * @return the operations
         */
        public KafkaTopicsLiveTopicsAsync.WithRawResponse liveTopics() {
            return KafkaTopicsAsync.this.liveTopics.withRawResponse();
        }

        /**
         * The {@code topics} operations.
         *
         * @return the operations
         */
        public KafkaTopicsTopicsAsync.WithRawResponse topics() {
            return KafkaTopicsAsync.this.topics.withRawResponse();
        }

        /**
         * The cluster as the broker reports it. A broker that is stopped or sleeping answers 200
         * with <code>reachability</code> set and the console's own counts.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaBrokerOverview>> retrieveKafkaServiceBroker(
                final UUID kafkaServiceId) {
            return retrieveKafkaServiceBroker(kafkaServiceId, RequestOptions.none());
        }

        /**
         * The cluster as the broker reports it. A broker that is stopped or sleeping answers 200
         * with <code>reachability</code> set and the console's own counts.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaBrokerOverview>> retrieveKafkaServiceBroker(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveKafkaServiceBroker(kafkaServiceId, requestOptions)
                    .sendRawAsync();
        }
    }
}
