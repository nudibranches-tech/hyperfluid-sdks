// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AllowBuilderEgressRequest;
import cloud.hyperfluid.models.Architecture;
import cloud.hyperfluid.models.BuilderEgressView;
import cloud.hyperfluid.models.ChangeView;
import cloud.hyperfluid.models.CreateChangeRequest;
import cloud.hyperfluid.models.DescribeRequest;
import cloud.hyperfluid.models.DescribeStarted;
import cloud.hyperfluid.models.EnvironmentView;
import cloud.hyperfluid.models.ForgeAccess;
import cloud.hyperfluid.models.ForgeAccessRequest;
import cloud.hyperfluid.models.NextVersion;
import cloud.hyperfluid.models.PreviewEntry;
import cloud.hyperfluid.models.ProductActivity;
import cloud.hyperfluid.models.ProductPeople;
import cloud.hyperfluid.models.ProductView;
import cloud.hyperfluid.models.ResourceKindsView;
import cloud.hyperfluid.models.SetBuilderEgressRequest;
import cloud.hyperfluid.models.SetDraftRequest;
import cloud.hyperfluid.models.SpecEditRequest;
import cloud.hyperfluid.models.SpecEditResult;
import cloud.hyperfluid.models.SpecView;
import cloud.hyperfluid.models.UpdateProductRequest;
import cloud.hyperfluid.streaming.BinaryResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.products} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilProducts {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final YggdrasilProductsCode code;

    private final YggdrasilProductsDesign design;

    private final YggdrasilProductsEnvironments environments;

    private final YggdrasilProductsReleases releases;

    private final YggdrasilProductsStyle style;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilProducts(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.code = new YggdrasilProductsCode(client);

        this.design = new YggdrasilProductsDesign(client);

        this.environments = new YggdrasilProductsEnvironments(client);

        this.releases = new YggdrasilProductsReleases(client);

        this.style = new YggdrasilProductsStyle(client);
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
     * The {@code code} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsCode code() {
        return code;
    }

    /**
     * The {@code design} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsDesign design() {
        return design;
    }

    /**
     * The {@code environments} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsEnvironments environments() {
        return environments;
    }

    /**
     * The {@code releases} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsReleases releases() {
        return releases;
    }

    /**
     * The {@code style} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsStyle style() {
        return style;
    }

    /**
     * A product with its owner, Changes and releases.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public ProductView retrieve(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return retrieve(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * A product with its owner, Changes and releases.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductView retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ProductView> exchangeRetrieve(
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
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(ProductView.class);
    }

    /**
     * Delete a product and its history; refused while an environment has an app or a Change is
     * open. Its repository is archived, never deleted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final UUID productId) {
        delete(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * Delete a product and its history; refused while an environment has an app or a Change is
     * open. Its repository is archived, never deleted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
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
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Rename a product, change its owner or steward team (the current team must consent and be a
     * member, a holder of <code>GroupUpdate</code> repairs a lost one), or name its Preview and
     * Production harbor, which must be the catalog's own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param updateProductRequest the request body
     * @return the response body
     */
    public ProductView update(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final UpdateProductRequest updateProductRequest) {
        return update(
                organizationId, harborId, productId, updateProductRequest, RequestOptions.none());
    }

    /**
     * Rename a product, change its owner or steward team (the current team must consent and be a
     * member, a holder of <code>GroupUpdate</code> repairs a lost one), or name its Preview and
     * Production harbor, which must be the catalog's own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param updateProductRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductView update(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final UpdateProductRequest updateProductRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId, harborId, productId, updateProductRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ProductView> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final UpdateProductRequest updateProductRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(updateProductRequest, "body");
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
                        .build();
        return client.call("PATCH", url)
                .json(updateProductRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(ProductView.class);
    }

    /**
     * What the product is made of and where it runs: its parts, databases, volumes and links, each
     * with the file and line it is read from, at a recorded version of <code>main</code> (the head
     * by default) or for a Change (before and after); the deployments that run it now; and the
     * Guardrails of the Plan that made it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public Architecture retrieveArchitecture(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return retrieveArchitecture(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsRetrieveArchitectureOptions.none(),
                RequestOptions.none());
    }

    /**
     * What the product is made of and where it runs: its parts, databases, volumes and links, each
     * with the file and line it is read from, at a recorded version of <code>main</code> (the head
     * by default) or for a Change (before and after); the deployments that run it now; and the
     * Guardrails of the Plan that made it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Architecture retrieveArchitecture(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsRetrieveArchitectureOptions options) {
        return retrieveArchitecture(
                organizationId, harborId, productId, options, RequestOptions.none());
    }

    /**
     * What the product is made of and where it runs: its parts, databases, volumes and links, each
     * with the file and line it is read from, at a recorded version of <code>main</code> (the head
     * by default) or for a Change (before and after); the deployments that run it now; and the
     * Guardrails of the Plan that made it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Architecture retrieveArchitecture(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return retrieveArchitecture(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsRetrieveArchitectureOptions.none(),
                requestOptions);
    }

    /**
     * What the product is made of and where it runs: its parts, databases, volumes and links, each
     * with the file and line it is read from, at a recorded version of <code>main</code> (the head
     * by default) or for a Change (before and after); the deployments that run it now; and the
     * Guardrails of the Plan that made it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Architecture retrieveArchitecture(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsRetrieveArchitectureOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveArchitecture(
                        organizationId, harborId, productId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Architecture> exchangeRetrieveArchitecture(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsRetrieveArchitectureOptions options,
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
                        .addPathSegments("architecture");
        Integer value1 = options.version().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("version", Utils.serializeQueryParam(value1));
        }
        UUID value2 = options.change().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("change", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(Architecture.class);
    }

    /**
     * The hosts the product's architect allowed for its Builder sessions (on top of the forge, the
     * model and the hosts its template declares), whether the caller may allow one, and the team
     * that decides: the steward team, else the owner team.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public BuilderEgressView retrieveBuilderEgress(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return retrieveBuilderEgress(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * The hosts the product's architect allowed for its Builder sessions (on top of the forge, the
     * model and the hosts its template declares), whether the caller may allow one, and the team
     * that decides: the steward team, else the owner team.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BuilderEgressView retrieveBuilderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveBuilderEgress(organizationId, harborId, productId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BuilderEgressView> exchangeRetrieveBuilderEgress(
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
                        .addPathSegments("builder-egress")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(BuilderEgressView.class);
    }

    /**
     * Replace the hosts allowed for the product's Builder sessions: a host taken away leaves the
     * profile when the next run starts, one added reaches it at once. Only the steward team, else
     * the owner team, may.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param setBuilderEgressRequest the request body
     * @return the response body
     */
    public BuilderEgressView updateBuilderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SetBuilderEgressRequest setBuilderEgressRequest) {
        return updateBuilderEgress(
                organizationId,
                harborId,
                productId,
                setBuilderEgressRequest,
                RequestOptions.none());
    }

    /**
     * Replace the hosts allowed for the product's Builder sessions: a host taken away leaves the
     * profile when the next run starts, one added reaches it at once. Only the steward team, else
     * the owner team, may.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param setBuilderEgressRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BuilderEgressView updateBuilderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SetBuilderEgressRequest setBuilderEgressRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateBuilderEgress(
                        organizationId,
                        harborId,
                        productId,
                        setBuilderEgressRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BuilderEgressView> exchangeUpdateBuilderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SetBuilderEgressRequest setBuilderEgressRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(setBuilderEgressRequest, "body");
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
                        .addPathSegments("builder-egress")
                        .build();
        return client.call("PUT", url)
                .json(setBuilderEgressRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "422")
                .options(requestOptions)
                .returning(BuilderEgressView.class);
    }

    /**
     * Allow a host a Builder ran into for every Builder session of the product: kept with the
     * product (every teammate's run gets it too) and added at once to the product's Builder
     * profile, so a run blocked on it goes on without a restart. Only the steward team, else the
     * owner team, may.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param allowBuilderEgressRequest the request body
     * @return the response body
     */
    public BuilderEgressView builderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final AllowBuilderEgressRequest allowBuilderEgressRequest) {
        return builderEgress(
                organizationId,
                harborId,
                productId,
                allowBuilderEgressRequest,
                RequestOptions.none());
    }

    /**
     * Allow a host a Builder ran into for every Builder session of the product: kept with the
     * product (every teammate's run gets it too) and added at once to the product's Builder
     * profile, so a run blocked on it goes on without a restart. Only the steward team, else the
     * owner team, may.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param allowBuilderEgressRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BuilderEgressView builderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final AllowBuilderEgressRequest allowBuilderEgressRequest,
            final RequestOptions requestOptions) {
        return exchangeBuilderEgress(
                        organizationId,
                        harborId,
                        productId,
                        allowBuilderEgressRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BuilderEgressView> exchangeBuilderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final AllowBuilderEgressRequest allowBuilderEgressRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(allowBuilderEgressRequest, "body");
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
                        .addPathSegments("builder-egress")
                        .build();
        return client.call("POST", url)
                .json(allowBuilderEgressRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "422")
                .options(requestOptions)
                .returning(BuilderEgressView.class);
    }

    /**
     * Open a Change on a product: a branch of its repository, a proposal, and, for the Assistant,
     * the Spec it wrote from a sentence, in one commit by the caller.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param createChangeRequest the request body
     * @return the response body
     */
    public ChangeView createChange(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final CreateChangeRequest createChangeRequest) {
        return createChange(
                organizationId, harborId, productId, createChangeRequest, RequestOptions.none());
    }

    /**
     * Open a Change on a product: a branch of its repository, a proposal, and, for the Assistant,
     * the Spec it wrote from a sentence, in one commit by the caller.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param createChangeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeView createChange(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final CreateChangeRequest createChangeRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateChange(
                        organizationId, harborId, productId, createChangeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeCreateChange(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final CreateChangeRequest createChangeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(createChangeRequest, "body");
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
                        .addPathSegments("changes")
                        .build();
        return client.call("POST", url)
                .json(createChangeRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "502")
                .options(requestOptions)
                .returning(ChangeView.class);
    }

    /**
     * Run the Example checks of the release Staging runs. The console calls the app over HTTP, step
     * by step, and stores what it answers on Staging: only these results make an Example Checked or
     * Failing. The owner or the technical team runs them, once a minute per product, while Staging
     * runs the release and is Ready.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public EnvironmentView createCheck(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return createCheck(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * Run the Example checks of the release Staging runs. The console calls the app over HTTP, step
     * by step, and stores what it answers on Staging: only these results make an Example Checked or
     * Failing. The owner or the technical team runs them, once a minute per product, while Staging
     * runs the release and is Ready.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EnvironmentView createCheck(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeCreateCheck(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EnvironmentView> exchangeCreateCheck(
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
                        .addPathSegments("checks")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "429")
                .options(requestOptions)
                .returning(EnvironmentView.class);
    }

    /**
     * Describe what's built: opens a draft Change of kind <code>describe</code> ("Describe what's
     * built", by the caller) with the proposals the files make (Parts, Entities, Decisions, Roles),
     * asks a crawl of <code>main</code>'s Build, and starts the Assistant. While one is open, 409
     * <code>describe_in_progress: &lt;id&gt;</code> names it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param describeRequest the request body
     * @return the response body
     */
    public DescribeStarted describe(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final DescribeRequest describeRequest) {
        return describe(
                organizationId, harborId, productId, describeRequest, RequestOptions.none());
    }

    /**
     * Describe what's built: opens a draft Change of kind <code>describe</code> ("Describe what's
     * built", by the caller) with the proposals the files make (Parts, Entities, Decisions, Roles),
     * asks a crawl of <code>main</code>'s Build, and starts the Assistant. While one is open, 409
     * <code>describe_in_progress: &lt;id&gt;</code> names it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param describeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DescribeStarted describe(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final DescribeRequest describeRequest,
            final RequestOptions requestOptions) {
        return exchangeDescribe(
                        organizationId, harborId, productId, describeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DescribeStarted> exchangeDescribe(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final DescribeRequest describeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(describeRequest, "body");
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
                        .addPathSegments("describe")
                        .build();
        return client.call("POST", url)
                .json(describeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(DescribeStarted.class);
    }

    /**
     * Make another live Change the caller's current draft on this product.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param setDraftRequest the request body
     * @return the response body
     */
    public ProductView updateDraft(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SetDraftRequest setDraftRequest) {
        return updateDraft(
                organizationId, harborId, productId, setDraftRequest, RequestOptions.none());
    }

    /**
     * Make another live Change the caller's current draft on this product.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param setDraftRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductView updateDraft(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SetDraftRequest setDraftRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDraft(
                        organizationId, harborId, productId, setDraftRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ProductView> exchangeUpdateDraft(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SetDraftRequest setDraftRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(setDraftRequest, "body");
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
                        .addPathSegments("draft")
                        .build();
        return client.call("PUT", url)
                .json(setDraftRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(ProductView.class);
    }

    /**
     * Edit the Spec where it is read: Need, Rule, Example and Access items go into the caller's
     * current draft (created by the first edit) as OpenSpec delta files committed as the caller; a
     * Resource rewrites the draft's <code>yggdrasil/resources.yaml</code> (its <code>infra</code>
     * layer), admitted against the resource kind registry and what the organization offers.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param specEditRequest the request body
     * @return the response body
     */
    public SpecEditResult createEdit(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SpecEditRequest specEditRequest) {
        return createEdit(
                organizationId, harborId, productId, specEditRequest, RequestOptions.none());
    }

    /**
     * Edit the Spec where it is read: Need, Rule, Example and Access items go into the caller's
     * current draft (created by the first edit) as OpenSpec delta files committed as the caller; a
     * Resource rewrites the draft's <code>yggdrasil/resources.yaml</code> (its <code>infra</code>
     * layer), admitted against the resource kind registry and what the organization offers.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param specEditRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpecEditResult createEdit(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SpecEditRequest specEditRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateEdit(
                        organizationId, harborId, productId, specEditRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SpecEditResult> exchangeCreateEdit(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SpecEditRequest specEditRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(specEditRequest, "body");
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
                        .addPathSegments("edits")
                        .build();
        return client.call("POST", url)
                .json(specEditRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(SpecEditResult.class);
    }

    /**
     * What happened to a product, newest first: every step of its Changes, and each release's life
     * (cut, built, put on Staging, checked, signed off, put live, returned), each row naming who,
     * when, and the Change, release and environment it is about.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public ProductActivity listEvents(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return listEvents(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * What happened to a product, newest first: every step of its Changes, and each release's life
     * (cut, built, put on Staging, checked, signed off, put live, returned), each row naming who,
     * when, and the Change, release and environment it is about.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductActivity listEvents(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeListEvents(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ProductActivity> exchangeListEvents(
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
                        .addPathSegments("events")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ProductActivity.class);
    }

    /**
     * Open the product in the forge: the caller, a person of the product's owner or steward team,
     * is put in the repository's forge write team (Change branches and comments; <code>main</code>
     * and the tags stay the console's), and gets the page to open: the repository, or the request
     * to merge of the Change <code>change_id</code> (its branch while it has none). Nobody else's
     * access changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param forgeAccessRequest the request body
     * @return the response body
     */
    public ForgeAccess forgeAccess(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final ForgeAccessRequest forgeAccessRequest) {
        return forgeAccess(
                organizationId, harborId, productId, forgeAccessRequest, RequestOptions.none());
    }

    /**
     * Open the product in the forge: the caller, a person of the product's owner or steward team,
     * is put in the repository's forge write team (Change branches and comments; <code>main</code>
     * and the tags stay the console's), and gets the page to open: the repository, or the request
     * to merge of the Change <code>change_id</code> (its branch while it has none). Nobody else's
     * access changes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param forgeAccessRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ForgeAccess forgeAccess(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final ForgeAccessRequest forgeAccessRequest,
            final RequestOptions requestOptions) {
        return exchangeForgeAccess(
                        organizationId, harborId, productId, forgeAccessRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ForgeAccess> exchangeForgeAccess(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final ForgeAccessRequest forgeAccessRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(productId, "product_id");
        Objects.requireNonNull(forgeAccessRequest, "body");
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
                        .addPathSegments("forge-access")
                        .build();
        return client.call("POST", url)
                .json(forgeAccessRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(ForgeAccess.class);
    }

    /**
     * The later versions a product keeps beside it since it was built from its first one ("Choose a
     * first version"), by number: what the app's page offers to build next. A read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public List<NextVersion> listNextVersions(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return listNextVersions(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * The later versions a product keeps beside it since it was built from its first one ("Choose a
     * first version"), by number: what the app's page offers to build next. A read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<NextVersion> listNextVersions(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeListNextVersions(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<NextVersion>> exchangeListNextVersions(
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
                        .addPathSegments("next-versions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<NextVersion>>() {});
    }

    /**
     * The product's <code>openspec/</code> folder at a recorded Spec version, archive included, as
     * a zip.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse exportOpenspec(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return exportOpenspec(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsExportOpenspecOptions.none(),
                RequestOptions.none());
    }

    /**
     * The product's <code>openspec/</code> folder at a recorded Spec version, archive included, as
     * a zip.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse exportOpenspec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsExportOpenspecOptions options) {
        return exportOpenspec(organizationId, harborId, productId, options, RequestOptions.none());
    }

    /**
     * The product's <code>openspec/</code> folder at a recorded Spec version, archive included, as
     * a zip.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse exportOpenspec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exportOpenspec(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsExportOpenspecOptions.none(),
                requestOptions);
    }

    /**
     * The product's <code>openspec/</code> folder at a recorded Spec version, archive included, as
     * a zip.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse exportOpenspec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsExportOpenspecOptions options,
            final RequestOptions requestOptions) {
        return exchangeExportOpenspec(organizationId, harborId, productId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BinaryResponse> exchangeExportOpenspec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsExportOpenspecOptions options,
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
                        .addPathSegments("openspec");
        Integer value1 = options.version().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("version", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returningBinary();
    }

    /**
     * The people of a product: the members of its owner and technical teams, one row per person
     * with every role they hold.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public ProductPeople retrievePeople(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return retrievePeople(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * The people of a product: the members of its owner and technical teams, one row per person
     * with every role they hold.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductPeople retrievePeople(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeRetrievePeople(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ProductPeople> exchangeRetrievePeople(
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
                        .addPathSegments("people")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ProductPeople.class);
    }

    /**
     * The Previews of the product's draft and open Changes, the newest Change first: running,
     * asleep (since when), stopped (by whom, when), and whether the caller may stop or start each.
     * One query; nothing is asked of Kubernetes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public List<PreviewEntry> listPreviews(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return listPreviews(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * The Previews of the product's draft and open Changes, the newest Change first: running,
     * asleep (since when), stopped (by whom, when), and whether the caller may stop or start each.
     * One query; nothing is asked of Kubernetes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PreviewEntry> listPreviews(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeListPreviews(organizationId, harborId, productId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PreviewEntry>> exchangeListPreviews(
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
                        .addPathSegments("previews")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<PreviewEntry>>() {});
    }

    /**
     * The resource kinds a product's Spec may declare (PostgreSQL, bucket, secret, model), each
     * with whether the organization offers it now, the feature it needs, what its <code>config
     * </code> reads and what removing one does; the models the organization's AI gateway offers the
     * product.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public ResourceKindsView listResourceKinds(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return listResourceKinds(organizationId, harborId, productId, RequestOptions.none());
    }

    /**
     * The resource kinds a product's Spec may declare (PostgreSQL, bucket, secret, model), each
     * with whether the organization offers it now, the feature it needs, what its <code>config
     * </code> reads and what removing one does; the models the organization's AI gateway offers the
     * product.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceKindsView listResourceKinds(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return exchangeListResourceKinds(organizationId, harborId, productId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceKindsView> exchangeListResourceKinds(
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
                        .addPathSegments("resource-kinds")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "503")
                .options(requestOptions)
                .returning(ResourceKindsView.class);
    }

    /**
     * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
     * branch, read from the repository: its items, parts, Interfaces, edges, resources and files,
     * and what is wrong in them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body
     */
    public SpecView retrieveSpec(
            final UUID organizationId, final UUID harborId, final UUID productId) {
        return retrieveSpec(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsRetrieveSpecOptions.none(),
                RequestOptions.none());
    }

    /**
     * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
     * branch, read from the repository: its items, parts, Interfaces, edges, resources and files,
     * and what is wrong in them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public SpecView retrieveSpec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsRetrieveSpecOptions options) {
        return retrieveSpec(organizationId, harborId, productId, options, RequestOptions.none());
    }

    /**
     * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
     * branch, read from the repository: its items, parts, Interfaces, edges, resources and files,
     * and what is wrong in them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpecView retrieveSpec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return retrieveSpec(
                organizationId,
                harborId,
                productId,
                YggdrasilProductsRetrieveSpecOptions.none(),
                requestOptions);
    }

    /**
     * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
     * branch, read from the repository: its items, parts, Interfaces, edges, resources and files,
     * and what is wrong in them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpecView retrieveSpec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsRetrieveSpecOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveSpec(organizationId, harborId, productId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SpecView> exchangeRetrieveSpec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsRetrieveSpecOptions options,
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
                        .addPathSegments("spec");
        Integer value1 = options.version().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("version", Utils.serializeQueryParam(value1));
        }
        UUID value2 = options.changeId().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("change_id", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(SpecView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code code} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsCode.WithRawResponse code() {
            return YggdrasilProducts.this.code.withRawResponse();
        }

        /**
         * The {@code design} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsDesign.WithRawResponse design() {
            return YggdrasilProducts.this.design.withRawResponse();
        }

        /**
         * The {@code environments} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsEnvironments.WithRawResponse environments() {
            return YggdrasilProducts.this.environments.withRawResponse();
        }

        /**
         * The {@code releases} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsReleases.WithRawResponse releases() {
            return YggdrasilProducts.this.releases.withRawResponse();
        }

        /**
         * The {@code style} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsStyle.WithRawResponse style() {
            return YggdrasilProducts.this.style.withRawResponse();
        }

        /**
         * A product with its owner, Changes and releases.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ProductView> retrieve(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return retrieve(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * A product with its owner, Changes and releases.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductView> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeRetrieve(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a product and its history; refused while an environment has an app or a Change is
         * open. Its repository is archived, never deleted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return delete(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * Delete a product and its history; refused while an environment has an app or a Change is
         * open. Its repository is archived, never deleted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeDelete(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
        }

        /**
         * Rename a product, change its owner or steward team (the current team must consent and be
         * a member, a holder of <code>GroupUpdate</code> repairs a lost one), or name its Preview
         * and Production harbor, which must be the catalog's own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param updateProductRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ProductView> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final UpdateProductRequest updateProductRequest) {
            return update(
                    organizationId,
                    harborId,
                    productId,
                    updateProductRequest,
                    RequestOptions.none());
        }

        /**
         * Rename a product, change its owner or steward team (the current team must consent and be
         * a member, a holder of <code>GroupUpdate</code> repairs a lost one), or name its Preview
         * and Production harbor, which must be the catalog's own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param updateProductRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductView> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final UpdateProductRequest updateProductRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            productId,
                            updateProductRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * What the product is made of and where it runs: its parts, databases, volumes and links,
         * each with the file and line it is read from, at a recorded version of <code>main</code>
         * (the head by default) or for a Change (before and after); the deployments that run it
         * now; and the Guardrails of the Plan that made it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Architecture> retrieveArchitecture(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return retrieveArchitecture(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsRetrieveArchitectureOptions.none(),
                    RequestOptions.none());
        }

        /**
         * What the product is made of and where it runs: its parts, databases, volumes and links,
         * each with the file and line it is read from, at a recorded version of <code>main</code>
         * (the head by default) or for a Change (before and after); the deployments that run it
         * now; and the Guardrails of the Plan that made it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Architecture> retrieveArchitecture(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsRetrieveArchitectureOptions options) {
            return retrieveArchitecture(
                    organizationId, harborId, productId, options, RequestOptions.none());
        }

        /**
         * What the product is made of and where it runs: its parts, databases, volumes and links,
         * each with the file and line it is read from, at a recorded version of <code>main</code>
         * (the head by default) or for a Change (before and after); the deployments that run it
         * now; and the Guardrails of the Plan that made it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Architecture> retrieveArchitecture(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return retrieveArchitecture(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsRetrieveArchitectureOptions.none(),
                    requestOptions);
        }

        /**
         * What the product is made of and where it runs: its parts, databases, volumes and links,
         * each with the file and line it is read from, at a recorded version of <code>main</code>
         * (the head by default) or for a Change (before and after); the deployments that run it
         * now; and the Guardrails of the Plan that made it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Architecture> retrieveArchitecture(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsRetrieveArchitectureOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeRetrieveArchitecture(
                            organizationId, harborId, productId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * The hosts the product's architect allowed for its Builder sessions (on top of the forge,
         * the model and the hosts its template declares), whether the caller may allow one, and the
         * team that decides: the steward team, else the owner team.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BuilderEgressView> retrieveBuilderEgress(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return retrieveBuilderEgress(
                    organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * The hosts the product's architect allowed for its Builder sessions (on top of the forge,
         * the model and the hosts its template declares), whether the caller may allow one, and the
         * team that decides: the steward team, else the owner team.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BuilderEgressView> retrieveBuilderEgress(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeRetrieveBuilderEgress(
                            organizationId, harborId, productId, requestOptions)
                    .sendRaw();
        }

        /**
         * Replace the hosts allowed for the product's Builder sessions: a host taken away leaves
         * the profile when the next run starts, one added reaches it at once. Only the steward
         * team, else the owner team, may.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param setBuilderEgressRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BuilderEgressView> updateBuilderEgress(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SetBuilderEgressRequest setBuilderEgressRequest) {
            return updateBuilderEgress(
                    organizationId,
                    harborId,
                    productId,
                    setBuilderEgressRequest,
                    RequestOptions.none());
        }

        /**
         * Replace the hosts allowed for the product's Builder sessions: a host taken away leaves
         * the profile when the next run starts, one added reaches it at once. Only the steward
         * team, else the owner team, may.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param setBuilderEgressRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BuilderEgressView> updateBuilderEgress(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SetBuilderEgressRequest setBuilderEgressRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeUpdateBuilderEgress(
                            organizationId,
                            harborId,
                            productId,
                            setBuilderEgressRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Allow a host a Builder ran into for every Builder session of the product: kept with the
         * product (every teammate's run gets it too) and added at once to the product's Builder
         * profile, so a run blocked on it goes on without a restart. Only the steward team, else
         * the owner team, may.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param allowBuilderEgressRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<BuilderEgressView> builderEgress(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final AllowBuilderEgressRequest allowBuilderEgressRequest) {
            return builderEgress(
                    organizationId,
                    harborId,
                    productId,
                    allowBuilderEgressRequest,
                    RequestOptions.none());
        }

        /**
         * Allow a host a Builder ran into for every Builder session of the product: kept with the
         * product (every teammate's run gets it too) and added at once to the product's Builder
         * profile, so a run blocked on it goes on without a restart. Only the steward team, else
         * the owner team, may.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param allowBuilderEgressRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BuilderEgressView> builderEgress(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final AllowBuilderEgressRequest allowBuilderEgressRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeBuilderEgress(
                            organizationId,
                            harborId,
                            productId,
                            allowBuilderEgressRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Open a Change on a product: a branch of its repository, a proposal, and, for the
         * Assistant, the Spec it wrote from a sentence, in one commit by the caller.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param createChangeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> createChange(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final CreateChangeRequest createChangeRequest) {
            return createChange(
                    organizationId,
                    harborId,
                    productId,
                    createChangeRequest,
                    RequestOptions.none());
        }

        /**
         * Open a Change on a product: a branch of its repository, a proposal, and, for the
         * Assistant, the Spec it wrote from a sentence, in one commit by the caller.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param createChangeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> createChange(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final CreateChangeRequest createChangeRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeCreateChange(
                            organizationId,
                            harborId,
                            productId,
                            createChangeRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Run the Example checks of the release Staging runs. The console calls the app over HTTP,
         * step by step, and stores what it answers on Staging: only these results make an Example
         * Checked or Failing. The owner or the technical team runs them, once a minute per product,
         * while Staging runs the release and is Ready.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentView> createCheck(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return createCheck(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * Run the Example checks of the release Staging runs. The console calls the app over HTTP,
         * step by step, and stores what it answers on Staging: only these results make an Example
         * Checked or Failing. The owner or the technical team runs them, once a minute per product,
         * while Staging runs the release and is Ready.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentView> createCheck(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeCreateCheck(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
        }

        /**
         * Describe what's built: opens a draft Change of kind <code>describe</code> ("Describe
         * what's built", by the caller) with the proposals the files make (Parts, Entities,
         * Decisions, Roles), asks a crawl of <code>main</code>'s Build, and starts the Assistant.
         * While one is open, 409 <code>describe_in_progress: &lt;id&gt;</code> names it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param describeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DescribeStarted> describe(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final DescribeRequest describeRequest) {
            return describe(
                    organizationId, harborId, productId, describeRequest, RequestOptions.none());
        }

        /**
         * Describe what's built: opens a draft Change of kind <code>describe</code> ("Describe
         * what's built", by the caller) with the proposals the files make (Parts, Entities,
         * Decisions, Roles), asks a crawl of <code>main</code>'s Build, and starts the Assistant.
         * While one is open, 409 <code>describe_in_progress: &lt;id&gt;</code> names it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param describeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DescribeStarted> describe(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final DescribeRequest describeRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeDescribe(
                            organizationId, harborId, productId, describeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Make another live Change the caller's current draft on this product.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param setDraftRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ProductView> updateDraft(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SetDraftRequest setDraftRequest) {
            return updateDraft(
                    organizationId, harborId, productId, setDraftRequest, RequestOptions.none());
        }

        /**
         * Make another live Change the caller's current draft on this product.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param setDraftRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductView> updateDraft(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SetDraftRequest setDraftRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeUpdateDraft(
                            organizationId, harborId, productId, setDraftRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Edit the Spec where it is read: Need, Rule, Example and Access items go into the caller's
         * current draft (created by the first edit) as OpenSpec delta files committed as the
         * caller; a Resource rewrites the draft's <code>yggdrasil/resources.yaml</code> (its <code>
         * infra</code> layer), admitted against the resource kind registry and what the
         * organization offers.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param specEditRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SpecEditResult> createEdit(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SpecEditRequest specEditRequest) {
            return createEdit(
                    organizationId, harborId, productId, specEditRequest, RequestOptions.none());
        }

        /**
         * Edit the Spec where it is read: Need, Rule, Example and Access items go into the caller's
         * current draft (created by the first edit) as OpenSpec delta files committed as the
         * caller; a Resource rewrites the draft's <code>yggdrasil/resources.yaml</code> (its <code>
         * infra</code> layer), admitted against the resource kind registry and what the
         * organization offers.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param specEditRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpecEditResult> createEdit(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SpecEditRequest specEditRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeCreateEdit(
                            organizationId, harborId, productId, specEditRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * What happened to a product, newest first: every step of its Changes, and each release's
         * life (cut, built, put on Staging, checked, signed off, put live, returned), each row
         * naming who, when, and the Change, release and environment it is about.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ProductActivity> listEvents(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return listEvents(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * What happened to a product, newest first: every step of its Changes, and each release's
         * life (cut, built, put on Staging, checked, signed off, put live, returned), each row
         * naming who, when, and the Change, release and environment it is about.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductActivity> listEvents(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeListEvents(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
        }

        /**
         * Open the product in the forge: the caller, a person of the product's owner or steward
         * team, is put in the repository's forge write team (Change branches and comments; <code>
         * main</code> and the tags stay the console's), and gets the page to open: the repository,
         * or the request to merge of the Change <code>change_id</code> (its branch while it has
         * none). Nobody else's access changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param forgeAccessRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ForgeAccess> forgeAccess(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final ForgeAccessRequest forgeAccessRequest) {
            return forgeAccess(
                    organizationId, harborId, productId, forgeAccessRequest, RequestOptions.none());
        }

        /**
         * Open the product in the forge: the caller, a person of the product's owner or steward
         * team, is put in the repository's forge write team (Change branches and comments; <code>
         * main</code> and the tags stay the console's), and gets the page to open: the repository,
         * or the request to merge of the Change <code>change_id</code> (its branch while it has
         * none). Nobody else's access changes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param forgeAccessRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ForgeAccess> forgeAccess(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final ForgeAccessRequest forgeAccessRequest,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeForgeAccess(
                            organizationId, harborId, productId, forgeAccessRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * The later versions a product keeps beside it since it was built from its first one
         * ("Choose a first version"), by number: what the app's page offers to build next. A read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<NextVersion>> listNextVersions(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return listNextVersions(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * The later versions a product keeps beside it since it was built from its first one
         * ("Choose a first version"), by number: what the app's page offers to build next. A read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<NextVersion>> listNextVersions(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeListNextVersions(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
        }

        /**
         * The product's <code>openspec/</code> folder at a recorded Spec version, archive included,
         * as a zip.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> exportOpenspec(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return exportOpenspec(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsExportOpenspecOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The product's <code>openspec/</code> folder at a recorded Spec version, archive included,
         * as a zip.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> exportOpenspec(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsExportOpenspecOptions options) {
            return exportOpenspec(
                    organizationId, harborId, productId, options, RequestOptions.none());
        }

        /**
         * The product's <code>openspec/</code> folder at a recorded Spec version, archive included,
         * as a zip.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> exportOpenspec(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return exportOpenspec(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsExportOpenspecOptions.none(),
                    requestOptions);
        }

        /**
         * The product's <code>openspec/</code> folder at a recorded Spec version, archive included,
         * as a zip.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> exportOpenspec(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsExportOpenspecOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeExportOpenspec(
                            organizationId, harborId, productId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * The people of a product: the members of its owner and technical teams, one row per person
         * with every role they hold.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ProductPeople> retrievePeople(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return retrievePeople(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * The people of a product: the members of its owner and technical teams, one row per person
         * with every role they hold.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductPeople> retrievePeople(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeRetrievePeople(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
        }

        /**
         * The Previews of the product's draft and open Changes, the newest Change first: running,
         * asleep (since when), stopped (by whom, when), and whether the caller may stop or start
         * each. One query; nothing is asked of Kubernetes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PreviewEntry>> listPreviews(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return listPreviews(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * The Previews of the product's draft and open Changes, the newest Change first: running,
         * asleep (since when), stopped (by whom, when), and whether the caller may stop or start
         * each. One query; nothing is asked of Kubernetes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PreviewEntry>> listPreviews(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeListPreviews(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
        }

        /**
         * The resource kinds a product's Spec may declare (PostgreSQL, bucket, secret, model), each
         * with whether the organization offers it now, the feature it needs, what its <code>config
         * </code> reads and what removing one does; the models the organization's AI gateway offers
         * the product.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceKindsView> listResourceKinds(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return listResourceKinds(organizationId, harborId, productId, RequestOptions.none());
        }

        /**
         * The resource kinds a product's Spec may declare (PostgreSQL, bucket, secret, model), each
         * with whether the organization offers it now, the feature it needs, what its <code>config
         * </code> reads and what removing one does; the models the organization's AI gateway offers
         * the product.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceKindsView> listResourceKinds(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeListResourceKinds(organizationId, harborId, productId, requestOptions)
                    .sendRaw();
        }

        /**
         * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
         * branch, read from the repository: its items, parts, Interfaces, edges, resources and
         * files, and what is wrong in them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SpecView> retrieveSpec(
                final UUID organizationId, final UUID harborId, final UUID productId) {
            return retrieveSpec(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsRetrieveSpecOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
         * branch, read from the repository: its items, parts, Interfaces, edges, resources and
         * files, and what is wrong in them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<SpecView> retrieveSpec(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsRetrieveSpecOptions options) {
            return retrieveSpec(
                    organizationId, harborId, productId, options, RequestOptions.none());
        }

        /**
         * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
         * branch, read from the repository: its items, parts, Interfaces, edges, resources and
         * files, and what is wrong in them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpecView> retrieveSpec(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return retrieveSpec(
                    organizationId,
                    harborId,
                    productId,
                    YggdrasilProductsRetrieveSpecOptions.none(),
                    requestOptions);
        }

        /**
         * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
         * branch, read from the repository: its items, parts, Interfaces, edges, resources and
         * files, and what is wrong in them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpecView> retrieveSpec(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsRetrieveSpecOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilProducts.this
                    .exchangeRetrieveSpec(
                            organizationId, harborId, productId, options, requestOptions)
                    .sendRaw();
        }
    }
}
