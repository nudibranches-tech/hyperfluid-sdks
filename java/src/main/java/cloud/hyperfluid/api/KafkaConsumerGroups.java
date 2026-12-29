// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.KafkaConsumerGroupDetail;
import cloud.hyperfluid.models.KafkaConsumerGroupSummary;
import cloud.hyperfluid.models.KafkaConsumerGroupsPage;
import cloud.hyperfluid.models.ResetKafkaConsumerGroupOffsetsRequest;
import cloud.hyperfluid.models.ResetKafkaConsumerGroupOffsetsResponse;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_consumer_groups} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class KafkaConsumerGroups {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaConsumerGroups(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage listKafkaServiceConsumerGroups(
            final UUID kafkaServiceId) {
        return listKafkaServiceConsumerGroups(
                kafkaServiceId,
                KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage listKafkaServiceConsumerGroups(
            final UUID kafkaServiceId,
            final KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions options) {
        return listKafkaServiceConsumerGroups(kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage listKafkaServiceConsumerGroups(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return listKafkaServiceConsumerGroups(
                kafkaServiceId,
                KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage listKafkaServiceConsumerGroups(
            final UUID kafkaServiceId,
            final KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions options,
            final RequestOptions requestOptions) {
        return pageOfListKafkaServiceConsumerGroups(
                exchangeListKafkaServiceConsumerGroups(kafkaServiceId, options, requestOptions)
                        .send(),
                kafkaServiceId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<KafkaConsumerGroupsPage> exchangeListKafkaServiceConsumerGroups(
            final UUID kafkaServiceId,
            final KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions options,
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
                        .addPathSegments("consumer-groups");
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(KafkaConsumerGroupsPage.class);
    }

    private KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage
            pageOfListKafkaServiceConsumerGroups(
                    KafkaConsumerGroupsPage response,
                    final UUID kafkaServiceId,
                    final KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions options,
                    final RequestOptions requestOptions) {
        List<KafkaConsumerGroupSummary> items = itemsOfListKafkaServiceConsumerGroups(response);
        Long next =
                nextOfListKafkaServiceConsumerGroups(response, items, options.page().orElse(0L));
        return new KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listKafkaServiceConsumerGroups(
                                        kafkaServiceId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<KafkaConsumerGroupSummary> itemsOfListKafkaServiceConsumerGroups(
            KafkaConsumerGroupsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListKafkaServiceConsumerGroups(
            KafkaConsumerGroupsPage response, List<KafkaConsumerGroupSummary> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body
     */
    public KafkaConsumerGroupDetail retrieveKafkaServiceConsumerGroup(
            final UUID kafkaServiceId, final String groupId) {
        return retrieveKafkaServiceConsumerGroup(kafkaServiceId, groupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaConsumerGroupDetail retrieveKafkaServiceConsumerGroup(
            final UUID kafkaServiceId, final String groupId, final RequestOptions requestOptions) {
        return exchangeRetrieveKafkaServiceConsumerGroup(kafkaServiceId, groupId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaConsumerGroupDetail>
            exchangeRetrieveKafkaServiceConsumerGroup(
                    final UUID kafkaServiceId,
                    final String groupId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(groupId, "group_id");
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
                        .addPathSegments("consumer-groups")
                        .addPathSegment(Utils.pathSegment("group_id", groupId))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returning(KafkaConsumerGroupDetail.class);
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     */
    public void deleteKafkaServiceConsumerGroup(final UUID kafkaServiceId, final String groupId) {
        deleteKafkaServiceConsumerGroup(kafkaServiceId, groupId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteKafkaServiceConsumerGroup(
            final UUID kafkaServiceId, final String groupId, final RequestOptions requestOptions) {
        exchangeDeleteKafkaServiceConsumerGroup(kafkaServiceId, groupId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteKafkaServiceConsumerGroup(
            final UUID kafkaServiceId, final String groupId, final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(groupId, "group_id");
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
                        .addPathSegments("consumer-groups")
                        .addPathSegment(Utils.pathSegment("group_id", groupId))
                        .build();
        return client.call("DELETE", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param resetKafkaConsumerGroupOffsetsRequest the request body
     * @return the response body
     */
    public ResetKafkaConsumerGroupOffsetsResponse offsetsResetKafkaServiceConsumerGroup(
            final UUID kafkaServiceId,
            final String groupId,
            final ResetKafkaConsumerGroupOffsetsRequest resetKafkaConsumerGroupOffsetsRequest) {
        return offsetsResetKafkaServiceConsumerGroup(
                kafkaServiceId,
                groupId,
                resetKafkaConsumerGroupOffsetsRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param resetKafkaConsumerGroupOffsetsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResetKafkaConsumerGroupOffsetsResponse offsetsResetKafkaServiceConsumerGroup(
            final UUID kafkaServiceId,
            final String groupId,
            final ResetKafkaConsumerGroupOffsetsRequest resetKafkaConsumerGroupOffsetsRequest,
            final RequestOptions requestOptions) {
        return exchangeOffsetsResetKafkaServiceConsumerGroup(
                        kafkaServiceId,
                        groupId,
                        resetKafkaConsumerGroupOffsetsRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResetKafkaConsumerGroupOffsetsResponse>
            exchangeOffsetsResetKafkaServiceConsumerGroup(
                    final UUID kafkaServiceId,
                    final String groupId,
                    final ResetKafkaConsumerGroupOffsetsRequest
                            resetKafkaConsumerGroupOffsetsRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(groupId, "group_id");
        Objects.requireNonNull(resetKafkaConsumerGroupOffsetsRequest, "body");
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
                        .addPathSegments("consumer-groups")
                        .addPathSegment(Utils.pathSegment("group_id", groupId))
                        .addPathSegments("offsets/reset")
                        .build();
        return client.call("POST", url)
                .json(resetKafkaConsumerGroupOffsetsRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(ResetKafkaConsumerGroupOffsetsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage>
                listKafkaServiceConsumerGroups(final UUID kafkaServiceId) {
            return listKafkaServiceConsumerGroups(
                    kafkaServiceId,
                    KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage>
                listKafkaServiceConsumerGroups(
                        final UUID kafkaServiceId,
                        final KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions options) {
            return listKafkaServiceConsumerGroups(kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage>
                listKafkaServiceConsumerGroups(
                        final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return listKafkaServiceConsumerGroups(
                    kafkaServiceId,
                    KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage>
                listKafkaServiceConsumerGroups(
                        final UUID kafkaServiceId,
                        final KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions options,
                        final RequestOptions requestOptions) {
            ApiResponse<KafkaConsumerGroupsPage> response =
                    exchangeListKafkaServiceConsumerGroups(kafkaServiceId, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListKafkaServiceConsumerGroups(
                            response.body(), kafkaServiceId, options, requestOptions));
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaConsumerGroupDetail> retrieveKafkaServiceConsumerGroup(
                final UUID kafkaServiceId, final String groupId) {
            return retrieveKafkaServiceConsumerGroup(
                    kafkaServiceId, groupId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaConsumerGroupDetail> retrieveKafkaServiceConsumerGroup(
                final UUID kafkaServiceId,
                final String groupId,
                final RequestOptions requestOptions) {
            return KafkaConsumerGroups.this
                    .exchangeRetrieveKafkaServiceConsumerGroup(
                            kafkaServiceId, groupId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteKafkaServiceConsumerGroup(
                final UUID kafkaServiceId, final String groupId) {
            return deleteKafkaServiceConsumerGroup(kafkaServiceId, groupId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteKafkaServiceConsumerGroup(
                final UUID kafkaServiceId,
                final String groupId,
                final RequestOptions requestOptions) {
            return KafkaConsumerGroups.this
                    .exchangeDeleteKafkaServiceConsumerGroup(
                            kafkaServiceId, groupId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param resetKafkaConsumerGroupOffsetsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ResetKafkaConsumerGroupOffsetsResponse>
                offsetsResetKafkaServiceConsumerGroup(
                        final UUID kafkaServiceId,
                        final String groupId,
                        final ResetKafkaConsumerGroupOffsetsRequest
                                resetKafkaConsumerGroupOffsetsRequest) {
            return offsetsResetKafkaServiceConsumerGroup(
                    kafkaServiceId,
                    groupId,
                    resetKafkaConsumerGroupOffsetsRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param resetKafkaConsumerGroupOffsetsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResetKafkaConsumerGroupOffsetsResponse>
                offsetsResetKafkaServiceConsumerGroup(
                        final UUID kafkaServiceId,
                        final String groupId,
                        final ResetKafkaConsumerGroupOffsetsRequest
                                resetKafkaConsumerGroupOffsetsRequest,
                        final RequestOptions requestOptions) {
            return KafkaConsumerGroups.this
                    .exchangeOffsetsResetKafkaServiceConsumerGroup(
                            kafkaServiceId,
                            groupId,
                            resetKafkaConsumerGroupOffsetsRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
