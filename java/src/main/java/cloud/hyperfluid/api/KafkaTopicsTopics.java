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
 * The {@code kafka_topics.topics} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class KafkaTopicsTopics {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaTopicsTopics(HyperfluidHttpClient client) {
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
    public List<KafkaHfTopicResponse> list(final UUID kafkaServiceId) {
        return list(kafkaServiceId, KafkaTopicsTopicsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<KafkaHfTopicResponse> list(
            final UUID kafkaServiceId, final KafkaTopicsTopicsListOptions options) {
        return list(kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<KafkaHfTopicResponse> list(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return list(kafkaServiceId, KafkaTopicsTopicsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<KafkaHfTopicResponse> list(
            final UUID kafkaServiceId,
            final KafkaTopicsTopicsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(kafkaServiceId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<KafkaHfTopicResponse>> exchangeList(
            final UUID kafkaServiceId,
            final KafkaTopicsTopicsListOptions options,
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
    public KafkaHfTopicResponse create(
            final UUID kafkaServiceId, final CreateKafkaHfTopicRequest createKafkaHfTopicRequest) {
        return create(kafkaServiceId, createKafkaHfTopicRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/topics}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfTopicRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfTopicResponse create(
            final UUID kafkaServiceId,
            final CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(kafkaServiceId, createKafkaHfTopicRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfTopicResponse> exchangeCreate(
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
    public KafkaHfTopicResponse retrieve(final UUID kafkaServiceId, final UUID topicId) {
        return retrieve(kafkaServiceId, topicId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfTopicResponse retrieve(
            final UUID kafkaServiceId, final UUID topicId, final RequestOptions requestOptions) {
        return exchangeRetrieve(kafkaServiceId, topicId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfTopicResponse> exchangeRetrieve(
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
    public void delete(final UUID kafkaServiceId, final UUID topicId) {
        delete(kafkaServiceId, topicId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicId the {@code topic_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID kafkaServiceId, final UUID topicId, final RequestOptions requestOptions) {
        exchangeDelete(kafkaServiceId, topicId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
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
    public KafkaHfTopicResponse update(
            final UUID kafkaServiceId,
            final UUID topicId,
            final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest) {
        return update(kafkaServiceId, topicId, updateKafkaHfTopicRequest, RequestOptions.none());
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
    public KafkaHfTopicResponse update(
            final UUID kafkaServiceId,
            final UUID topicId,
            final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(kafkaServiceId, topicId, updateKafkaHfTopicRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfTopicResponse> exchangeUpdate(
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
        public ApiResponse<List<KafkaHfTopicResponse>> list(final UUID kafkaServiceId) {
            return list(kafkaServiceId, KafkaTopicsTopicsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfTopicResponse>> list(
                final UUID kafkaServiceId, final KafkaTopicsTopicsListOptions options) {
            return list(kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfTopicResponse>> list(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return list(kafkaServiceId, KafkaTopicsTopicsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfTopicResponse>> list(
                final UUID kafkaServiceId,
                final KafkaTopicsTopicsListOptions options,
                final RequestOptions requestOptions) {
            return KafkaTopicsTopics.this
                    .exchangeList(kafkaServiceId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfTopicRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> create(
                final UUID kafkaServiceId,
                final CreateKafkaHfTopicRequest createKafkaHfTopicRequest) {
            return create(kafkaServiceId, createKafkaHfTopicRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/topics}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfTopicRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> create(
                final UUID kafkaServiceId,
                final CreateKafkaHfTopicRequest createKafkaHfTopicRequest,
                final RequestOptions requestOptions) {
            return KafkaTopicsTopics.this
                    .exchangeCreate(kafkaServiceId, createKafkaHfTopicRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> retrieve(
                final UUID kafkaServiceId, final UUID topicId) {
            return retrieve(kafkaServiceId, topicId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> retrieve(
                final UUID kafkaServiceId,
                final UUID topicId,
                final RequestOptions requestOptions) {
            return KafkaTopicsTopics.this
                    .exchangeRetrieve(kafkaServiceId, topicId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID kafkaServiceId, final UUID topicId) {
            return delete(kafkaServiceId, topicId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicId the {@code topic_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID kafkaServiceId,
                final UUID topicId,
                final RequestOptions requestOptions) {
            return KafkaTopicsTopics.this
                    .exchangeDelete(kafkaServiceId, topicId, requestOptions)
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
        public ApiResponse<KafkaHfTopicResponse> update(
                final UUID kafkaServiceId,
                final UUID topicId,
                final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest) {
            return update(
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
        public ApiResponse<KafkaHfTopicResponse> update(
                final UUID kafkaServiceId,
                final UUID topicId,
                final UpdateKafkaHfTopicRequest updateKafkaHfTopicRequest,
                final RequestOptions requestOptions) {
            return KafkaTopicsTopics.this
                    .exchangeUpdate(
                            kafkaServiceId, topicId, updateKafkaHfTopicRequest, requestOptions)
                    .sendRaw();
        }
    }
}
