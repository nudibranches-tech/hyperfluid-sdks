// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.LlmAsyncJobKind;
import cloud.hyperfluid.models.LlmAsyncJobList;
import cloud.hyperfluid.models.LlmAsyncJobState;
import cloud.hyperfluid.models.LlmAsyncJobView;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code deferred_inference.async_jobs} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class DeferredInferenceAsyncJobs {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DeferredInferenceAsyncJobs(HyperfluidHttpClient client) {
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
     * Batches and async requests of the organization, newest first.
     *
     * <p>Metadata only. <code>kind</code> separates batches from async requests; <code>state</code>
     * narrows to one state. Pass the last <code>id</code> as <code>after</code> for the next page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public LlmAsyncJobList list(final UUID organizationId) {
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
     * @return the response body
     */
    public LlmAsyncJobList list(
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
     * @return the response body
     */
    public LlmAsyncJobList list(final UUID organizationId, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public LlmAsyncJobList list(
            final UUID organizationId,
            final DeferredInferenceAsyncJobsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LlmAsyncJobList> exchangeList(
            final UUID organizationId,
            final DeferredInferenceAsyncJobsListOptions options,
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
                        .addPathSegments("sapience/async-jobs");
        LlmAsyncJobState value1 = options.state().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("state", Utils.serializeQueryParam(value1));
        }
        LlmAsyncJobKind value2 = options.kind().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("kind", Utils.serializeQueryParam(value2));
        }
        UUID value3 = options.after().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("after", Utils.serializeQueryParam(value3));
        }
        Integer value4 = options.limit().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(LlmAsyncJobList.class);
    }

    /**
     * One batch or async request: progress counters, tokens, errors of a rejected batch and the ids
     * of its files.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param jobId the {@code job_id} path parameter
     * @return the response body
     */
    public LlmAsyncJobView retrieve(final UUID organizationId, final UUID jobId) {
        return retrieve(organizationId, jobId, RequestOptions.none());
    }

    /**
     * One batch or async request: progress counters, tokens, errors of a rejected batch and the ids
     * of its files.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param jobId the {@code job_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LlmAsyncJobView retrieve(
            final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, jobId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LlmAsyncJobView> exchangeRetrieve(
            final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(jobId, "job_id");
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
                        .addPathSegments("sapience/async-jobs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "job_id",
                                        Utils.encodePathParam("job_id", jobId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(LlmAsyncJobView.class);
    }

    /**
     * Ask a batch or an async request to stop. Requires <code>llm_async_job:cancel</code>.
     *
     * <p>Items not started are cancelled; items already running finish and are kept. Asking again,
     * or asking for a job that already stopped, answers the job as it is.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param jobId the {@code job_id} path parameter
     * @return the response body
     */
    public LlmAsyncJobView cancel(final UUID organizationId, final UUID jobId) {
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
     * @return the response body
     */
    public LlmAsyncJobView cancel(
            final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
        return exchangeCancel(organizationId, jobId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LlmAsyncJobView> exchangeCancel(
            final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(jobId, "job_id");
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
                        .addPathSegments("sapience/async-jobs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "job_id",
                                        Utils.encodePathParam("job_id", jobId, "simple", false)))
                        .addPathSegments("cancel")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(LlmAsyncJobView.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncJobList> list(final UUID organizationId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncJobList> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncJobList> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncJobList> list(
                final UUID organizationId,
                final DeferredInferenceAsyncJobsListOptions options,
                final RequestOptions requestOptions) {
            return DeferredInferenceAsyncJobs.this
                    .exchangeList(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * One batch or async request: progress counters, tokens, errors of a rejected batch and the
         * ids of its files.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param jobId the {@code job_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncJobView> retrieve(final UUID organizationId, final UUID jobId) {
            return retrieve(organizationId, jobId, RequestOptions.none());
        }

        /**
         * One batch or async request: progress counters, tokens, errors of a rejected batch and the
         * ids of its files.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param jobId the {@code job_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncJobView> retrieve(
                final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
            return DeferredInferenceAsyncJobs.this
                    .exchangeRetrieve(organizationId, jobId, requestOptions)
                    .sendRaw();
        }

        /**
         * Ask a batch or an async request to stop. Requires <code>llm_async_job:cancel</code>.
         *
         * <p>Items not started are cancelled; items already running finish and are kept. Asking
         * again, or asking for a job that already stopped, answers the job as it is.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param jobId the {@code job_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncJobView> cancel(final UUID organizationId, final UUID jobId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncJobView> cancel(
                final UUID organizationId, final UUID jobId, final RequestOptions requestOptions) {
            return DeferredInferenceAsyncJobs.this
                    .exchangeCancel(organizationId, jobId, requestOptions)
                    .sendRaw();
        }
    }
}
