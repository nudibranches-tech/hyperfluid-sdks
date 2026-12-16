// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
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

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.products} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilProductsAsync {
    private final YggdrasilProducts sync;
    private final WithRawResponse withRawResponse;

    private final YggdrasilProductsCodeAsync code;

    private final YggdrasilProductsDesignAsync design;

    private final YggdrasilProductsEnvironmentsAsync environments;

    private final YggdrasilProductsReleasesAsync releases;

    private final YggdrasilProductsStyleAsync style;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilProductsAsync(YggdrasilProducts sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.code = new YggdrasilProductsCodeAsync(sync.code());

        this.design = new YggdrasilProductsDesignAsync(sync.design());

        this.environments = new YggdrasilProductsEnvironmentsAsync(sync.environments());

        this.releases = new YggdrasilProductsReleasesAsync(sync.releases());

        this.style = new YggdrasilProductsStyleAsync(sync.style());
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
    public YggdrasilProductsCodeAsync code() {
        return code;
    }

    /**
     * The {@code design} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsDesignAsync design() {
        return design;
    }

    /**
     * The {@code environments} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsEnvironmentsAsync environments() {
        return environments;
    }

    /**
     * The {@code releases} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsReleasesAsync releases() {
        return releases;
    }

    /**
     * The {@code style} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsStyleAsync style() {
        return style;
    }

    /**
     * A product with its owner, Changes and releases.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ProductView> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductView> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, productId, requestOptions)
                .sendAsync();
    }

    /**
     * Delete a product and its history; refused while an environment has an app or a Change is
     * open. Its repository is archived, never deleted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, productId, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductView> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductView> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final UpdateProductRequest updateProductRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, productId, updateProductRequest, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Architecture> retrieveArchitecture(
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
     * @return the response body, once received
     */
    public CompletableFuture<Architecture> retrieveArchitecture(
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
     * @return the response body, once received
     */
    public CompletableFuture<Architecture> retrieveArchitecture(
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
     * @return the response body, once received
     */
    public CompletableFuture<Architecture> retrieveArchitecture(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsRetrieveArchitectureOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveArchitecture(
                        organizationId, harborId, productId, options, requestOptions)
                .sendAsync();
    }

    /**
     * The hosts the product's architect allowed for its Builder sessions (on top of the forge, the
     * model and the hosts its template declares), whether the caller may allow one, and the team
     * that decides: the steward team, else the owner team.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BuilderEgressView> retrieveBuilderEgress(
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
     * @return the response body, once received
     */
    public CompletableFuture<BuilderEgressView> retrieveBuilderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveBuilderEgress(
                        organizationId, harborId, productId, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<BuilderEgressView> updateBuilderEgress(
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
     * @return the response body, once received
     */
    public CompletableFuture<BuilderEgressView> updateBuilderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SetBuilderEgressRequest setBuilderEgressRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateBuilderEgress(
                        organizationId,
                        harborId,
                        productId,
                        setBuilderEgressRequest,
                        requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<BuilderEgressView> builderEgress(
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
     * @return the response body, once received
     */
    public CompletableFuture<BuilderEgressView> builderEgress(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final AllowBuilderEgressRequest allowBuilderEgressRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeBuilderEgress(
                        organizationId,
                        harborId,
                        productId,
                        allowBuilderEgressRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * Open a Change on a product: a branch of its repository, a proposal, and, for the Assistant,
     * the Spec it wrote from a sentence, in one commit by the caller.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param createChangeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> createChange(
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> createChange(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final CreateChangeRequest createChangeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateChange(
                        organizationId, harborId, productId, createChangeRequest, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentView> createCheck(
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
     * @return the response body, once received
     */
    public CompletableFuture<EnvironmentView> createCheck(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCheck(organizationId, harborId, productId, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<DescribeStarted> describe(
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
     * @return the response body, once received
     */
    public CompletableFuture<DescribeStarted> describe(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final DescribeRequest describeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDescribe(
                        organizationId, harborId, productId, describeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Make another live Change the caller's current draft on this product.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @param setDraftRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ProductView> updateDraft(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductView> updateDraft(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SetDraftRequest setDraftRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDraft(
                        organizationId, harborId, productId, setDraftRequest, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<SpecEditResult> createEdit(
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
     * @return the response body, once received
     */
    public CompletableFuture<SpecEditResult> createEdit(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final SpecEditRequest specEditRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateEdit(
                        organizationId, harborId, productId, specEditRequest, requestOptions)
                .sendAsync();
    }

    /**
     * What happened to a product, newest first: every step of its Changes, and each release's life
     * (cut, built, put on Staging, checked, signed off, put live, returned), each row naming who,
     * when, and the Change, release and environment it is about.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ProductActivity> listEvents(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductActivity> listEvents(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeListEvents(organizationId, harborId, productId, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ForgeAccess> forgeAccess(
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
     * @return the response body, once received
     */
    public CompletableFuture<ForgeAccess> forgeAccess(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final ForgeAccessRequest forgeAccessRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeForgeAccess(
                        organizationId, harborId, productId, forgeAccessRequest, requestOptions)
                .sendAsync();
    }

    /**
     * The later versions a product keeps beside it since it was built from its first one ("Choose a
     * first version"), by number: what the app's page offers to build next. A read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NextVersion>> listNextVersions(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<NextVersion>> listNextVersions(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeListNextVersions(organizationId, harborId, productId, requestOptions)
                .sendAsync();
    }

    /**
     * The product's <code>openspec/</code> folder at a recorded Spec version, archive included, as
     * a zip.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> exportOpenspec(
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
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> exportOpenspec(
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
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> exportOpenspec(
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
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> exportOpenspec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsExportOpenspecOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeExportOpenspec(
                        organizationId, harborId, productId, options, requestOptions)
                .sendAsync();
    }

    /**
     * The people of a product: the members of its owner and technical teams, one row per person
     * with every role they hold.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ProductPeople> retrievePeople(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductPeople> retrievePeople(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrievePeople(organizationId, harborId, productId, requestOptions)
                .sendAsync();
    }

    /**
     * The Previews of the product's draft and open Changes, the newest Change first: running,
     * asleep (since when), stopped (by whom, when), and whether the caller may stop or start each.
     * One query; nothing is asked of Kubernetes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PreviewEntry>> listPreviews(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<PreviewEntry>> listPreviews(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeListPreviews(organizationId, harborId, productId, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceKindsView> listResourceKinds(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceKindsView> listResourceKinds(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final RequestOptions requestOptions) {
        return sync.exchangeListResourceKinds(organizationId, harborId, productId, requestOptions)
                .sendAsync();
    }

    /**
     * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
     * branch, read from the repository: its items, parts, Interfaces, edges, resources and files,
     * and what is wrong in them.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param productId the {@code product_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SpecView> retrieveSpec(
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
     * @return the response body, once received
     */
    public CompletableFuture<SpecView> retrieveSpec(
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
     * @return the response body, once received
     */
    public CompletableFuture<SpecView> retrieveSpec(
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
     * @return the response body, once received
     */
    public CompletableFuture<SpecView> retrieveSpec(
            final UUID organizationId,
            final UUID harborId,
            final UUID productId,
            final YggdrasilProductsRetrieveSpecOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSpec(
                        organizationId, harborId, productId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code code} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsCodeAsync.WithRawResponse code() {
            return YggdrasilProductsAsync.this.code.withRawResponse();
        }

        /**
         * The {@code design} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsDesignAsync.WithRawResponse design() {
            return YggdrasilProductsAsync.this.design.withRawResponse();
        }

        /**
         * The {@code environments} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsEnvironmentsAsync.WithRawResponse environments() {
            return YggdrasilProductsAsync.this.environments.withRawResponse();
        }

        /**
         * The {@code releases} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsReleasesAsync.WithRawResponse releases() {
            return YggdrasilProductsAsync.this.releases.withRawResponse();
        }

        /**
         * The {@code style} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsStyleAsync.WithRawResponse style() {
            return YggdrasilProductsAsync.this.style.withRawResponse();
        }

        /**
         * A product with its owner, Changes and releases.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductView>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductView>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a product and its history; refused while an environment has an app or a Change is
         * open. Its repository is archived, never deleted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductView>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductView>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final UpdateProductRequest updateProductRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            productId,
                            updateProductRequest,
                            requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Architecture>> retrieveArchitecture(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Architecture>> retrieveArchitecture(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Architecture>> retrieveArchitecture(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Architecture>> retrieveArchitecture(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsRetrieveArchitectureOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveArchitecture(
                            organizationId, harborId, productId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The hosts the product's architect allowed for its Builder sessions (on top of the forge,
         * the model and the hosts its template declares), whether the caller may allow one, and the
         * team that decides: the steward team, else the owner team.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuilderEgressView>> retrieveBuilderEgress(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuilderEgressView>> retrieveBuilderEgress(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveBuilderEgress(
                            organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuilderEgressView>> updateBuilderEgress(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuilderEgressView>> updateBuilderEgress(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SetBuilderEgressRequest setBuilderEgressRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateBuilderEgress(
                            organizationId,
                            harborId,
                            productId,
                            setBuilderEgressRequest,
                            requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuilderEgressView>> builderEgress(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuilderEgressView>> builderEgress(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final AllowBuilderEgressRequest allowBuilderEgressRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeBuilderEgress(
                            organizationId,
                            harborId,
                            productId,
                            allowBuilderEgressRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Open a Change on a product: a branch of its repository, a proposal, and, for the
         * Assistant, the Spec it wrote from a sentence, in one commit by the caller.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param createChangeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> createChange(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> createChange(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final CreateChangeRequest createChangeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateChange(
                            organizationId,
                            harborId,
                            productId,
                            createChangeRequest,
                            requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentView>> createCheck(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EnvironmentView>> createCheck(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCheck(organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeStarted>> describe(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DescribeStarted>> describe(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final DescribeRequest describeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDescribe(
                            organizationId, harborId, productId, describeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Make another live Change the caller's current draft on this product.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @param setDraftRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductView>> updateDraft(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductView>> updateDraft(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SetDraftRequest setDraftRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDraft(
                            organizationId, harborId, productId, setDraftRequest, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpecEditResult>> createEdit(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpecEditResult>> createEdit(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final SpecEditRequest specEditRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateEdit(
                            organizationId, harborId, productId, specEditRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * What happened to a product, newest first: every step of its Changes, and each release's
         * life (cut, built, put on Staging, checked, signed off, put live, returned), each row
         * naming who, when, and the Change, release and environment it is about.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductActivity>> listEvents(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductActivity>> listEvents(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeListEvents(organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgeAccess>> forgeAccess(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForgeAccess>> forgeAccess(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final ForgeAccessRequest forgeAccessRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeForgeAccess(
                            organizationId, harborId, productId, forgeAccessRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The later versions a product keeps beside it since it was built from its first one
         * ("Choose a first version"), by number: what the app's page offers to build next. A read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextVersion>>> listNextVersions(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextVersion>>> listNextVersions(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeListNextVersions(
                            organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The product's <code>openspec/</code> folder at a recorded Spec version, archive included,
         * as a zip.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> exportOpenspec(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> exportOpenspec(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> exportOpenspec(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> exportOpenspec(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsExportOpenspecOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeExportOpenspec(
                            organizationId, harborId, productId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The people of a product: the members of its owner and technical teams, one row per person
         * with every role they hold.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductPeople>> retrievePeople(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductPeople>> retrievePeople(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrievePeople(organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The Previews of the product's draft and open Changes, the newest Change first: running,
         * asleep (since when), stopped (by whom, when), and whether the caller may stop or start
         * each. One query; nothing is asked of Kubernetes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PreviewEntry>>> listPreviews(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PreviewEntry>>> listPreviews(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeListPreviews(organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceKindsView>> listResourceKinds(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceKindsView>> listResourceKinds(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final RequestOptions requestOptions) {
            return sync.exchangeListResourceKinds(
                            organizationId, harborId, productId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The Spec at a recorded version of <code>main</code>, or at the head of an open Change's
         * branch, read from the repository: its items, parts, Interfaces, edges, resources and
         * files, and what is wrong in them.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param productId the {@code product_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpecView>> retrieveSpec(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpecView>> retrieveSpec(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpecView>> retrieveSpec(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpecView>> retrieveSpec(
                final UUID organizationId,
                final UUID harborId,
                final UUID productId,
                final YggdrasilProductsRetrieveSpecOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSpec(
                            organizationId, harborId, productId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
