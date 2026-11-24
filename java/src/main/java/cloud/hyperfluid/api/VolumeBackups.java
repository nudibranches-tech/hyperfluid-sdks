// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateVolumeBackupRequest;
import cloud.hyperfluid.models.CreateVolumeRestoreRequest;
import cloud.hyperfluid.models.ForgeAlignmentResponse;
import cloud.hyperfluid.models.VolumeBackupCoverageResponse;
import cloud.hyperfluid.models.VolumeBackupResponse;
import cloud.hyperfluid.models.VolumeBackupSourceKind;
import cloud.hyperfluid.models.VolumeRestoreResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code volume_backups} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class VolumeBackups {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public VolumeBackups(HyperfluidHttpClient client) {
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
     * Which of the source control forge's restore points its database can come back to: the
     * database's archive window, the points inside it and the newest of them, the one to propose.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param consumerName the {@code consumer_name} required parameter
     * @return the response body
     */
    public ForgeAlignmentResponse retrieveOrganizationHarborVolumeBackupAlignment(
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
     * @return the response body
     */
    public ForgeAlignmentResponse retrieveOrganizationHarborVolumeBackupAlignment(
            final UUID organizationId,
            final UUID harborId,
            final String consumerName,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationHarborVolumeBackupAlignment(
                        organizationId, harborId, consumerName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ForgeAlignmentResponse>
            exchangeRetrieveOrganizationHarborVolumeBackupAlignment(
                    final UUID organizationId,
                    final UUID harborId,
                    final String consumerName,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(consumerName, "consumer_name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volume-backup-alignment");
        url.addQueryParameter("consumer_name", consumerName);
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ForgeAlignmentResponse.class);
    }

    /**
     * The backup state of the environment's live volumes: coverage, last success, next run and
     * point count. Filter by app or workstation for its Backups tab.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<VolumeBackupCoverageResponse> listOrganizationHarborVolumeBackupCoverage(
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
     * @return the response body
     */
    public List<VolumeBackupCoverageResponse> listOrganizationHarborVolumeBackupCoverage(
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
     * @return the response body
     */
    public List<VolumeBackupCoverageResponse> listOrganizationHarborVolumeBackupCoverage(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public List<VolumeBackupCoverageResponse> listOrganizationHarborVolumeBackupCoverage(
            final UUID organizationId,
            final UUID harborId,
            final VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationHarborVolumeBackupCoverage(
                        organizationId, harborId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<VolumeBackupCoverageResponse>>
            exchangeListOrganizationHarborVolumeBackupCoverage(
                    final UUID organizationId,
                    final UUID harborId,
                    final VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volume-backup-coverage");
        VolumeBackupSourceKind value1 = options.sourceKind().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("source_kind", Utils.serializeQueryParam(value1));
        }
        String value2 = options.sourceName().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("source_name", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<VolumeBackupCoverageResponse>>() {});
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
     * @return the response body
     */
    public List<VolumeBackupResponse> list(final UUID organizationId, final UUID harborId) {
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
     * @return the response body
     */
    public List<VolumeBackupResponse> list(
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
     * @return the response body
     */
    public List<VolumeBackupResponse> list(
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
     * @return the response body
     */
    public List<VolumeBackupResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final VolumeBackupsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<VolumeBackupResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final VolumeBackupsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volume-backups");
        VolumeBackupSourceKind value1 = options.sourceKind().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("source_kind", Utils.serializeQueryParam(value1));
        }
        String value2 = options.sourceName().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("source_name", value2);
        }
        String value3 = options.claimName().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("claim_name", value3);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<VolumeBackupResponse>>() {});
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
     * @return the response body
     */
    public VolumeBackupResponse create(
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
     * @return the response body
     */
    public VolumeBackupResponse create(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeBackupRequest createVolumeBackupRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, createVolumeBackupRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VolumeBackupResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeBackupRequest createVolumeBackupRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createVolumeBackupRequest, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volume-backups")
                        .build();
        return client.call("POST", url)
                .json(createVolumeBackupRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(VolumeBackupResponse.class);
    }

    /**
     * One restore point. Another user's workstation point is <code>403</code> without <code>
     * volume_backup:manage_workspaces</code>; with it, the read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public VolumeBackupResponse retrieve(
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
     * @return the response body
     */
    public VolumeBackupResponse retrieve(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VolumeBackupResponse> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volume-backups")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(VolumeBackupResponse.class);
    }

    /**
     * The environment's restores, newest first: running, finished and failed ones.
     *
     * <p>A workstation's restore is the user's who asked; another user's appears only to a caller
     * holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<VolumeRestoreResponse> listOrganizationHarborVolumeRestores(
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
     * @return the response body
     */
    public List<VolumeRestoreResponse> listOrganizationHarborVolumeRestores(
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
     * @return the response body
     */
    public List<VolumeRestoreResponse> listOrganizationHarborVolumeRestores(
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
     * @return the response body
     */
    public List<VolumeRestoreResponse> listOrganizationHarborVolumeRestores(
            final UUID organizationId,
            final UUID harborId,
            final VolumeBackupsListOrganizationHarborVolumeRestoresOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationHarborVolumeRestores(
                        organizationId, harborId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<VolumeRestoreResponse>>
            exchangeListOrganizationHarborVolumeRestores(
                    final UUID organizationId,
                    final UUID harborId,
                    final VolumeBackupsListOrganizationHarborVolumeRestoresOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volume-restores");
        VolumeBackupSourceKind value1 = options.consumerKind().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("consumer_kind", Utils.serializeQueryParam(value1));
        }
        String value2 = options.consumerName().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("consumer_name", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<VolumeRestoreResponse>>() {});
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
     * @return the response body
     */
    public VolumeRestoreResponse createOrganizationHarborVolumeRestore(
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
     * @return the response body
     */
    public VolumeRestoreResponse createOrganizationHarborVolumeRestore(
            final UUID organizationId,
            final UUID harborId,
            final CreateVolumeRestoreRequest createVolumeRestoreRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationHarborVolumeRestore(
                        organizationId, harborId, createVolumeRestoreRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VolumeRestoreResponse>
            exchangeCreateOrganizationHarborVolumeRestore(
                    final UUID organizationId,
                    final UUID harborId,
                    final CreateVolumeRestoreRequest createVolumeRestoreRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createVolumeRestoreRequest, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volume-restores")
                        .build();
        return client.call("POST", url)
                .json(createVolumeRestoreRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "429")
                .options(requestOptions)
                .returning(VolumeRestoreResponse.class);
    }

    /**
     * One restore. Another user's workstation restore is <code>403</code> without <code>
     * volume_backup:manage_workspaces</code>; with it, the read is audited.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public VolumeRestoreResponse retrieveOrganizationHarborVolumeRestore(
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
     * @return the response body
     */
    public VolumeRestoreResponse retrieveOrganizationHarborVolumeRestore(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationHarborVolumeRestore(
                        organizationId, harborId, name, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<VolumeRestoreResponse>
            exchangeRetrieveOrganizationHarborVolumeRestore(
                    final UUID organizationId,
                    final UUID harborId,
                    final String name,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volume-restores")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(VolumeRestoreResponse.class);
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
     */
    public void deleteOrganizationHarborVolumeRestore(
            final UUID organizationId, final UUID harborId, final String name) {
        deleteOrganizationHarborVolumeRestore(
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
     */
    public void deleteOrganizationHarborVolumeRestore(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        exchangeDeleteOrganizationHarborVolumeRestore(
                        organizationId, harborId, name, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationHarborVolumeRestore(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("volume-restores")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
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
         * @return the status, headers and body
         */
        public ApiResponse<ForgeAlignmentResponse> retrieveOrganizationHarborVolumeBackupAlignment(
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
         * @return the status, headers and body
         */
        public ApiResponse<ForgeAlignmentResponse> retrieveOrganizationHarborVolumeBackupAlignment(
                final UUID organizationId,
                final UUID harborId,
                final String consumerName,
                final RequestOptions requestOptions) {
            return VolumeBackups.this
                    .exchangeRetrieveOrganizationHarborVolumeBackupAlignment(
                            organizationId, harborId, consumerName, requestOptions)
                    .sendRaw();
        }

        /**
         * The backup state of the environment's live volumes: coverage, last success, next run and
         * point count. Filter by app or workstation for its Backups tab.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeBackupCoverageResponse>>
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeBackupCoverageResponse>>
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeBackupCoverageResponse>>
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeBackupCoverageResponse>>
                listOrganizationHarborVolumeBackupCoverage(
                        final UUID organizationId,
                        final UUID harborId,
                        final VolumeBackupsListOrganizationHarborVolumeBackupCoverageOptions
                                options,
                        final RequestOptions requestOptions) {
            return VolumeBackups.this
                    .exchangeListOrganizationHarborVolumeBackupCoverage(
                            organizationId, harborId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeBackupResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeBackupResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeBackupResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeBackupResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final VolumeBackupsListOptions options,
                final RequestOptions requestOptions) {
            return VolumeBackups.this
                    .exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<VolumeBackupResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<VolumeBackupResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateVolumeBackupRequest createVolumeBackupRequest,
                final RequestOptions requestOptions) {
            return VolumeBackups.this
                    .exchangeCreate(
                            organizationId, harborId, createVolumeBackupRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * One restore point. Another user's workstation point is <code>403</code> without <code>
         * volume_backup:manage_workspaces</code>; with it, the read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VolumeBackupResponse> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<VolumeBackupResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return VolumeBackups.this
                    .exchangeRetrieve(organizationId, harborId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * The environment's restores, newest first: running, finished and failed ones.
         *
         * <p>A workstation's restore is the user's who asked; another user's appears only to a
         * caller holding <code>volume_backup:manage_workspaces</code>, and that read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeRestoreResponse>> listOrganizationHarborVolumeRestores(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeRestoreResponse>> listOrganizationHarborVolumeRestores(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeRestoreResponse>> listOrganizationHarborVolumeRestores(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<VolumeRestoreResponse>> listOrganizationHarborVolumeRestores(
                final UUID organizationId,
                final UUID harborId,
                final VolumeBackupsListOrganizationHarborVolumeRestoresOptions options,
                final RequestOptions requestOptions) {
            return VolumeBackups.this
                    .exchangeListOrganizationHarborVolumeRestores(
                            organizationId, harborId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<VolumeRestoreResponse> createOrganizationHarborVolumeRestore(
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
         * @return the status, headers and body
         */
        public ApiResponse<VolumeRestoreResponse> createOrganizationHarborVolumeRestore(
                final UUID organizationId,
                final UUID harborId,
                final CreateVolumeRestoreRequest createVolumeRestoreRequest,
                final RequestOptions requestOptions) {
            return VolumeBackups.this
                    .exchangeCreateOrganizationHarborVolumeRestore(
                            organizationId, harborId, createVolumeRestoreRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * One restore. Another user's workstation restore is <code>403</code> without <code>
         * volume_backup:manage_workspaces</code>; with it, the read is audited.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VolumeRestoreResponse> retrieveOrganizationHarborVolumeRestore(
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
         * @return the status, headers and body
         */
        public ApiResponse<VolumeRestoreResponse> retrieveOrganizationHarborVolumeRestore(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return VolumeBackups.this
                    .exchangeRetrieveOrganizationHarborVolumeRestore(
                            organizationId, harborId, name, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborVolumeRestore(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationHarborVolumeRestore(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return VolumeBackups.this
                    .exchangeDeleteOrganizationHarborVolumeRestore(
                            organizationId, harborId, name, requestOptions)
                    .sendRaw();
        }
    }
}
