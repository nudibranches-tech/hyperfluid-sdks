// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateIdentityProviderRequest;
import cloud.hyperfluid.models.IdentityProvider;
import cloud.hyperfluid.models.IdentityProviderList;
import cloud.hyperfluid.models.ImportSamlMetadataRequest;
import cloud.hyperfluid.models.SamlMetadata;
import cloud.hyperfluid.models.UpdateIdentityProviderRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code identity_providers} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IdentityProviders {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IdentityProviders(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/identity-providers}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public IdentityProviderList list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/identity-providers}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IdentityProviderList list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IdentityProviderList> exchangeList(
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
                        .addPathSegments("identity-providers")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(IdentityProviderList.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/identity-providers}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createIdentityProviderRequest the request body
     * @return the response body
     */
    public IdentityProvider create(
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
     * @return the response body
     */
    public IdentityProvider create(
            final UUID organizationId,
            final CreateIdentityProviderRequest createIdentityProviderRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createIdentityProviderRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IdentityProvider> exchangeCreate(
            final UUID organizationId,
            final CreateIdentityProviderRequest createIdentityProviderRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createIdentityProviderRequest, "body");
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
                        .addPathSegments("identity-providers")
                        .build();
        return client.call("POST", url)
                .json(createIdentityProviderRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(IdentityProvider.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importSamlMetadataRequest the request body
     * @return the response body
     */
    public SamlMetadata samlMetadata(
            final UUID organizationId, final ImportSamlMetadataRequest importSamlMetadataRequest) {
        return samlMetadata(organizationId, importSamlMetadataRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importSamlMetadataRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SamlMetadata samlMetadata(
            final UUID organizationId,
            final ImportSamlMetadataRequest importSamlMetadataRequest,
            final RequestOptions requestOptions) {
        return exchangeSamlMetadata(organizationId, importSamlMetadataRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SamlMetadata> exchangeSamlMetadata(
            final UUID organizationId,
            final ImportSamlMetadataRequest importSamlMetadataRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(importSamlMetadataRequest, "body");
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
                        .addPathSegments("identity-providers/saml-metadata")
                        .build();
        return client.call("POST", url)
                .json(importSamlMetadataRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(SamlMetadata.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @return the response body
     */
    public IdentityProvider retrieve(final UUID organizationId, final String alias) {
        return retrieve(organizationId, alias, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IdentityProvider retrieve(
            final UUID organizationId, final String alias, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, alias, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IdentityProvider> exchangeRetrieve(
            final UUID organizationId, final String alias, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(alias, "alias");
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
                        .addPathSegments("identity-providers")
                        .addPathSegment(Utils.pathSegment("alias", alias))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(IdentityProvider.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @param updateIdentityProviderRequest the request body
     * @return the response body
     */
    public IdentityProvider update(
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
     * @return the response body
     */
    public IdentityProvider update(
            final UUID organizationId,
            final String alias,
            final UpdateIdentityProviderRequest updateIdentityProviderRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, alias, updateIdentityProviderRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IdentityProvider> exchangeUpdate(
            final UUID organizationId,
            final String alias,
            final UpdateIdentityProviderRequest updateIdentityProviderRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(alias, "alias");
        Objects.requireNonNull(updateIdentityProviderRequest, "body");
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
                        .addPathSegments("identity-providers")
                        .addPathSegment(Utils.pathSegment("alias", alias))
                        .build();
        return client.call("PUT", url)
                .json(updateIdentityProviderRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(IdentityProvider.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     */
    public void delete(final UUID organizationId, final String alias) {
        delete(organizationId, alias, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alias the {@code alias} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final String alias, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, alias, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final String alias, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(alias, "alias");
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
                        .addPathSegments("identity-providers")
                        .addPathSegment(Utils.pathSegment("alias", alias))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/identity-providers}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IdentityProviderList> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/identity-providers}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IdentityProviderList> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return IdentityProviders.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/identity-providers}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createIdentityProviderRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IdentityProvider> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<IdentityProvider> create(
                final UUID organizationId,
                final CreateIdentityProviderRequest createIdentityProviderRequest,
                final RequestOptions requestOptions) {
            return IdentityProviders.this
                    .exchangeCreate(organizationId, createIdentityProviderRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importSamlMetadataRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SamlMetadata> samlMetadata(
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
         * @return the status, headers and body
         */
        public ApiResponse<SamlMetadata> samlMetadata(
                final UUID organizationId,
                final ImportSamlMetadataRequest importSamlMetadataRequest,
                final RequestOptions requestOptions) {
            return IdentityProviders.this
                    .exchangeSamlMetadata(organizationId, importSamlMetadataRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IdentityProvider> retrieve(
                final UUID organizationId, final String alias) {
            return retrieve(organizationId, alias, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IdentityProvider> retrieve(
                final UUID organizationId,
                final String alias,
                final RequestOptions requestOptions) {
            return IdentityProviders.this
                    .exchangeRetrieve(organizationId, alias, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @param updateIdentityProviderRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IdentityProvider> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<IdentityProvider> update(
                final UUID organizationId,
                final String alias,
                final UpdateIdentityProviderRequest updateIdentityProviderRequest,
                final RequestOptions requestOptions) {
            return IdentityProviders.this
                    .exchangeUpdate(
                            organizationId, alias, updateIdentityProviderRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final String alias) {
            return delete(organizationId, alias, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alias the {@code alias} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final String alias,
                final RequestOptions requestOptions) {
            return IdentityProviders.this
                    .exchangeDelete(organizationId, alias, requestOptions)
                    .sendRaw();
        }
    }
}
