// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.Page;
import cloud.hyperfluid.Paginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreatePipelineRequestV2;
import cloud.hyperfluid.models.CreateRefRequest;
import cloud.hyperfluid.models.GetRunResponse;
import cloud.hyperfluid.models.ListRunsResponse;
import cloud.hyperfluid.models.LogLevel;
import cloud.hyperfluid.models.LogStream;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.PipelineDetailResponse;
import cloud.hyperfluid.models.PipelineResponseData;
import cloud.hyperfluid.models.PipelineStats;
import cloud.hyperfluid.models.PipelineStatusFilter;
import cloud.hyperfluid.models.PipelinesPage;
import cloud.hyperfluid.models.PipelinesStats;
import cloud.hyperfluid.models.Ref;
import cloud.hyperfluid.models.RefStatus;
import cloud.hyperfluid.models.RefreshCredentialsSummary;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.SearchMode;
import cloud.hyperfluid.models.TestImapConnectionRequest;
import cloud.hyperfluid.models.TestImapConnectionResponse;
import cloud.hyperfluid.models.UpdatePipelineConfigRequest;
import cloud.hyperfluid.models.UpdatePipelineRequest;
import cloud.hyperfluid.models.UpdateRefRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code pipelines} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Pipelines {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Pipelines(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public PipelinesPage list(final UUID organizationId) {
        return list(organizationId, PipelinesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PipelinesPage list(final UUID organizationId, final PipelinesListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelinesPage list(final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, PipelinesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelinesPage list(
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PipelinesPage> exchangeList(
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("pipelines");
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
        PipelineStatusFilter value4 = options.status().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("status", Utils.serializeQueryParam(value4));
        }
        UUID value5 = options.harborId().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("harbor_id", Utils.serializeQueryParam(value5));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(PipelinesPage.class);
    }

    /**
     * Iterates over every item of {@link #list}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public Paginator<PipelineResponseData> listIter(final UUID organizationId) {
        return listIter(organizationId, PipelinesListOptions.none(), RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #list}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public Paginator<PipelineResponseData> listIter(
            final UUID organizationId, final PipelinesListOptions options) {
        return listIter(organizationId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #list}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public Paginator<PipelineResponseData> listIter(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listIter(organizationId, PipelinesListOptions.none(), requestOptions);
    }

    /**
     * Iterates over every item of {@link #list}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public Paginator<PipelineResponseData> listIter(
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(() -> pageOfList(organizationId, options, requestOptions));
    }

    private Page<PipelineResponseData> pageOfList(
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        PipelinesPage response = list(organizationId, options, requestOptions);
        List<PipelineResponseData> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.page().orElse(0L));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfList(
                                        organizationId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<PipelineResponseData> itemsOfList(PipelinesPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(PipelinesPage response, List<PipelineResponseData> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public PipelinesStats getPipelinesStats(final UUID organizationId) {
        return getPipelinesStats(
                organizationId, PipelinesGetPipelinesStatsOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PipelinesStats getPipelinesStats(
            final UUID organizationId, final PipelinesGetPipelinesStatsOptions options) {
        return getPipelinesStats(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelinesStats getPipelinesStats(
            final UUID organizationId, final RequestOptions requestOptions) {
        return getPipelinesStats(
                organizationId, PipelinesGetPipelinesStatsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelinesStats getPipelinesStats(
            final UUID organizationId,
            final PipelinesGetPipelinesStatsOptions options,
            final RequestOptions requestOptions) {
        return exchangeGetPipelinesStats(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PipelinesStats> exchangeGetPipelinesStats(
            final UUID organizationId,
            final PipelinesGetPipelinesStatsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("pipelines/stats");
        UUID value1 = options.harborId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("harbor_id", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(PipelinesStats.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testImapConnectionRequest the request body
     * @return the response body
     */
    public TestImapConnectionResponse testImapConnection(
            final UUID organizationId, final TestImapConnectionRequest testImapConnectionRequest) {
        return testImapConnection(organizationId, testImapConnectionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testImapConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TestImapConnectionResponse testImapConnection(
            final UUID organizationId,
            final TestImapConnectionRequest testImapConnectionRequest,
            final RequestOptions requestOptions) {
        return exchangeTestImapConnection(organizationId, testImapConnectionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<TestImapConnectionResponse> exchangeTestImapConnection(
            final UUID organizationId,
            final TestImapConnectionRequest testImapConnectionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(testImapConnectionRequest, "body");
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
                        .addPathSegments("pipelines/test-imap-connection")
                        .build();
        return client.call("POST", url)
                .json(testImapConnectionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(TestImapConnectionResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body
     */
    public PipelineDetailResponse retrieve(final UUID organizationId, final UUID pipelineId) {
        return retrieve(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelineDetailResponse retrieve(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PipelineDetailResponse> exchangeRetrieve(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(PipelineDetailResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID pipelineId) {
        delete(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param updatePipelineRequest the request body
     */
    public void update(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineRequest updatePipelineRequest) {
        update(organizationId, pipelineId, updatePipelineRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param updatePipelineRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void update(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineRequest updatePipelineRequest,
            final RequestOptions requestOptions) {
        exchangeUpdate(organizationId, pipelineId, updatePipelineRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdate(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineRequest updatePipelineRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
        Objects.requireNonNull(updatePipelineRequest, "body");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updatePipelineRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Update a SharePoint or GDrive connector's settings - site/library/folder,
     * service-account/tenant credential, destination bucket/prefix, schedule - without recreating
     * the pipeline. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for what stays
     * fixed (name, harbor, extraction) and why.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param updatePipelineConfigRequest the request body
     */
    public void updateConfig(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineConfigRequest updatePipelineConfigRequest) {
        updateConfig(
                organizationId, pipelineId, updatePipelineConfigRequest, RequestOptions.none());
    }

    /**
     * Update a SharePoint or GDrive connector's settings - site/library/folder,
     * service-account/tenant credential, destination bucket/prefix, schedule - without recreating
     * the pipeline. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for what stays
     * fixed (name, harbor, extraction) and why.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param updatePipelineConfigRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateConfig(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineConfigRequest updatePipelineConfigRequest,
            final RequestOptions requestOptions) {
        exchangeUpdateConfig(
                        organizationId, pipelineId, updatePipelineConfigRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateConfig(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineConfigRequest updatePipelineConfigRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
        Objects.requireNonNull(updatePipelineConfigRequest, "body");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("config")
                        .build();
        return client.call("PUT", url)
                .json(updatePipelineConfigRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Re-resolves S3 credentials for every S3 connection in the pipeline CRD and patches the CRD
     * <code>spec.pipelineConfig.raw</code>. Intended to be called after an org has migrated off a
     * legacy DataDock to the shared per-Org RGW (#2228) so scheduled pipeline runs pick up the new
     * credentials without operator recreating the pipeline.
     *
     * <p>Returns: - <code>200</code> with the per-connection backing sources on success - <code>404
     * </code> if neither the DB row nor the CRD for the pipeline exists - <code>409</code> if the
     * pipeline currently has a run in <code>Running</code> status — swapping creds out from under a
     * running task would corrupt the in-flight transfer
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body
     */
    public RefreshCredentialsSummary refreshCredentials(
            final UUID organizationId, final UUID pipelineId) {
        return refreshCredentials(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * Re-resolves S3 credentials for every S3 connection in the pipeline CRD and patches the CRD
     * <code>spec.pipelineConfig.raw</code>. Intended to be called after an org has migrated off a
     * legacy DataDock to the shared per-Org RGW (#2228) so scheduled pipeline runs pick up the new
     * credentials without operator recreating the pipeline.
     *
     * <p>Returns: - <code>200</code> with the per-connection backing sources on success - <code>404
     * </code> if neither the DB row nor the CRD for the pipeline exists - <code>409</code> if the
     * pipeline currently has a run in <code>Running</code> status — swapping creds out from under a
     * running task would corrupt the in-flight transfer
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RefreshCredentialsSummary refreshCredentials(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return exchangeRefreshCredentials(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RefreshCredentialsSummary> exchangeRefreshCredentials(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("refresh-credentials")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(RefreshCredentialsSummary.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body
     */
    public String countPipelineRefs(final UUID organizationId, final UUID pipelineId) {
        return countPipelineRefs(
                organizationId,
                pipelineId,
                PipelinesCountPipelineRefsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public String countPipelineRefs(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesCountPipelineRefsOptions options) {
        return countPipelineRefs(organizationId, pipelineId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String countPipelineRefs(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return countPipelineRefs(
                organizationId,
                pipelineId,
                PipelinesCountPipelineRefsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String countPipelineRefs(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesCountPipelineRefsOptions options,
            final RequestOptions requestOptions) {
        return exchangeCountPipelineRefs(organizationId, pipelineId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeCountPipelineRefs(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesCountPipelineRefsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("refs");
        RefStatus value1 = options.status().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("status", Utils.serializeQueryParam(value1));
        }
        String value2 = options.key().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("key", value2);
        }
        Boolean value3 = options.locked().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("locked", Utils.serializeQueryParam(value3));
        }
        OffsetDateTime value4 = options.updatedAtBefore().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("updated_at_before", Utils.serializeQueryParam(value4));
        }
        OffsetDateTime value5 = options.updatedAtAfter().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("updated_at_after", Utils.serializeQueryParam(value5));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningText();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     */
    public void resume(final UUID organizationId, final UUID pipelineId) {
        resume(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void resume(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        exchangeResume(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeResume(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("resume")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body
     */
    public ListRunsResponse listRuns(final UUID organizationId, final UUID pipelineId) {
        return listRuns(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListRunsResponse listRuns(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return exchangeListRuns(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListRunsResponse> exchangeListRuns(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("runs")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(ListRunsResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public GetRunResponse retrieveRun(
            final UUID organizationId, final UUID pipelineId, final UUID runId) {
        return retrieveRun(organizationId, pipelineId, runId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public GetRunResponse retrieveRun(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveRun(organizationId, pipelineId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<GetRunResponse> exchangeRetrieveRun(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
        Objects.requireNonNull(runId, "run_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(GetRunResponse.class);
    }

    /**
     * List the logs of one pipeline run, newest first.
     *
     * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly one
     * pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream</code> and
     * <code>limit</code> all apply. The query window defaults to the run's own span, so no <code>
     * range</code> or <code>start</code>/<code>end</code> is needed to read an old run; supplying
     * both <code>start</code> and <code>end</code> overrides it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listRunLogs(
            final UUID organizationId, final UUID pipelineId, final UUID runId) {
        return listRunLogs(
                organizationId,
                pipelineId,
                runId,
                PipelinesListRunLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * List the logs of one pipeline run, newest first.
     *
     * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly one
     * pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream</code> and
     * <code>limit</code> all apply. The query window defaults to the run's own span, so no <code>
     * range</code> or <code>start</code>/<code>end</code> is needed to read an old run; supplying
     * both <code>start</code> and <code>end</code> overrides it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listRunLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesListRunLogsOptions options) {
        return listRunLogs(organizationId, pipelineId, runId, options, RequestOptions.none());
    }

    /**
     * List the logs of one pipeline run, newest first.
     *
     * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly one
     * pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream</code> and
     * <code>limit</code> all apply. The query window defaults to the run's own span, so no <code>
     * range</code> or <code>start</code>/<code>end</code> is needed to read an old run; supplying
     * both <code>start</code> and <code>end</code> overrides it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listRunLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return listRunLogs(
                organizationId,
                pipelineId,
                runId,
                PipelinesListRunLogsOptions.none(),
                requestOptions);
    }

    /**
     * List the logs of one pipeline run, newest first.
     *
     * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly one
     * pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream</code> and
     * <code>limit</code> all apply. The query window defaults to the run's own span, so no <code>
     * range</code> or <code>start</code>/<code>end</code> is needed to read an old run; supplying
     * both <code>start</code> and <code>end</code> overrides it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listRunLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesListRunLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListRunLogs(organizationId, pipelineId, runId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListRunLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesListRunLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
        Objects.requireNonNull(runId, "run_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("logs");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        String value2 = options.search().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("search", value2);
        }
        SearchMode value3 = options.searchMode().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search_mode", Utils.serializeQueryParam(value3));
        }
        String value4 = options.pod().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("pod", value4);
        }
        String value5 = options.container().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("container", value5);
        }
        LogStream value6 = options.stream().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("stream", Utils.serializeQueryParam(value6));
        }
        LogLevel value7 = options.level().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("level", Utils.serializeQueryParam(value7));
        }
        Long value8 = options.start().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("start", Utils.serializeQueryParam(value8));
        }
        Long value9 = options.end().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("end", Utils.serializeQueryParam(value9));
        }
        Integer value10 = options.limit().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value10));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body
     */
    public PipelineStats getPipelineStats(final UUID organizationId, final UUID pipelineId) {
        return getPipelineStats(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelineStats getPipelineStats(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return exchangeGetPipelineStats(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PipelineStats> exchangeGetPipelineStats(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("stats")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(PipelineStats.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     */
    public void suspend(final UUID organizationId, final UUID pipelineId) {
        suspend(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void suspend(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        exchangeSuspend(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeSuspend(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("suspend")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     */
    public void trigger(final UUID organizationId, final UUID pipelineId) {
        trigger(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void trigger(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        exchangeTrigger(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeTrigger(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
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
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("trigger")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/refs/list}.
     *
     * @return the response body
     */
    public List<Ref> listRefsList() {
        return listRefsList(PipelinesListRefsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/refs/list}.
     *
     * @param options the optional parameters
     * @return the response body
     */
    public List<Ref> listRefsList(final PipelinesListRefsListOptions options) {
        return listRefsList(options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/refs/list}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Ref> listRefsList(final RequestOptions requestOptions) {
        return listRefsList(PipelinesListRefsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/refs/list}.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Ref> listRefsList(
            final PipelinesListRefsListOptions options, final RequestOptions requestOptions) {
        return exchangeListRefsList(options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Ref>> exchangeListRefsList(
            final PipelinesListRefsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v1/refs/list");
        UUID value1 = options.pipelineId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("pipeline_id", Utils.serializeQueryParam(value1));
        }
        String value2 = options.pipelineChecksum().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("pipeline_checksum", value2);
        }
        RefStatus value3 = options.status().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("status", Utils.serializeQueryParam(value3));
        }
        String value4 = options.key().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("key", value4);
        }
        OffsetDateTime value5 = options.updatedAtBefore().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("updated_at_before", Utils.serializeQueryParam(value5));
        }
        OffsetDateTime value6 = options.updatedAtAfter().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("updated_at_after", Utils.serializeQueryParam(value6));
        }
        Boolean value7 = options.lock().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("lock", Utils.serializeQueryParam(value7));
        }
        UUID value8 = options.lockedBy().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("locked_by", Utils.serializeQueryParam(value8));
        }
        Long value9 = options.limit().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value9));
        }
        Long value10 = options.offset().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value10));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<Ref>>() {});
    }

    /**
     * Registers refs in bulk, each with the status its entry names (absent means <code>pending
     * </code>).
     *
     * <p>Insert-only: a <code>(pipeline_id, pipeline_checksum, key)</code> that already exists
     * keeps the status it has and is NOT returned, so the reply is the rows actually created and a
     * <code>200 []</code> means every key was already there. This route cannot promote an existing
     * ref.
     *
     * <p>On the external router the batch must name exactly one pipeline and must not be empty —
     * that is the resource the request is authorized against — and a body that breaks either rule
     * answers 422 without reaching the authorization decision.
     *
     * @param createRefRequest the request body
     * @return the response body
     */
    public List<Ref> createManyRefs(final List<CreateRefRequest> createRefRequest) {
        return createManyRefs(createRefRequest, RequestOptions.none());
    }

    /**
     * Registers refs in bulk, each with the status its entry names (absent means <code>pending
     * </code>).
     *
     * <p>Insert-only: a <code>(pipeline_id, pipeline_checksum, key)</code> that already exists
     * keeps the status it has and is NOT returned, so the reply is the rows actually created and a
     * <code>200 []</code> means every key was already there. This route cannot promote an existing
     * ref.
     *
     * <p>On the external router the batch must name exactly one pipeline and must not be empty —
     * that is the resource the request is authorized against — and a body that breaks either rule
     * answers 422 without reaching the authorization decision.
     *
     * @param createRefRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Ref> createManyRefs(
            final List<CreateRefRequest> createRefRequest, final RequestOptions requestOptions) {
        return exchangeCreateManyRefs(createRefRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Ref>> exchangeCreateManyRefs(
            final List<CreateRefRequest> createRefRequest, final RequestOptions requestOptions) {
        Objects.requireNonNull(createRefRequest, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/refs/many").build();
        return client.call("POST", url)
                .json(createRefRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "422", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<Ref>>() {});
    }

    /**
     * {@code PUT /api/v1/refs/{key}}.
     *
     * @param key the {@code key} path parameter
     * @param updateRefRequest the request body
     * @return the response body
     */
    public Ref updateRef(final String key, final UpdateRefRequest updateRefRequest) {
        return updateRef(key, updateRefRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/refs/{key}}.
     *
     * @param key the {@code key} path parameter
     * @param updateRefRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Ref updateRef(
            final String key,
            final UpdateRefRequest updateRefRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateRef(key, updateRefRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Ref> exchangeUpdateRef(
            final String key,
            final UpdateRefRequest updateRefRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(updateRefRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/refs")
                        .addPathSegment(Utils.pathSegment("key", key))
                        .build();
        return client.call("PUT", url)
                .json(updateRefRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(Ref.class);
    }

    /**
     * Creates a pipeline CRD using the new V2 API with discriminated union
     *
     * @param createPipelineRequestV2 the request body
     * @return the response body
     */
    public PipelineResponseData create(final CreatePipelineRequestV2 createPipelineRequestV2) {
        return create(createPipelineRequestV2, RequestOptions.none());
    }

    /**
     * Creates a pipeline CRD using the new V2 API with discriminated union
     *
     * @param createPipelineRequestV2 the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelineResponseData create(
            final CreatePipelineRequestV2 createPipelineRequestV2,
            final RequestOptions requestOptions) {
        return exchangeCreate(createPipelineRequestV2, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PipelineResponseData> exchangeCreate(
            final CreatePipelineRequestV2 createPipelineRequestV2,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createPipelineRequestV2, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/pipelines").build();
        return client.call("POST", url)
                .json(createPipelineRequestV2)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(PipelineResponseData.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesPage> list(final UUID organizationId) {
            return list(organizationId, PipelinesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesPage> list(
                final UUID organizationId, final PipelinesListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesPage> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, PipelinesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesPage> list(
                final UUID organizationId,
                final PipelinesListOptions options,
                final RequestOptions requestOptions) {
            return Pipelines.this.exchangeList(organizationId, options, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesStats> getPipelinesStats(final UUID organizationId) {
            return getPipelinesStats(
                    organizationId,
                    PipelinesGetPipelinesStatsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesStats> getPipelinesStats(
                final UUID organizationId, final PipelinesGetPipelinesStatsOptions options) {
            return getPipelinesStats(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesStats> getPipelinesStats(
                final UUID organizationId, final RequestOptions requestOptions) {
            return getPipelinesStats(
                    organizationId, PipelinesGetPipelinesStatsOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesStats> getPipelinesStats(
                final UUID organizationId,
                final PipelinesGetPipelinesStatsOptions options,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeGetPipelinesStats(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testImapConnectionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<TestImapConnectionResponse> testImapConnection(
                final UUID organizationId,
                final TestImapConnectionRequest testImapConnectionRequest) {
            return testImapConnection(
                    organizationId, testImapConnectionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testImapConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TestImapConnectionResponse> testImapConnection(
                final UUID organizationId,
                final TestImapConnectionRequest testImapConnectionRequest,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeTestImapConnection(
                            organizationId, testImapConnectionRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PipelineDetailResponse> retrieve(
                final UUID organizationId, final UUID pipelineId) {
            return retrieve(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelineDetailResponse> retrieve(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeRetrieve(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID pipelineId) {
            return delete(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeDelete(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param updatePipelineRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID pipelineId,
                final UpdatePipelineRequest updatePipelineRequest) {
            return update(organizationId, pipelineId, updatePipelineRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param updatePipelineRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID pipelineId,
                final UpdatePipelineRequest updatePipelineRequest,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeUpdate(
                            organizationId, pipelineId, updatePipelineRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Update a SharePoint or GDrive connector's settings - site/library/folder,
         * service-account/tenant credential, destination bucket/prefix, schedule - without
         * recreating the pipeline. See <code>UpdatePipelineConfigRequest</code>'s own doc comment
         * for what stays fixed (name, harbor, extraction) and why.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param updatePipelineConfigRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateConfig(
                final UUID organizationId,
                final UUID pipelineId,
                final UpdatePipelineConfigRequest updatePipelineConfigRequest) {
            return updateConfig(
                    organizationId, pipelineId, updatePipelineConfigRequest, RequestOptions.none());
        }

        /**
         * Update a SharePoint or GDrive connector's settings - site/library/folder,
         * service-account/tenant credential, destination bucket/prefix, schedule - without
         * recreating the pipeline. See <code>UpdatePipelineConfigRequest</code>'s own doc comment
         * for what stays fixed (name, harbor, extraction) and why.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param updatePipelineConfigRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateConfig(
                final UUID organizationId,
                final UUID pipelineId,
                final UpdatePipelineConfigRequest updatePipelineConfigRequest,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeUpdateConfig(
                            organizationId, pipelineId, updatePipelineConfigRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Re-resolves S3 credentials for every S3 connection in the pipeline CRD and patches the
         * CRD <code>spec.pipelineConfig.raw</code>. Intended to be called after an org has migrated
         * off a legacy DataDock to the shared per-Org RGW (#2228) so scheduled pipeline runs pick
         * up the new credentials without operator recreating the pipeline.
         *
         * <p>Returns: - <code>200</code> with the per-connection backing sources on success -
         * <code>404</code> if neither the DB row nor the CRD for the pipeline exists - <code>409
         * </code> if the pipeline currently has a run in <code>Running</code> status — swapping
         * creds out from under a running task would corrupt the in-flight transfer
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RefreshCredentialsSummary> refreshCredentials(
                final UUID organizationId, final UUID pipelineId) {
            return refreshCredentials(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * Re-resolves S3 credentials for every S3 connection in the pipeline CRD and patches the
         * CRD <code>spec.pipelineConfig.raw</code>. Intended to be called after an org has migrated
         * off a legacy DataDock to the shared per-Org RGW (#2228) so scheduled pipeline runs pick
         * up the new credentials without operator recreating the pipeline.
         *
         * <p>Returns: - <code>200</code> with the per-connection backing sources on success -
         * <code>404</code> if neither the DB row nor the CRD for the pipeline exists - <code>409
         * </code> if the pipeline currently has a run in <code>Running</code> status — swapping
         * creds out from under a running task would corrupt the in-flight transfer
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RefreshCredentialsSummary> refreshCredentials(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeRefreshCredentials(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<String> countPipelineRefs(
                final UUID organizationId, final UUID pipelineId) {
            return countPipelineRefs(
                    organizationId,
                    pipelineId,
                    PipelinesCountPipelineRefsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<String> countPipelineRefs(
                final UUID organizationId,
                final UUID pipelineId,
                final PipelinesCountPipelineRefsOptions options) {
            return countPipelineRefs(organizationId, pipelineId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> countPipelineRefs(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return countPipelineRefs(
                    organizationId,
                    pipelineId,
                    PipelinesCountPipelineRefsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> countPipelineRefs(
                final UUID organizationId,
                final UUID pipelineId,
                final PipelinesCountPipelineRefsOptions options,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeCountPipelineRefs(organizationId, pipelineId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> resume(final UUID organizationId, final UUID pipelineId) {
            return resume(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> resume(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeResume(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListRunsResponse> listRuns(
                final UUID organizationId, final UUID pipelineId) {
            return listRuns(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListRunsResponse> listRuns(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeListRuns(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<GetRunResponse> retrieveRun(
                final UUID organizationId, final UUID pipelineId, final UUID runId) {
            return retrieveRun(organizationId, pipelineId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<GetRunResponse> retrieveRun(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeRetrieveRun(organizationId, pipelineId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * List the logs of one pipeline run, newest first.
         *
         * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
         * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly
         * one pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream
         * </code> and <code>limit</code> all apply. The query window defaults to the run's own
         * span, so no <code>range</code> or <code>start</code>/<code>end</code> is needed to read
         * an old run; supplying both <code>start</code> and <code>end</code> overrides it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listRunLogs(
                final UUID organizationId, final UUID pipelineId, final UUID runId) {
            return listRunLogs(
                    organizationId,
                    pipelineId,
                    runId,
                    PipelinesListRunLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List the logs of one pipeline run, newest first.
         *
         * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
         * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly
         * one pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream
         * </code> and <code>limit</code> all apply. The query window defaults to the run's own
         * span, so no <code>range</code> or <code>start</code>/<code>end</code> is needed to read
         * an old run; supplying both <code>start</code> and <code>end</code> overrides it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listRunLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final PipelinesListRunLogsOptions options) {
            return listRunLogs(organizationId, pipelineId, runId, options, RequestOptions.none());
        }

        /**
         * List the logs of one pipeline run, newest first.
         *
         * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
         * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly
         * one pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream
         * </code> and <code>limit</code> all apply. The query window defaults to the run's own
         * span, so no <code>range</code> or <code>start</code>/<code>end</code> is needed to read
         * an old run; supplying both <code>start</code> and <code>end</code> overrides it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listRunLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return listRunLogs(
                    organizationId,
                    pipelineId,
                    runId,
                    PipelinesListRunLogsOptions.none(),
                    requestOptions);
        }

        /**
         * List the logs of one pipeline run, newest first.
         *
         * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
         * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly
         * one pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream
         * </code> and <code>limit</code> all apply. The query window defaults to the run's own
         * span, so no <code>range</code> or <code>start</code>/<code>end</code> is needed to read
         * an old run; supplying both <code>start</code> and <code>end</code> overrides it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listRunLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final PipelinesListRunLogsOptions options,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeListRunLogs(organizationId, pipelineId, runId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PipelineStats> getPipelineStats(
                final UUID organizationId, final UUID pipelineId) {
            return getPipelineStats(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelineStats> getPipelineStats(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeGetPipelineStats(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> suspend(final UUID organizationId, final UUID pipelineId) {
            return suspend(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> suspend(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeSuspend(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> trigger(final UUID organizationId, final UUID pipelineId) {
            return trigger(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> trigger(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeTrigger(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/refs/list}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<Ref>> listRefsList() {
            return listRefsList(PipelinesListRefsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/refs/list}.
         *
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<Ref>> listRefsList(final PipelinesListRefsListOptions options) {
            return listRefsList(options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/refs/list}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Ref>> listRefsList(final RequestOptions requestOptions) {
            return listRefsList(PipelinesListRefsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/refs/list}.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Ref>> listRefsList(
                final PipelinesListRefsListOptions options, final RequestOptions requestOptions) {
            return Pipelines.this.exchangeListRefsList(options, requestOptions).sendRaw();
        }

        /**
         * Registers refs in bulk, each with the status its entry names (absent means <code>pending
         * </code>).
         *
         * <p>Insert-only: a <code>(pipeline_id, pipeline_checksum, key)</code> that already exists
         * keeps the status it has and is NOT returned, so the reply is the rows actually created
         * and a <code>200 []</code> means every key was already there. This route cannot promote an
         * existing ref.
         *
         * <p>On the external router the batch must name exactly one pipeline and must not be empty
         * — that is the resource the request is authorized against — and a body that breaks either
         * rule answers 422 without reaching the authorization decision.
         *
         * @param createRefRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<List<Ref>> createManyRefs(
                final List<CreateRefRequest> createRefRequest) {
            return createManyRefs(createRefRequest, RequestOptions.none());
        }

        /**
         * Registers refs in bulk, each with the status its entry names (absent means <code>pending
         * </code>).
         *
         * <p>Insert-only: a <code>(pipeline_id, pipeline_checksum, key)</code> that already exists
         * keeps the status it has and is NOT returned, so the reply is the rows actually created
         * and a <code>200 []</code> means every key was already there. This route cannot promote an
         * existing ref.
         *
         * <p>On the external router the batch must name exactly one pipeline and must not be empty
         * — that is the resource the request is authorized against — and a body that breaks either
         * rule answers 422 without reaching the authorization decision.
         *
         * @param createRefRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Ref>> createManyRefs(
                final List<CreateRefRequest> createRefRequest,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeCreateManyRefs(createRefRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/refs/{key}}.
         *
         * @param key the {@code key} path parameter
         * @param updateRefRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Ref> updateRef(
                final String key, final UpdateRefRequest updateRefRequest) {
            return updateRef(key, updateRefRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/refs/{key}}.
         *
         * @param key the {@code key} path parameter
         * @param updateRefRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Ref> updateRef(
                final String key,
                final UpdateRefRequest updateRefRequest,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeUpdateRef(key, updateRefRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Creates a pipeline CRD using the new V2 API with discriminated union
         *
         * @param createPipelineRequestV2 the request body
         * @return the status, headers and body
         */
        public ApiResponse<PipelineResponseData> create(
                final CreatePipelineRequestV2 createPipelineRequestV2) {
            return create(createPipelineRequestV2, RequestOptions.none());
        }

        /**
         * Creates a pipeline CRD using the new V2 API with discriminated union
         *
         * @param createPipelineRequestV2 the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelineResponseData> create(
                final CreatePipelineRequestV2 createPipelineRequestV2,
                final RequestOptions requestOptions) {
            return Pipelines.this.exchangeCreate(createPipelineRequestV2, requestOptions).sendRaw();
        }
    }
}
