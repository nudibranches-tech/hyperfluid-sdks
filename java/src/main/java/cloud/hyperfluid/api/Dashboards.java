// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CopilotGenerateRequest;
import cloud.hyperfluid.models.CopilotGenerateResponse;
import cloud.hyperfluid.models.CreateDashboardRequest;
import cloud.hyperfluid.models.Dashboard;
import cloud.hyperfluid.models.DashboardSummary;
import cloud.hyperfluid.models.DashboardVersionSummary;
import cloud.hyperfluid.models.DuplicateDashboardRequest;
import cloud.hyperfluid.models.TransferDashboardRequest;
import cloud.hyperfluid.models.UpdateDashboardRequest;
import cloud.hyperfluid.models.WidgetHealth;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dashboards} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Dashboards {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Dashboards(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<DashboardSummary> list(final UUID harborId) {
        return list(harborId, DashboardsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<DashboardSummary> list(final UUID harborId, final DashboardsListOptions options) {
        return list(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DashboardSummary> list(final UUID harborId, final RequestOptions requestOptions) {
        return list(harborId, DashboardsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DashboardSummary> list(
            final UUID harborId,
            final DashboardsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DashboardSummary>> exchangeList(
            final UUID harborId,
            final DashboardsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards");
        UUID value1 = options.containerAppId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("container_app_id", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<DashboardSummary>>() {});
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createDashboardRequest the request body
     * @return the response body
     */
    public Dashboard create(
            final UUID harborId, final CreateDashboardRequest createDashboardRequest) {
        return create(harborId, createDashboardRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createDashboardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Dashboard create(
            final UUID harborId,
            final CreateDashboardRequest createDashboardRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(harborId, createDashboardRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Dashboard> exchangeCreate(
            final UUID harborId,
            final CreateDashboardRequest createDashboardRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createDashboardRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .build();
        return client.call("POST", url)
                .json(createDashboardRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(Dashboard.class);
    }

    /**
     * NL → widget spec. The schema grounding is fetched with the *author's* JWT (same trust
     * boundary as the SQL editor); proposals are validated SELECT-only before they ever reach the
     * client.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param copilotGenerateRequest the request body
     * @return the response body
     */
    public CopilotGenerateResponse copilot(
            final UUID harborId, final CopilotGenerateRequest copilotGenerateRequest) {
        return copilot(harborId, copilotGenerateRequest, RequestOptions.none());
    }

    /**
     * NL → widget spec. The schema grounding is fetched with the *author's* JWT (same trust
     * boundary as the SQL editor); proposals are validated SELECT-only before they ever reach the
     * client.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param copilotGenerateRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CopilotGenerateResponse copilot(
            final UUID harborId,
            final CopilotGenerateRequest copilotGenerateRequest,
            final RequestOptions requestOptions) {
        return exchangeCopilot(harborId, copilotGenerateRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CopilotGenerateResponse> exchangeCopilot(
            final UUID harborId,
            final CopilotGenerateRequest copilotGenerateRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(copilotGenerateRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards/copilot")
                        .build();
        return client.call("POST", url)
                .json(copilotGenerateRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(CopilotGenerateResponse.class);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/trash}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<DashboardSummary> listTrash(final UUID harborId) {
        return listTrash(harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/trash}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DashboardSummary> listTrash(
            final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListTrash(harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DashboardSummary>> exchangeListTrash(
            final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards/trash")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<DashboardSummary>>() {});
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body
     */
    public Dashboard retrieve(final UUID harborId, final UUID dashboardId) {
        return retrieve(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Dashboard retrieve(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return exchangeRetrieve(harborId, dashboardId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Dashboard> exchangeRetrieve(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Dashboard.class);
    }

    /**
     * {@code PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param updateDashboardRequest the request body
     * @return the response body
     */
    public Dashboard update(
            final UUID harborId,
            final UUID dashboardId,
            final UpdateDashboardRequest updateDashboardRequest) {
        return update(harborId, dashboardId, updateDashboardRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param updateDashboardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Dashboard update(
            final UUID harborId,
            final UUID dashboardId,
            final UpdateDashboardRequest updateDashboardRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(harborId, dashboardId, updateDashboardRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Dashboard> exchangeUpdate(
            final UUID harborId,
            final UUID dashboardId,
            final UpdateDashboardRequest updateDashboardRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        Objects.requireNonNull(updateDashboardRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(updateDashboardRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(Dashboard.class);
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     */
    public void delete(final UUID harborId, final UUID dashboardId) {
        delete(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        exchangeDelete(harborId, dashboardId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param duplicateDashboardRequest the request body
     * @return the response body
     */
    public Dashboard duplicate(
            final UUID harborId,
            final UUID dashboardId,
            final DuplicateDashboardRequest duplicateDashboardRequest) {
        return duplicate(harborId, dashboardId, duplicateDashboardRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param duplicateDashboardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Dashboard duplicate(
            final UUID harborId,
            final UUID dashboardId,
            final DuplicateDashboardRequest duplicateDashboardRequest,
            final RequestOptions requestOptions) {
        return exchangeDuplicate(harborId, dashboardId, duplicateDashboardRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Dashboard> exchangeDuplicate(
            final UUID harborId,
            final UUID dashboardId,
            final DuplicateDashboardRequest duplicateDashboardRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        Objects.requireNonNull(duplicateDashboardRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .addPathSegments("duplicate")
                        .build();
        return client.call("POST", url)
                .json(duplicateDashboardRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Dashboard.class);
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body
     */
    public List<WidgetHealth> checkHealth(final UUID harborId, final UUID dashboardId) {
        return checkHealth(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WidgetHealth> checkHealth(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return exchangeCheckHealth(harborId, dashboardId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<WidgetHealth>> exchangeCheckHealth(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .addPathSegments("health")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<WidgetHealth>>() {});
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body
     */
    public Dashboard restore(final UUID harborId, final UUID dashboardId) {
        return restore(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Dashboard restore(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return exchangeRestore(harborId, dashboardId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Dashboard> exchangeRestore(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .addPathSegments("restore")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Dashboard.class);
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param transferDashboardRequest the request body
     * @return the response body
     */
    public Dashboard transfer(
            final UUID harborId,
            final UUID dashboardId,
            final TransferDashboardRequest transferDashboardRequest) {
        return transfer(harborId, dashboardId, transferDashboardRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param transferDashboardRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Dashboard transfer(
            final UUID harborId,
            final UUID dashboardId,
            final TransferDashboardRequest transferDashboardRequest,
            final RequestOptions requestOptions) {
        return exchangeTransfer(harborId, dashboardId, transferDashboardRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Dashboard> exchangeTransfer(
            final UUID harborId,
            final UUID dashboardId,
            final TransferDashboardRequest transferDashboardRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        Objects.requireNonNull(transferDashboardRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .addPathSegments("transfer")
                        .build();
        return client.call("POST", url)
                .json(transferDashboardRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Dashboard.class);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body
     */
    public List<DashboardVersionSummary> listVersions(final UUID harborId, final UUID dashboardId) {
        return listVersions(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DashboardVersionSummary> listVersions(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return exchangeListVersions(harborId, dashboardId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DashboardVersionSummary>> exchangeListVersions(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .addPathSegments("versions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<DashboardVersionSummary>>() {});
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param versionNo the {@code version_no} path parameter
     * @return the response body
     */
    public Dashboard restoreVersion(
            final UUID harborId, final UUID dashboardId, final Integer versionNo) {
        return restoreVersion(harborId, dashboardId, versionNo, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param versionNo the {@code version_no} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Dashboard restoreVersion(
            final UUID harborId,
            final UUID dashboardId,
            final Integer versionNo,
            final RequestOptions requestOptions) {
        return exchangeRestoreVersion(harborId, dashboardId, versionNo, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Dashboard> exchangeRestoreVersion(
            final UUID harborId,
            final UUID dashboardId,
            final Integer versionNo,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        Objects.requireNonNull(versionNo, "version_no");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .addPathSegments("versions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "version_no",
                                        Utils.encodePathParam(
                                                "version_no", versionNo, "simple", false)))
                        .addPathSegments("restore")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Dashboard.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardSummary>> list(final UUID harborId) {
            return list(harborId, DashboardsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardSummary>> list(
                final UUID harborId, final DashboardsListOptions options) {
            return list(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardSummary>> list(
                final UUID harborId, final RequestOptions requestOptions) {
            return list(harborId, DashboardsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardSummary>> list(
                final UUID harborId,
                final DashboardsListOptions options,
                final RequestOptions requestOptions) {
            return Dashboards.this.exchangeList(harborId, options, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createDashboardRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> create(
                final UUID harborId, final CreateDashboardRequest createDashboardRequest) {
            return create(harborId, createDashboardRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createDashboardRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> create(
                final UUID harborId,
                final CreateDashboardRequest createDashboardRequest,
                final RequestOptions requestOptions) {
            return Dashboards.this
                    .exchangeCreate(harborId, createDashboardRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * NL → widget spec. The schema grounding is fetched with the *author's* JWT (same trust
         * boundary as the SQL editor); proposals are validated SELECT-only before they ever reach
         * the client.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param copilotGenerateRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CopilotGenerateResponse> copilot(
                final UUID harborId, final CopilotGenerateRequest copilotGenerateRequest) {
            return copilot(harborId, copilotGenerateRequest, RequestOptions.none());
        }

        /**
         * NL → widget spec. The schema grounding is fetched with the *author's* JWT (same trust
         * boundary as the SQL editor); proposals are validated SELECT-only before they ever reach
         * the client.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param copilotGenerateRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CopilotGenerateResponse> copilot(
                final UUID harborId,
                final CopilotGenerateRequest copilotGenerateRequest,
                final RequestOptions requestOptions) {
            return Dashboards.this
                    .exchangeCopilot(harborId, copilotGenerateRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/trash}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardSummary>> listTrash(final UUID harborId) {
            return listTrash(harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/trash}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardSummary>> listTrash(
                final UUID harborId, final RequestOptions requestOptions) {
            return Dashboards.this.exchangeListTrash(harborId, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> retrieve(final UUID harborId, final UUID dashboardId) {
            return retrieve(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> retrieve(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return Dashboards.this
                    .exchangeRetrieve(harborId, dashboardId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param updateDashboardRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> update(
                final UUID harborId,
                final UUID dashboardId,
                final UpdateDashboardRequest updateDashboardRequest) {
            return update(harborId, dashboardId, updateDashboardRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param updateDashboardRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> update(
                final UUID harborId,
                final UUID dashboardId,
                final UpdateDashboardRequest updateDashboardRequest,
                final RequestOptions requestOptions) {
            return Dashboards.this
                    .exchangeUpdate(harborId, dashboardId, updateDashboardRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID harborId, final UUID dashboardId) {
            return delete(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return Dashboards.this.exchangeDelete(harborId, dashboardId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param duplicateDashboardRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> duplicate(
                final UUID harborId,
                final UUID dashboardId,
                final DuplicateDashboardRequest duplicateDashboardRequest) {
            return duplicate(
                    harborId, dashboardId, duplicateDashboardRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param duplicateDashboardRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> duplicate(
                final UUID harborId,
                final UUID dashboardId,
                final DuplicateDashboardRequest duplicateDashboardRequest,
                final RequestOptions requestOptions) {
            return Dashboards.this
                    .exchangeDuplicate(
                            harborId, dashboardId, duplicateDashboardRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<WidgetHealth>> checkHealth(
                final UUID harborId, final UUID dashboardId) {
            return checkHealth(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<WidgetHealth>> checkHealth(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return Dashboards.this
                    .exchangeCheckHealth(harborId, dashboardId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> restore(final UUID harborId, final UUID dashboardId) {
            return restore(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> restore(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return Dashboards.this.exchangeRestore(harborId, dashboardId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param transferDashboardRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> transfer(
                final UUID harborId,
                final UUID dashboardId,
                final TransferDashboardRequest transferDashboardRequest) {
            return transfer(harborId, dashboardId, transferDashboardRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param transferDashboardRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> transfer(
                final UUID harborId,
                final UUID dashboardId,
                final TransferDashboardRequest transferDashboardRequest,
                final RequestOptions requestOptions) {
            return Dashboards.this
                    .exchangeTransfer(
                            harborId, dashboardId, transferDashboardRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardVersionSummary>> listVersions(
                final UUID harborId, final UUID dashboardId) {
            return listVersions(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardVersionSummary>> listVersions(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return Dashboards.this
                    .exchangeListVersions(harborId, dashboardId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param versionNo the {@code version_no} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> restoreVersion(
                final UUID harborId, final UUID dashboardId, final Integer versionNo) {
            return restoreVersion(harborId, dashboardId, versionNo, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param versionNo the {@code version_no} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> restoreVersion(
                final UUID harborId,
                final UUID dashboardId,
                final Integer versionNo,
                final RequestOptions requestOptions) {
            return Dashboards.this
                    .exchangeRestoreVersion(harborId, dashboardId, versionNo, requestOptions)
                    .sendRaw();
        }
    }
}
