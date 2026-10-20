// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.LaunchNextflowRunRequestBody;
import cloud.hyperfluid.models.NextflowRunDetailResponse;
import cloud.hyperfluid.models.NextflowRunResponse;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code nextflow.runs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class NextflowRunsAsync {
    private final NextflowRuns sync;
    private final WithRawResponse withRawResponse;

    private final NextflowRunsTasksAsync tasks;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public NextflowRunsAsync(NextflowRuns sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.tasks = new NextflowRunsTasksAsync(sync.tasks());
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
    public NextflowRunsTasksAsync tasks() {
        return tasks;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowRunResponse>> list(
            final UUID organizationId, final UUID nextflowId) {
        return list(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowRunResponse>> list(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, nextflowId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param launchNextflowRunRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<NextflowRunResponse> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<NextflowRunResponse> create(
            final UUID organizationId,
            final UUID nextflowId,
            final LaunchNextflowRunRequestBody launchNextflowRunRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, nextflowId, launchNextflowRunRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<NextflowRunDetailResponse> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<NextflowRunDetailResponse> retrieve(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, nextflowId, runId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return delete(organizationId, nextflowId, runId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, nextflowId, runId, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> cancel(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> cancel(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeCancel(organizationId, nextflowId, runId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final NextflowRunsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, nextflowId, runId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code tasks} operations.
         *
         * @return the operations
         */
        public NextflowRunsTasksAsync.WithRawResponse tasks() {
            return NextflowRunsAsync.this.tasks.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowRunResponse>>> list(
                final UUID organizationId, final UUID nextflowId) {
            return list(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowRunResponse>>> list(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, nextflowId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param launchNextflowRunRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowRunResponse>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowRunResponse>> create(
                final UUID organizationId,
                final UUID nextflowId,
                final LaunchNextflowRunRequestBody launchNextflowRunRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            nextflowId,
                            launchNextflowRunRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowRunDetailResponse>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowRunDetailResponse>> retrieve(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, nextflowId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, nextflowId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> cancel(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> cancel(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeCancel(organizationId, nextflowId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final NextflowRunsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, nextflowId, runId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
