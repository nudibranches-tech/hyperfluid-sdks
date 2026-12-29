// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.KafkaHfTopicResponse;
import cloud.hyperfluid.models.KafkaLiveTopic;
import cloud.hyperfluid.models.KafkaLiveTopicsPage;
import cloud.hyperfluid.models.KafkaTopicConfigsResponse;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_topics.live_topics} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class KafkaTopicsLiveTopics {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaTopicsLiveTopics(HyperfluidHttpClient client) {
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
     * The topics on the broker merged with the console's records, with their drift. Reserved topics
     * are listed only with <code>include_internal</code>. A broker that is stopped or sleeping
     * gives the console's rows only, <code>drift: unknown</code>.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaTopicsLiveTopicsListPage list(final UUID kafkaServiceId) {
        return list(kafkaServiceId, KafkaTopicsLiveTopicsListOptions.none(), RequestOptions.none());
    }

    /**
     * The topics on the broker merged with the console's records, with their drift. Reserved topics
     * are listed only with <code>include_internal</code>. A broker that is stopped or sleeping
     * gives the console's rows only, <code>drift: unknown</code>.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaTopicsLiveTopicsListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaTopicsLiveTopicsListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaTopicsLiveTopicsListPage list(
            final UUID kafkaServiceId,
            final KafkaTopicsLiveTopicsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(kafkaServiceId, options, requestOptions).send(),
                kafkaServiceId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<KafkaLiveTopicsPage> exchangeList(
            final UUID kafkaServiceId,
            final KafkaTopicsLiveTopicsListOptions options,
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
                        .addPathSegments("live-topics");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.search().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search", value3);
        }
        Boolean value4 = options.includeInternal().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("include_internal", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(KafkaLiveTopicsPage.class);
    }

    private KafkaTopicsLiveTopicsListPage pageOfList(
            KafkaLiveTopicsPage response,
            final UUID kafkaServiceId,
            final KafkaTopicsLiveTopicsListOptions options,
            final RequestOptions requestOptions) {
        List<KafkaLiveTopic> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.page().orElse(0L));
        return new KafkaTopicsLiveTopicsListPage(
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

    static List<KafkaLiveTopic> itemsOfList(KafkaLiveTopicsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(KafkaLiveTopicsPage response, List<KafkaLiveTopic> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * Puts an unmanaged topic of the broker under management, with the partitions, replication
     * factor and dynamic configs it has now. The topic is never reverted and never deleted with its
     * record (<code>deletionPolicy: unmanage</code>).
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @return the response body
     */
    public KafkaHfTopicResponse adopt(final UUID kafkaServiceId, final String topicName) {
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
     * @return the response body
     */
    public KafkaHfTopicResponse adopt(
            final UUID kafkaServiceId,
            final String topicName,
            final RequestOptions requestOptions) {
        return exchangeAdopt(kafkaServiceId, topicName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfTopicResponse> exchangeAdopt(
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
                        .addPathSegments("adopt")
                        .build();
        return client.call("POST", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(KafkaHfTopicResponse.class);
    }

    /**
     * Every config of a live topic, defaults included. Sensitive values are never returned.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @return the response body
     */
    public KafkaTopicConfigsResponse listConfigs(
            final UUID kafkaServiceId, final String topicName) {
        return listConfigs(kafkaServiceId, topicName, RequestOptions.none());
    }

    /**
     * Every config of a live topic, defaults included. Sensitive values are never returned.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param topicName the {@code topic_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaTopicConfigsResponse listConfigs(
            final UUID kafkaServiceId,
            final String topicName,
            final RequestOptions requestOptions) {
        return exchangeListConfigs(kafkaServiceId, topicName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaTopicConfigsResponse> exchangeListConfigs(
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
                        .addPathSegments("configs")
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(KafkaTopicConfigsResponse.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaTopicsLiveTopicsListPage> list(final UUID kafkaServiceId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaTopicsLiveTopicsListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaTopicsLiveTopicsListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaTopicsLiveTopicsListPage> list(
                final UUID kafkaServiceId,
                final KafkaTopicsLiveTopicsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<KafkaLiveTopicsPage> response =
                    exchangeList(kafkaServiceId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), kafkaServiceId, options, requestOptions));
        }

        /**
         * Puts an unmanaged topic of the broker under management, with the partitions, replication
         * factor and dynamic configs it has now. The topic is never reverted and never deleted with
         * its record (<code>deletionPolicy: unmanage</code>).
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> adopt(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfTopicResponse> adopt(
                final UUID kafkaServiceId,
                final String topicName,
                final RequestOptions requestOptions) {
            return KafkaTopicsLiveTopics.this
                    .exchangeAdopt(kafkaServiceId, topicName, requestOptions)
                    .sendRaw();
        }

        /**
         * Every config of a live topic, defaults included. Sensitive values are never returned.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaTopicConfigsResponse> listConfigs(
                final UUID kafkaServiceId, final String topicName) {
            return listConfigs(kafkaServiceId, topicName, RequestOptions.none());
        }

        /**
         * Every config of a live topic, defaults included. Sensitive values are never returned.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param topicName the {@code topic_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaTopicConfigsResponse> listConfigs(
                final UUID kafkaServiceId,
                final String topicName,
                final RequestOptions requestOptions) {
            return KafkaTopicsLiveTopics.this
                    .exchangeListConfigs(kafkaServiceId, topicName, requestOptions)
                    .sendRaw();
        }
    }
}
