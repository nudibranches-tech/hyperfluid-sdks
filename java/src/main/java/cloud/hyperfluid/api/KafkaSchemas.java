// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.KafkaTopicSchemasResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_schemas} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class KafkaSchemas {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final KafkaSchemasSchemas schemas;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaSchemas(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.schemas = new KafkaSchemasSchemas(client);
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
    public KafkaSchemasSchemas schemas() {
        return schemas;
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @return the response body
     */
    public KafkaTopicSchemasResponse listKafkaServiceLiveTopicSchemas(
            final UUID kafkaServiceId, final String topicName) {
        return listKafkaServiceLiveTopicSchemas(kafkaServiceId, topicName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaTopicSchemasResponse listKafkaServiceLiveTopicSchemas(
            final UUID kafkaServiceId,
            final String topicName,
            final RequestOptions requestOptions) {
        return exchangeListKafkaServiceLiveTopicSchemas(kafkaServiceId, topicName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaTopicSchemasResponse>
            exchangeListKafkaServiceLiveTopicSchemas(
                    final UUID kafkaServiceId,
                    final String topicName,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(topicName, "topic_name");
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
                        .addPathSegments("live-topics")
                        .addPathSegment(Utils.pathSegment("topic_name", topicName))
                        .addPathSegments("schemas")
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(KafkaTopicSchemasResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code schemas} operations.
         *
         * @return the operations
         */
        public KafkaSchemasSchemas.WithRawResponse schemas() {
            return KafkaSchemas.this.schemas.withRawResponse();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaTopicSchemasResponse> listKafkaServiceLiveTopicSchemas(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaTopicSchemasResponse> listKafkaServiceLiveTopicSchemas(
                final UUID kafkaServiceId,
                final String topicName,
                final RequestOptions requestOptions) {
            return KafkaSchemas.this
                    .exchangeListKafkaServiceLiveTopicSchemas(
                            kafkaServiceId, topicName, requestOptions)
                    .sendRaw();
        }
    }
}
