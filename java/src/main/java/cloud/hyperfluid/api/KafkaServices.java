// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateKafkaHfServiceRequest;
import cloud.hyperfluid.models.KafkaHfServiceResponse;
import cloud.hyperfluid.models.KafkaMetadata;
import cloud.hyperfluid.models.UpdateKafkaHfServiceRequest;
import cloud.hyperfluid.streaming.BinaryResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_services} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class KafkaServices {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaServices(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body
     */
    public KafkaHfServiceResponse retrieve(final UUID kafkaServiceId) {
        return retrieve(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfServiceResponse retrieve(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return exchangeRetrieve(kafkaServiceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfServiceResponse> exchangeRetrieve(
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
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(KafkaHfServiceResponse.class);
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     */
    public void deleteKafkaHfService(final UUID kafkaServiceId) {
        deleteKafkaHfService(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteKafkaHfService(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        exchangeDeleteKafkaHfService(kafkaServiceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteKafkaHfService(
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
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param updateKafkaHfServiceRequest the request body
     * @return the response body
     */
    public KafkaHfServiceResponse update(
            final UUID kafkaServiceId,
            final UpdateKafkaHfServiceRequest updateKafkaHfServiceRequest) {
        return update(kafkaServiceId, updateKafkaHfServiceRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param updateKafkaHfServiceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfServiceResponse update(
            final UUID kafkaServiceId,
            final UpdateKafkaHfServiceRequest updateKafkaHfServiceRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(kafkaServiceId, updateKafkaHfServiceRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfServiceResponse> exchangeUpdate(
            final UUID kafkaServiceId,
            final UpdateKafkaHfServiceRequest updateKafkaHfServiceRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(updateKafkaHfServiceRequest, "body");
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
                        .build();
        return client.call("PATCH", url)
                .json(updateKafkaHfServiceRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(KafkaHfServiceResponse.class);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/last-bundle}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveLastBundle(final UUID kafkaServiceId) {
        return retrieveLastBundle(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/last-bundle}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveLastBundle(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return exchangeRetrieveLastBundle(kafkaServiceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BinaryResponse> exchangeRetrieveLastBundle(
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
                        .addPathSegments("last-bundle")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningBinary();
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/metadata}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body
     */
    public KafkaMetadata retrieveMetadata(final UUID kafkaServiceId) {
        return retrieveMetadata(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/metadata}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaMetadata retrieveMetadata(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return exchangeRetrieveMetadata(kafkaServiceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaMetadata> exchangeRetrieveMetadata(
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
                        .addPathSegments("metadata")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(KafkaMetadata.class);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<KafkaHfServiceResponse> list(final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, KafkaServicesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<KafkaHfServiceResponse> list(
            final UUID orgId, final UUID harborId, final KafkaServicesListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<KafkaHfServiceResponse> list(
            final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
        return list(orgId, harborId, KafkaServicesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<KafkaHfServiceResponse> list(
            final UUID orgId,
            final UUID harborId,
            final KafkaServicesListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(orgId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<KafkaHfServiceResponse>> exchangeList(
            final UUID orgId,
            final UUID harborId,
            final KafkaServicesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("kafka-services");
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
                .returning(new TypeReference<List<KafkaHfServiceResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createKafkaHfServiceRequest the request body
     * @return the response body
     */
    public KafkaHfServiceResponse create(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfServiceRequest createKafkaHfServiceRequest) {
        return create(orgId, harborId, createKafkaHfServiceRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createKafkaHfServiceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfServiceResponse create(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfServiceRequest createKafkaHfServiceRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(orgId, harborId, createKafkaHfServiceRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfServiceResponse> exchangeCreate(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfServiceRequest createKafkaHfServiceRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createKafkaHfServiceRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("kafka-services")
                        .build();
        return client.call("POST", url)
                .json(createKafkaHfServiceRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(KafkaHfServiceResponse.class);
    }

    /**
     * Deprecated: superseded by the id-scoped canonical <code>
     * DELETE /api/v1/kafka-services/{kafka_service_id}</code> above. Kept as a harbor-scoped alias
     * only because hfctl/terraform may still be pinned to this path — do not remove without a
     * deprecation window.
     *
     * <p>Deprecated: use <code>DELETE /api/v1/kafka-services/{kafka_service_id}</code> instead.
     * Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     */
    public void deleteKafkaHfServiceByHarbor(
            final UUID orgId, final UUID harborId, final UUID kafkaServiceId) {
        deleteKafkaHfServiceByHarbor(orgId, harborId, kafkaServiceId, RequestOptions.none());
    }

    /**
     * Deprecated: superseded by the id-scoped canonical <code>
     * DELETE /api/v1/kafka-services/{kafka_service_id}</code> above. Kept as a harbor-scoped alias
     * only because hfctl/terraform may still be pinned to this path — do not remove without a
     * deprecation window.
     *
     * <p>Deprecated: use <code>DELETE /api/v1/kafka-services/{kafka_service_id}</code> instead.
     * Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteKafkaHfServiceByHarbor(
            final UUID orgId,
            final UUID harborId,
            final UUID kafkaServiceId,
            final RequestOptions requestOptions) {
        exchangeDeleteKafkaHfServiceByHarbor(orgId, harborId, kafkaServiceId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteKafkaHfServiceByHarbor(
            final UUID orgId,
            final UUID harborId,
            final UUID kafkaServiceId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("kafka-services")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kafka_service_id",
                                        Utils.encodePathParam(
                                                "kafka_service_id",
                                                kafkaServiceId,
                                                "simple",
                                                false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfServiceResponse> retrieve(final UUID kafkaServiceId) {
            return retrieve(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfServiceResponse> retrieve(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return KafkaServices.this.exchangeRetrieve(kafkaServiceId, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteKafkaHfService(final UUID kafkaServiceId) {
            return deleteKafkaHfService(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteKafkaHfService(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return KafkaServices.this
                    .exchangeDeleteKafkaHfService(kafkaServiceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param updateKafkaHfServiceRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfServiceResponse> update(
                final UUID kafkaServiceId,
                final UpdateKafkaHfServiceRequest updateKafkaHfServiceRequest) {
            return update(kafkaServiceId, updateKafkaHfServiceRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param updateKafkaHfServiceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfServiceResponse> update(
                final UUID kafkaServiceId,
                final UpdateKafkaHfServiceRequest updateKafkaHfServiceRequest,
                final RequestOptions requestOptions) {
            return KafkaServices.this
                    .exchangeUpdate(kafkaServiceId, updateKafkaHfServiceRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/last-bundle}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrieveLastBundle(final UUID kafkaServiceId) {
            return retrieveLastBundle(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/last-bundle}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrieveLastBundle(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return KafkaServices.this
                    .exchangeRetrieveLastBundle(kafkaServiceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/metadata}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaMetadata> retrieveMetadata(final UUID kafkaServiceId) {
            return retrieveMetadata(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/metadata}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaMetadata> retrieveMetadata(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return KafkaServices.this
                    .exchangeRetrieveMetadata(kafkaServiceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfServiceResponse>> list(
                final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, KafkaServicesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfServiceResponse>> list(
                final UUID orgId, final UUID harborId, final KafkaServicesListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfServiceResponse>> list(
                final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
            return list(orgId, harborId, KafkaServicesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<KafkaHfServiceResponse>> list(
                final UUID orgId,
                final UUID harborId,
                final KafkaServicesListOptions options,
                final RequestOptions requestOptions) {
            return KafkaServices.this
                    .exchangeList(orgId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createKafkaHfServiceRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfServiceResponse> create(
                final UUID orgId,
                final UUID harborId,
                final CreateKafkaHfServiceRequest createKafkaHfServiceRequest) {
            return create(orgId, harborId, createKafkaHfServiceRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createKafkaHfServiceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfServiceResponse> create(
                final UUID orgId,
                final UUID harborId,
                final CreateKafkaHfServiceRequest createKafkaHfServiceRequest,
                final RequestOptions requestOptions) {
            return KafkaServices.this
                    .exchangeCreate(orgId, harborId, createKafkaHfServiceRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Deprecated: superseded by the id-scoped canonical <code>
         * DELETE /api/v1/kafka-services/{kafka_service_id}</code> above. Kept as a harbor-scoped
         * alias only because hfctl/terraform may still be pinned to this path — do not remove
         * without a deprecation window.
         *
         * <p>Deprecated: use <code>DELETE /api/v1/kafka-services/{kafka_service_id}</code> instead.
         * Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteKafkaHfServiceByHarbor(
                final UUID orgId, final UUID harborId, final UUID kafkaServiceId) {
            return deleteKafkaHfServiceByHarbor(
                    orgId, harborId, kafkaServiceId, RequestOptions.none());
        }

        /**
         * Deprecated: superseded by the id-scoped canonical <code>
         * DELETE /api/v1/kafka-services/{kafka_service_id}</code> above. Kept as a harbor-scoped
         * alias only because hfctl/terraform may still be pinned to this path — do not remove
         * without a deprecation window.
         *
         * <p>Deprecated: use <code>DELETE /api/v1/kafka-services/{kafka_service_id}</code> instead.
         * Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteKafkaHfServiceByHarbor(
                final UUID orgId,
                final UUID harborId,
                final UUID kafkaServiceId,
                final RequestOptions requestOptions) {
            return KafkaServices.this
                    .exchangeDeleteKafkaHfServiceByHarbor(
                            orgId, harborId, kafkaServiceId, requestOptions)
                    .sendRaw();
        }
    }
}
