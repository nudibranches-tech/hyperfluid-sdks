// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ComputeDockCrdSpecResponse;
import cloud.hyperfluid.models.ComputeDockResponse;
import cloud.hyperfluid.models.CreateComputeDockCrdRequestBody;
import cloud.hyperfluid.models.PatchComputeDockCrdRequestBody;
import cloud.hyperfluid.models.PatchComputeDockCrdResponse;
import cloud.hyperfluid.models.SignComputeDockSshKeyRequest;
import cloud.hyperfluid.models.SignComputeDockSshKeyResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code compute_docks} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ComputeDocksAsync {
    private final ComputeDocks sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ComputeDocksAsync(ComputeDocks sync) {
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param signComputeDockSshKeyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SignComputeDockSshKeyResponse> sshSign(
            final UUID organizationId,
            final UUID computeDockId,
            final SignComputeDockSshKeyRequest signComputeDockSshKeyRequest) {
        return sshSign(
                organizationId, computeDockId, signComputeDockSshKeyRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param signComputeDockSshKeyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SignComputeDockSshKeyResponse> sshSign(
            final UUID organizationId,
            final UUID computeDockId,
            final SignComputeDockSshKeyRequest signComputeDockSshKeyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSshSign(
                        organizationId, computeDockId, signComputeDockSshKeyRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ComputeDockResponse> retrieve(
            final UUID organizationId, final UUID instanceId) {
        return retrieve(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ComputeDockResponse> retrieve(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ComputeDockCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID instanceId) {
        return retrieveCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ComputeDockCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID instanceId) {
        return deleteCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchComputeDockCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<PatchComputeDockCrdResponse> updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchComputeDockCrdRequestBody patchComputeDockCrdRequestBody) {
        return updateCrd(
                organizationId, instanceId, patchComputeDockCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchComputeDockCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PatchComputeDockCrdResponse> updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchComputeDockCrdRequestBody patchComputeDockCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId, instanceId, patchComputeDockCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ComputeDockResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, ComputeDocksListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<ComputeDockResponse>> list(
            final UUID organizationId, final UUID harborId, final ComputeDocksListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ComputeDockResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, ComputeDocksListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ComputeDockResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final ComputeDocksListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createComputeDockCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ComputeDockResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateComputeDockCrdRequestBody createComputeDockCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createComputeDockCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createComputeDockCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ComputeDockResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateComputeDockCrdRequestBody createComputeDockCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId, harborId, createComputeDockCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param signComputeDockSshKeyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignComputeDockSshKeyResponse>> sshSign(
                final UUID organizationId,
                final UUID computeDockId,
                final SignComputeDockSshKeyRequest signComputeDockSshKeyRequest) {
            return sshSign(
                    organizationId,
                    computeDockId,
                    signComputeDockSshKeyRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param signComputeDockSshKeyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignComputeDockSshKeyResponse>> sshSign(
                final UUID organizationId,
                final UUID computeDockId,
                final SignComputeDockSshKeyRequest signComputeDockSshKeyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSshSign(
                            organizationId,
                            computeDockId,
                            signComputeDockSshKeyRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ComputeDockResponse>> retrieve(
                final UUID organizationId, final UUID instanceId) {
            return retrieve(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ComputeDockResponse>> retrieve(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, instanceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ComputeDockCrdSpecResponse>> retrieveCrd(
                final UUID organizationId, final UUID instanceId) {
            return retrieveCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ComputeDockCrdSpecResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID instanceId) {
            return deleteCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchComputeDockCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PatchComputeDockCrdResponse>> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchComputeDockCrdRequestBody patchComputeDockCrdRequestBody) {
            return updateCrd(
                    organizationId,
                    instanceId,
                    patchComputeDockCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchComputeDockCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PatchComputeDockCrdResponse>> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchComputeDockCrdRequestBody patchComputeDockCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId,
                            instanceId,
                            patchComputeDockCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ComputeDockResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    ComputeDocksListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ComputeDockResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final ComputeDocksListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ComputeDockResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, ComputeDocksListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ComputeDockResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final ComputeDocksListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createComputeDockCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ComputeDockResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateComputeDockCrdRequestBody createComputeDockCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createComputeDockCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createComputeDockCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ComputeDockResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateComputeDockCrdRequestBody createComputeDockCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createComputeDockCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
