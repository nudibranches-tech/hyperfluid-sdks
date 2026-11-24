// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RedTeamDocumentResponse;
import cloud.hyperfluid.models.RedTeamFindingsExport;
import cloud.hyperfluid.models.RedTeamRunResponse;
import cloud.hyperfluid.models.RedTeamRunState;
import cloud.hyperfluid.models.RedTeamValidationErrorsResponse;
import cloud.hyperfluid.models.StartRedTeamRunRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code red_team.runs} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class RedTeamRuns {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final RedTeamRunsCoverage coverage;

    private final RedTeamRunsFindings findings;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RedTeamRuns(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.coverage = new RedTeamRunsCoverage(client);

        this.findings = new RedTeamRunsFindings(client);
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
     * The {@code coverage} operations.
     *
     * @return the operations
     */
    public RedTeamRunsCoverage coverage() {
        return coverage;
    }

    /**
     * The {@code findings} operations.
     *
     * @return the operations
     */
    public RedTeamRunsFindings findings() {
        return findings;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<RedTeamRunResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RedTeamRunsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<RedTeamRunResponse> list(
            final UUID organizationId, final UUID harborId, final RedTeamRunsListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<RedTeamRunResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, RedTeamRunsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<RedTeamRunResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final RedTeamRunsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RedTeamRunResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final RedTeamRunsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/runs");
        UUID value1 = options.repositoryId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repository_id", Utils.serializeQueryParam(value1));
        }
        RedTeamRunState value2 = options.status().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("status", Utils.serializeQueryParam(value2));
        }
        Long value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<RedTeamRunResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param startRedTeamRunRequest the request body
     * @return the response body
     */
    public RedTeamRunResponse create(
            final UUID organizationId,
            final UUID harborId,
            final StartRedTeamRunRequest startRedTeamRunRequest) {
        return create(organizationId, harborId, startRedTeamRunRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param startRedTeamRunRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamRunResponse create(
            final UUID organizationId,
            final UUID harborId,
            final StartRedTeamRunRequest startRedTeamRunRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, startRedTeamRunRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamRunResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final StartRedTeamRunRequest startRedTeamRunRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(startRedTeamRunRequest, "body");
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
                        .addPathSegments("red-team/runs")
                        .build();
        return client.call("POST", url)
                .json(startRedTeamRunRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamRunResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public RedTeamRunResponse retrieve(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return retrieve(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamRunResponse retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RedTeamRunResponse> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RedTeamRunResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public RedTeamRunResponse cancel(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return cancel(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamRunResponse cancel(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeCancel(organizationId, harborId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RedTeamRunResponse> exchangeCancel(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("cancel")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamRunResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param kind the {@code kind} path parameter
     * @return the response body
     */
    public RedTeamDocumentResponse retrieveDocument(
            final UUID organizationId, final UUID harborId, final UUID runId, final String kind) {
        return retrieveDocument(organizationId, harborId, runId, kind, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param kind the {@code kind} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamDocumentResponse retrieveDocument(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final String kind,
            final RequestOptions requestOptions) {
        return exchangeRetrieveDocument(organizationId, harborId, runId, kind, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamDocumentResponse> exchangeRetrieveDocument(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final String kind,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(kind, "kind");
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
                        .addPathSegments("red-team/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("documents")
                        .addPathSegment(Utils.pathSegment("kind", kind))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(RedTeamDocumentResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public RedTeamFindingsExport exportFindings(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return exportFindings(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamFindingsExport exportFindings(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeExportFindings(organizationId, harborId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RedTeamFindingsExport> exchangeExportFindings(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("export/findings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamFindingsExport.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public Object exportSarif(final UUID organizationId, final UUID harborId, final UUID runId) {
        return exportSarif(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Object exportSarif(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeExportSarif(organizationId, harborId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Object> exchangeExportSarif(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("export/sarif")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(new TypeReference<Object>() {});
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public RedTeamValidationErrorsResponse listValidationErrors(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return listValidationErrors(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamValidationErrorsResponse listValidationErrors(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeListValidationErrors(organizationId, harborId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RedTeamValidationErrorsResponse> exchangeListValidationErrors(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("validation-errors")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RedTeamValidationErrorsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code coverage} operations.
         *
         * @return the operations
         */
        public RedTeamRunsCoverage.WithRawResponse coverage() {
            return RedTeamRuns.this.coverage.withRawResponse();
        }

        /**
         * The {@code findings} operations.
         *
         * @return the operations
         */
        public RedTeamRunsFindings.WithRawResponse findings() {
            return RedTeamRuns.this.findings.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamRunResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId, harborId, RedTeamRunsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamRunResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RedTeamRunsListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamRunResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, RedTeamRunsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamRunResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RedTeamRunsListOptions options,
                final RequestOptions requestOptions) {
            return RedTeamRuns.this
                    .exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param startRedTeamRunRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRunResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final StartRedTeamRunRequest startRedTeamRunRequest) {
            return create(organizationId, harborId, startRedTeamRunRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param startRedTeamRunRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRunResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final StartRedTeamRunRequest startRedTeamRunRequest,
                final RequestOptions requestOptions) {
            return RedTeamRuns.this
                    .exchangeCreate(
                            organizationId, harborId, startRedTeamRunRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRunResponse> retrieve(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return retrieve(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRunResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return RedTeamRuns.this
                    .exchangeRetrieve(organizationId, harborId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRunResponse> cancel(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return cancel(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamRunResponse> cancel(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return RedTeamRuns.this
                    .exchangeCancel(organizationId, harborId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param kind the {@code kind} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamDocumentResponse> retrieveDocument(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final String kind) {
            return retrieveDocument(organizationId, harborId, runId, kind, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param kind the {@code kind} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamDocumentResponse> retrieveDocument(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final String kind,
                final RequestOptions requestOptions) {
            return RedTeamRuns.this
                    .exchangeRetrieveDocument(organizationId, harborId, runId, kind, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamFindingsExport> exportFindings(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return exportFindings(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamFindingsExport> exportFindings(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return RedTeamRuns.this
                    .exchangeExportFindings(organizationId, harborId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Object> exportSarif(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return exportSarif(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Object> exportSarif(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return RedTeamRuns.this
                    .exchangeExportSarif(organizationId, harborId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamValidationErrorsResponse> listValidationErrors(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return listValidationErrors(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamValidationErrorsResponse> listValidationErrors(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return RedTeamRuns.this
                    .exchangeListValidationErrors(organizationId, harborId, runId, requestOptions)
                    .sendRaw();
        }
    }
}
