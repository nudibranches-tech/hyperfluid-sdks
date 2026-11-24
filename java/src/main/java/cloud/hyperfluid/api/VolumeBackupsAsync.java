// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateVolumeBackupRequest;
import cloud.hyperfluid.models.CreateVolumeRestoreRequest;
import cloud.hyperfluid.models.ForgeAlignmentResponse;
import cloud.hyperfluid.models.VolumeBackupCoverageResponse;
import cloud.hyperfluid.models.VolumeBackupResponse;
import cloud.hyperfluid.models.VolumeRestoreResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code volume_backups} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class VolumeBackupsAsync {
    private final VolumeBackups sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public VolumeBackupsAsync(VolumeBackups sync) {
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
     * Which of the source control forge's restore points its database can come back to: the
     * database's archive window, the points inside it and the newest of them, the one to propose.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param consumerName the {@code consumer_name} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<ForgeAlignmentResponse>
            retrieveOrganizationHarborVolumeBackupAlignment(
                    final UUID organizationId, final UUID harborId, final String consumerName) {
        return retrieveOrganizationHarborVolumeBackupAlignment(
                organizationId, harborId, consumerName, RequestOptions.none());
    }

    /**
     * Which of the source control forge's restore points its database can come back to: the
     * database's archive window, the points inside it and the newest of them, the one to propose.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param consumerName the {@code consumer_name} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ForgeAlignmentResponse>
            retrieveOrganizationHarborVolumeBackupAlignment(
                    final UUID organizationId,
                    final UUID harborId,
                    final String consumerName,
                    final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborVolumeBackupAlignment(
                        organizationId, harborId, consumerName, requestOptions)
                .sendAsync();
    }

    /**
     * The backup state of the environment's live volumes: coverage, last success, next run and
     * point count. Filter by app or workstation for its Backups tab.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeBackupCoverageResponse>>
            listOrganizationHarborVolumeBackupCoverage(
                    final UUID organizationId, final UUID harborId) {
        return listOrganizationHarborVolumeBackupCoverage(
                organizationId,
                harborId,
                VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions.none(),
                RequestOptions.none());
    }

    /**
     * The backup state of the environment's live volumes: coverage, last success, next run and
     * point count. Filter by app or workstation for its Backups tab.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeBackupCoverageResponse>>
            listOrganizationHarborVolumeBackupCoverage(
                    final UUID organizationId,
                    final UUID harborId,
                    final VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions options) {
        return listOrganizationHarborVolumeBackupCoverage(
                organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * The backup state of the environment's live volumes: coverage, last success, next run and
     * point count. Filter by app or workstation for its Backups tab.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeBackupCoverageResponse>>
            listOrganizationHarborVolumeBackupCoverage(
                    final UUID organizationId,
                    final UUID harborId,
                    final RequestOptions requestOptions) {
        return listOrganizationHarborVolumeBackupCoverage(
                organizationId,
                harborId,
                VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions.none(),
                requestOptions);
    }

    /**
     * The backup state of the environment's live volumes: coverage, last success, next run and
     * point count. Filter by app or workstation for its Backups tab.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeBackupCoverageResponse>>
            listOrganizationHarborVolumeBackupCoverage(
                    final UUID organizationId,
                    final UUID harborId,
                    final VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationHarborVolumeBackupCoverage(
                        organizationId, harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * The environment's restore points, newest first, deleted apps' and workstations' included.
     *
     * <p>History groups by volume name: a volume deleted and re-created under the same name keeps
     * its earlier points. Another user's workstation points appear only to a caller holding <code>
     * volume_backup:manage_workspaces</code>, and that read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeBackupResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, VolumeBackupsListOptions.none(), RequestOptions.none());
    }

    /**
     * The environment's restore points, newest first, deleted apps' and workstations' included.
     *
     * <p>History groups by volume name: a volume deleted and re-created under the same name keeps
     * its earlier points. Another user's workstation points appear only to a caller holding <code>
     * volume_backup:manage_workspaces</code>, and that read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeBackupResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final VolumeBackupsListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * The environment's restore points, newest first, deleted apps' and workstations' included.
     *
     * <p>History groups by volume name: a volume deleted and re-created under the same name keeps
     * its earlier points. Another user's workstation points appear only to a caller holding <code>
     * volume_backup:manage_workspaces</code>, and that read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeBackupResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, VolumeBackupsListOptions.none(), requestOptions);
    }

    /**
     * The environment's restore points, newest first, deleted apps' and workstations' included.
     *
     * <p>History groups by volume name: a volume deleted and re-created under the same name keeps
     * its earlier points. Another user's workstation points appear only to a caller holding <code>
     * volume_backup:manage_workspaces</code>, and that read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeBackupResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final VolumeBackupsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * Back up a volume now. <code>202</code>: the operator takes the point; poll it until it is no
     * longer <code>in_flight</code>. <code>409</code> while a point of the volume is in flight or
     * the volume is not backed up. A workstation's volume needs its owner, or <code>
     * volume_backup:manage_workspaces</code> (audited).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVolumeBackupRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<VolumeBackupResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeBackupRequest createVolumeBackupRequest) {
        return create(organizationId, harborId, createVolumeBackupRequest, RequestOptions.none());
    }

    /**
     * Back up a volume now. <code>202</code>: the operator takes the point; poll it until it is no
     * longer <code>in_flight</code>. <code>409</code> while a point of the volume is in flight or
     * the volume is not backed up. A workstation's volume needs its owner, or <code>
     * volume_backup:manage_workspaces</code> (audited).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVolumeBackupRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VolumeBackupResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeBackupRequest createVolumeBackupRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, createVolumeBackupRequest, requestOptions)
                .sendAsync();
    }

    /**
     * One restore point. Another user's workstation point is <code>403</code> without <code>
     * volume_backup:manage_workspaces</code>; with it, the read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VolumeBackupResponse> retrieve(
            final UUID organizationId, final UUID harborId, final String name) {
        return retrieve(organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * One restore point. Another user's workstation point is <code>403</code> without <code>
     * volume_backup:manage_workspaces</code>; with it, the read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VolumeBackupResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, name, requestOptions).sendAsync();
    }

    /**
     * The environment's restores, newest first: running, finished and failed ones.
     *
     * <p>A workstation's restore is the user's who asked; another user's appears only to a caller
     * holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeRestoreResponse>> listOrganizationHarborVolumeRestores(
            final UUID organizationId, final UUID harborId) {
        return listOrganizationHarborVolumeRestores(
                organizationId,
                harborId,
                VolumeBackupsListOrganizationHarborVolumeRestoresOptions.none(),
                RequestOptions.none());
    }

    /**
     * The environment's restores, newest first: running, finished and failed ones.
     *
     * <p>A workstation's restore is the user's who asked; another user's appears only to a caller
     * holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeRestoreResponse>> listOrganizationHarborVolumeRestores(
            final UUID organizationId,
            final UUID harborId,
            final VolumeBackupsListOrganizationHarborVolumeRestoresOptions options) {
        return listOrganizationHarborVolumeRestores(
                organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * The environment's restores, newest first: running, finished and failed ones.
     *
     * <p>A workstation's restore is the user's who asked; another user's appears only to a caller
     * holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeRestoreResponse>> listOrganizationHarborVolumeRestores(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return listOrganizationHarborVolumeRestores(
                organizationId,
                harborId,
                VolumeBackupsListOrganizationHarborVolumeRestoresOptions.none(),
                requestOptions);
    }

    /**
     * The environment's restores, newest first: running, finished and failed ones.
     *
     * <p>A workstation's restore is the user's who asked; another user's appears only to a caller
     * holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<VolumeRestoreResponse>> listOrganizationHarborVolumeRestores(
            final UUID organizationId,
            final UUID harborId,
            final VolumeBackupsListOrganizationHarborVolumeRestoresOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationHarborVolumeRestores(
                        organizationId, harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Restores a restore point. <code>202</code>: the operator does the work; poll the restore
     * until it is no longer <code>in_flight</code>. <code>InPlace</code> replaces the volume of the
     * stopped app the point was taken from (<code>409</code> while it runs). With <code>
     * align_database</code>, the source control forge's volume and database come back to the
     * point's time together; the restore stops and restarts the forge itself, and needs <code>
     * app_instance:update</code> on its <code>AppInstance</code> (<code>409</code> when the
     * database's archive does not reach the point, naming the newest point it reaches). <code>
     * NewClaim</code> creates a new volume: a new persistence entry of an app (<code>volume_name
     * </code>), a new app, or a new workstation. It also needs <code>container_app:update</code> on
     * an existing app, and the create permission of a new app or workstation. A workstation's point
     * is its owner's, or <code>volume_backup:manage_workspaces</code>' (audited). An app's point
     * restored into another app also needs <code>container_app:update</code> on the source app, and
     * the points of the source control forge and of template-installed apps only go back to their
     * own app. <code>409</code> for a point that is not complete, a volume another restore still
     * holds, or a volume name already in use; <code>429</code> past the environment's daily limit
     * of restores.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVolumeRestoreRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<VolumeRestoreResponse> createOrganizationHarborVolumeRestore(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeRestoreRequest createVolumeRestoreRequest) {
        return createOrganizationHarborVolumeRestore(
                organizationId, harborId, createVolumeRestoreRequest, RequestOptions.none());
    }

    /**
     * Restores a restore point. <code>202</code>: the operator does the work; poll the restore
     * until it is no longer <code>in_flight</code>. <code>InPlace</code> replaces the volume of the
     * stopped app the point was taken from (<code>409</code> while it runs). With <code>
     * align_database</code>, the source control forge's volume and database come back to the
     * point's time together; the restore stops and restarts the forge itself, and needs <code>
     * app_instance:update</code> on its <code>AppInstance</code> (<code>409</code> when the
     * database's archive does not reach the point, naming the newest point it reaches). <code>
     * NewClaim</code> creates a new volume: a new persistence entry of an app (<code>volume_name
     * </code>), a new app, or a new workstation. It also needs <code>container_app:update</code> on
     * an existing app, and the create permission of a new app or workstation. A workstation's point
     * is its owner's, or <code>volume_backup:manage_workspaces</code>' (audited). An app's point
     * restored into another app also needs <code>container_app:update</code> on the source app, and
     * the points of the source control forge and of template-installed apps only go back to their
     * own app. <code>409</code> for a point that is not complete, a volume another restore still
     * holds, or a volume name already in use; <code>429</code> past the environment's daily limit
     * of restores.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createVolumeRestoreRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VolumeRestoreResponse> createOrganizationHarborVolumeRestore(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeRestoreRequest createVolumeRestoreRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationHarborVolumeRestore(
                        organizationId, harborId, createVolumeRestoreRequest, requestOptions)
                .sendAsync();
    }

    /**
     * One restore. Another user's workstation restore is <code>403</code> without <code>
     * volume_backup:manage_workspaces</code>; with it, the read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VolumeRestoreResponse> retrieveOrganizationHarborVolumeRestore(
            final UUID organizationId, final UUID harborId, final String name) {
        return retrieveOrganizationHarborVolumeRestore(
                organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * One restore. Another user's workstation restore is <code>403</code> without <code>
     * volume_backup:manage_workspaces</code>; with it, the read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VolumeRestoreResponse> retrieveOrganizationHarborVolumeRestore(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationHarborVolumeRestore(
                        organizationId, harborId, name, requestOptions)
                .sendAsync();
    }

    /**
     * Releases the hold of a failed restore: "start with an empty volume". Only a restore that
     * failed after the old volume was deleted, and kept the volume held, can be released (<code>409
     * </code> otherwise); the operator then lets the app create the volume empty. The release is
     * audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborVolumeRestore(
            final UUID organizationId, final UUID harborId, final String name) {
        return deleteOrganizationHarborVolumeRestore(
                organizationId, harborId, name, RequestOptions.none());
    }

    /**
     * Releases the hold of a failed restore: "start with an empty volume". Only a restore that
     * failed after the old volume was deleted, and kept the volume held, can be released (<code>409
     * </code> otherwise); the operator then lets the app create the volume empty. The release is
     * audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationHarborVolumeRestore(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationHarborVolumeRestore(
                        organizationId, harborId, name, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Which of the source control forge's restore points its database can come back to: the
         * database's archive window, the points inside it and the newest of them, the one to
         * propose.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param consumerName the {@code consumer_name} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgeAlignmentResponse>>
                retrieveOrganizationHarborVolumeBackupAlignment(
                        final UUID organizationId, final UUID harborId, final String consumerName) {
            return retrieveOrganizationHarborVolumeBackupAlignment(
                    organizationId, harborId, consumerName, RequestOptions.none());
        }

        /**
         * Which of the source control forge's restore points its database can come back to: the
         * database's archive window, the points inside it and the newest of them, the one to
         * propose.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param consumerName the {@code consumer_name} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgeAlignmentResponse>>
                retrieveOrganizationHarborVolumeBackupAlignment(
                        final UUID organizationId,
                        final UUID harborId,
                        final String consumerName,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborVolumeBackupAlignment(
                            organizationId, harborId, consumerName, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The backup state of the environment's live volumes: coverage, last success, next run and
         * point count. Filter by app or workstation for its Backups tab.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeBackupCoverageResponse>>>
                listOrganizationHarborVolumeBackupCoverage(
                        final UUID organizationId, final UUID harborId) {
            return listOrganizationHarborVolumeBackupCoverage(
                    organizationId,
                    harborId,
                    VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The backup state of the environment's live volumes: coverage, last success, next run and
         * point count. Filter by app or workstation for its Backups tab.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeBackupCoverageResponse>>>
                listOrganizationHarborVolumeBackupCoverage(
                        final UUID organizationId,
                        final UUID harborId,
                        final VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions
                                options) {
            return listOrganizationHarborVolumeBackupCoverage(
                    organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * The backup state of the environment's live volumes: coverage, last success, next run and
         * point count. Filter by app or workstation for its Backups tab.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeBackupCoverageResponse>>>
                listOrganizationHarborVolumeBackupCoverage(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return listOrganizationHarborVolumeBackupCoverage(
                    organizationId,
                    harborId,
                    VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions.none(),
                    requestOptions);
        }

        /**
         * The backup state of the environment's live volumes: coverage, last success, next run and
         * point count. Filter by app or workstation for its Backups tab.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeBackupCoverageResponse>>>
                listOrganizationHarborVolumeBackupCoverage(
                        final UUID organizationId,
                        final UUID harborId,
                        final VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions
                                options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationHarborVolumeBackupCoverage(
                            organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The environment's restore points, newest first, deleted apps' and workstations' included.
         *
         * <p>History groups by volume name: a volume deleted and re-created under the same name
         * keeps its earlier points. Another user's workstation points appear only to a caller
         * holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeBackupResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId,
                    harborId,
                    VolumeBackupsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The environment's restore points, newest first, deleted apps' and workstations' included.
         *
         * <p>History groups by volume name: a volume deleted and re-created under the same name
         * keeps its earlier points. Another user's workstation points appear only to a caller
         * holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeBackupResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final VolumeBackupsListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * The environment's restore points, newest first, deleted apps' and workstations' included.
         *
         * <p>History groups by volume name: a volume deleted and re-created under the same name
         * keeps its earlier points. Another user's workstation points appear only to a caller
         * holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeBackupResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, VolumeBackupsListOptions.none(), requestOptions);
        }

        /**
         * The environment's restore points, newest first, deleted apps' and workstations' included.
         *
         * <p>History groups by volume name: a volume deleted and re-created under the same name
         * keeps its earlier points. Another user's workstation points appear only to a caller
         * holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeBackupResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final VolumeBackupsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Back up a volume now. <code>202</code>: the operator takes the point; poll it until it is
         * no longer <code>in_flight</code>. <code>409</code> while a point of the volume is in
         * flight or the volume is not backed up. A workstation's volume needs its owner, or <code>
         * volume_backup:manage_workspaces</code> (audited).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVolumeBackupRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeBackupResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateVolumeBackupRequest createVolumeBackupRequest) {
            return create(
                    organizationId, harborId, createVolumeBackupRequest, RequestOptions.none());
        }

        /**
         * Back up a volume now. <code>202</code>: the operator takes the point; poll it until it is
         * no longer <code>in_flight</code>. <code>409</code> while a point of the volume is in
         * flight or the volume is not backed up. A workstation's volume needs its owner, or <code>
         * volume_backup:manage_workspaces</code> (audited).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVolumeBackupRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeBackupResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateVolumeBackupRequest createVolumeBackupRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, createVolumeBackupRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One restore point. Another user's workstation point is <code>403</code> without <code>
         * volume_backup:manage_workspaces</code>; with it, the read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeBackupResponse>> retrieve(
                final UUID organizationId, final UUID harborId, final String name) {
            return retrieve(organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * One restore point. Another user's workstation point is <code>403</code> without <code>
         * volume_backup:manage_workspaces</code>; with it, the read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeBackupResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The environment's restores, newest first: running, finished and failed ones.
         *
         * <p>A workstation's restore is the user's who asked; another user's appears only to a
         * caller holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeRestoreResponse>>>
                listOrganizationHarborVolumeRestores(
                        final UUID organizationId, final UUID harborId) {
            return listOrganizationHarborVolumeRestores(
                    organizationId,
                    harborId,
                    VolumeBackupsListOrganizationHarborVolumeRestoresOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The environment's restores, newest first: running, finished and failed ones.
         *
         * <p>A workstation's restore is the user's who asked; another user's appears only to a
         * caller holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeRestoreResponse>>>
                listOrganizationHarborVolumeRestores(
                        final UUID organizationId,
                        final UUID harborId,
                        final VolumeBackupsListOrganizationHarborVolumeRestoresOptions options) {
            return listOrganizationHarborVolumeRestores(
                    organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * The environment's restores, newest first: running, finished and failed ones.
         *
         * <p>A workstation's restore is the user's who asked; another user's appears only to a
         * caller holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeRestoreResponse>>>
                listOrganizationHarborVolumeRestores(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return listOrganizationHarborVolumeRestores(
                    organizationId,
                    harborId,
                    VolumeBackupsListOrganizationHarborVolumeRestoresOptions.none(),
                    requestOptions);
        }

        /**
         * The environment's restores, newest first: running, finished and failed ones.
         *
         * <p>A workstation's restore is the user's who asked; another user's appears only to a
         * caller holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<VolumeRestoreResponse>>>
                listOrganizationHarborVolumeRestores(
                        final UUID organizationId,
                        final UUID harborId,
                        final VolumeBackupsListOrganizationHarborVolumeRestoresOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationHarborVolumeRestores(
                            organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Restores a restore point. <code>202</code>: the operator does the work; poll the restore
         * until it is no longer <code>in_flight</code>. <code>InPlace</code> replaces the volume of
         * the stopped app the point was taken from (<code>409</code> while it runs). With <code>
         * align_database</code>, the source control forge's volume and database come back to the
         * point's time together; the restore stops and restarts the forge itself, and needs <code>
         * app_instance:update</code> on its <code>AppInstance</code> (<code>409</code> when the
         * database's archive does not reach the point, naming the newest point it reaches). <code>
         * NewClaim</code> creates a new volume: a new persistence entry of an app (<code>
         * volume_name</code>), a new app, or a new workstation. It also needs <code>
         * container_app:update</code> on an existing app, and the create permission of a new app or
         * workstation. A workstation's point is its owner's, or <code>
         * volume_backup:manage_workspaces</code>' (audited). An app's point restored into another
         * app also needs <code>container_app:update</code> on the source app, and the points of the
         * source control forge and of template-installed apps only go back to their own app. <code>
         * 409</code> for a point that is not complete, a volume another restore still holds, or a
         * volume name already in use; <code>429</code> past the environment's daily limit of
         * restores.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVolumeRestoreRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeRestoreResponse>>
                createOrganizationHarborVolumeRestore(
                        final UUID organizationId,
                        final UUID harborId,
                        final CreateVolumeRestoreRequest createVolumeRestoreRequest) {
            return createOrganizationHarborVolumeRestore(
                    organizationId, harborId, createVolumeRestoreRequest, RequestOptions.none());
        }

        /**
         * Restores a restore point. <code>202</code>: the operator does the work; poll the restore
         * until it is no longer <code>in_flight</code>. <code>InPlace</code> replaces the volume of
         * the stopped app the point was taken from (<code>409</code> while it runs). With <code>
         * align_database</code>, the source control forge's volume and database come back to the
         * point's time together; the restore stops and restarts the forge itself, and needs <code>
         * app_instance:update</code> on its <code>AppInstance</code> (<code>409</code> when the
         * database's archive does not reach the point, naming the newest point it reaches). <code>
         * NewClaim</code> creates a new volume: a new persistence entry of an app (<code>
         * volume_name</code>), a new app, or a new workstation. It also needs <code>
         * container_app:update</code> on an existing app, and the create permission of a new app or
         * workstation. A workstation's point is its owner's, or <code>
         * volume_backup:manage_workspaces</code>' (audited). An app's point restored into another
         * app also needs <code>container_app:update</code> on the source app, and the points of the
         * source control forge and of template-installed apps only go back to their own app. <code>
         * 409</code> for a point that is not complete, a volume another restore still holds, or a
         * volume name already in use; <code>429</code> past the environment's daily limit of
         * restores.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createVolumeRestoreRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeRestoreResponse>>
                createOrganizationHarborVolumeRestore(
                        final UUID organizationId,
                        final UUID harborId,
                        final CreateVolumeRestoreRequest createVolumeRestoreRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationHarborVolumeRestore(
                            organizationId, harborId, createVolumeRestoreRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One restore. Another user's workstation restore is <code>403</code> without <code>
         * volume_backup:manage_workspaces</code>; with it, the read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeRestoreResponse>>
                retrieveOrganizationHarborVolumeRestore(
                        final UUID organizationId, final UUID harborId, final String name) {
            return retrieveOrganizationHarborVolumeRestore(
                    organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * One restore. Another user's workstation restore is <code>403</code> without <code>
         * volume_backup:manage_workspaces</code>; with it, the read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VolumeRestoreResponse>>
                retrieveOrganizationHarborVolumeRestore(
                        final UUID organizationId,
                        final UUID harborId,
                        final String name,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationHarborVolumeRestore(
                            organizationId, harborId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Releases the hold of a failed restore: "start with an empty volume". Only a restore that
         * failed after the old volume was deleted, and kept the volume held, can be released (
         * <code>409</code> otherwise); the operator then lets the app create the volume empty. The
         * release is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationHarborVolumeRestore(
                final UUID organizationId, final UUID harborId, final String name) {
            return deleteOrganizationHarborVolumeRestore(
                    organizationId, harborId, name, RequestOptions.none());
        }

        /**
         * Releases the hold of a failed restore: "start with an empty volume". Only a restore that
         * failed after the old volume was deleted, and kept the volume held, can be released (
         * <code>409</code> otherwise); the operator then lets the app create the volume empty. The
         * release is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationHarborVolumeRestore(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationHarborVolumeRestore(
                            organizationId, harborId, name, requestOptions)
                    .sendRawAsync();
        }
    }
}
