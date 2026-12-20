// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.LlmAsyncJobList;
import cloud.hyperfluid.models.LlmAsyncJobView;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code deferred_inference.async_jobs} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DeferredInferenceAsyncJobsAsync {
    private final DeferredInferenceAsyncJobs sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DeferredInferenceAsyncJobsAsync(DeferredInferenceAsyncJobs sync) {
        this.sync = sync;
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
     * Batches and async requests of the organization, newest first.
     *
     * <p>Metadata only. <code>kind</code> separates batches from async requests; <code>state</code>
     * narrows to one state. Pass the last <code>id</code> as <code>after</code> for the next page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncJobList> list(final UUID organizationId) {
        return list(
                organizationId,
                DeferredInferenceAsyncJobsListOptions.none(),
                RequestOptions.none());
    }

    /**
     * Batches and async requests of the organization, newest first.
     *
     * <p>Metadata only. <code>kind</code> separates batches from async requests; <code>state</code>
     * narrows to one state. Pass the last <code>id</code> as <code>after</code> for the next page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncJobList> list(
            final UUID organizationId, final DeferredInferenceAsyncJobsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * Batches and async requests of the organization, newest first.
     *
     * <p>Metadata only. <code>kind</code> separates batches from async requests; <code>state</code>
     * narrows to one state. Pass the last <code>id</code> as <code>after</code> for the next page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncJobList> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, DeferredInferenceAsyncJobsListOptions.none(), requestOptions);
    }

    /**
     * Batches and async requests of the organization, newest first.
     *
     * <p>Metadata only. <code>kind</code> separates batches from async requests; <code>state</code>
     * narrows to one state. Pass the last <code>id</code> as <code>after</code> for the next page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncJobList> list(
            final UUID organizationId,
            final DeferredInferenceAsyncJobsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * One batch or async request: progress counters, tokens, errors of a rejected batch and the ids
     * of its files.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param jobId the {@code job_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncJobView> retrieve(
            final UUID organizationId, final UUID jobId) {
        return retrieve(organizationId, jobId, RequestOptions.none());
    }

    /**
     * One batch or async request: progress counters, tokens, errors of a rejected batch and the ids
     * of its files.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param jobId the {@code job_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncJobView> retrieve(
            final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, jobId, requestOptions).sendAsync();
    }

    /**
     * Ask a batch or an async request to stop. Requires <code>llm_async_job:cancel</code>.
     *
     * <p>Items not started are cancelled; items already running finish and are kept. Asking again,
     * or asking for a job that already stopped, answers the job as it is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param jobId the {@code job_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncJobView> cancel(final UUID organizationId, final UUID jobId) {
        return cancel(organizationId, jobId, RequestOptions.none());
    }

    /**
     * Ask a batch or an async request to stop. Requires <code>llm_async_job:cancel</code>.
     *
     * <p>Items not started are cancelled; items already running finish and are kept. Asking again,
     * or asking for a job that already stopped, answers the job as it is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param jobId the {@code job_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncJobView> cancel(
            final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
        return sync.exchangeCancel(organizationId, jobId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Batches and async requests of the organization, newest first.
         *
         * <p>Metadata only. <code>kind</code> separates batches from async requests; <code>state
         * </code> narrows to one state. Pass the last <code>id</code> as <code>after</code> for the
         * next page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncJobList>> list(final UUID organizationId) {
            return list(
                    organizationId,
                    DeferredInferenceAsyncJobsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Batches and async requests of the organization, newest first.
         *
         * <p>Metadata only. <code>kind</code> separates batches from async requests; <code>state
         * </code> narrows to one state. Pass the last <code>id</code> as <code>after</code> for the
         * next page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncJobList>> list(
                final UUID organizationId, final DeferredInferenceAsyncJobsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * Batches and async requests of the organization, newest first.
         *
         * <p>Metadata only. <code>kind</code> separates batches from async requests; <code>state
         * </code> narrows to one state. Pass the last <code>id</code> as <code>after</code> for the
         * next page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncJobList>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(
                    organizationId, DeferredInferenceAsyncJobsListOptions.none(), requestOptions);
        }

        /**
         * Batches and async requests of the organization, newest first.
         *
         * <p>Metadata only. <code>kind</code> separates batches from async requests; <code>state
         * </code> narrows to one state. Pass the last <code>id</code> as <code>after</code> for the
         * next page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncJobList>> list(
                final UUID organizationId,
                final DeferredInferenceAsyncJobsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * One batch or async request: progress counters, tokens, errors of a rejected batch and the
         * ids of its files.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param jobId the {@code job_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncJobView>> retrieve(
                final UUID organizationId, final UUID jobId) {
            return retrieve(organizationId, jobId, RequestOptions.none());
        }

        /**
         * One batch or async request: progress counters, tokens, errors of a rejected batch and the
         * ids of its files.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param jobId the {@code job_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncJobView>> retrieve(
                final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, jobId, requestOptions).sendRawAsync();
        }

        /**
         * Ask a batch or an async request to stop. Requires <code>llm_async_job:cancel</code>.
         *
         * <p>Items not started are cancelled; items already running finish and are kept. Asking
         * again, or asking for a job that already stopped, answers the job as it is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param jobId the {@code job_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncJobView>> cancel(
                final UUID organizationId, final UUID jobId) {
            return cancel(organizationId, jobId, RequestOptions.none());
        }

        /**
         * Ask a batch or an async request to stop. Requires <code>llm_async_job:cancel</code>.
         *
         * <p>Items not started are cancelled; items already running finish and are kept. Asking
         * again, or asking for a job that already stopped, answers the job as it is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param jobId the {@code job_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncJobView>> cancel(
                final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
            return sync.exchangeCancel(organizationId, jobId, requestOptions).sendRawAsync();
        }
    }
}
