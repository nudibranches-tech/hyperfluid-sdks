// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateKafkaHfAccessRequest;
import cloud.hyperfluid.models.KafkaHfAccessResponse;
import cloud.hyperfluid.models.KafkaHfAccessesPage;
import cloud.hyperfluid.models.UpdateKafkaHfAccessRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_accesses} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaAccessesAsync {
    private final KafkaAccesses sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaAccessesAsync(KafkaAccesses sync) {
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
     * {@code GET /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfAccessResponse> retrieve(final UUID accessId) {
        return retrieve(accessId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfAccessResponse> retrieve(
            final UUID accessId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(accessId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID accessId) {
        return delete(accessId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID accessId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(accessId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @param updateKafkaHfAccessRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfAccessResponse> update(
            final UUID accessId, final UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest) {
        return update(accessId, updateKafkaHfAccessRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @param updateKafkaHfAccessRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfAccessResponse> update(
            final UUID accessId,
            final UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(accessId, updateKafkaHfAccessRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<KafkaAccessesListKafkaServiceAccessesAsyncPage>
            listKafkaServiceAccesses(final UUID kafkaServiceId) {
        return listKafkaServiceAccesses(
                kafkaServiceId,
                KafkaAccessesListKafkaServiceAccessesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<KafkaAccessesListKafkaServiceAccessesAsyncPage>
            listKafkaServiceAccesses(
                    final UUID kafkaServiceId,
                    final KafkaAccessesListKafkaServiceAccessesOptions options) {
        return listKafkaServiceAccesses(kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaAccessesListKafkaServiceAccessesAsyncPage>
            listKafkaServiceAccesses(
                    final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return listKafkaServiceAccesses(
                kafkaServiceId,
                KafkaAccessesListKafkaServiceAccessesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaAccessesListKafkaServiceAccessesAsyncPage>
            listKafkaServiceAccesses(
                    final UUID kafkaServiceId,
                    final KafkaAccessesListKafkaServiceAccessesOptions options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListKafkaServiceAccesses(kafkaServiceId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListKafkaServiceAccesses(
                                        response, kafkaServiceId, options, requestOptions));
    }

    private KafkaAccessesListKafkaServiceAccessesAsyncPage pageOfListKafkaServiceAccesses(
            KafkaHfAccessesPage response,
            final UUID kafkaServiceId,
            final KafkaAccessesListKafkaServiceAccessesOptions options,
            final RequestOptions requestOptions) {
        List<KafkaHfAccessResponse> items = KafkaAccesses.itemsOfListKafkaServiceAccesses(response);
        Long next =
                KafkaAccesses.nextOfListKafkaServiceAccesses(
                        response, items, options.page().orElse(0L));
        return new KafkaAccessesListKafkaServiceAccessesAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listKafkaServiceAccesses(
                                        kafkaServiceId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/accesses}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfAccessRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfAccessResponse> createKafkaServiceAccess(
            final UUID kafkaServiceId,
            final CreateKafkaHfAccessRequest createKafkaHfAccessRequest) {
        return createKafkaServiceAccess(
                kafkaServiceId, createKafkaHfAccessRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/accesses}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfAccessRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfAccessResponse> createKafkaServiceAccess(
            final UUID kafkaServiceId,
            final CreateKafkaHfAccessRequest createKafkaHfAccessRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateKafkaServiceAccess(
                        kafkaServiceId, createKafkaHfAccessRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfAccessResponse>> retrieve(final UUID accessId) {
            return retrieve(accessId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfAccessResponse>> retrieve(
                final UUID accessId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(accessId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID accessId) {
            return delete(accessId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID accessId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(accessId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @param updateKafkaHfAccessRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfAccessResponse>> update(
                final UUID accessId, final UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest) {
            return update(accessId, updateKafkaHfAccessRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @param updateKafkaHfAccessRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfAccessResponse>> update(
                final UUID accessId,
                final UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(accessId, updateKafkaHfAccessRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaAccessesListKafkaServiceAccessesAsyncPage>>
                listKafkaServiceAccesses(final UUID kafkaServiceId) {
            return listKafkaServiceAccesses(
                    kafkaServiceId,
                    KafkaAccessesListKafkaServiceAccessesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaAccessesListKafkaServiceAccessesAsyncPage>>
                listKafkaServiceAccesses(
                        final UUID kafkaServiceId,
                        final KafkaAccessesListKafkaServiceAccessesOptions options) {
            return listKafkaServiceAccesses(kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaAccessesListKafkaServiceAccessesAsyncPage>>
                listKafkaServiceAccesses(
                        final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return listKafkaServiceAccesses(
                    kafkaServiceId,
                    KafkaAccessesListKafkaServiceAccessesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaAccessesListKafkaServiceAccessesAsyncPage>>
                listKafkaServiceAccesses(
                        final UUID kafkaServiceId,
                        final KafkaAccessesListKafkaServiceAccessesOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListKafkaServiceAccesses(kafkaServiceId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListKafkaServiceAccesses(
                                                    response.body(),
                                                    kafkaServiceId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/accesses}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfAccessRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfAccessResponse>> createKafkaServiceAccess(
                final UUID kafkaServiceId,
                final CreateKafkaHfAccessRequest createKafkaHfAccessRequest) {
            return createKafkaServiceAccess(
                    kafkaServiceId, createKafkaHfAccessRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/accesses}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfAccessRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfAccessResponse>> createKafkaServiceAccess(
                final UUID kafkaServiceId,
                final CreateKafkaHfAccessRequest createKafkaHfAccessRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateKafkaServiceAccess(
                            kafkaServiceId, createKafkaHfAccessRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
