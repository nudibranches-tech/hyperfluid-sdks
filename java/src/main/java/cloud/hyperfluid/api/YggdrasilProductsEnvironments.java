// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ConfirmRequest;
import cloud.hyperfluid.models.DeploymentEvent;
import cloud.hyperfluid.models.EnvironmentKind;
import cloud.hyperfluid.models.EnvironmentView;
import cloud.hyperfluid.models.PinRequest;
import cloud.hyperfluid.models.SecretEnvironment;
import cloud.hyperfluid.models.SetSecretValueRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.products.environments} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class YggdrasilProductsEnvironments {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilProductsEnvironments(HyperfluidHttpClient client) {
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
     * Staging and Production: their harbor, the pinned release and what the live app says about it
     * (read with the caller's own container-app rights).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public List<EnvironmentView> list(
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
     * @return the response body
     */
    public List<EnvironmentView> list(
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
     * @return the response body
     */
    public List<EnvironmentView> list(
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
     * @return the response body
     */
    public List<EnvironmentView> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsEnvironmentsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, productId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<EnvironmentView>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsEnvironmentsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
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
                        .addPathSegments("yggdrasil/products")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "product_id",
                                        Utils.encodePathParam(
                                                "product_id", productId, "simple", false)))
                        .addPathSegments("environments");
        UUID value1 = options.releaseId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("release_id", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<EnvironmentView>>() {});
    }

    /**
     * Every move of Staging and Production, newest first: the release put there, the one it
     * replaced, who moved it, why on a Return, and what the move did to the data.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public List<DeploymentEvent> listHistory(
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
     * @return the response body
     */
    public List<DeploymentEvent> listHistory(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeListHistory(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DeploymentEvent>> exchangeListHistory(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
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
                        .addPathSegments("yggdrasil/products")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "product_id",
                                        Utils.encodePathParam(
                                                "product_id", productId, "simple", false)))
                        .addPathSegments("environments/history")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<DeploymentEvent>>() {});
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
     */
    public void updateSecret(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SecretEnvironment environment,
            final String resourceId,
            final SetSecretValueRequest setSecretValueRequest) {
        updateSecret(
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
     */
    public void updateSecret(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SecretEnvironment environment,
            final String resourceId,
            final SetSecretValueRequest setSecretValueRequest,
            final RequestOptions requestOptions) {
        exchangeUpdateSecret(
                        organizationId,
                        harborId,
                        productId,
                        environment,
                        resourceId,
                        setSecretValueRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateSecret(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SecretEnvironment environment,
            final String resourceId,
            final SetSecretValueRequest setSecretValueRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(environment, "environment");
        Objects.requireNonNull(resourceId, "resource_id");
        Objects.requireNonNull(setSecretValueRequest, "body");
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
                        .addPathSegments("yggdrasil/products")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "product_id",
                                        Utils.encodePathParam(
                                                "product_id", productId, "simple", false)))
                        .addPathSegments("environments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "environment",
                                        Utils.encodePathParam(
                                                "environment", environment, "simple", false)))
                        .addPathSegments("secrets")
                        .addPathSegment(Utils.pathSegment("resource_id", resourceId))
                        .build();
        return client.call("PUT", url)
                .json(setSecretValueRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returningNothing();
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
     * @return the response body
     */
    public EnvironmentView dataDelete(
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
     * @return the response body
     */
    public EnvironmentView dataDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final ConfirmRequest confirmRequest,
            final RequestOptions requestOptions) {
        return exchangeDataDelete(
                        organizationId, harborId, productId, kind, confirmRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EnvironmentView> exchangeDataDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final ConfirmRequest confirmRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(confirmRequest, "body");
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
                        .addPathSegments("yggdrasil/products")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "product_id",
                                        Utils.encodePathParam(
                                                "product_id", productId, "simple", false)))
                        .addPathSegments("environments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kind",
                                        Utils.encodePathParam("kind", kind, "simple", false)))
                        .addPathSegments("data/delete")
                        .build();
        return client.call("POST", url)
                .json(confirmRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(EnvironmentView.class);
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
     * @return the response body
     */
    public EnvironmentView decommission(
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
     * @return the response body
     */
    public EnvironmentView decommission(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final ConfirmRequest confirmRequest,
            final RequestOptions requestOptions) {
        return exchangeDecommission(
                        organizationId, harborId, productId, kind, confirmRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EnvironmentView> exchangeDecommission(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final ConfirmRequest confirmRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(confirmRequest, "body");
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
                        .addPathSegments("yggdrasil/products")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "product_id",
                                        Utils.encodePathParam(
                                                "product_id", productId, "simple", false)))
                        .addPathSegments("environments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kind",
                                        Utils.encodePathParam("kind", kind, "simple", false)))
                        .addPathSegments("decommission")
                        .build();
        return client.call("POST", url)
                .json(confirmRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(EnvironmentView.class);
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
     * @return the response body
     */
    public EnvironmentView pin(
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
     * @return the response body
     */
    public EnvironmentView pin(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final PinRequest pinRequest,
            final RequestOptions requestOptions) {
        return exchangePin(organizationId, harborId, productId, kind, pinRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EnvironmentView> exchangePin(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final EnvironmentKind kind,
            final PinRequest pinRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(pinRequest, "body");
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
                        .addPathSegments("yggdrasil/products")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "product_id",
                                        Utils.encodePathParam(
                                                "product_id", productId, "simple", false)))
                        .addPathSegments("environments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kind",
                                        Utils.encodePathParam("kind", kind, "simple", false)))
                        .addPathSegments("pin")
                        .build();
        return client.call("POST", url)
                .json(pinRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(EnvironmentView.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<List<EnvironmentView>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<EnvironmentView>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<EnvironmentView>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<EnvironmentView>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsEnvironmentsListOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilProductsEnvironments.this
                    .exchangeList(organizationId, harborId, productId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Every move of Staging and Production, newest first: the release put there, the one it
         * replaced, who moved it, why on a Return, and what the move did to the data.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DeploymentEvent>> listHistory(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<DeploymentEvent>> listHistory(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProductsEnvironments.this
                    .exchangeListHistory(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateSecret(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateSecret(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SecretEnvironment environment,
                final String resourceId,
                final SetSecretValueRequest setSecretValueRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProductsEnvironments.this
                    .exchangeUpdateSecret(
                            organizationId,
                            harborId,
                            productId,
                            environment,
                            resourceId,
                            setSecretValueRequest,
                            requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentView> dataDelete(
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
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentView> dataDelete(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final EnvironmentKind kind,
                final ConfirmRequest confirmRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProductsEnvironments.this
                    .exchangeDataDelete(
                            organizationId,
                            harborId,
                            productId,
                            kind,
                            confirmRequest,
                            requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentView> decommission(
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
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentView> decommission(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final EnvironmentKind kind,
                final ConfirmRequest confirmRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProductsEnvironments.this
                    .exchangeDecommission(
                            organizationId,
                            harborId,
                            productId,
                            kind,
                            confirmRequest,
                            requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentView> pin(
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
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentView> pin(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final EnvironmentKind kind,
                final PinRequest pinRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProductsEnvironments.this
                    .exchangePin(
                            organizationId, harborId, productId, kind, pinRequest, requestOptions)
                    .sendRaw();
        }
    }
}
