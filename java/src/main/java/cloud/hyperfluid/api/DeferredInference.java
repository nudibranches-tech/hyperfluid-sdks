// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.LlmAsyncUsageView;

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
