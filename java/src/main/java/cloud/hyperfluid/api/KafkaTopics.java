// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.KafkaBrokerOverview;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_topics} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class KafkaTopics {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final KafkaTopicsLiveTopics liveTopics;

    private final KafkaTopicsTopics topics;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaTopics(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.liveTopics = new KafkaTopicsLiveTopics(client);

        this.topics = new KafkaTopicsTopics(client);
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
    public KafkaTopicsLiveTopics liveTopics() {
        return liveTopics;
    }

    /**
     * The {@code topics} operations.
     *
     * @return the operations
     */
    public KafkaTopicsTopics topics() {
        return topics;
    }

    /**
     * The cluster as the broker reports it. A broker that is stopped or sleeping answers 200 with
     * <code>reachability</code> set and the console's own counts.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body
     */
    public KafkaBrokerOverview retrieveKafkaServiceBroker(final UUID kafkaServiceId) {
        return retrieveKafkaServiceBroker(kafkaServiceId, RequestOptions.none());
    }

    /**
     * The cluster as the broker reports it. A broker that is stopped or sleeping answers 200 with
     * <code>reachability</code> set and the console's own counts.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaBrokerOverview retrieveKafkaServiceBroker(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return exchangeRetrieveKafkaServiceBroker(kafkaServiceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaBrokerOverview> exchangeRetrieveKafkaServiceBroker(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-services")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kafka_service_id",
                                        Utils.encodePathParam(
                                                "kafka_service_id",
                                                kafkaServiceId,
                                                "simple",
                                                false)))
                        .addPathSegments("broker")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(KafkaBrokerOverview.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code live_topics} operations.
         *
         * @return the operations
         */
        public KafkaTopicsLiveTopics.WithRawResponse liveTopics() {
            return KafkaTopics.this.liveTopics.withRawResponse();
        }

        /**
         * The {@code topics} operations.
         *
         * @return the operations
         */
        public KafkaTopicsTopics.WithRawResponse topics() {
            return KafkaTopics.this.topics.withRawResponse();
        }

        /**
         * The cluster as the broker reports it. A broker that is stopped or sleeping answers 200
         * with <code>reachability</code> set and the console's own counts.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaBrokerOverview> retrieveKafkaServiceBroker(
                final UUID kafkaServiceId) {
            return retrieveKafkaServiceBroker(kafkaServiceId, RequestOptions.none());
        }

        /**
         * The cluster as the broker reports it. A broker that is stopped or sleeping answers 200
         * with <code>reachability</code> set and the console's own counts.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaBrokerOverview> retrieveKafkaServiceBroker(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return KafkaTopics.this
                    .exchangeRetrieveKafkaServiceBroker(kafkaServiceId, requestOptions)
                    .sendRaw();
        }
    }
}
