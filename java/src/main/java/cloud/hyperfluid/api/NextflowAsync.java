// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateNextflowCrdRequestBody;
import cloud.hyperfluid.models.NextflowCrdResponse;
import cloud.hyperfluid.models.NextflowDefaultsResponse;
import cloud.hyperfluid.models.NextflowResponse;
import cloud.hyperfluid.models.PatchNextflowCrdRequestBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code nextflow} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class NextflowAsync {
    private final Nextflow sync;
    private final WithRawResponse withRawResponse;

    private final NextflowRunsAsync runs;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public NextflowAsync(Nextflow sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.runs = new NextflowRunsAsync(sync.runs());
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
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public NextflowRunsAsync runs() {
        return runs;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, NextflowListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowResponse>> list(
            final UUID organizationId, final UUID harborId, final NextflowListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, NextflowListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final NextflowListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createNextflowCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<NextflowResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateNextflowCrdRequestBody createNextflowCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createNextflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createNextflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateNextflowCrdRequestBody createNextflowCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId, harborId, createNextflowCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<NextflowDefaultsResponse> listDefaults(
            final UUID organizationId, final UUID harborId) {
        return listDefaults(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowDefaultsResponse> listDefaults(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListDefaults(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<NextflowResponse> retrieve(
            final UUID organizationId, final UUID nextflowId) {
        return retrieve(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowResponse> retrieve(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, nextflowId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<NextflowCrdResponse> retrieveCrd(
            final UUID organizationId, final UUID nextflowId) {
        return retrieveCrd(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowCrdResponse> retrieveCrd(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, nextflowId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID nextflowId) {
        return deleteCrd(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, nextflowId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param patchNextflowCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID nextflowId,
            final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody) {
        return updateCrd(
                organizationId, nextflowId, patchNextflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param patchNextflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID nextflowId,
            final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId, nextflowId, patchNextflowCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public NextflowRunsAsync.WithRawResponse runs() {
            return NextflowAsync.this.runs.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId, harborId, NextflowListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowResponse>>> list(
                final UUID organizationId, final UUID harborId, final NextflowListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, NextflowListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final NextflowListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createNextflowCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateNextflowCrdRequestBody createNextflowCrdRequestBody) {
            return createCrd(
                    organizationId, harborId, createNextflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createNextflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateNextflowCrdRequestBody createNextflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId, harborId, createNextflowCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowDefaultsResponse>> listDefaults(
                final UUID organizationId, final UUID harborId) {
            return listDefaults(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowDefaultsResponse>> listDefaults(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListDefaults(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowResponse>> retrieve(
                final UUID organizationId, final UUID nextflowId) {
            return retrieve(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowResponse>> retrieve(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, nextflowId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowCrdResponse>> retrieveCrd(
                final UUID organizationId, final UUID nextflowId) {
            return retrieveCrd(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowCrdResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, nextflowId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID nextflowId) {
            return deleteCrd(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, nextflowId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param patchNextflowCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody) {
            return updateCrd(
                    organizationId, nextflowId, patchNextflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param patchNextflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId, nextflowId, patchNextflowCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
