// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateKafkaHfTopicRequest;
import cloud.hyperfluid.models.KafkaHfTopicResponse;
import cloud.hyperfluid.models.UpdateKafkaHfTopicRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_topics} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class KafkaTopics {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaTopics(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public List<KafkaHfTopicResponse> listKafkaServiceTopics(final UUID kafkaServiceId) {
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
     * @return the response body
     */
    public List<KafkaHfTopicResponse> listKafkaServiceTopics(
            final UUID kafkaServiceId, final KafkaTopicsListKafkaServiceTopicsOptions options) {
        return listKafkaServiceTopics(kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<KafkaHfTopicResponse> listKafkaServiceTopics(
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
     * @return the response body
     */
    public List<KafkaHfTopicResponse> listKafkaServiceTopics(
            final UUID kafkaServiceId,
            final KafkaTopicsListKafkaServiceTopicsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListKafkaServiceTopics(kafkaServiceId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<KafkaHfTopicResponse>> exchangeListKafkaServiceTopics(
            final UUID kafkaServiceId,
            final KafkaTopicsListKafkaServiceTopicsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("topics");
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.offset().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<KafkaHfTopicResponse>>() {});
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfTopicRequest the request body
     * @return the response body
     */
    public KafkaHfTopicResponse createKafkaServiceTopic(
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
     * @return the response body
     */
    public KafkaHfTopicResponse createKafkaServiceTopic(
            final UUID kafkaServiceId,
            final CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateKafkaServiceTopic(
                        kafkaServiceId, createKafkaHfTopicRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfTopicResponse> exchangeCreateKafkaServiceTopic(
            final UUID kafkaServiceId,
            final CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(createKafkaHfTopicRequest, "body");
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
                        .addPathSegments("topics")
                        .build();
        return client.call("POST", url)
                .json(createKafkaHfTopicRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(KafkaHfTopicResponse.class);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @return the response body
     */
    public KafkaHfTopicResponse retrieveKafkaServiceTopic(
            final UUID kafkaServiceId, final UUID topicId) {
        return retrieveKafkaServiceTopic(kafkaServiceId, topicId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfTopicResponse retrieveKafkaServiceTopic(
            final UUID kafkaServiceId, final UUID topicId, final RequestOptions requestOptions) {
        return exchangeRetrieveKafkaServiceTopic(kafkaServiceId, topicId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfTopicResponse> exchangeRetrieveKafkaServiceTopic(
            final UUID kafkaServiceId, final UUID topicId, final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(topicId, "topic_id");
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
                        .addPathSegments("topics")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "topic_id",
                                        Utils.encodePathParam(
                                                "topic_id", topicId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(KafkaHfTopicResponse.class);
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     */
    public void deleteKafkaServiceTopic(final UUID kafkaServiceId, final UUID topicId) {
        deleteKafkaServiceTopic(kafkaServiceId, topicId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteKafkaServiceTopic(
            final UUID kafkaServiceId, final UUID topicId, final RequestOptions requestOptions) {
        exchangeDeleteKafkaServiceTopic(kafkaServiceId, topicId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteKafkaServiceTopic(
            final UUID kafkaServiceId, final UUID topicId, final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(topicId, "topic_id");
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
                        .addPathSegments("topics")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "topic_id",
                                        Utils.encodePathParam(
                                                "topic_id", topicId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @param updateKafkaHfTopicRequest the request body
     * @return the response body
     */
    public KafkaHfTopicResponse updateKafkaServiceTopic(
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
     * @return the response body
     */
    public KafkaHfTopicResponse updateKafkaServiceTopic(
            final UUID kafkaServiceId,
            final UUID topicId,
            final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateKafkaServiceTopic(
                        kafkaServiceId, topicId, updateKafkaHfTopicRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfTopicResponse> exchangeUpdateKafkaServiceTopic(
            final UUID kafkaServiceId,
            final UUID topicId,
            final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(topicId, "topic_id");
        Objects.requireNonNull(updateKafkaHfTopicRequest, "body");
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
                        .addPathSegments("topics")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "topic_id",
                                        Utils.encodePathParam(
                                                "topic_id", topicId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateKafkaHfTopicRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(KafkaHfTopicResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfTopicResponse>> listKafkaServiceTopics(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfTopicResponse>> listKafkaServiceTopics(
                final UUID kafkaServiceId, final KafkaTopicsListKafkaServiceTopicsOptions options) {
            return listKafkaServiceTopics(kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfTopicResponse>> listKafkaServiceTopics(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfTopicResponse>> listKafkaServiceTopics(
                final UUID kafkaServiceId,
                final KafkaTopicsListKafkaServiceTopicsOptions options,
                final RequestOptions requestOptions) {
            return KafkaTopics.this
                    .exchangeListKafkaServiceTopics(kafkaServiceId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfTopicRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> createKafkaServiceTopic(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> createKafkaServiceTopic(
                final UUID kafkaServiceId,
                final CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
                final RequestOptions requestOptions) {
            return KafkaTopics.this
                    .exchangeCreateKafkaServiceTopic(
                            kafkaServiceId, createKafkaHfTopicRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> retrieveKafkaServiceTopic(
                final UUID kafkaServiceId, final UUID topicId) {
            return retrieveKafkaServiceTopic(kafkaServiceId, topicId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> retrieveKafkaServiceTopic(
                final UUID kafkaServiceId,
                final UUID topicId,
                final RequestOptions requestOptions) {
            return KafkaTopics.this
                    .exchangeRetrieveKafkaServiceTopic(kafkaServiceId, topicId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteKafkaServiceTopic(
                final UUID kafkaServiceId, final UUID topicId) {
            return deleteKafkaServiceTopic(kafkaServiceId, topicId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteKafkaServiceTopic(
                final UUID kafkaServiceId,
                final UUID topicId,
                final RequestOptions requestOptions) {
            return KafkaTopics.this
                    .exchangeDeleteKafkaServiceTopic(kafkaServiceId, topicId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @param updateKafkaHfTopicRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> updateKafkaServiceTopic(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> updateKafkaServiceTopic(
                final UUID kafkaServiceId,
                final UUID topicId,
                final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
                final RequestOptions requestOptions) {
            return KafkaTopics.this
                    .exchangeUpdateKafkaServiceTopic(
                            kafkaServiceId, topicId, updateKafkaHfTopicRequest, requestOptions)
                    .sendRaw();
        }
    }
}
