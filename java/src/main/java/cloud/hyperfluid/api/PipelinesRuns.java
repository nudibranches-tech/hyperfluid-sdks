// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.GetRunResponse;
import cloud.hyperfluid.models.ListRunsResponse;
import cloud.hyperfluid.models.LogLevel;
import cloud.hyperfluid.models.LogStream;
import cloud.hyperfluid.models.LogsInclude;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.SearchMode;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code pipelines.runs} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class PipelinesRuns {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PipelinesRuns(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body
     */
    public ListRunsResponse list(final UUID organizationId, final UUID pipelineId) {
        return list(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListRunsResponse list(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListRunsResponse> exchangeList(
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
    public GetRunResponse retrieve(
            final UUID organizationId, final UUID pipelineId, final UUID runId) {
        return retrieve(organizationId, pipelineId, runId, RequestOptions.none());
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
    public GetRunResponse retrieve(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, pipelineId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<GetRunResponse> exchangeRetrieve(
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
    public ResourceLogsResponse listLogs(
            final UUID organizationId, final UUID pipelineId, final UUID runId) {
        return listLogs(
                organizationId,
                pipelineId,
                runId,
                PipelinesRunsListLogsOptions.none(),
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
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesRunsListLogsOptions options) {
        return listLogs(organizationId, pipelineId, runId, options, RequestOptions.none());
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
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                pipelineId,
                runId,
                PipelinesRunsListLogsOptions.none(),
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
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesRunsListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, pipelineId, runId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesRunsListLogsOptions options,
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
        LogsInclude value11 = options.include().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("include", Utils.serializeQueryParam(value11));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "500",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListRunsResponse> list(
                final UUID organizationId, final UUID pipelineId) {
            return list(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListRunsResponse> list(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return PipelinesRuns.this
                    .exchangeList(organizationId, pipelineId, requestOptions)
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
        public ApiResponse<GetRunResponse> retrieve(
                final UUID organizationId, final UUID pipelineId, final UUID runId) {
            return retrieve(organizationId, pipelineId, runId, RequestOptions.none());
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
        public ApiResponse<GetRunResponse> retrieve(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return PipelinesRuns.this
                    .exchangeRetrieve(organizationId, pipelineId, runId, requestOptions)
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
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId, final UUID pipelineId, final UUID runId) {
            return listLogs(
                    organizationId,
                    pipelineId,
                    runId,
                    PipelinesRunsListLogsOptions.none(),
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
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final PipelinesRunsListLogsOptions options) {
            return listLogs(organizationId, pipelineId, runId, options, RequestOptions.none());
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
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    pipelineId,
                    runId,
                    PipelinesRunsListLogsOptions.none(),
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
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final PipelinesRunsListLogsOptions options,
                final RequestOptions requestOptions) {
            return PipelinesRuns.this
                    .exchangeListLogs(organizationId, pipelineId, runId, options, requestOptions)
                    .sendRaw();
        }
    }
}
