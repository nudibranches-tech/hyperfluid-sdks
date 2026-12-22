// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.LlmAsyncCounts;
import cloud.hyperfluid.models.LlmAsyncRetentionView;
import cloud.hyperfluid.models.LlmAsyncUsageView;
import cloud.hyperfluid.models.SetLlmAsyncRetentionBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code deferred_inference} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DeferredInference {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final DeferredInferenceAsyncFiles asyncFiles;

    private final DeferredInferenceAsyncJobs asyncJobs;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DeferredInference(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.asyncFiles = new DeferredInferenceAsyncFiles(client);

        this.asyncJobs = new DeferredInferenceAsyncJobs(client);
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
    public DeferredInferenceAsyncFiles asyncFiles() {
        return asyncFiles;
    }

    /**
     * The {@code async_jobs} operations.
     *
     * @return the operations
     */
    public DeferredInferenceAsyncJobs asyncJobs() {
        return asyncJobs;
    }

    /**
     * How many batches, async requests and files the organization has: the totals of the three
     * lists of the Deferred page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public LlmAsyncCounts listOrganizationSapienceAsyncCounts(final UUID organizationId) {
        return listOrganizationSapienceAsyncCounts(organizationId, RequestOptions.none());
    }

    /**
     * How many batches, async requests and files the organization has: the totals of the three
     * lists of the Deferred page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LlmAsyncCounts listOrganizationSapienceAsyncCounts(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationSapienceAsyncCounts(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LlmAsyncCounts> exchangeListOrganizationSapienceAsyncCounts(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("sapience/async-counts")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(LlmAsyncCounts.class);
    }

    /**
     * How long the organization keeps the content of its batches and async requests after they end:
     * the value in force, where it comes from, and the bounds of a new value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public LlmAsyncRetentionView retrieveOrganizationSapienceAsyncRetention(
            final UUID organizationId) {
        return retrieveOrganizationSapienceAsyncRetention(organizationId, RequestOptions.none());
    }

    /**
     * How long the organization keeps the content of its batches and async requests after they end:
     * the value in force, where it comes from, and the bounds of a new value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LlmAsyncRetentionView retrieveOrganizationSapienceAsyncRetention(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationSapienceAsyncRetention(organizationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<LlmAsyncRetentionView>
            exchangeRetrieveOrganizationSapienceAsyncRetention(
                    final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("sapience/async-retention")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(LlmAsyncRetentionView.class);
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
     * @return the response body
     */
    public LlmAsyncRetentionView updateOrganizationSapienceAsyncRetention(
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
     * @return the response body
     */
    public LlmAsyncRetentionView updateOrganizationSapienceAsyncRetention(
            final UUID organizationId,
            final SetLlmAsyncRetentionBody setLlmAsyncRetentionBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationSapienceAsyncRetention(
                        organizationId, setLlmAsyncRetentionBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<LlmAsyncRetentionView>
            exchangeUpdateOrganizationSapienceAsyncRetention(
                    final UUID organizationId,
                    final SetLlmAsyncRetentionBody setLlmAsyncRetentionBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(setLlmAsyncRetentionBody, "body");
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
                        .addPathSegments("sapience/async-retention")
                        .build();
        return client.call("PUT", url)
                .json(setLlmAsyncRetentionBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(LlmAsyncRetentionView.class);
    }

    /**
     * Stored bytes and queued items of the organization against the platform's limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public LlmAsyncUsageView retrieveOrganizationSapienceAsyncUsage(final UUID organizationId) {
        return retrieveOrganizationSapienceAsyncUsage(organizationId, RequestOptions.none());
    }

    /**
     * Stored bytes and queued items of the organization against the platform's limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LlmAsyncUsageView retrieveOrganizationSapienceAsyncUsage(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationSapienceAsyncUsage(organizationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<LlmAsyncUsageView> exchangeRetrieveOrganizationSapienceAsyncUsage(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("sapience/async-usage")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(LlmAsyncUsageView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code async_files} operations.
         *
         * @return the operations
         */
        public DeferredInferenceAsyncFiles.WithRawResponse asyncFiles() {
            return DeferredInference.this.asyncFiles.withRawResponse();
        }

        /**
         * The {@code async_jobs} operations.
         *
         * @return the operations
         */
        public DeferredInferenceAsyncJobs.WithRawResponse asyncJobs() {
            return DeferredInference.this.asyncJobs.withRawResponse();
        }

        /**
         * How many batches, async requests and files the organization has: the totals of the three
         * lists of the Deferred page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncCounts> listOrganizationSapienceAsyncCounts(
                final UUID organizationId) {
            return listOrganizationSapienceAsyncCounts(organizationId, RequestOptions.none());
        }

        /**
         * How many batches, async requests and files the organization has: the totals of the three
         * lists of the Deferred page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncCounts> listOrganizationSapienceAsyncCounts(
                final UUID organizationId, final RequestOptions requestOptions) {
            return DeferredInference.this
                    .exchangeListOrganizationSapienceAsyncCounts(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * How long the organization keeps the content of its batches and async requests after they
         * end: the value in force, where it comes from, and the bounds of a new value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncRetentionView> retrieveOrganizationSapienceAsyncRetention(
                final UUID organizationId) {
            return retrieveOrganizationSapienceAsyncRetention(
                    organizationId, RequestOptions.none());
        }

        /**
         * How long the organization keeps the content of its batches and async requests after they
         * end: the value in force, where it comes from, and the bounds of a new value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncRetentionView> retrieveOrganizationSapienceAsyncRetention(
                final UUID organizationId, final RequestOptions requestOptions) {
            return DeferredInference.this
                    .exchangeRetrieveOrganizationSapienceAsyncRetention(
                            organizationId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncRetentionView> updateOrganizationSapienceAsyncRetention(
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
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncRetentionView> updateOrganizationSapienceAsyncRetention(
                final UUID organizationId,
                final SetLlmAsyncRetentionBody setLlmAsyncRetentionBody,
                final RequestOptions requestOptions) {
            return DeferredInference.this
                    .exchangeUpdateOrganizationSapienceAsyncRetention(
                            organizationId, setLlmAsyncRetentionBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Stored bytes and queued items of the organization against the platform's limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncUsageView> retrieveOrganizationSapienceAsyncUsage(
                final UUID organizationId) {
            return retrieveOrganizationSapienceAsyncUsage(organizationId, RequestOptions.none());
        }

        /**
         * Stored bytes and queued items of the organization against the platform's limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LlmAsyncUsageView> retrieveOrganizationSapienceAsyncUsage(
                final UUID organizationId, final RequestOptions requestOptions) {
            return DeferredInference.this
                    .exchangeRetrieveOrganizationSapienceAsyncUsage(organizationId, requestOptions)
                    .sendRaw();
        }
    }
}
