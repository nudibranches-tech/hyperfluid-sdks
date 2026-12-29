// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CountRefRequest;
import cloud.hyperfluid.models.CreatePipelineRequestV2;
import cloud.hyperfluid.models.CreateRefRequest;
import cloud.hyperfluid.models.PipelineDetailResponse;
import cloud.hyperfluid.models.PipelineEditableConfig;
import cloud.hyperfluid.models.PipelineResponseData;
import cloud.hyperfluid.models.PipelineSort;
import cloud.hyperfluid.models.PipelineStatusFilter;
import cloud.hyperfluid.models.PipelinesPage;
import cloud.hyperfluid.models.Ref;
import cloud.hyperfluid.models.RefStatus;
import cloud.hyperfluid.models.RefreshCredentialsSummary;
import cloud.hyperfluid.models.SetPipelineEgressRequest;
import cloud.hyperfluid.models.SetPipelineOffPeakRequest;
import cloud.hyperfluid.models.SortDir;
import cloud.hyperfluid.models.TestImapConnectionRequest;
import cloud.hyperfluid.models.TestImapConnectionResponse;
import cloud.hyperfluid.models.TestS3ConnectionRequest;
import cloud.hyperfluid.models.TestS3ConnectionResponse;
import cloud.hyperfluid.models.TriggerAt;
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

    private final PipelinesRuns runs;

    private final PipelinesStatsApi stats;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Pipelines(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.runs = new PipelinesRuns(client);

        this.stats = new PipelinesStatsApi(client);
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
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public PipelinesRuns runs() {
        return runs;
    }

    /**
     * The {@code stats} operations.
     *
     * @return the operations
     */
    public PipelinesStatsApi stats() {
        return stats;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public PipelinesListPage list(final UUID organizationId) {
        return list(organizationId, PipelinesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public PipelinesListPage list(final UUID organizationId, final PipelinesListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PipelinesListPage list(final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, PipelinesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PipelinesListPage list(
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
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
        String value4 = options.name().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("name", value4);
        }
        PipelineStatusFilter value5 = options.status().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("status", Utils.serializeQueryParam(value5));
        }
        UUID value6 = options.harborId().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("harbor_id", Utils.serializeQueryParam(value6));
        }
        PipelineSort value7 = options.sort().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value7));
        }
        SortDir value8 = options.dir().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value8));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(PipelinesPage.class);
    }

    private PipelinesListPage pageOfList(
            PipelinesPage response,
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        List<PipelineResponseData> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.page().orElse(0L));
        return new PipelinesListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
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
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testS3ConnectionRequest the request body
     * @return the response body
     */
    public TestS3ConnectionResponse testS3Connection(
            final UUID organizationId, final TestS3ConnectionRequest testS3ConnectionRequest) {
        return testS3Connection(organizationId, testS3ConnectionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testS3ConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TestS3ConnectionResponse testS3Connection(
            final UUID organizationId,
            final TestS3ConnectionRequest testS3ConnectionRequest,
            final RequestOptions requestOptions) {
        return exchangeTestS3Connection(organizationId, testS3ConnectionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<TestS3ConnectionResponse> exchangeTestS3Connection(
            final UUID organizationId,
            final TestS3ConnectionRequest testS3ConnectionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(testS3ConnectionRequest, "body");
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
                        .addPathSegments("pipelines/test-s3-connection")
                        .build();
        return client.call("POST", url)
                .json(testS3ConnectionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "422", "500")
                .options(requestOptions)
                .returning(TestS3ConnectionResponse.class);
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * The settings of a pipeline as its edit form reads them, rebuilt from its stored definition. A
     * key stored inline is never returned: its field is listed in <code>literal_credentials</code>,
     * and an edit leaving it blank keeps it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body
     */
    public PipelineEditableConfig retrieveConfig(final UUID organizationId, final UUID pipelineId) {
        return retrieveConfig(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * The settings of a pipeline as its edit form reads them, rebuilt from its stored definition. A
     * key stored inline is never returned: its field is listed in <code>literal_credentials</code>,
     * and an edit leaving it blank keeps it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelineEditableConfig retrieveConfig(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return exchangeRetrieveConfig(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PipelineEditableConfig> exchangeRetrieveConfig(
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
                        .addPathSegments("config")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(PipelineEditableConfig.class);
    }

    /**
     * Update a pipeline's settings without recreating it: every setting it was created with, or
     * only its schedule. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for what
     * stays fixed (name, environment, schedule kind).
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
     * Update a pipeline's settings without recreating it: every setting it was created with, or
     * only its schedule. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for what
     * stays fixed (name, environment, schedule kind).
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
                        "500",
                        "503",
                        "504")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Replace the egress lists attached to a pipeline, of any type. Allowed while a run is in
     * progress.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param setPipelineEgressRequest the request body
     */
    public void updateEgress(
            final UUID organizationId,
            final UUID pipelineId,
            final SetPipelineEgressRequest setPipelineEgressRequest) {
        updateEgress(organizationId, pipelineId, setPipelineEgressRequest, RequestOptions.none());
    }

    /**
     * Replace the egress lists attached to a pipeline, of any type. Allowed while a run is in
     * progress.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param setPipelineEgressRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateEgress(
            final UUID organizationId,
            final UUID pipelineId,
            final SetPipelineEgressRequest setPipelineEgressRequest,
            final RequestOptions requestOptions) {
        exchangeUpdateEgress(organizationId, pipelineId, setPipelineEgressRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateEgress(
            final UUID organizationId,
            final UUID pipelineId,
            final SetPipelineEgressRequest setPipelineEgressRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
        Objects.requireNonNull(setPipelineEgressRequest, "body");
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
                        .addPathSegments("egress")
                        .build();
        return client.call("PUT", url)
                .json(setPipelineEgressRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Restrict a pipeline to the platform's off-peak windows, or lift the restriction.
     *
     * <p>A separate route rather than a field of the pipeline PATCH: that body is applied as
     * stated, so an omitted field there means "automatic", and a client that only suspends a
     * pipeline must not clear this setting.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param setPipelineOffPeakRequest the request body
     */
    public void updateOffPeak(
            final UUID organizationId,
            final UUID pipelineId,
            final SetPipelineOffPeakRequest setPipelineOffPeakRequest) {
        updateOffPeak(organizationId, pipelineId, setPipelineOffPeakRequest, RequestOptions.none());
    }

    /**
     * Restrict a pipeline to the platform's off-peak windows, or lift the restriction.
     *
     * <p>A separate route rather than a field of the pipeline PATCH: that body is applied as
     * stated, so an omitted field there means "automatic", and a client that only suspends a
     * pipeline must not clear this setting.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param setPipelineOffPeakRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOffPeak(
            final UUID organizationId,
            final UUID pipelineId,
            final SetPipelineOffPeakRequest setPipelineOffPeakRequest,
            final RequestOptions requestOptions) {
        exchangeUpdateOffPeak(organizationId, pipelineId, setPipelineOffPeakRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOffPeak(
            final UUID organizationId,
            final UUID pipelineId,
            final SetPipelineOffPeakRequest setPipelineOffPeakRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
        Objects.requireNonNull(setPipelineOffPeakRequest, "body");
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
                        .addPathSegments("off-peak")
                        .build();
        return client.call("PUT", url)
                .json(setPipelineOffPeakRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Refresh the S3 credentials of every S3 connection of a pipeline. <code>409</code> while the
     * pipeline has a run in progress.
     *
     * <p>Call it when the storage credentials of the organization changed, so that the scheduled
     * runs use the new ones.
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
     * Refresh the S3 credentials of every S3 connection of a pipeline. <code>409</code> while the
     * pipeline has a run in progress.
     *
     * <p>Call it when the storage credentials of the organization changed, so that the scheduled
     * runs use the new ones.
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returningNothing();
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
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
        trigger(organizationId, pipelineId, PipelinesTriggerOptions.none(), RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param options the optional parameters
     */
    public void trigger(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesTriggerOptions options) {
        trigger(organizationId, pipelineId, options, RequestOptions.none());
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
        trigger(organizationId, pipelineId, PipelinesTriggerOptions.none(), requestOptions);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     */
    public void trigger(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesTriggerOptions options,
            final RequestOptions requestOptions) {
        exchangeTrigger(organizationId, pipelineId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeTrigger(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesTriggerOptions options,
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
                        .addPathSegments("trigger");
        TriggerAt value1 = options.at().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("at", Utils.serializeQueryParam(value1));
        }
        return client.call("POST", url.build())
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
     * {@code POST /api/v1/refs/count}.
     *
     * @param countRefRequest the request body
     * @return the response body
     */
    public String countRefs(final CountRefRequest countRefRequest) {
        return countRefs(countRefRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/refs/count}.
     *
     * @param countRefRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String countRefs(
            final CountRefRequest countRefRequest, final RequestOptions requestOptions) {
        return exchangeCountRefs(countRefRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeCountRefs(
            final CountRefRequest countRefRequest, final RequestOptions requestOptions) {
        Objects.requireNonNull(countRefRequest, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/refs/count").build();
        return client.call("POST", url)
                .json(countRefRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningText();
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
     * Create a pipeline. The configuration is a union discriminated by pipeline type.
     *
     * @param createPipelineRequestV2 the request body
     * @return the response body
     */
    public PipelineResponseData create(final CreatePipelineRequestV2 createPipelineRequestV2) {
        return create(createPipelineRequestV2, RequestOptions.none());
    }

    /**
     * Create a pipeline. The configuration is a union discriminated by pipeline type.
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
                        "500",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(PipelineResponseData.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public PipelinesRuns.WithRawResponse runs() {
            return Pipelines.this.runs.withRawResponse();
        }

        /**
         * The {@code stats} operations.
         *
         * @return the operations
         */
        public PipelinesStatsApi.WithRawResponse stats() {
            return Pipelines.this.stats.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<PipelinesListPage> list(final UUID organizationId) {
            return list(organizationId, PipelinesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<PipelinesListPage> list(
                final UUID organizationId, final PipelinesListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PipelinesListPage> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, PipelinesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PipelinesListPage> list(
                final UUID organizationId,
                final PipelinesListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<PipelinesPage> response =
                    exchangeList(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), organizationId, options, requestOptions));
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
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testS3ConnectionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<TestS3ConnectionResponse> testS3Connection(
                final UUID organizationId, final TestS3ConnectionRequest testS3ConnectionRequest) {
            return testS3Connection(organizationId, testS3ConnectionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testS3ConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TestS3ConnectionResponse> testS3Connection(
                final UUID organizationId,
                final TestS3ConnectionRequest testS3ConnectionRequest,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeTestS3Connection(
                            organizationId, testS3ConnectionRequest, requestOptions)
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
         * The settings of a pipeline as its edit form reads them, rebuilt from its stored
         * definition. A key stored inline is never returned: its field is listed in <code>
         * literal_credentials</code>, and an edit leaving it blank keeps it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PipelineEditableConfig> retrieveConfig(
                final UUID organizationId, final UUID pipelineId) {
            return retrieveConfig(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * The settings of a pipeline as its edit form reads them, rebuilt from its stored
         * definition. A key stored inline is never returned: its field is listed in <code>
         * literal_credentials</code>, and an edit leaving it blank keeps it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelineEditableConfig> retrieveConfig(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeRetrieveConfig(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }

        /**
         * Update a pipeline's settings without recreating it: every setting it was created with, or
         * only its schedule. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for
         * what stays fixed (name, environment, schedule kind).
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
         * Update a pipeline's settings without recreating it: every setting it was created with, or
         * only its schedule. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for
         * what stays fixed (name, environment, schedule kind).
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
         * Replace the egress lists attached to a pipeline, of any type. Allowed while a run is in
         * progress.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param setPipelineEgressRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateEgress(
                final UUID organizationId,
                final UUID pipelineId,
                final SetPipelineEgressRequest setPipelineEgressRequest) {
            return updateEgress(
                    organizationId, pipelineId, setPipelineEgressRequest, RequestOptions.none());
        }

        /**
         * Replace the egress lists attached to a pipeline, of any type. Allowed while a run is in
         * progress.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param setPipelineEgressRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateEgress(
                final UUID organizationId,
                final UUID pipelineId,
                final SetPipelineEgressRequest setPipelineEgressRequest,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeUpdateEgress(
                            organizationId, pipelineId, setPipelineEgressRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Restrict a pipeline to the platform's off-peak windows, or lift the restriction.
         *
         * <p>A separate route rather than a field of the pipeline PATCH: that body is applied as
         * stated, so an omitted field there means "automatic", and a client that only suspends a
         * pipeline must not clear this setting.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param setPipelineOffPeakRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOffPeak(
                final UUID organizationId,
                final UUID pipelineId,
                final SetPipelineOffPeakRequest setPipelineOffPeakRequest) {
            return updateOffPeak(
                    organizationId, pipelineId, setPipelineOffPeakRequest, RequestOptions.none());
        }

        /**
         * Restrict a pipeline to the platform's off-peak windows, or lift the restriction.
         *
         * <p>A separate route rather than a field of the pipeline PATCH: that body is applied as
         * stated, so an omitted field there means "automatic", and a client that only suspends a
         * pipeline must not clear this setting.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param setPipelineOffPeakRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOffPeak(
                final UUID organizationId,
                final UUID pipelineId,
                final SetPipelineOffPeakRequest setPipelineOffPeakRequest,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeUpdateOffPeak(
                            organizationId, pipelineId, setPipelineOffPeakRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Refresh the S3 credentials of every S3 connection of a pipeline. <code>409</code> while
         * the pipeline has a run in progress.
         *
         * <p>Call it when the storage credentials of the organization changed, so that the
         * scheduled runs use the new ones.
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
         * Refresh the S3 credentials of every S3 connection of a pipeline. <code>409</code> while
         * the pipeline has a run in progress.
         *
         * <p>Call it when the storage credentials of the organization changed, so that the
         * scheduled runs use the new ones.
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
            return trigger(
                    organizationId,
                    pipelineId,
                    PipelinesTriggerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Void> trigger(
                final UUID organizationId,
                final UUID pipelineId,
                final PipelinesTriggerOptions options) {
            return trigger(organizationId, pipelineId, options, RequestOptions.none());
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
            return trigger(
                    organizationId, pipelineId, PipelinesTriggerOptions.none(), requestOptions);
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> trigger(
                final UUID organizationId,
                final UUID pipelineId,
                final PipelinesTriggerOptions options,
                final RequestOptions requestOptions) {
            return Pipelines.this
                    .exchangeTrigger(organizationId, pipelineId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/refs/count}.
         *
         * @param countRefRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<String> countRefs(final CountRefRequest countRefRequest) {
            return countRefs(countRefRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/refs/count}.
         *
         * @param countRefRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> countRefs(
                final CountRefRequest countRefRequest, final RequestOptions requestOptions) {
            return Pipelines.this.exchangeCountRefs(countRefRequest, requestOptions).sendRaw();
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
         * Create a pipeline. The configuration is a union discriminated by pipeline type.
         *
         * @param createPipelineRequestV2 the request body
         * @return the status, headers and body
         */
        public ApiResponse<PipelineResponseData> create(
                final CreatePipelineRequestV2 createPipelineRequestV2) {
            return create(createPipelineRequestV2, RequestOptions.none());
        }

        /**
         * Create a pipeline. The configuration is a union discriminated by pipeline type.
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
