// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.KafkaConsumerGroupDetail;
import cloud.hyperfluid.models.KafkaConsumerGroupSummary;
import cloud.hyperfluid.models.KafkaConsumerGroupsPage;
import cloud.hyperfluid.models.ResetKafkaConsumerGroupOffsetsRequest;
import cloud.hyperfluid.models.ResetKafkaConsumerGroupOffsetsResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_consumer_groups} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaConsumerGroupsAsync {
    private final KafkaConsumerGroups sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaConsumerGroupsAsync(KafkaConsumerGroups sync) {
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
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage>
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
     * @return the page, once received
     */
    public CompletableFuture<KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage>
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
     * @return the page, once received
     */
    public CompletableFuture<KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage>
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
     * @return the page, once received
     */
    public CompletableFuture<KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage>
            listKafkaServiceConsumerGroups(
                    final UUID kafkaServiceId,
                    final KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListKafkaServiceConsumerGroups(kafkaServiceId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListKafkaServiceConsumerGroups(
                                        response, kafkaServiceId, options, requestOptions));
    }

    private KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage
            pageOfListKafkaServiceConsumerGroups(
                    KafkaConsumerGroupsPage response,
                    final UUID kafkaServiceId,
                    final KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions options,
                    final RequestOptions requestOptions) {
        List<KafkaConsumerGroupSummary> items =
                KafkaConsumerGroups.itemsOfListKafkaServiceConsumerGroups(response);
        Long next =
                KafkaConsumerGroups.nextOfListKafkaServiceConsumerGroups(
                        response, items, options.page().orElse(0L));
        return new KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage(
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

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaConsumerGroupDetail> retrieveKafkaServiceConsumerGroup(
            final UUID kafkaServiceId, final String groupId) {
        return retrieveKafkaServiceConsumerGroup(kafkaServiceId, groupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaConsumerGroupDetail> retrieveKafkaServiceConsumerGroup(
            final UUID kafkaServiceId, final String groupId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveKafkaServiceConsumerGroup(
                        kafkaServiceId, groupId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteKafkaServiceConsumerGroup(
            final UUID kafkaServiceId, final String groupId) {
        return deleteKafkaServiceConsumerGroup(kafkaServiceId, groupId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteKafkaServiceConsumerGroup(
            final UUID kafkaServiceId, final String groupId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteKafkaServiceConsumerGroup(kafkaServiceId, groupId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param groupId the {@code group_id} path parameter
     * @param resetKafkaConsumerGroupOffsetsRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ResetKafkaConsumerGroupOffsetsResponse>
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
     * @return the response body, once received
     */
    public CompletableFuture<ResetKafkaConsumerGroupOffsetsResponse>
            offsetsResetKafkaServiceConsumerGroup(
                    final UUID kafkaServiceId,
                    final String groupId,
                    final ResetKafkaConsumerGroupOffsetsRequest
                            resetKafkaConsumerGroupOffsetsRequest,
                    final RequestOptions requestOptions) {
        return sync.exchangeOffsetsResetKafkaServiceConsumerGroup(
                        kafkaServiceId,
                        groupId,
                        resetKafkaConsumerGroupOffsetsRequest,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage>>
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage>>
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage>>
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<KafkaConsumerGroupsListKafkaServiceConsumerGroupsAsyncPage>>
                listKafkaServiceConsumerGroups(
                        final UUID kafkaServiceId,
                        final KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListKafkaServiceConsumerGroups(
                            kafkaServiceId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListKafkaServiceConsumerGroups(
                                                    response.body(),
                                                    kafkaServiceId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaConsumerGroupDetail>>
                retrieveKafkaServiceConsumerGroup(final UUID kafkaServiceId, final String groupId) {
            return retrieveKafkaServiceConsumerGroup(
                    kafkaServiceId, groupId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaConsumerGroupDetail>>
                retrieveKafkaServiceConsumerGroup(
                        final UUID kafkaServiceId,
                        final String groupId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveKafkaServiceConsumerGroup(
                            kafkaServiceId, groupId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteKafkaServiceConsumerGroup(
                final UUID kafkaServiceId, final String groupId) {
            return deleteKafkaServiceConsumerGroup(kafkaServiceId, groupId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteKafkaServiceConsumerGroup(
                final UUID kafkaServiceId,
                final String groupId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteKafkaServiceConsumerGroup(
                            kafkaServiceId, groupId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param groupId the {@code group_id} path parameter
         * @param resetKafkaConsumerGroupOffsetsRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResetKafkaConsumerGroupOffsetsResponse>>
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResetKafkaConsumerGroupOffsetsResponse>>
                offsetsResetKafkaServiceConsumerGroup(
                        final UUID kafkaServiceId,
                        final String groupId,
                        final ResetKafkaConsumerGroupOffsetsRequest
                                resetKafkaConsumerGroupOffsetsRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeOffsetsResetKafkaServiceConsumerGroup(
                            kafkaServiceId,
                            groupId,
                            resetKafkaConsumerGroupOffsetsRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
