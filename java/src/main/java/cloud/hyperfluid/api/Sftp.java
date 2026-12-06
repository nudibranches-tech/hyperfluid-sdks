// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateSftpAccountRequest;
import cloud.hyperfluid.models.PatchSftpAccountRequest;
import cloud.hyperfluid.models.PatchSftpSettingsRequest;
import cloud.hyperfluid.models.SftpAccountView;
import cloud.hyperfluid.models.SftpBucketView;
import cloud.hyperfluid.models.SftpKeyInput;
import cloud.hyperfluid.models.SftpKeyView;
import cloud.hyperfluid.models.SftpSettingsView;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code sftp} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Sftp {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Sftp(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<SftpAccountView> listHarborSftpAccounts(final UUID harborId) {
        return listHarborSftpAccounts(harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SftpAccountView> listHarborSftpAccounts(
            final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListHarborSftpAccounts(harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SftpAccountView>> exchangeListHarborSftpAccounts(
            final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("sftp-accounts")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<SftpAccountView>>() {});
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createSftpAccountRequest the request body
     * @return the response body
     */
    public SftpAccountView createHarborSftpAccount(
            final UUID harborId, final CreateSftpAccountRequest createSftpAccountRequest) {
        return createHarborSftpAccount(harborId, createSftpAccountRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createSftpAccountRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SftpAccountView createHarborSftpAccount(
            final UUID harborId,
            final CreateSftpAccountRequest createSftpAccountRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateHarborSftpAccount(harborId, createSftpAccountRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SftpAccountView> exchangeCreateHarborSftpAccount(
            final UUID harborId,
            final CreateSftpAccountRequest createSftpAccountRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createSftpAccountRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("sftp-accounts")
                        .build();
        return client.call("POST", url)
                .json(createSftpAccountRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422")
                .options(requestOptions)
                .returning(SftpAccountView.class);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @return the response body
     */
    public SftpAccountView retrieveHarborSftpAccount(final UUID harborId, final UUID accountId) {
        return retrieveHarborSftpAccount(harborId, accountId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SftpAccountView retrieveHarborSftpAccount(
            final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
        return exchangeRetrieveHarborSftpAccount(harborId, accountId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SftpAccountView> exchangeRetrieveHarborSftpAccount(
            final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(accountId, "account_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("sftp-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "account_id",
                                        Utils.encodePathParam(
                                                "account_id", accountId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(SftpAccountView.class);
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     */
    public void deleteHarborSftpAccount(final UUID harborId, final UUID accountId) {
        deleteHarborSftpAccount(harborId, accountId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteHarborSftpAccount(
            final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
        exchangeDeleteHarborSftpAccount(harborId, accountId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteHarborSftpAccount(
            final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(accountId, "account_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("sftp-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "account_id",
                                        Utils.encodePathParam(
                                                "account_id", accountId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param patchSftpAccountRequest the request body
     * @return the response body
     */
    public SftpAccountView updateHarborSftpAccount(
            final UUID harborId,
            final UUID accountId,
            final PatchSftpAccountRequest patchSftpAccountRequest) {
        return updateHarborSftpAccount(
                harborId, accountId, patchSftpAccountRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param patchSftpAccountRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SftpAccountView updateHarborSftpAccount(
            final UUID harborId,
            final UUID accountId,
            final PatchSftpAccountRequest patchSftpAccountRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateHarborSftpAccount(
                        harborId, accountId, patchSftpAccountRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SftpAccountView> exchangeUpdateHarborSftpAccount(
            final UUID harborId,
            final UUID accountId,
            final PatchSftpAccountRequest patchSftpAccountRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(accountId, "account_id");
        Objects.requireNonNull(patchSftpAccountRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("sftp-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "account_id",
                                        Utils.encodePathParam(
                                                "account_id", accountId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(patchSftpAccountRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422")
                .options(requestOptions)
                .returning(SftpAccountView.class);
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param sftpKeyInput the request body
     * @return the response body
     */
    public SftpKeyView createHarborSftpAccountKey(
            final UUID harborId, final UUID accountId, final SftpKeyInput sftpKeyInput) {
        return createHarborSftpAccountKey(harborId, accountId, sftpKeyInput, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param sftpKeyInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SftpKeyView createHarborSftpAccountKey(
            final UUID harborId,
            final UUID accountId,
            final SftpKeyInput sftpKeyInput,
            final RequestOptions requestOptions) {
        return exchangeCreateHarborSftpAccountKey(harborId, accountId, sftpKeyInput, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SftpKeyView> exchangeCreateHarborSftpAccountKey(
            final UUID harborId,
            final UUID accountId,
            final SftpKeyInput sftpKeyInput,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(accountId, "account_id");
        Objects.requireNonNull(sftpKeyInput, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("sftp-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "account_id",
                                        Utils.encodePathParam(
                                                "account_id", accountId, "simple", false)))
                        .addPathSegments("keys")
                        .build();
        return client.call("POST", url)
                .json(sftpKeyInput)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(SftpKeyView.class);
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param keyId the {@code key_id} path parameter
     */
    public void deleteHarborSftpAccountKey(
            final UUID harborId, final UUID accountId, final UUID keyId) {
        deleteHarborSftpAccountKey(harborId, accountId, keyId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteHarborSftpAccountKey(
            final UUID harborId,
            final UUID accountId,
            final UUID keyId,
            final RequestOptions requestOptions) {
        exchangeDeleteHarborSftpAccountKey(harborId, accountId, keyId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteHarborSftpAccountKey(
            final UUID harborId,
            final UUID accountId,
            final UUID keyId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(accountId, "account_id");
        Objects.requireNonNull(keyId, "key_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("sftp-accounts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "account_id",
                                        Utils.encodePathParam(
                                                "account_id", accountId, "simple", false)))
                        .addPathSegments("keys")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "key_id",
                                        Utils.encodePathParam("key_id", keyId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<SftpBucketView> listHarborSftpBuckets(final UUID harborId) {
        return listHarborSftpBuckets(harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SftpBucketView> listHarborSftpBuckets(
            final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListHarborSftpBuckets(harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SftpBucketView>> exchangeListHarborSftpBuckets(
            final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("sftp-buckets")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<SftpBucketView>>() {});
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/sftp}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public SftpSettingsView retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/sftp}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SftpSettingsView retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SftpSettingsView> exchangeRetrieve(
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
                        .addPathSegments("storage/sftp")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(SftpSettingsView.class);
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/sftp}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param patchSftpSettingsRequest the request body
     * @return the response body
     */
    public SftpSettingsView update(
            final UUID organizationId, final PatchSftpSettingsRequest patchSftpSettingsRequest) {
        return update(organizationId, patchSftpSettingsRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/sftp}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param patchSftpSettingsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SftpSettingsView update(
            final UUID organizationId,
            final PatchSftpSettingsRequest patchSftpSettingsRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, patchSftpSettingsRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SftpSettingsView> exchangeUpdate(
            final UUID organizationId,
            final PatchSftpSettingsRequest patchSftpSettingsRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(patchSftpSettingsRequest, "body");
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
                        .addPathSegments("storage/sftp")
                        .build();
        return client.call("PATCH", url)
                .json(patchSftpSettingsRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(SftpSettingsView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SftpAccountView>> listHarborSftpAccounts(final UUID harborId) {
            return listHarborSftpAccounts(harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SftpAccountView>> listHarborSftpAccounts(
                final UUID harborId, final RequestOptions requestOptions) {
            return Sftp.this.exchangeListHarborSftpAccounts(harborId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createSftpAccountRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SftpAccountView> createHarborSftpAccount(
                final UUID harborId, final CreateSftpAccountRequest createSftpAccountRequest) {
            return createHarborSftpAccount(
                    harborId, createSftpAccountRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createSftpAccountRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SftpAccountView> createHarborSftpAccount(
                final UUID harborId,
                final CreateSftpAccountRequest createSftpAccountRequest,
                final RequestOptions requestOptions) {
            return Sftp.this
                    .exchangeCreateHarborSftpAccount(
                            harborId, createSftpAccountRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SftpAccountView> retrieveHarborSftpAccount(
                final UUID harborId, final UUID accountId) {
            return retrieveHarborSftpAccount(harborId, accountId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SftpAccountView> retrieveHarborSftpAccount(
                final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
            return Sftp.this
                    .exchangeRetrieveHarborSftpAccount(harborId, accountId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteHarborSftpAccount(
                final UUID harborId, final UUID accountId) {
            return deleteHarborSftpAccount(harborId, accountId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteHarborSftpAccount(
                final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
            return Sftp.this
                    .exchangeDeleteHarborSftpAccount(harborId, accountId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param patchSftpAccountRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SftpAccountView> updateHarborSftpAccount(
                final UUID harborId,
                final UUID accountId,
                final PatchSftpAccountRequest patchSftpAccountRequest) {
            return updateHarborSftpAccount(
                    harborId, accountId, patchSftpAccountRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param patchSftpAccountRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SftpAccountView> updateHarborSftpAccount(
                final UUID harborId,
                final UUID accountId,
                final PatchSftpAccountRequest patchSftpAccountRequest,
                final RequestOptions requestOptions) {
            return Sftp.this
                    .exchangeUpdateHarborSftpAccount(
                            harborId, accountId, patchSftpAccountRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param sftpKeyInput the request body
         * @return the status, headers and body
         */
        public ApiResponse<SftpKeyView> createHarborSftpAccountKey(
                final UUID harborId, final UUID accountId, final SftpKeyInput sftpKeyInput) {
            return createHarborSftpAccountKey(
                    harborId, accountId, sftpKeyInput, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param sftpKeyInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SftpKeyView> createHarborSftpAccountKey(
                final UUID harborId,
                final UUID accountId,
                final SftpKeyInput sftpKeyInput,
                final RequestOptions requestOptions) {
            return Sftp.this
                    .exchangeCreateHarborSftpAccountKey(
                            harborId, accountId, sftpKeyInput, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteHarborSftpAccountKey(
                final UUID harborId, final UUID accountId, final UUID keyId) {
            return deleteHarborSftpAccountKey(harborId, accountId, keyId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteHarborSftpAccountKey(
                final UUID harborId,
                final UUID accountId,
                final UUID keyId,
                final RequestOptions requestOptions) {
            return Sftp.this
                    .exchangeDeleteHarborSftpAccountKey(harborId, accountId, keyId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SftpBucketView>> listHarborSftpBuckets(final UUID harborId) {
            return listHarborSftpBuckets(harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SftpBucketView>> listHarborSftpBuckets(
                final UUID harborId, final RequestOptions requestOptions) {
            return Sftp.this.exchangeListHarborSftpBuckets(harborId, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/sftp}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SftpSettingsView> retrieve(final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/sftp}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SftpSettingsView> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Sftp.this.exchangeRetrieve(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage/sftp}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param patchSftpSettingsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SftpSettingsView> update(
                final UUID organizationId,
                final PatchSftpSettingsRequest patchSftpSettingsRequest) {
            return update(organizationId, patchSftpSettingsRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage/sftp}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param patchSftpSettingsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SftpSettingsView> update(
                final UUID organizationId,
                final PatchSftpSettingsRequest patchSftpSettingsRequest,
                final RequestOptions requestOptions) {
            return Sftp.this
                    .exchangeUpdate(organizationId, patchSftpSettingsRequest, requestOptions)
                    .sendRaw();
        }
    }
}
