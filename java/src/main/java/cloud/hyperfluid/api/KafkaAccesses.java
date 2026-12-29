// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateKafkaHfAccessRequest;
import cloud.hyperfluid.models.KafkaHfAccessResponse;
import cloud.hyperfluid.models.KafkaHfAccessesPage;
import cloud.hyperfluid.models.UpdateKafkaHfAccessRequest;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_accesses} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class KafkaAccesses {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaAccesses(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @return the response body
     */
    public KafkaHfAccessResponse retrieve(final UUID accessId) {
        return retrieve(accessId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfAccessResponse retrieve(
            final UUID accessId, final RequestOptions requestOptions) {
        return exchangeRetrieve(accessId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfAccessResponse> exchangeRetrieve(
            final UUID accessId, final RequestOptions requestOptions) {
        Objects.requireNonNull(accessId, "access_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-accesses")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "access_id",
                                        Utils.encodePathParam(
                                                "access_id", accessId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(KafkaHfAccessResponse.class);
    }

    /**
     * {@code DELETE /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     */
    public void delete(final UUID accessId) {
        delete(accessId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID accessId, final RequestOptions requestOptions) {
        exchangeDelete(accessId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID accessId, final RequestOptions requestOptions) {
        Objects.requireNonNull(accessId, "access_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-accesses")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "access_id",
                                        Utils.encodePathParam(
                                                "access_id", accessId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @param updateKafkaHfAccessRequest the request body
     * @return the response body
     */
    public KafkaHfAccessResponse update(
            final UUID accessId, final UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest) {
        return update(accessId, updateKafkaHfAccessRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/kafka-accesses/{access_id}}.
     *
     * @param accessId the {@code access_id} path parameter
     * @param updateKafkaHfAccessRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfAccessResponse update(
            final UUID accessId,
            final UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(accessId, updateKafkaHfAccessRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfAccessResponse> exchangeUpdate(
            final UUID accessId,
            final UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(accessId, "access_id");
        Objects.requireNonNull(updateKafkaHfAccessRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-accesses")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "access_id",
                                        Utils.encodePathParam(
                                                "access_id", accessId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateKafkaHfAccessRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422")
                .options(requestOptions)
                .returning(KafkaHfAccessResponse.class);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaAccessesListKafkaServiceAccessesPage listKafkaServiceAccesses(
            final UUID kafkaServiceId) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaAccessesListKafkaServiceAccessesPage listKafkaServiceAccesses(
            final UUID kafkaServiceId, final KafkaAccessesListKafkaServiceAccessesOptions options) {
        return listKafkaServiceAccesses(kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaAccessesListKafkaServiceAccessesPage listKafkaServiceAccesses(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaAccessesListKafkaServiceAccessesPage listKafkaServiceAccesses(
            final UUID kafkaServiceId,
            final KafkaAccessesListKafkaServiceAccessesOptions options,
            final RequestOptions requestOptions) {
        return pageOfListKafkaServiceAccesses(
                exchangeListKafkaServiceAccesses(kafkaServiceId, options, requestOptions).send(),
                kafkaServiceId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<KafkaHfAccessesPage> exchangeListKafkaServiceAccesses(
            final UUID kafkaServiceId,
            final KafkaAccessesListKafkaServiceAccessesOptions options,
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
                        .addPathSegments("accesses");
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
        UUID value4 = options.clientId().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("client_id", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(KafkaHfAccessesPage.class);
    }

    private KafkaAccessesListKafkaServiceAccessesPage pageOfListKafkaServiceAccesses(
            KafkaHfAccessesPage response,
            final UUID kafkaServiceId,
            final KafkaAccessesListKafkaServiceAccessesOptions options,
            final RequestOptions requestOptions) {
        List<KafkaHfAccessResponse> items = itemsOfListKafkaServiceAccesses(response);
        Long next = nextOfListKafkaServiceAccesses(response, items, options.page().orElse(0L));
        return new KafkaAccessesListKafkaServiceAccessesPage(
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

    static List<KafkaHfAccessResponse> itemsOfListKafkaServiceAccesses(
            KafkaHfAccessesPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListKafkaServiceAccesses(
            KafkaHfAccessesPage response, List<KafkaHfAccessResponse> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/accesses}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfAccessRequest the request body
     * @return the response body
     */
    public KafkaHfAccessResponse createKafkaServiceAccess(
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
     * @return the response body
     */
    public KafkaHfAccessResponse createKafkaServiceAccess(
            final UUID kafkaServiceId,
            final CreateKafkaHfAccessRequest createKafkaHfAccessRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateKafkaServiceAccess(
                        kafkaServiceId, createKafkaHfAccessRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfAccessResponse> exchangeCreateKafkaServiceAccess(
            final UUID kafkaServiceId,
            final CreateKafkaHfAccessRequest createKafkaHfAccessRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(createKafkaHfAccessRequest, "body");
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
                        .addPathSegments("accesses")
                        .build();
        return client.call("POST", url)
                .json(createKafkaHfAccessRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "422")
                .options(requestOptions)
                .returning(KafkaHfAccessResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfAccessResponse> retrieve(final UUID accessId) {
            return retrieve(accessId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfAccessResponse> retrieve(
                final UUID accessId, final RequestOptions requestOptions) {
            return KafkaAccesses.this.exchangeRetrieve(accessId, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID accessId) {
            return delete(accessId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID accessId, final RequestOptions requestOptions) {
            return KafkaAccesses.this.exchangeDelete(accessId, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @param updateKafkaHfAccessRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfAccessResponse> update(
                final UUID accessId, final UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest) {
            return update(accessId, updateKafkaHfAccessRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/kafka-accesses/{access_id}}.
         *
         * @param accessId the {@code access_id} path parameter
         * @param updateKafkaHfAccessRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfAccessResponse> update(
                final UUID accessId,
                final UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest,
                final RequestOptions requestOptions) {
            return KafkaAccesses.this
                    .exchangeUpdate(accessId, updateKafkaHfAccessRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<KafkaAccessesListKafkaServiceAccessesPage> listKafkaServiceAccesses(
                final UUID kafkaServiceId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaAccessesListKafkaServiceAccessesPage> listKafkaServiceAccesses(
                final UUID kafkaServiceId,
                final KafkaAccessesListKafkaServiceAccessesOptions options) {
            return listKafkaServiceAccesses(kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/accesses}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<KafkaAccessesListKafkaServiceAccessesPage> listKafkaServiceAccesses(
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaAccessesListKafkaServiceAccessesPage> listKafkaServiceAccesses(
                final UUID kafkaServiceId,
                final KafkaAccessesListKafkaServiceAccessesOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<KafkaHfAccessesPage> response =
                    exchangeListKafkaServiceAccesses(kafkaServiceId, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListKafkaServiceAccesses(
                            response.body(), kafkaServiceId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/accesses}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfAccessRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfAccessResponse> createKafkaServiceAccess(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfAccessResponse> createKafkaServiceAccess(
                final UUID kafkaServiceId,
                final CreateKafkaHfAccessRequest createKafkaHfAccessRequest,
                final RequestOptions requestOptions) {
            return KafkaAccesses.this
                    .exchangeCreateKafkaServiceAccess(
                            kafkaServiceId, createKafkaHfAccessRequest, requestOptions)
                    .sendRaw();
        }
    }
}
