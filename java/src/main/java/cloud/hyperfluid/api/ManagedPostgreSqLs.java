// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateManagedPostgresqlCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlCrdSpecResponse;
import cloud.hyperfluid.models.ManagedPostgresqlResponse;
import cloud.hyperfluid.models.PatchManagedPostgresqlCrdRequestBody;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code managed_postgre_sq_ls} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ManagedPostgreSqLs {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedPostgreSqLs(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<ManagedPostgresqlResponse> listOrganizationHarborManagedPostgresqls(
            final UUID organizationId, final UUID harborId) {
        return listOrganizationHarborManagedPostgresqls(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ManagedPostgresqlResponse> listOrganizationHarborManagedPostgresqls(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListOrganizationHarborManagedPostgresqls(
                        organizationId, harborId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<ManagedPostgresqlResponse>>
            exchangeListOrganizationHarborManagedPostgresqls(
                    final UUID organizationId,
                    final UUID harborId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("managed-postgresqls")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<ManagedPostgresqlResponse>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createManagedPostgresqlCrdRequestBody the request body
     * @return the response body
     */
    public ManagedPostgresqlResponse createManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody) {
        return createManagedPostgresqlCrd(
                organizationId,
                harborId,
                createManagedPostgresqlCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createManagedPostgresqlCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlResponse createManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateManagedPostgresqlCrd(
                        organizationId,
                        harborId,
                        createManagedPostgresqlCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlResponse> exchangeCreateManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createManagedPostgresqlCrdRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("managed-postgresqls/crd")
                        .build();
        return client.call("POST", url)
                .json(createManagedPostgresqlCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlResponse retrieveOrganizationManagedPostgresql(
            final UUID organizationId, final UUID instanceId) {
        return retrieveOrganizationManagedPostgresql(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlResponse retrieveOrganizationManagedPostgresql(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationManagedPostgresql(
                        organizationId, instanceId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlResponse>
            exchangeRetrieveOrganizationManagedPostgresql(
                    final UUID organizationId,
                    final UUID instanceId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlCrdSpecResponse retrieveOrganizationManagedPostgresqlCrd(
            final UUID organizationId, final UUID instanceId) {
        return retrieveOrganizationManagedPostgresqlCrd(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlCrdSpecResponse retrieveOrganizationManagedPostgresqlCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationManagedPostgresqlCrd(
                        organizationId, instanceId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlCrdSpecResponse>
            exchangeRetrieveOrganizationManagedPostgresqlCrd(
                    final UUID organizationId,
                    final UUID instanceId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlCrdSpecResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     */
    public void deleteOrganizationManagedPostgresqlCrd(
            final UUID organizationId, final UUID instanceId) {
        deleteOrganizationManagedPostgresqlCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationManagedPostgresqlCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationManagedPostgresqlCrd(organizationId, instanceId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationManagedPostgresqlCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchManagedPostgresqlCrdRequestBody the request body
     */
    public void updateOrganizationManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody) {
        updateOrganizationManagedPostgresqlCrd(
                organizationId,
                instanceId,
                patchManagedPostgresqlCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchManagedPostgresqlCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateOrganizationManagedPostgresqlCrd(
                        organizationId,
                        instanceId,
                        patchManagedPostgresqlCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOrganizationManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(patchManagedPostgresqlCrdRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchManagedPostgresqlCrdRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public EventStream<SseEvent> listOrganizationManagedPostgresqlLogs(
            final UUID organizationId, final UUID instanceId) {
        return listOrganizationManagedPostgresqlLogs(
                organizationId,
                instanceId,
                ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public EventStream<SseEvent> listOrganizationManagedPostgresqlLogs(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions options) {
        return listOrganizationManagedPostgresqlLogs(
                organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listOrganizationManagedPostgresqlLogs(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listOrganizationManagedPostgresqlLogs(
                organizationId,
                instanceId,
                ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listOrganizationManagedPostgresqlLogs(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationManagedPostgresqlLogs(
                        organizationId, instanceId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EventStream<SseEvent>>
            exchangeListOrganizationManagedPostgresqlLogs(
                    final UUID organizationId,
                    final UUID instanceId,
                    final ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("logs");
        Long value1 = options.tailLines().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("tail_lines", Utils.serializeQueryParam(value1));
        }
        Boolean value2 = options.follow().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("follow", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404", "500")
                .options(requestOptions)
                .returningEvents();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ManagedPostgresqlResponse>>
                listOrganizationHarborManagedPostgresqls(
                        final UUID organizationId, final UUID harborId) {
            return listOrganizationHarborManagedPostgresqls(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ManagedPostgresqlResponse>>
                listOrganizationHarborManagedPostgresqls(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return ManagedPostgreSqLs.this
                    .exchangeListOrganizationHarborManagedPostgresqls(
                            organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createManagedPostgresqlCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlResponse> createManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody) {
            return createManagedPostgresqlCrd(
                    organizationId,
                    harborId,
                    createManagedPostgresqlCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createManagedPostgresqlCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlResponse> createManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqLs.this
                    .exchangeCreateManagedPostgresqlCrd(
                            organizationId,
                            harborId,
                            createManagedPostgresqlCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlResponse> retrieveOrganizationManagedPostgresql(
                final UUID organizationId, final UUID instanceId) {
            return retrieveOrganizationManagedPostgresql(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlResponse> retrieveOrganizationManagedPostgresql(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqLs.this
                    .exchangeRetrieveOrganizationManagedPostgresql(
                            organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlCrdSpecResponse>
                retrieveOrganizationManagedPostgresqlCrd(
                        final UUID organizationId, final UUID instanceId) {
            return retrieveOrganizationManagedPostgresqlCrd(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlCrdSpecResponse>
                retrieveOrganizationManagedPostgresqlCrd(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return ManagedPostgreSqLs.this
                    .exchangeRetrieveOrganizationManagedPostgresqlCrd(
                            organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationManagedPostgresqlCrd(
                final UUID organizationId, final UUID instanceId) {
            return deleteOrganizationManagedPostgresqlCrd(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqLs.this
                    .exchangeDeleteOrganizationManagedPostgresqlCrd(
                            organizationId, instanceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchManagedPostgresqlCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody) {
            return updateOrganizationManagedPostgresqlCrd(
                    organizationId,
                    instanceId,
                    patchManagedPostgresqlCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchManagedPostgresqlCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqLs.this
                    .exchangeUpdateOrganizationManagedPostgresqlCrd(
                            organizationId,
                            instanceId,
                            patchManagedPostgresqlCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listOrganizationManagedPostgresqlLogs(
                final UUID organizationId, final UUID instanceId) {
            return listOrganizationManagedPostgresqlLogs(
                    organizationId,
                    instanceId,
                    ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listOrganizationManagedPostgresqlLogs(
                final UUID organizationId,
                final UUID instanceId,
                final ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions options) {
            return listOrganizationManagedPostgresqlLogs(
                    organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listOrganizationManagedPostgresqlLogs(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listOrganizationManagedPostgresqlLogs(
                    organizationId,
                    instanceId,
                    ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listOrganizationManagedPostgresqlLogs(
                final UUID organizationId,
                final UUID instanceId,
                final ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions options,
                final RequestOptions requestOptions) {
            return ManagedPostgreSqLs.this
                    .exchangeListOrganizationManagedPostgresqlLogs(
                            organizationId, instanceId, options, requestOptions)
                    .sendRaw();
        }
    }
}
