// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CountSecretsResponse;
import cloud.hyperfluid.models.CreateSecretRequestBody;
import cloud.hyperfluid.models.DeleteDirectoryResponse;
import cloud.hyperfluid.models.ListSecretsResponse;
import cloud.hyperfluid.models.SecretMetadataResponse;
import cloud.hyperfluid.models.SecretValueResponse;
import cloud.hyperfluid.models.TagOptions;
import cloud.hyperfluid.models.UpdateSecretRequestBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code secrets} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SecretsAsync {
    private final Secrets sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SecretsAsync(Secrets sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<SecretsListAsyncPage> list(final UUID organizationId) {
        return list(organizationId, SecretsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<SecretsListAsyncPage> list(
            final UUID organizationId, final SecretsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<SecretsListAsyncPage> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, SecretsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<SecretsListAsyncPage> list(
            final UUID organizationId,
            final SecretsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, organizationId, options, requestOptions));
    }

    private SecretsListAsyncPage pageOfList(
            ListSecretsResponse response,
            final UUID organizationId,
            final SecretsListOptions options,
            final RequestOptions requestOptions) {
        List<SecretMetadataResponse> items = Secrets.itemsOfList(response);
        Long next = Secrets.nextOfList(response, items, options.offset().orElse(0L));
        return new SecretsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        organizationId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createSecretRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<SecretMetadataResponse> create(
            final UUID organizationId, final CreateSecretRequestBody createSecretRequestBody) {
        return create(organizationId, createSecretRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/secrets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createSecretRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SecretMetadataResponse> create(
            final UUID organizationId,
            final CreateSecretRequestBody createSecretRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createSecretRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CountSecretsResponse> count(final UUID organizationId) {
        return count(organizationId, SecretsCountOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CountSecretsResponse> count(
            final UUID organizationId, final SecretsCountOptions options) {
        return count(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CountSecretsResponse> count(
            final UUID organizationId, final RequestOptions requestOptions) {
        return count(organizationId, SecretsCountOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CountSecretsResponse> count(
            final UUID organizationId,
            final SecretsCountOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCount(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/secrets/directory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param prefix the {@code prefix} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<DeleteDirectoryResponse> deleteDirectory(
            final UUID organizationId, final String prefix) {
        return deleteDirectory(organizationId, prefix, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/secrets/directory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param prefix the {@code prefix} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DeleteDirectoryResponse> deleteDirectory(
            final UUID organizationId, final String prefix, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDirectory(organizationId, prefix, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<TagOptions> listTags(final UUID organizationId) {
        return listTags(organizationId, SecretsListTagsOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<TagOptions> listTags(
            final UUID organizationId, final SecretsListTagsOptions options) {
        return listTags(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TagOptions> listTags(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listTags(organizationId, SecretsListTagsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TagOptions> listTags(
            final UUID organizationId,
            final SecretsListTagsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListTags(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SecretMetadataResponse> retrieve(
            final UUID organizationId, final UUID secretId) {
        return retrieve(organizationId, secretId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SecretMetadataResponse> retrieve(
            final UUID organizationId, final UUID secretId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, secretId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param updateSecretRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<SecretMetadataResponse> update(
            final UUID organizationId,
            final UUID secretId,
            final UpdateSecretRequestBody updateSecretRequestBody) {
        return update(organizationId, secretId, updateSecretRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param updateSecretRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SecretMetadataResponse> update(
            final UUID organizationId,
            final UUID secretId,
            final UpdateSecretRequestBody updateSecretRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, secretId, updateSecretRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID secretId) {
        return delete(organizationId, secretId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID secretId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, secretId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SecretValueResponse> retrieveValue(
            final UUID organizationId, final UUID secretId) {
        return retrieveValue(organizationId, secretId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param secretId the {@code secret_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SecretValueResponse> retrieveValue(
            final UUID organizationId, final UUID secretId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveValue(organizationId, secretId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SecretsListAsyncPage>> list(
                final UUID organizationId) {
            return list(organizationId, SecretsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SecretsListAsyncPage>> list(
                final UUID organizationId, final SecretsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SecretsListAsyncPage>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, SecretsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SecretsListAsyncPage>> list(
                final UUID organizationId,
                final SecretsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSecretRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecretMetadataResponse>> create(
                final UUID organizationId, final CreateSecretRequestBody createSecretRequestBody) {
            return create(organizationId, createSecretRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/secrets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSecretRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecretMetadataResponse>> create(
                final UUID organizationId,
                final CreateSecretRequestBody createSecretRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createSecretRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CountSecretsResponse>> count(
                final UUID organizationId) {
            return count(organizationId, SecretsCountOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CountSecretsResponse>> count(
                final UUID organizationId, final SecretsCountOptions options) {
            return count(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CountSecretsResponse>> count(
                final UUID organizationId, final RequestOptions requestOptions) {
            return count(organizationId, SecretsCountOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/count}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CountSecretsResponse>> count(
                final UUID organizationId,
                final SecretsCountOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCount(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/secrets/directory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param prefix the {@code prefix} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DeleteDirectoryResponse>> deleteDirectory(
                final UUID organizationId, final String prefix) {
            return deleteDirectory(organizationId, prefix, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/secrets/directory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param prefix the {@code prefix} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DeleteDirectoryResponse>> deleteDirectory(
                final UUID organizationId,
                final String prefix,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteDirectory(organizationId, prefix, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagOptions>> listTags(final UUID organizationId) {
            return listTags(organizationId, SecretsListTagsOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagOptions>> listTags(
                final UUID organizationId, final SecretsListTagsOptions options) {
            return listTags(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagOptions>> listTags(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listTags(organizationId, SecretsListTagsOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/tags}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TagOptions>> listTags(
                final UUID organizationId,
                final SecretsListTagsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListTags(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecretMetadataResponse>> retrieve(
                final UUID organizationId, final UUID secretId) {
            return retrieve(organizationId, secretId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecretMetadataResponse>> retrieve(
                final UUID organizationId,
                final UUID secretId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, secretId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param updateSecretRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecretMetadataResponse>> update(
                final UUID organizationId,
                final UUID secretId,
                final UpdateSecretRequestBody updateSecretRequestBody) {
            return update(organizationId, secretId, updateSecretRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param updateSecretRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecretMetadataResponse>> update(
                final UUID organizationId,
                final UUID secretId,
                final UpdateSecretRequestBody updateSecretRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, secretId, updateSecretRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID secretId) {
            return delete(organizationId, secretId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID secretId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, secretId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecretValueResponse>> retrieveValue(
                final UUID organizationId, final UUID secretId) {
            return retrieveValue(organizationId, secretId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param secretId the {@code secret_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecretValueResponse>> retrieveValue(
                final UUID organizationId,
                final UUID secretId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveValue(organizationId, secretId, requestOptions)
                    .sendRawAsync();
        }
    }
}
