// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.NextflowRunTaskResponse;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code nextflow.runs.tasks} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class NextflowRunsTasks {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public NextflowRunsTasks(HyperfluidHttpClient client) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public List<NextflowRunTaskResponse> list(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return list(organizationId, nextflowId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<NextflowRunTaskResponse> list(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, nextflowId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<NextflowRunTaskResponse>> exchangeList(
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
                        .addPathSegments("tasks")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<NextflowRunTaskResponse>>() {});
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final String podName) {
        return listLogs(
                organizationId,
                nextflowId,
                runId,
                podName,
                NextflowRunsTasksListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final String podName,
            final NextflowRunsTasksListLogsOptions options) {
        return listLogs(organizationId, nextflowId, runId, podName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final String podName,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                nextflowId,
                runId,
                podName,
                NextflowRunsTasksListLogsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<SseEvent> listLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final String podName,
            final NextflowRunsTasksListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, nextflowId, runId, podName, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EventStream<SseEvent>> exchangeListLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final String podName,
            final NextflowRunsTasksListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(podName, "pod_name");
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
                        .addPathSegments("tasks")
                        .addPathSegment(Utils.pathSegment("pod_name", podName))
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
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<NextflowRunTaskResponse>> list(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return list(organizationId, nextflowId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<NextflowRunTaskResponse>> list(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return NextflowRunsTasks.this
                    .exchangeList(organizationId, nextflowId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final String podName) {
            return listLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    podName,
                    NextflowRunsTasksListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final String podName,
                final NextflowRunsTasksListLogsOptions options) {
            return listLogs(
                    organizationId, nextflowId, runId, podName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final String podName,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    podName,
                    NextflowRunsTasksListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<SseEvent>> listLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final String podName,
                final NextflowRunsTasksListLogsOptions options,
                final RequestOptions requestOptions) {
            return NextflowRunsTasks.this
                    .exchangeListLogs(
                            organizationId, nextflowId, runId, podName, options, requestOptions)
                    .sendRaw();
        }
    }
}
