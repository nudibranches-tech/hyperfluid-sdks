// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BackupTargetCrdSpecResponse;
import cloud.hyperfluid.models.BackupTargetResponse;
import cloud.hyperfluid.models.BackupTargetVolumePointsResponse;
import cloud.hyperfluid.models.CreateBackupTargetCrdRequestBody;
import cloud.hyperfluid.models.PatchBackupTargetCrdRequestBody;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code backup_targets} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class BackupTargets {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public BackupTargets(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @return the response body
     */
    public BackupTargetResponse retrieve(final UUID organizationId, final UUID backupTargetId) {
        return retrieve(organizationId, backupTargetId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BackupTargetResponse retrieve(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, backupTargetId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BackupTargetResponse> exchangeRetrieve(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(backupTargetId, "backup_target_id");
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
                        .addPathSegments("backup-targets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "backup_target_id",
                                        Utils.encodePathParam(
                                                "backup_target_id",
                                                backupTargetId,
                                                "simple",
                                                false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(BackupTargetResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @return the response body
     */
    public BackupTargetCrdSpecResponse retrieveCrd(
            final UUID organizationId, final UUID backupTargetId) {
        return retrieveCrd(organizationId, backupTargetId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BackupTargetCrdSpecResponse retrieveCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, backupTargetId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BackupTargetCrdSpecResponse> exchangeRetrieveCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(backupTargetId, "backup_target_id");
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
                        .addPathSegments("backup-targets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "backup_target_id",
                                        Utils.encodePathParam(
                                                "backup_target_id",
                                                backupTargetId,
                                                "simple",
                                                false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(BackupTargetCrdSpecResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID backupTargetId) {
        deleteCrd(organizationId, backupTargetId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, backupTargetId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(backupTargetId, "backup_target_id");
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
                        .addPathSegments("backup-targets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "backup_target_id",
                                        Utils.encodePathParam(
                                                "backup_target_id",
                                                backupTargetId,
                                                "simple",
                                                false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @param patchBackupTargetCrdRequestBody the request body
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final PatchBackupTargetCrdRequestBody patchBackupTargetCrdRequestBody) {
        updateCrd(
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
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final PatchBackupTargetCrdRequestBody patchBackupTargetCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateCrd(
                        organizationId,
                        backupTargetId,
                        patchBackupTargetCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateCrd(
            final UUID organizationId,
            final UUID backupTargetId,
            final PatchBackupTargetCrdRequestBody patchBackupTargetCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(backupTargetId, "backup_target_id");
        Objects.requireNonNull(patchBackupTargetCrdRequestBody, "body");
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
                        .addPathSegments("backup-targets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "backup_target_id",
                                        Utils.encodePathParam(
                                                "backup_target_id",
                                                backupTargetId,
                                                "simple",
                                                false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchBackupTargetCrdRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupTargetId the {@code backup_target_id} path parameter
     * @return the response body
     */
    public BackupTargetVolumePointsResponse listVolumePoints(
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
     * @return the response body
     */
    public BackupTargetVolumePointsResponse listVolumePoints(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        return exchangeListVolumePoints(organizationId, backupTargetId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BackupTargetVolumePointsResponse> exchangeListVolumePoints(
            final UUID organizationId,
            final UUID backupTargetId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(backupTargetId, "backup_target_id");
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
                        .addPathSegments("backup-targets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "backup_target_id",
                                        Utils.encodePathParam(
                                                "backup_target_id",
                                                backupTargetId,
                                                "simple",
                                                false)))
                        .addPathSegments("volume-points")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(BackupTargetVolumePointsResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<BackupTargetResponse> list(final UUID organizationId, final UUID harborId) {
        return list(
                organizationId, harborId, BackupTargetsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<BackupTargetResponse> list(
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
     * @return the response body
     */
    public List<BackupTargetResponse> list(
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
     * @return the response body
     */
    public List<BackupTargetResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final BackupTargetsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<BackupTargetResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final BackupTargetsListOptions options,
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
                        .addPathSegments("backup-targets");
        String value1 = options.slug().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("slug", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<BackupTargetResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createBackupTargetCrdRequestBody the request body
     * @return the response body
     */
    public BackupTargetResponse createCrd(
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
     * @return the response body
     */
    public BackupTargetResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateBackupTargetCrdRequestBody createBackupTargetCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId, harborId, createBackupTargetCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BackupTargetResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateBackupTargetCrdRequestBody createBackupTargetCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createBackupTargetCrdRequestBody, "body");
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
                        .addPathSegments("backup-targets/crd")
                        .build();
        return client.call("POST", url)
                .json(createBackupTargetCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(BackupTargetResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BackupTargetResponse> retrieve(
                final UUID organizationId, final UUID backupTargetId) {
            return retrieve(organizationId, backupTargetId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BackupTargetResponse> retrieve(
                final UUID organizationId,
                final UUID backupTargetId,
                final RequestOptions requestOptions) {
            return BackupTargets.this
                    .exchangeRetrieve(organizationId, backupTargetId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BackupTargetCrdSpecResponse> retrieveCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<BackupTargetCrdSpecResponse> retrieveCrd(
                final UUID organizationId,
                final UUID backupTargetId,
                final RequestOptions requestOptions) {
            return BackupTargets.this
                    .exchangeRetrieveCrd(organizationId, backupTargetId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID backupTargetId) {
            return deleteCrd(organizationId, backupTargetId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID backupTargetId,
                final RequestOptions requestOptions) {
            return BackupTargets.this
                    .exchangeDeleteCrd(organizationId, backupTargetId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @param patchBackupTargetCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID backupTargetId,
                final PatchBackupTargetCrdRequestBody patchBackupTargetCrdRequestBody,
                final RequestOptions requestOptions) {
            return BackupTargets.this
                    .exchangeUpdateCrd(
                            organizationId,
                            backupTargetId,
                            patchBackupTargetCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/backup-targets/{backup_target_id}/volume-points}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupTargetId the {@code backup_target_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BackupTargetVolumePointsResponse> listVolumePoints(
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
         * @return the status, headers and body
         */
        public ApiResponse<BackupTargetVolumePointsResponse> listVolumePoints(
                final UUID organizationId,
                final UUID backupTargetId,
                final RequestOptions requestOptions) {
            return BackupTargets.this
                    .exchangeListVolumePoints(organizationId, backupTargetId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<BackupTargetResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<BackupTargetResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<BackupTargetResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<BackupTargetResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final BackupTargetsListOptions options,
                final RequestOptions requestOptions) {
            return BackupTargets.this
                    .exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/backup-targets/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createBackupTargetCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<BackupTargetResponse> createCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<BackupTargetResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateBackupTargetCrdRequestBody createBackupTargetCrdRequestBody,
                final RequestOptions requestOptions) {
            return BackupTargets.this
                    .exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createBackupTargetCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
