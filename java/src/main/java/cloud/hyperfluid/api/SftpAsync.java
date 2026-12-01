// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateSftpAccountRequest;
import cloud.hyperfluid.models.PatchSftpAccountRequest;
import cloud.hyperfluid.models.PatchSftpSettingsRequest;
import cloud.hyperfluid.models.SftpAccountView;
import cloud.hyperfluid.models.SftpBucketView;
import cloud.hyperfluid.models.SftpKeyInput;
import cloud.hyperfluid.models.SftpKeyView;
import cloud.hyperfluid.models.SftpSettingsView;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code sftp} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class SftpAsync {
    private final Sftp sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SftpAsync(Sftp sync) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SftpAccountView>> listHarborSftpAccounts(final UUID harborId) {
        return listHarborSftpAccounts(harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SftpAccountView>> listHarborSftpAccounts(
            final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListHarborSftpAccounts(harborId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createSftpAccountRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SftpAccountView> createHarborSftpAccount(
            final UUID harborId, final CreateSftpAccountRequest createSftpAccountRequest) {
        return createHarborSftpAccount(harborId, createSftpAccountRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createSftpAccountRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SftpAccountView> createHarborSftpAccount(
            final UUID harborId,
            final CreateSftpAccountRequest createSftpAccountRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateHarborSftpAccount(
                        harborId, createSftpAccountRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SftpAccountView> retrieveHarborSftpAccount(
            final UUID harborId, final UUID accountId) {
        return retrieveHarborSftpAccount(harborId, accountId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SftpAccountView> retrieveHarborSftpAccount(
            final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveHarborSftpAccount(harborId, accountId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteHarborSftpAccount(
            final UUID harborId, final UUID accountId) {
        return deleteHarborSftpAccount(harborId, accountId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteHarborSftpAccount(
            final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteHarborSftpAccount(harborId, accountId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param patchSftpAccountRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SftpAccountView> updateHarborSftpAccount(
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
     * @return the response body, once received
     */
    public CompletableFuture<SftpAccountView> updateHarborSftpAccount(
            final UUID harborId,
            final UUID accountId,
            final PatchSftpAccountRequest patchSftpAccountRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateHarborSftpAccount(
                        harborId, accountId, patchSftpAccountRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param sftpKeyInput the request body
     * @return the response body, once received
     */
    public CompletableFuture<SftpKeyView> createHarborSftpAccountKey(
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
     * @return the response body, once received
     */
    public CompletableFuture<SftpKeyView> createHarborSftpAccountKey(
            final UUID harborId,
            final UUID accountId,
            final SftpKeyInput sftpKeyInput,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateHarborSftpAccountKey(
                        harborId, accountId, sftpKeyInput, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param accountId the {@code account_id} path parameter
     * @param keyId the {@code key_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteHarborSftpAccountKey(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteHarborSftpAccountKey(
            final UUID harborId,
            final UUID accountId,
            final UUID keyId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteHarborSftpAccountKey(harborId, accountId, keyId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SftpBucketView>> listHarborSftpBuckets(final UUID harborId) {
        return listHarborSftpBuckets(harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/sftp-buckets}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SftpBucketView>> listHarborSftpBuckets(
            final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListHarborSftpBuckets(harborId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/sftp}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SftpSettingsView> retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/sftp}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SftpSettingsView> retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/sftp}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param patchSftpSettingsRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SftpSettingsView> update(
            final UUID organizationId, final PatchSftpSettingsRequest patchSftpSettingsRequest) {
        return update(organizationId, patchSftpSettingsRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/sftp}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param patchSftpSettingsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SftpSettingsView> update(
            final UUID organizationId,
            final PatchSftpSettingsRequest patchSftpSettingsRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, patchSftpSettingsRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SftpAccountView>>> listHarborSftpAccounts(
                final UUID harborId) {
            return listHarborSftpAccounts(harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SftpAccountView>>> listHarborSftpAccounts(
                final UUID harborId, final RequestOptions requestOptions) {
            return sync.exchangeListHarborSftpAccounts(harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createSftpAccountRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpAccountView>> createHarborSftpAccount(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpAccountView>> createHarborSftpAccount(
                final UUID harborId,
                final CreateSftpAccountRequest createSftpAccountRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateHarborSftpAccount(
                            harborId, createSftpAccountRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpAccountView>> retrieveHarborSftpAccount(
                final UUID harborId, final UUID accountId) {
            return retrieveHarborSftpAccount(harborId, accountId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpAccountView>> retrieveHarborSftpAccount(
                final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveHarborSftpAccount(harborId, accountId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteHarborSftpAccount(
                final UUID harborId, final UUID accountId) {
            return deleteHarborSftpAccount(harborId, accountId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteHarborSftpAccount(
                final UUID harborId, final UUID accountId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteHarborSftpAccount(harborId, accountId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param patchSftpAccountRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpAccountView>> updateHarborSftpAccount(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpAccountView>> updateHarborSftpAccount(
                final UUID harborId,
                final UUID accountId,
                final PatchSftpAccountRequest patchSftpAccountRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateHarborSftpAccount(
                            harborId, accountId, patchSftpAccountRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param sftpKeyInput the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpKeyView>> createHarborSftpAccountKey(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpKeyView>> createHarborSftpAccountKey(
                final UUID harborId,
                final UUID accountId,
                final SftpKeyInput sftpKeyInput,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateHarborSftpAccountKey(
                            harborId, accountId, sftpKeyInput, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param accountId the {@code account_id} path parameter
         * @param keyId the {@code key_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteHarborSftpAccountKey(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteHarborSftpAccountKey(
                final UUID harborId,
                final UUID accountId,
                final UUID keyId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteHarborSftpAccountKey(
                            harborId, accountId, keyId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SftpBucketView>>> listHarborSftpBuckets(
                final UUID harborId) {
            return listHarborSftpBuckets(harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/sftp-buckets}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SftpBucketView>>> listHarborSftpBuckets(
                final UUID harborId, final RequestOptions requestOptions) {
            return sync.exchangeListHarborSftpBuckets(harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/sftp}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpSettingsView>> retrieve(
                final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/sftp}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpSettingsView>> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage/sftp}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param patchSftpSettingsRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpSettingsView>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SftpSettingsView>> update(
                final UUID organizationId,
                final PatchSftpSettingsRequest patchSftpSettingsRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, patchSftpSettingsRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
