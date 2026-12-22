// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.LlmAsyncCounts;
import cloud.hyperfluid.models.LlmAsyncRetentionView;
import cloud.hyperfluid.models.LlmAsyncUsageView;
import cloud.hyperfluid.models.SetLlmAsyncRetentionBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code deferred_inference} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DeferredInferenceAsync {
    private final DeferredInference sync;
    private final WithRawResponse withRawResponse;

    private final DeferredInferenceAsyncFilesAsync asyncFiles;

    private final DeferredInferenceAsyncJobsAsync asyncJobs;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DeferredInferenceAsync(DeferredInference sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.asyncFiles = new DeferredInferenceAsyncFilesAsync(sync.asyncFiles());

        this.asyncJobs = new DeferredInferenceAsyncJobsAsync(sync.asyncJobs());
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
     * The {@code async_files} operations.
     *
     * @return the operations
     */
    public DeferredInferenceAsyncFilesAsync asyncFiles() {
        return asyncFiles;
    }

    /**
     * The {@code async_jobs} operations.
     *
     * @return the operations
     */
    public DeferredInferenceAsyncJobsAsync asyncJobs() {
        return asyncJobs;
    }

    /**
     * How many batches, async requests and files the organization has: the totals of the three
     * lists of the Deferred page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncCounts> listOrganizationSapienceAsyncCounts(
            final UUID organizationId) {
        return listOrganizationSapienceAsyncCounts(organizationId, RequestOptions.none());
    }

    /**
     * How many batches, async requests and files the organization has: the totals of the three
     * lists of the Deferred page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncCounts> listOrganizationSapienceAsyncCounts(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationSapienceAsyncCounts(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * How long the organization keeps the content of its batches and async requests after they end:
     * the value in force, where it comes from, and the bounds of a new value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncRetentionView> retrieveOrganizationSapienceAsyncRetention(
            final UUID organizationId) {
        return retrieveOrganizationSapienceAsyncRetention(organizationId, RequestOptions.none());
    }

    /**
     * How long the organization keeps the content of its batches and async requests after they end:
     * the value in force, where it comes from, and the bounds of a new value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncRetentionView> retrieveOrganizationSapienceAsyncRetention(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationSapienceAsyncRetention(
                        organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * Set how long the organization keeps the content of its batches and async requests after they
     * end. Requires <code>llm_async_job:set_retention</code>.
     *
     * <p>Whole hours within the rule's bounds (1 to 720). Applies to jobs that end after the
     * change: a job already ended keeps the date it was given. The change is recorded in the
     * organization's audit log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setLlmAsyncRetentionBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncRetentionView> updateOrganizationSapienceAsyncRetention(
            final UUID organizationId, final SetLlmAsyncRetentionBody setLlmAsyncRetentionBody) {
        return updateOrganizationSapienceAsyncRetention(
                organizationId, setLlmAsyncRetentionBody, RequestOptions.none());
    }

    /**
     * Set how long the organization keeps the content of its batches and async requests after they
     * end. Requires <code>llm_async_job:set_retention</code>.
     *
     * <p>Whole hours within the rule's bounds (1 to 720). Applies to jobs that end after the
     * change: a job already ended keeps the date it was given. The change is recorded in the
     * organization's audit log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setLlmAsyncRetentionBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncRetentionView> updateOrganizationSapienceAsyncRetention(
            final UUID organizationId,
            final SetLlmAsyncRetentionBody setLlmAsyncRetentionBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationSapienceAsyncRetention(
                        organizationId, setLlmAsyncRetentionBody, requestOptions)
                .sendAsync();
    }

    /**
     * Stored bytes and queued items of the organization against the platform's limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncUsageView> retrieveOrganizationSapienceAsyncUsage(
            final UUID organizationId) {
        return retrieveOrganizationSapienceAsyncUsage(organizationId, RequestOptions.none());
    }

    /**
     * Stored bytes and queued items of the organization against the platform's limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LlmAsyncUsageView> retrieveOrganizationSapienceAsyncUsage(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationSapienceAsyncUsage(organizationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code async_files} operations.
         *
         * @return the operations
         */
        public DeferredInferenceAsyncFilesAsync.WithRawResponse asyncFiles() {
            return DeferredInferenceAsync.this.asyncFiles.withRawResponse();
        }

        /**
         * The {@code async_jobs} operations.
         *
         * @return the operations
         */
        public DeferredInferenceAsyncJobsAsync.WithRawResponse asyncJobs() {
            return DeferredInferenceAsync.this.asyncJobs.withRawResponse();
        }

        /**
         * How many batches, async requests and files the organization has: the totals of the three
         * lists of the Deferred page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncCounts>> listOrganizationSapienceAsyncCounts(
                final UUID organizationId) {
            return listOrganizationSapienceAsyncCounts(organizationId, RequestOptions.none());
        }

        /**
         * How many batches, async requests and files the organization has: the totals of the three
         * lists of the Deferred page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncCounts>> listOrganizationSapienceAsyncCounts(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationSapienceAsyncCounts(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * How long the organization keeps the content of its batches and async requests after they
         * end: the value in force, where it comes from, and the bounds of a new value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncRetentionView>>
                retrieveOrganizationSapienceAsyncRetention(final UUID organizationId) {
            return retrieveOrganizationSapienceAsyncRetention(
                    organizationId, RequestOptions.none());
        }

        /**
         * How long the organization keeps the content of its batches and async requests after they
         * end: the value in force, where it comes from, and the bounds of a new value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncRetentionView>>
                retrieveOrganizationSapienceAsyncRetention(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationSapienceAsyncRetention(
                            organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Set how long the organization keeps the content of its batches and async requests after
         * they end. Requires <code>llm_async_job:set_retention</code>.
         *
         * <p>Whole hours within the rule's bounds (1 to 720). Applies to jobs that end after the
         * change: a job already ended keeps the date it was given. The change is recorded in the
         * organization's audit log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setLlmAsyncRetentionBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncRetentionView>>
                updateOrganizationSapienceAsyncRetention(
                        final UUID organizationId,
                        final SetLlmAsyncRetentionBody setLlmAsyncRetentionBody) {
            return updateOrganizationSapienceAsyncRetention(
                    organizationId, setLlmAsyncRetentionBody, RequestOptions.none());
        }

        /**
         * Set how long the organization keeps the content of its batches and async requests after
         * they end. Requires <code>llm_async_job:set_retention</code>.
         *
         * <p>Whole hours within the rule's bounds (1 to 720). Applies to jobs that end after the
         * change: a job already ended keeps the date it was given. The change is recorded in the
         * organization's audit log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setLlmAsyncRetentionBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncRetentionView>>
                updateOrganizationSapienceAsyncRetention(
                        final UUID organizationId,
                        final SetLlmAsyncRetentionBody setLlmAsyncRetentionBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationSapienceAsyncRetention(
                            organizationId, setLlmAsyncRetentionBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Stored bytes and queued items of the organization against the platform's limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncUsageView>>
                retrieveOrganizationSapienceAsyncUsage(final UUID organizationId) {
            return retrieveOrganizationSapienceAsyncUsage(organizationId, RequestOptions.none());
        }

        /**
         * Stored bytes and queued items of the organization against the platform's limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LlmAsyncUsageView>>
                retrieveOrganizationSapienceAsyncUsage(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationSapienceAsyncUsage(
                            organizationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
