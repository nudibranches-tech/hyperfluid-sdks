// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BackupTargetCrdSpecResponse;
import cloud.hyperfluid.models.BackupTargetResponse;
import cloud.hyperfluid.models.BackupTargetVolumePointsResponse;
import cloud.hyperfluid.models.CreateBackupTargetCrdRequestBody;
import cloud.hyperfluid.models.PatchBackupTargetCrdRequestBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code backup_targets} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class BackupTargetsAsync {
    private final BackupTargets sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public BackupTargetsAsync(BackupTargets sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BackupTargetResponse> retrieve(
            final UUID organizationId, final UUID backupTargetId) {
        return retrieve(organizationId, backupTargetId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BackupTargetResponse> retrieve(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, backupTargetId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BackupTargetCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID backupTargetId) {
        return retrieveCrd(organizationId, backupTargetId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BackupTargetCrdSpecResponse> retrieveCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, backupTargetId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID backupTargetId) {
        return deleteCrd(organizationId, backupTargetId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, backupTargetId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param patchBackupTargetCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final PatchBackupTargetCrdRequestBody patchBackupTargetCrdRequestBody) {
        return updateCrd(
                organizationId,
                backupTargetId,
                patchBackupTargetCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param patchBackupTargetCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final PatchBackupTargetCrdRequestBody patchBackupTargetCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId,
                        backupTargetId,
                        patchBackupTargetCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BackupTargetVolumePointsResponse> listVolumePoints(
            final UUID organizationId, final UUID backupTargetId) {
        return listVolumePoints(organizationId, backupTargetId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BackupTargetVolumePointsResponse> listVolumePoints(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        return sync.exchangeListVolumePoints(organizationId, backupTargetId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<BackupTargetResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, BackupTargetsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<BackupTargetResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final BackupTargetsListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<BackupTargetResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, BackupTargetsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<BackupTargetResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final BackupTargetsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createBackupTargetCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<BackupTargetResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateBackupTargetCrdRequestBody createBackupTargetCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createBackupTargetCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createBackupTargetCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BackupTargetResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateBackupTargetCrdRequestBody createBackupTargetCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId, harborId, createBackupTargetCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BackupTargetResponse>> retrieve(
                final UUID organizationId, final UUID backupTargetId) {
            return retrieve(organizationId, backupTargetId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BackupTargetResponse>> retrieve(
                final UUID organizationId,
                final UUID backupTargetId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, backupTargetId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BackupTargetCrdSpecResponse>> retrieveCrd(
                final UUID organizationId, final UUID backupTargetId) {
            return retrieveCrd(organizationId, backupTargetId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BackupTargetCrdSpecResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID backupTargetId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, backupTargetId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID backupTargetId) {
            return deleteCrd(organizationId, backupTargetId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID backupTargetId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, backupTargetId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @param patchBackupTargetCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID backupTargetId,
                final PatchBackupTargetCrdRequestBody patchBackupTargetCrdRequestBody) {
            return updateCrd(
                    organizationId,
                    backupTargetId,
                    patchBackupTargetCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @param patchBackupTargetCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID backupTargetId,
                final PatchBackupTargetCrdRequestBody patchBackupTargetCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId,
                            backupTargetId,
                            patchBackupTargetCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BackupTargetVolumePointsResponse>> listVolumePoints(
                final UUID organizationId, final UUID backupTargetId) {
            return listVolumePoints(organizationId, backupTargetId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BackupTargetVolumePointsResponse>> listVolumePoints(
                final UUID organizationId,
                final UUID backupTargetId,
                final RequestOptions requestOptions) {
            return sync.exchangeListVolumePoints(organizationId, backupTargetId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BackupTargetResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    BackupTargetsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BackupTargetResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final BackupTargetsListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BackupTargetResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, BackupTargetsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<BackupTargetResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final BackupTargetsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createBackupTargetCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BackupTargetResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateBackupTargetCrdRequestBody createBackupTargetCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createBackupTargetCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createBackupTargetCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BackupTargetResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateBackupTargetCrdRequestBody createBackupTargetCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createBackupTargetCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
