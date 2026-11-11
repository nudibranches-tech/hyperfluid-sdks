// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateIdentityProviderRequest;
import cloud.hyperfluid.models.IdentityProvider;
import cloud.hyperfluid.models.IdentityProviderList;
import cloud.hyperfluid.models.ImportSamlMetadataRequest;
import cloud.hyperfluid.models.SamlMetadata;
import cloud.hyperfluid.models.UpdateIdentityProviderRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code identity_providers} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IdentityProvidersAsync {
    private final IdentityProviders sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IdentityProvidersAsync(IdentityProviders sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/identity-providers}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IdentityProviderList> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/identity-providers}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IdentityProviderList> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/identity-providers}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createIdentityProviderRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IdentityProvider> create(
            final UUID organizationId,
            final CreateIdentityProviderRequest createIdentityProviderRequest) {
        return create(organizationId, createIdentityProviderRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/identity-providers}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createIdentityProviderRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IdentityProvider> create(
            final UUID organizationId,
            final CreateIdentityProviderRequest createIdentityProviderRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createIdentityProviderRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importSamlMetadataRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SamlMetadata> samlMetadata(
            final UUID organizationId, final ImportSamlMetadataRequest importSamlMetadataRequest) {
        return samlMetadata(organizationId, importSamlMetadataRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importSamlMetadataRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SamlMetadata> samlMetadata(
            final UUID organizationId,
            final ImportSamlMetadataRequest importSamlMetadataRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSamlMetadata(organizationId, importSamlMetadataRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IdentityProvider> retrieve(
            final UUID organizationId, final String alias) {
        return retrieve(organizationId, alias, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IdentityProvider> retrieve(
            final UUID organizationId, final String alias, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, alias, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @param updateIdentityProviderRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IdentityProvider> update(
            final UUID organizationId,
            final String alias,
            final UpdateIdentityProviderRequest updateIdentityProviderRequest) {
        return update(organizationId, alias, updateIdentityProviderRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @param updateIdentityProviderRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IdentityProvider> update(
            final UUID organizationId,
            final String alias,
            final UpdateIdentityProviderRequest updateIdentityProviderRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, alias, updateIdentityProviderRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final String alias) {
        return delete(organizationId, alias, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final String alias, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, alias, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/identity-providers}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityProviderList>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/identity-providers}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityProviderList>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/identity-providers}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createIdentityProviderRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityProvider>> create(
                final UUID organizationId,
                final CreateIdentityProviderRequest createIdentityProviderRequest) {
            return create(organizationId, createIdentityProviderRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/identity-providers}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createIdentityProviderRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityProvider>> create(
                final UUID organizationId,
                final CreateIdentityProviderRequest createIdentityProviderRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, createIdentityProviderRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importSamlMetadataRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SamlMetadata>> samlMetadata(
                final UUID organizationId,
                final ImportSamlMetadataRequest importSamlMetadataRequest) {
            return samlMetadata(organizationId, importSamlMetadataRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importSamlMetadataRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SamlMetadata>> samlMetadata(
                final UUID organizationId,
                final ImportSamlMetadataRequest importSamlMetadataRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSamlMetadata(
                            organizationId, importSamlMetadataRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityProvider>> retrieve(
                final UUID organizationId, final String alias) {
            return retrieve(organizationId, alias, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityProvider>> retrieve(
                final UUID organizationId,
                final String alias,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, alias, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @param updateIdentityProviderRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityProvider>> update(
                final UUID organizationId,
                final String alias,
                final UpdateIdentityProviderRequest updateIdentityProviderRequest) {
            return update(
                    organizationId, alias, updateIdentityProviderRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @param updateIdentityProviderRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IdentityProvider>> update(
                final UUID organizationId,
                final String alias,
                final UpdateIdentityProviderRequest updateIdentityProviderRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, alias, updateIdentityProviderRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final String alias) {
            return delete(organizationId, alias, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final String alias,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, alias, requestOptions).sendRawAsync();
        }
    }
}
