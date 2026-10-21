// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.LaunchNextflowRunRequestBody;
import cloud.hyperfluid.models.NextflowRunDetailResponse;
import cloud.hyperfluid.models.NextflowRunResponse;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code nextflow.runs} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class NextflowRuns {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final NextflowRunsTasks tasks;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public NextflowRuns(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.tasks = new NextflowRunsTasks(client);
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
     * The {@code tasks} operations.
     *
     * @return the operations
     */
    public NextflowRunsTasks tasks() {
        return tasks;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body
     */
    public List<NextflowRunResponse> list(final UUID organizationId, final UUID nextflowId) {
        return list(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<NextflowRunResponse> list(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, nextflowId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<NextflowRunResponse>> exchangeList(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("runs")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<NextflowRunResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param launchNextflowRunRequestBody the request body
     * @return the response body
     */
    public NextflowRunResponse create(
            final UUID organizationId,
            final UUID nextflowId,
            final LaunchNextflowRunRequestBody launchNextflowRunRequestBody) {
        return create(
                organizationId, nextflowId, launchNextflowRunRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param launchNextflowRunRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public NextflowRunResponse create(
            final UUID organizationId,
            final UUID nextflowId,
            final LaunchNextflowRunRequestBody launchNextflowRunRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, nextflowId, launchNextflowRunRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<NextflowRunResponse> exchangeCreate(
            final UUID organizationId,
            final UUID nextflowId,
            final LaunchNextflowRunRequestBody launchNextflowRunRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
        Objects.requireNonNull(launchNextflowRunRequestBody, "body");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("runs")
                        .build();
        return client.call("POST", url)
                .json(launchNextflowRunRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(NextflowRunResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public NextflowRunDetailResponse retrieve(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return retrieve(organizationId, nextflowId, runId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public NextflowRunDetailResponse retrieve(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, nextflowId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<NextflowRunDetailResponse> exchangeRetrieve(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(NextflowRunDetailResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID nextflowId, final UUID runId) {
        delete(organizationId, nextflowId, runId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, nextflowId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     */
    public void cancel(final UUID organizationId, final UUID nextflowId, final UUID runId) {
        cancel(organizationId, nextflowId, runId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void cancel(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        exchangeCancel(organizationId, nextflowId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCancel(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("cancel")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return listLogs(
                organizationId,
                nextflowId,
                runId,
                NextflowRunsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final NextflowRunsListLogsOptions options) {
        return listLogs(organizationId, nextflowId, runId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                nextflowId,
                runId,
                NextflowRunsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final NextflowRunsListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, nextflowId, runId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EventStream<SseEvent>> exchangeListLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final NextflowRunsListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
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
                        .addPathSegments("nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("logs");
        Long value1 = options.tailLines().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("tail_lines", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningEvents();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code tasks} operations.
         *
         * @return the operations
         */
        public NextflowRunsTasks.WithRawResponse tasks() {
            return NextflowRuns.this.tasks.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<NextflowRunResponse>> list(
                final UUID organizationId, final UUID nextflowId) {
            return list(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<NextflowRunResponse>> list(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return NextflowRuns.this
                    .exchangeList(organizationId, nextflowId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param launchNextflowRunRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<NextflowRunResponse> create(
                final UUID organizationId,
                final UUID nextflowId,
                final LaunchNextflowRunRequestBody launchNextflowRunRequestBody) {
            return create(
                    organizationId,
                    nextflowId,
                    launchNextflowRunRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param launchNextflowRunRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<NextflowRunResponse> create(
                final UUID organizationId,
                final UUID nextflowId,
                final LaunchNextflowRunRequestBody launchNextflowRunRequestBody,
                final RequestOptions requestOptions) {
            return NextflowRuns.this
                    .exchangeCreate(
                            organizationId,
                            nextflowId,
                            launchNextflowRunRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<NextflowRunDetailResponse> retrieve(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return retrieve(organizationId, nextflowId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<NextflowRunDetailResponse> retrieve(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return NextflowRuns.this
                    .exchangeRetrieve(organizationId, nextflowId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return delete(organizationId, nextflowId, runId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return NextflowRuns.this
                    .exchangeDelete(organizationId, nextflowId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> cancel(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return cancel(organizationId, nextflowId, runId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> cancel(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return NextflowRuns.this
                    .exchangeCancel(organizationId, nextflowId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return listLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    NextflowRunsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final NextflowRunsListLogsOptions options) {
            return listLogs(organizationId, nextflowId, runId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    NextflowRunsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final NextflowRunsListLogsOptions options,
                final RequestOptions requestOptions) {
            return NextflowRuns.this
                    .exchangeListLogs(organizationId, nextflowId, runId, options, requestOptions)
                    .sendRaw();
        }
    }
}
