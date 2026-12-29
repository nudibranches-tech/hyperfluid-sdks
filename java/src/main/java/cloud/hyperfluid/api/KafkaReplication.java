// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateKafkaHfReplicationRequest;
import cloud.hyperfluid.models.KafkaHfReplicationResponse;
import cloud.hyperfluid.models.KafkaHfReplicationsPage;
import cloud.hyperfluid.models.UpdateKafkaHfReplicationRequest;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_replication} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class KafkaReplication {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaReplication(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @return the response body
     */
    public KafkaHfReplicationResponse retrieve(final UUID replicationId) {
        return retrieve(replicationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfReplicationResponse retrieve(
            final UUID replicationId, final RequestOptions requestOptions) {
        return exchangeRetrieve(replicationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfReplicationResponse> exchangeRetrieve(
            final UUID replicationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(replicationId, "replication_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-replications")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "replication_id",
                                        Utils.encodePathParam(
                                                "replication_id", replicationId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(KafkaHfReplicationResponse.class);
    }

    /**
     * {@code DELETE /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     */
    public void delete(final UUID replicationId) {
        delete(replicationId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID replicationId, final RequestOptions requestOptions) {
        exchangeDelete(replicationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID replicationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(replicationId, "replication_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-replications")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "replication_id",
                                        Utils.encodePathParam(
                                                "replication_id", replicationId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param updateKafkaHfReplicationRequest the request body
     * @return the response body
     */
    public KafkaHfReplicationResponse update(
            final UUID replicationId,
            final UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest) {
        return update(replicationId, updateKafkaHfReplicationRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param updateKafkaHfReplicationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfReplicationResponse update(
            final UUID replicationId,
            final UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(replicationId, updateKafkaHfReplicationRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfReplicationResponse> exchangeUpdate(
            final UUID replicationId,
            final UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(replicationId, "replication_id");
        Objects.requireNonNull(updateKafkaHfReplicationRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-replications")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "replication_id",
                                        Utils.encodePathParam(
                                                "replication_id", replicationId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateKafkaHfReplicationRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422")
                .options(requestOptions)
                .returning(KafkaHfReplicationResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaReplicationListPage list(final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, KafkaReplicationListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaReplicationListPage list(
            final UUID orgId, final UUID harborId, final KafkaReplicationListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaReplicationListPage list(
            final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
        return list(orgId, harborId, KafkaReplicationListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaReplicationListPage list(
            final UUID orgId,
            final UUID harborId,
            final KafkaReplicationListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(orgId, harborId, options, requestOptions).send(),
                orgId,
                harborId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<KafkaHfReplicationsPage> exchangeList(
            final UUID orgId,
            final UUID harborId,
            final KafkaReplicationListOptions options,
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
                        .addPathSegments("kafka-replications");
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
                .returning(KafkaHfReplicationsPage.class);
    }

    private KafkaReplicationListPage pageOfList(
            KafkaHfReplicationsPage response,
            final UUID orgId,
            final UUID harborId,
            final KafkaReplicationListOptions options,
            final RequestOptions requestOptions) {
        List<KafkaHfReplicationResponse> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.page().orElse(0L));
        return new KafkaReplicationListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        orgId,
                                        harborId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<KafkaHfReplicationResponse> itemsOfList(KafkaHfReplicationsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(
            KafkaHfReplicationsPage response,
            List<KafkaHfReplicationResponse> items,
            Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createKafkaHfReplicationRequest the request body
     * @return the response body
     */
    public KafkaHfReplicationResponse create(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest) {
        return create(orgId, harborId, createKafkaHfReplicationRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createKafkaHfReplicationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfReplicationResponse create(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(orgId, harborId, createKafkaHfReplicationRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfReplicationResponse> exchangeCreate(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createKafkaHfReplicationRequest, "body");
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
                        .addPathSegments("kafka-replications")
                        .build();
        return client.call("POST", url)
                .json(createKafkaHfReplicationRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422")
                .options(requestOptions)
                .returning(KafkaHfReplicationResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfReplicationResponse> retrieve(final UUID replicationId) {
            return retrieve(replicationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfReplicationResponse> retrieve(
                final UUID replicationId, final RequestOptions requestOptions) {
            return KafkaReplication.this.exchangeRetrieve(replicationId, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID replicationId) {
            return delete(replicationId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID replicationId, final RequestOptions requestOptions) {
            return KafkaReplication.this.exchangeDelete(replicationId, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param updateKafkaHfReplicationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfReplicationResponse> update(
                final UUID replicationId,
                final UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest) {
            return update(replicationId, updateKafkaHfReplicationRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param updateKafkaHfReplicationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfReplicationResponse> update(
                final UUID replicationId,
                final UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest,
                final RequestOptions requestOptions) {
            return KafkaReplication.this
                    .exchangeUpdate(replicationId, updateKafkaHfReplicationRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<KafkaReplicationListPage> list(final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, KafkaReplicationListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<KafkaReplicationListPage> list(
                final UUID orgId, final UUID harborId, final KafkaReplicationListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<KafkaReplicationListPage> list(
                final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
            return list(orgId, harborId, KafkaReplicationListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<KafkaReplicationListPage> list(
                final UUID orgId,
                final UUID harborId,
                final KafkaReplicationListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<KafkaHfReplicationsPage> response =
                    exchangeList(orgId, harborId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), orgId, harborId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createKafkaHfReplicationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfReplicationResponse> create(
                final UUID orgId,
                final UUID harborId,
                final CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest) {
            return create(orgId, harborId, createKafkaHfReplicationRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createKafkaHfReplicationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfReplicationResponse> create(
                final UUID orgId,
                final UUID harborId,
                final CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest,
                final RequestOptions requestOptions) {
            return KafkaReplication.this
                    .exchangeCreate(
                            orgId, harborId, createKafkaHfReplicationRequest, requestOptions)
                    .sendRaw();
        }
    }
}
