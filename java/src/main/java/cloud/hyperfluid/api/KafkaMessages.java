// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.KafkaDecodeMode;
import cloud.hyperfluid.models.KafkaMessage;
import cloud.hyperfluid.models.KafkaMessagesPage;
import cloud.hyperfluid.models.KafkaReadFrom;
import cloud.hyperfluid.models.ProduceKafkaMessageRequest;
import cloud.hyperfluid.models.ProduceKafkaMessageResponse;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_messages} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class KafkaMessages {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaMessages(HyperfluidHttpClient client) {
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
     * Reads records of a topic without joining a consumer group and without committing.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param from the {@code from} required parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaMessagesListKafkaServiceLiveTopicMessagesPage listKafkaServiceLiveTopicMessages(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaMessagesListKafkaServiceLiveTopicMessagesPage listKafkaServiceLiveTopicMessages(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaMessagesListKafkaServiceLiveTopicMessagesPage listKafkaServiceLiveTopicMessages(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaMessagesListKafkaServiceLiveTopicMessagesPage listKafkaServiceLiveTopicMessages(
            final UUID kafkaServiceId,
            final String topicName,
            final KafkaReadFrom from,
            final KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
            final RequestOptions requestOptions) {
        return pageOfListKafkaServiceLiveTopicMessages(
                exchangeListKafkaServiceLiveTopicMessages(
                                kafkaServiceId, topicName, from, options, requestOptions)
                        .send(),
                kafkaServiceId,
                topicName,
                from,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<KafkaMessagesPage> exchangeListKafkaServiceLiveTopicMessages(
            final UUID kafkaServiceId,
            final String topicName,
            final KafkaReadFrom from,
            final KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(topicName, "topic_name");
        Objects.requireNonNull(from, "from");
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
                        .addPathSegments("live-topics")
                        .addPathSegment(Utils.pathSegment("topic_name", topicName))
                        .addPathSegments("messages");
        Integer value1 = options.partition().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("partition", Utils.serializeQueryParam(value1));
        }
        url.addQueryParameter("from", Utils.serializeQueryParam(from));
        Long value3 = options.offset().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value3));
        }
        Long value4 = options.timestampMs().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("timestamp_ms", Utils.serializeQueryParam(value4));
        }
        Integer value5 = options.limit().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value5));
        }
        Integer value6 = options.maxBytes().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("max_bytes", Utils.serializeQueryParam(value6));
        }
        KafkaDecodeMode value7 = options.decode().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("decode", Utils.serializeQueryParam(value7));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(KafkaMessagesPage.class);
    }

    private KafkaMessagesListKafkaServiceLiveTopicMessagesPage
            pageOfListKafkaServiceLiveTopicMessages(
                    KafkaMessagesPage response,
                    final UUID kafkaServiceId,
                    final String topicName,
                    final KafkaReadFrom from,
                    final KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
                    final RequestOptions requestOptions) {
        List<KafkaMessage> items = itemsOfListKafkaServiceLiveTopicMessages(response);
        Long next =
                nextOfListKafkaServiceLiveTopicMessages(
                        response, items, options.offset().orElse(0L));
        return new KafkaMessagesListKafkaServiceLiveTopicMessagesPage(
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

    static List<KafkaMessage> itemsOfListKafkaServiceLiveTopicMessages(KafkaMessagesPage response) {
        return Utils.optional(response.messages()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListKafkaServiceLiveTopicMessages(
            KafkaMessagesPage response, List<KafkaMessage> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        Long next = current + items.size();
        return next;
    }

    /**
     * Produces one test record to a topic.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param produceKafkaMessageRequest the request body
     * @return the response body
     */
    public ProduceKafkaMessageResponse createKafkaServiceLiveTopicMessage(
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
     * @return the response body
     */
    public ProduceKafkaMessageResponse createKafkaServiceLiveTopicMessage(
            final UUID kafkaServiceId,
            final String topicName,
            final ProduceKafkaMessageRequest produceKafkaMessageRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateKafkaServiceLiveTopicMessage(
                        kafkaServiceId, topicName, produceKafkaMessageRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ProduceKafkaMessageResponse>
            exchangeCreateKafkaServiceLiveTopicMessage(
                    final UUID kafkaServiceId,
                    final String topicName,
                    final ProduceKafkaMessageRequest produceKafkaMessageRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(topicName, "topic_name");
        Objects.requireNonNull(produceKafkaMessageRequest, "body");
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
                        .addPathSegments("messages")
                        .build();
        return client.call("POST", url)
                .json(produceKafkaMessageRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "413",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(ProduceKafkaMessageResponse.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaMessagesListKafkaServiceLiveTopicMessagesPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaMessagesListKafkaServiceLiveTopicMessagesPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaMessagesListKafkaServiceLiveTopicMessagesPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaMessagesListKafkaServiceLiveTopicMessagesPage>
                listKafkaServiceLiveTopicMessages(
                        final UUID kafkaServiceId,
                        final String topicName,
                        final KafkaReadFrom from,
                        final KafkaMessagesListKafkaServiceLiveTopicMessagesOptions options,
                        final RequestOptions requestOptions) {
            ApiResponse<KafkaMessagesPage> response =
                    exchangeListKafkaServiceLiveTopicMessages(
                                    kafkaServiceId, topicName, from, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListKafkaServiceLiveTopicMessages(
                            response.body(),
                            kafkaServiceId,
                            topicName,
                            from,
                            options,
                            requestOptions));
        }

        /**
         * Produces one test record to a topic.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param produceKafkaMessageRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ProduceKafkaMessageResponse> createKafkaServiceLiveTopicMessage(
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
         * @return the status, headers and body
         */
        public ApiResponse<ProduceKafkaMessageResponse> createKafkaServiceLiveTopicMessage(
                final UUID kafkaServiceId,
                final String topicName,
                final ProduceKafkaMessageRequest produceKafkaMessageRequest,
                final RequestOptions requestOptions) {
            return KafkaMessages.this
                    .exchangeCreateKafkaServiceLiveTopicMessage(
                            kafkaServiceId, topicName, produceKafkaMessageRequest, requestOptions)
                    .sendRaw();
        }
    }
}
