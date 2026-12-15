// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ConfirmRequest;
import cloud.hyperfluid.models.DeploymentEvent;
import cloud.hyperfluid.models.EnvironmentKind;
import cloud.hyperfluid.models.EnvironmentView;
import cloud.hyperfluid.models.PinRequest;
import cloud.hyperfluid.models.SecretEnvironment;
import cloud.hyperfluid.models.SetSecretValueRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.products.environments} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilProductsEnvironmentsAsync {
    private final YggdrasilProductsEnvironments sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilProductsEnvironmentsAsync(YggdrasilProductsEnvironments sync) {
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
     * Staging and Production: their harbor, the pinned release and what the live app says about it
     * (read with the caller's own container-app rights).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<EnvironmentView>> list(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return list(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsEnvironmentsListOptions.none(),
                RequestOptions.none());
    }

    /**
     * Staging and Production: their harbor, the pinned release and what the live app says about it
     * (read with the caller's own container-app rights).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<EnvironmentView>> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsEnvironmentsListOptions options) {
        return list(organizationId, harborId, productId, options, RequestOptions.none());
    }

    /**
     * Staging and Production: their harbor, the pinned release and what the live app says about it
     * (read with the caller's own container-app rights).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<EnvironmentView>> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return list(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsEnvironmentsListOptions.none(),
                requestOptions);
    }

    /**
     * Staging and Production: their harbor, the pinned release and what the live app says about it
     * (read with the caller's own container-app rights).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<EnvironmentView>> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsEnvironmentsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, productId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Every move of Staging and Production, newest first: the release put there, the one it
     * replaced, who moved it, why on a Return, and what the move did to the data.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<DeploymentEvent>> listHistory(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return listHistory(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * Every move of Staging and Production, newest first: the release put there, the one it
     * replaced, who moved it, why on a Return, and what the move did to the data.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<DeploymentEvent>> listHistory(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeListHistory(organizationId, harborId, productId, requestOptions)
                .sendAsync();
    }

    /**
     * Set the value of a <code>secret</code> resource in an environment: Staging's, Production's,
     * or the one every Preview of the product shares (draft code never reads a Staging or
     * Production value). Yggdrasil makes the Secret Manager entry (<code>
     * ygg/&lt;product&gt;/&lt;prod|stg|preview&gt;/&lt;resource id&gt;</code>) empty and never
     * writes it afterwards: only this call or the Secret Manager does. The value is never returned
     * by any route nor logged. The apps that read it wait until it holds one, then go on at their
     * place's next tick. The caller needs the right to pin the environment (the Previews':
     * Staging's) and their own Secret Manager rights on the entry.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param environment the {@code environment} path parameter
     * @param resourceId the {@code resource_id} path parameter
     * @param setSecretValueRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateSecret(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SecretEnvironment environment,
            final String resourceId,
            final SetSecretValueRequest setSecretValueRequest) {
        return updateSecret(
                organizationId,
                harborId,
                productId,
                environment,
                resourceId,
                setSecretValueRequest,
                RequestOptions.none());
    }

    /**
     * Set the value of a <code>secret</code> resource in an environment: Staging's, Production's,
     * or the one every Preview of the product shares (draft code never reads a Staging or
     * Production value). Yggdrasil makes the Secret Manager entry (<code>
     * ygg/&lt;product&gt;/&lt;prod|stg|preview&gt;/&lt;resource id&gt;</code>) empty and never
     * writes it afterwards: only this call or the Secret Manager does. The value is never returned
     * by any route nor logged. The apps that read it wait until it holds one, then go on at their
     * place's next tick. The caller needs the right to pin the environment (the Previews':
     * Staging's) and their own Secret Manager rights on the entry.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param environment the {@code environment} path parameter
     * @param resourceId the {@code resource_id} path parameter
     * @param setSecretValueRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateSecret(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SecretEnvironment environment,
            final String resourceId,
            final SetSecretValueRequest setSecretValueRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateSecret(
                        organizationId,
                        harborId,
                        productId,
                        environment,
                        resourceId,
                        setSecretValueRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * Delete the databases, buckets and secrets a decommissioned environment kept, as the caller (a
     * person of the owner team, with their own delete rights on each). Refused while a final backup
     * has not completed. No second person approves it. The caller types <code>
     * &lt;product slug&gt;/&lt;environment&gt;</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param kind the {@code kind} path parameter
     * @param confirmRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentView> dataDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final ConfirmRequest confirmRequest) {
        return dataDelete(
                organizationId, harborId, productId, kind, confirmRequest, RequestOptions.none());
    }

    /**
     * Delete the databases, buckets and secrets a decommissioned environment kept, as the caller (a
     * person of the owner team, with their own delete rights on each). Refused while a final backup
     * has not completed. No second person approves it. The caller types <code>
     * &lt;product slug&gt;/&lt;environment&gt;</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param kind the {@code kind} path parameter
     * @param confirmRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentView> dataDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final ConfirmRequest confirmRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDataDelete(
                        organizationId, harborId, productId, kind, confirmRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Decommission Staging or Production: its apps and jobs are removed, a final backup of each of
     * its databases is asked of the platform, and its databases, buckets and secrets are kept,
     * detached, until "Delete data". The caller needs the right to pin the environment and types
     * <code>&lt;product slug&gt;/&lt;environment&gt;</code>. On an environment already
     * decommissioned, the final backups that never started or failed are asked again. A new pin
     * onto it takes its data back.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param kind the {@code kind} path parameter
     * @param confirmRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentView> decommission(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final ConfirmRequest confirmRequest) {
        return decommission(
                organizationId, harborId, productId, kind, confirmRequest, RequestOptions.none());
    }

    /**
     * Decommission Staging or Production: its apps and jobs are removed, a final backup of each of
     * its databases is asked of the platform, and its databases, buckets and secrets are kept,
     * detached, until "Delete data". The caller needs the right to pin the environment and types
     * <code>&lt;product slug&gt;/&lt;environment&gt;</code>. On an environment already
     * decommissioned, the final backups that never started or failed are asked again. A new pin
     * onto it takes its data back.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param kind the {@code kind} path parameter
     * @param confirmRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentView> decommission(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final ConfirmRequest confirmRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDecommission(
                        organizationId, harborId, productId, kind, confirmRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Run a Release in an environment. The caller needs the container-app right on the harbor
     * (create) or on the app itself (update). Production also needs the release live in Staging and
     * a release review by someone of the technical team who wrote none of it. Returning is pinning
     * an earlier release.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param kind the {@code kind} path parameter
     * @param pinRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentView> pin(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final PinRequest pinRequest) {
        return pin(organizationId, harborId, productId, kind, pinRequest, RequestOptions.none());
    }

    /**
     * Run a Release in an environment. The caller needs the container-app right on the harbor
     * (create) or on the app itself (update). Production also needs the release live in Staging and
     * a release review by someone of the technical team who wrote none of it. Returning is pinning
     * an earlier release.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param kind the {@code kind} path parameter
     * @param pinRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentView> pin(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final PinRequest pinRequest,
            final RequestOptions requestOptions) {
        return sync.exchangePin(
                        organizationId, harborId, productId, kind, pinRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Staging and Production: their harbor, the pinned release and what the live app says about
         * it (read with the caller's own container-app rights).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EnvironmentView>>> list(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return list(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsEnvironmentsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Staging and Production: their harbor, the pinned release and what the live app says about
         * it (read with the caller's own container-app rights).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EnvironmentView>>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsEnvironmentsListOptions options) {
            return list(organizationId, harborId, productId, options, RequestOptions.none());
        }

        /**
         * Staging and Production: their harbor, the pinned release and what the live app says about
         * it (read with the caller's own container-app rights).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EnvironmentView>>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsEnvironmentsListOptions.none(),
                    requestOptions);
        }

        /**
         * Staging and Production: their harbor, the pinned release and what the live app says about
         * it (read with the caller's own container-app rights).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EnvironmentView>>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsEnvironmentsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, productId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Every move of Staging and Production, newest first: the release put there, the one it
         * replaced, who moved it, why on a Return, and what the move did to the data.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DeploymentEvent>>> listHistory(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return listHistory(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * Every move of Staging and Production, newest first: the release put there, the one it
         * replaced, who moved it, why on a Return, and what the move did to the data.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<DeploymentEvent>>> listHistory(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeListHistory(organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Set the value of a <code>secret</code> resource in an environment: Staging's,
         * Production's, or the one every Preview of the product shares (draft code never reads a
         * Staging or Production value). Yggdrasil makes the Secret Manager entry (<code>
         * ygg/&lt;product&gt;/&lt;prod|stg|preview&gt;/&lt;resource id&gt;</code>) empty and never
         * writes it afterwards: only this call or the Secret Manager does. The value is never
         * returned by any route nor logged. The apps that read it wait until it holds one, then go
         * on at their place's next tick. The caller needs the right to pin the environment (the
         * Previews': Staging's) and their own Secret Manager rights on the entry.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param environment the {@code environment} path parameter
         * @param resourceId the {@code resource_id} path parameter
         * @param setSecretValueRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateSecret(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SecretEnvironment environment,
                final String resourceId,
                final SetSecretValueRequest setSecretValueRequest) {
            return updateSecret(
                    organizationId,
                    harborId,
                    productId,
                    environment,
                    resourceId,
                    setSecretValueRequest,
                    RequestOptions.none());
        }

        /**
         * Set the value of a <code>secret</code> resource in an environment: Staging's,
         * Production's, or the one every Preview of the product shares (draft code never reads a
         * Staging or Production value). Yggdrasil makes the Secret Manager entry (<code>
         * ygg/&lt;product&gt;/&lt;prod|stg|preview&gt;/&lt;resource id&gt;</code>) empty and never
         * writes it afterwards: only this call or the Secret Manager does. The value is never
         * returned by any route nor logged. The apps that read it wait until it holds one, then go
         * on at their place's next tick. The caller needs the right to pin the environment (the
         * Previews': Staging's) and their own Secret Manager rights on the entry.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param environment the {@code environment} path parameter
         * @param resourceId the {@code resource_id} path parameter
         * @param setSecretValueRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateSecret(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SecretEnvironment environment,
                final String resourceId,
                final SetSecretValueRequest setSecretValueRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateSecret(
                            organizationId,
                            harborId,
                            productId,
                            environment,
                            resourceId,
                            setSecretValueRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete the databases, buckets and secrets a decommissioned environment kept, as the
         * caller (a person of the owner team, with their own delete rights on each). Refused while
         * a final backup has not completed. No second person approves it. The caller types <code>
         * &lt;product slug&gt;/&lt;environment&gt;</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param kind the {@code kind} path parameter
         * @param confirmRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentView>> dataDelete(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final EnvironmentKind kind,
                final ConfirmRequest confirmRequest) {
            return dataDelete(
                    organizationId,
                    harborId,
                    productId,
                    kind,
                    confirmRequest,
                    RequestOptions.none());
        }

        /**
         * Delete the databases, buckets and secrets a decommissioned environment kept, as the
         * caller (a person of the owner team, with their own delete rights on each). Refused while
         * a final backup has not completed. No second person approves it. The caller types <code>
         * &lt;product slug&gt;/&lt;environment&gt;</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param kind the {@code kind} path parameter
         * @param confirmRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentView>> dataDelete(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final EnvironmentKind kind,
                final ConfirmRequest confirmRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDataDelete(
                            organizationId,
                            harborId,
                            productId,
                            kind,
                            confirmRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Decommission Staging or Production: its apps and jobs are removed, a final backup of each
         * of its databases is asked of the platform, and its databases, buckets and secrets are
         * kept, detached, until "Delete data". The caller needs the right to pin the environment
         * and types <code>&lt;product slug&gt;/&lt;environment&gt;</code>. On an environment
         * already decommissioned, the final backups that never started or failed are asked again. A
         * new pin onto it takes its data back.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param kind the {@code kind} path parameter
         * @param confirmRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentView>> decommission(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final EnvironmentKind kind,
                final ConfirmRequest confirmRequest) {
            return decommission(
                    organizationId,
                    harborId,
                    productId,
                    kind,
                    confirmRequest,
                    RequestOptions.none());
        }

        /**
         * Decommission Staging or Production: its apps and jobs are removed, a final backup of each
         * of its databases is asked of the platform, and its databases, buckets and secrets are
         * kept, detached, until "Delete data". The caller needs the right to pin the environment
         * and types <code>&lt;product slug&gt;/&lt;environment&gt;</code>. On an environment
         * already decommissioned, the final backups that never started or failed are asked again. A
         * new pin onto it takes its data back.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param kind the {@code kind} path parameter
         * @param confirmRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentView>> decommission(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final EnvironmentKind kind,
                final ConfirmRequest confirmRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDecommission(
                            organizationId,
                            harborId,
                            productId,
                            kind,
                            confirmRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Run a Release in an environment. The caller needs the container-app right on the harbor
         * (create) or on the app itself (update). Production also needs the release live in Staging
         * and a release review by someone of the technical team who wrote none of it. Returning is
         * pinning an earlier release.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param kind the {@code kind} path parameter
         * @param pinRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentView>> pin(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final EnvironmentKind kind,
                final PinRequest pinRequest) {
            return pin(
                    organizationId, harborId, productId, kind, pinRequest, RequestOptions.none());
        }

        /**
         * Run a Release in an environment. The caller needs the container-app right on the harbor
         * (create) or on the app itself (update). Production also needs the release live in Staging
         * and a release review by someone of the technical team who wrote none of it. Returning is
         * pinning an earlier release.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param kind the {@code kind} path parameter
         * @param pinRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentView>> pin(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final EnvironmentKind kind,
                final PinRequest pinRequest,
                final RequestOptions requestOptions) {
            return sync.exchangePin(
                            organizationId, harborId, productId, kind, pinRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
