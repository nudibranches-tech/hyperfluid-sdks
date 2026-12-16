// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AppWake;
import cloud.hyperfluid.models.Home;
import cloud.hyperfluid.models.Inbox;
import cloud.hyperfluid.models.PlanView;
import cloud.hyperfluid.models.Portfolio;
import cloud.hyperfluid.models.ProductDraftSlot;
import cloud.hyperfluid.models.SaveProductDraftRequest;
import cloud.hyperfluid.models.SavedProductDraft;
import cloud.hyperfluid.models.SetupReadiness;
import cloud.hyperfluid.models.Template;
import cloud.hyperfluid.models.UpdateTaskRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Yggdrasil {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final YggdrasilApprovalRules approvalRules;

    private final YggdrasilAssist assist;

    private final YggdrasilBuilds builds;

    private final YggdrasilChanges changes;

    private final YggdrasilDrafts drafts;

    private final YggdrasilNodes nodes;

    private final YggdrasilProducts products;

    private final YggdrasilReleases releases;

    private final YggdrasilRuns runs;

    private final YggdrasilSettings settings;

    private final YggdrasilStyle style;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Yggdrasil(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.approvalRules = new YggdrasilApprovalRules(client);

        this.assist = new YggdrasilAssist(client);

        this.builds = new YggdrasilBuilds(client);

        this.changes = new YggdrasilChanges(client);

        this.drafts = new YggdrasilDrafts(client);

        this.nodes = new YggdrasilNodes(client);

        this.products = new YggdrasilProducts(client);

        this.releases = new YggdrasilReleases(client);

        this.runs = new YggdrasilRuns(client);

        this.settings = new YggdrasilSettings(client);

        this.style = new YggdrasilStyle(client);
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
     * The {@code approval_rules} operations.
     *
     * @return the operations
     */
    public YggdrasilApprovalRules approvalRules() {
        return approvalRules;
    }

    /**
     * The {@code assist} operations.
     *
     * @return the operations
     */
    public YggdrasilAssist assist() {
        return assist;
    }

    /**
     * The {@code builds} operations.
     *
     * @return the operations
     */
    public YggdrasilBuilds builds() {
        return builds;
    }

    /**
     * The {@code changes} operations.
     *
     * @return the operations
     */
    public YggdrasilChanges changes() {
        return changes;
    }

    /**
     * The {@code drafts} operations.
     *
     * @return the operations
     */
    public YggdrasilDrafts drafts() {
        return drafts;
    }

    /**
     * The {@code nodes} operations.
     *
     * @return the operations
     */
    public YggdrasilNodes nodes() {
        return nodes;
    }

    /**
     * The {@code products} operations.
     *
     * @return the operations
     */
    public YggdrasilProducts products() {
        return products;
    }

    /**
     * The {@code releases} operations.
     *
     * @return the operations
     */
    public YggdrasilReleases releases() {
        return releases;
    }

    /**
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public YggdrasilRuns runs() {
        return runs;
    }

    /**
     * The {@code settings} operations.
     *
     * @return the operations
     */
    public YggdrasilSettings settings() {
        return settings;
    }

    /**
     * The {@code style} operations.
     *
     * @return the operations
     */
    public YggdrasilStyle style() {
        return style;
    }

    /**
     * One attempt to wake an app of the organization (a Preview's, or Staging's or Production's,
     * which may run in another harbor) before it is opened: one request to the address the operator
     * reported for it, which wakes a Preview asleep. <code>awake</code> once the app answers with
     * something other than a 5xx; until then the page asks again, so a person never lands on the
     * <code>502</code> a cold start may answer. Nothing is written: the request is the one a
     * browser would send. The app is read as the caller may read it: one they may not read is
     * <code>unreadable</code>, never knocked on.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public AppWake wakeApp(final UUID organizationId, final UUID harborId, final UUID appId) {
        return wakeApp(organizationId, harborId, appId, RequestOptions.none());
    }

    /**
     * One attempt to wake an app of the organization (a Preview's, or Staging's or Production's,
     * which may run in another harbor) before it is opened: one request to the address the operator
     * reported for it, which wakes a Preview asleep. <code>awake</code> once the app answers with
     * something other than a 5xx; until then the page asks again, so a person never lands on the
     * <code>502</code> a cold start may answer. Nothing is written: the request is the one a
     * browser would send. The app is read as the caller may read it: one they may not read is
     * <code>unreadable</code>, never knocked on.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AppWake wakeApp(
            final UUID organizationId,
            final UUID harborId,
            final UUID appId,
            final RequestOptions requestOptions) {
        return exchangeWakeApp(organizationId, harborId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AppWake> exchangeWakeApp(
            final UUID organizationId,
            final UUID harborId,
            final UUID appId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("yggdrasil/apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("wake")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AppWake.class);
    }

    /**
     * The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public Home retrieveHome(final UUID organizationId, final UUID harborId) {
        return retrieveHome(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Home retrieveHome(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveHome(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Home> exchangeRetrieveHome(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("yggdrasil/home")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(Home.class);
    }

    /**
     * What waits on the caller across the products of the catalog (the oldest first), each
     * product's next step whoever takes it (the catalog's "Next" column), and the Changes whose
     * state could not be read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public Inbox retrieveInbox(final UUID organizationId, final UUID harborId) {
        return retrieveInbox(organizationId, harborId, RequestOptions.none());
    }

    /**
     * What waits on the caller across the products of the catalog (the oldest first), each
     * product's next step whoever takes it (the catalog's "Next" column), and the Changes whose
     * state could not be read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Inbox retrieveInbox(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveInbox(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Inbox> exchangeRetrieveInbox(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("yggdrasil/inbox")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Inbox.class);
    }

    /**
     * Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param taskId the {@code task_id} path parameter
     * @param updateTaskRequest the request body
     * @return the response body
     */
    public PlanView updatePlanTask(
            final UUID organizationId,
            final UUID harborId,
            final UUID taskId,
            final UpdateTaskRequest updateTaskRequest) {
        return updatePlanTask(
                organizationId, harborId, taskId, updateTaskRequest, RequestOptions.none());
    }

    /**
     * Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param taskId the {@code task_id} path parameter
     * @param updateTaskRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PlanView updatePlanTask(
            final UUID organizationId,
            final UUID harborId,
            final UUID taskId,
            final UpdateTaskRequest updateTaskRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdatePlanTask(
                        organizationId, harborId, taskId, updateTaskRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PlanView> exchangeUpdatePlanTask(
            final UUID organizationId,
            final UUID harborId,
            final UUID taskId,
            final UpdateTaskRequest updateTaskRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(taskId, "task_id");
        Objects.requireNonNull(updateTaskRequest, "body");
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
                        .addPathSegments("yggdrasil/plan-tasks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "task_id",
                                        Utils.encodePathParam("task_id", taskId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateTaskRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(PlanView.class);
    }

    /**
     * Every app of the catalog: its owner team, the version in use (or what it waits for, and for
     * whom), who may reach it, the data it holds, what it uses, and how the version in use runs.
     * Production's apps are read with the caller's own container-app rights.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public Portfolio retrievePortfolio(final UUID organizationId, final UUID harborId) {
        return retrievePortfolio(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Every app of the catalog: its owner team, the version in use (or what it waits for, and for
     * whom), who may reach it, the data it holds, what it uses, and how the version in use runs.
     * Production's apps are read with the caller's own container-app rights.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Portfolio retrievePortfolio(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrievePortfolio(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Portfolio> exchangeRetrievePortfolio(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("yggdrasil/portfolio")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Portfolio.class);
    }

    /**
     * The caller's newest New product in progress in this catalog, when they have one. Kept for a
     * console that still reads the single draft: the journey reads <code>…/drafts/{draft_id}</code>
     * .
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public ProductDraftSlot retrieveProductDraft(final UUID organizationId, final UUID harborId) {
        return retrieveProductDraft(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The caller's newest New product in progress in this catalog, when they have one. Kept for a
     * console that still reads the single draft: the journey reads <code>…/drafts/{draft_id}</code>
     * .
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductDraftSlot retrieveProductDraft(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveProductDraft(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ProductDraftSlot> exchangeRetrieveProductDraft(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("yggdrasil/product-draft")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ProductDraftSlot.class);
    }

    /**
     * Saves over the caller's newest New product in progress, or starts one. Kept for a console
     * that still saves the single draft: the journey saves <code>…/drafts/{draft_id}</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveProductDraftRequest the request body
     * @return the response body
     */
    public SavedProductDraft updateProductDraft(
            final UUID organizationId,
            final UUID harborId,
            final SaveProductDraftRequest saveProductDraftRequest) {
        return updateProductDraft(
                organizationId, harborId, saveProductDraftRequest, RequestOptions.none());
    }

    /**
     * Saves over the caller's newest New product in progress, or starts one. Kept for a console
     * that still saves the single draft: the journey saves <code>…/drafts/{draft_id}</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveProductDraftRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SavedProductDraft updateProductDraft(
            final UUID organizationId,
            final UUID harborId,
            final SaveProductDraftRequest saveProductDraftRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateProductDraft(
                        organizationId, harborId, saveProductDraftRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SavedProductDraft> exchangeUpdateProductDraft(
            final UUID organizationId,
            final UUID harborId,
            final SaveProductDraftRequest saveProductDraftRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(saveProductDraftRequest, "body");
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
                        .addPathSegments("yggdrasil/product-draft")
                        .build();
        return client.call("PUT", url)
                .json(saveProductDraftRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "422")
                .options(requestOptions)
                .returning(SavedProductDraft.class);
    }

    /**
     * Drops the caller's newest New product in progress. Kept for a console that still drops the
     * single draft: the journey drops <code>…/drafts/{draft_id}</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     */
    public void deleteProductDraft(final UUID organizationId, final UUID harborId) {
        deleteProductDraft(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Drops the caller's newest New product in progress. Kept for a console that still drops the
     * single draft: the journey drops <code>…/drafts/{draft_id}</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteProductDraft(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        exchangeDeleteProductDraft(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteProductDraft(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("yggdrasil/product-draft")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * What this environment still needs before the caller can take an app from a need to a running
     * build, each item with its code, a sentence, whether it blocks, and whether the caller may fix
     * it (and where): the AI model and whether its provider takes the key (the last check, at most
     * a few minutes old: the provider is not asked on every read), the code host, the caller's
     * right to create workstations, and a build runner or the right to create one (the Builder's
     * preflight). Empty and <code>ready</code> when nothing is missing. A read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public SetupReadiness retrieveReadiness(final UUID organizationId, final UUID harborId) {
        return retrieveReadiness(organizationId, harborId, RequestOptions.none());
    }

    /**
     * What this environment still needs before the caller can take an app from a need to a running
     * build, each item with its code, a sentence, whether it blocks, and whether the caller may fix
     * it (and where): the AI model and whether its provider takes the key (the last check, at most
     * a few minutes old: the provider is not asked on every read), the code host, the caller's
     * right to create workstations, and a build runner or the right to create one (the Builder's
     * preflight). Empty and <code>ready</code> when nothing is missing. A read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SetupReadiness retrieveReadiness(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveReadiness(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SetupReadiness> exchangeRetrieveReadiness(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("yggdrasil/readiness")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(SetupReadiness.class);
    }

    /**
     * The templates a new product can start from, with the parts, database and volume each starts
     * with.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<Template> listTemplates(final UUID organizationId, final UUID harborId) {
        return listTemplates(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The templates a new product can start from, with the parts, database and volume each starts
     * with.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Template> listTemplates(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListTemplates(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Template>> exchangeListTemplates(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("yggdrasil/templates")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<Template>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code approval_rules} operations.
         *
         * @return the operations
         */
        public YggdrasilApprovalRules.WithRawResponse approvalRules() {
            return Yggdrasil.this.approvalRules.withRawResponse();
        }

        /**
         * The {@code assist} operations.
         *
         * @return the operations
         */
        public YggdrasilAssist.WithRawResponse assist() {
            return Yggdrasil.this.assist.withRawResponse();
        }

        /**
         * The {@code builds} operations.
         *
         * @return the operations
         */
        public YggdrasilBuilds.WithRawResponse builds() {
            return Yggdrasil.this.builds.withRawResponse();
        }

        /**
         * The {@code changes} operations.
         *
         * @return the operations
         */
        public YggdrasilChanges.WithRawResponse changes() {
            return Yggdrasil.this.changes.withRawResponse();
        }

        /**
         * The {@code drafts} operations.
         *
         * @return the operations
         */
        public YggdrasilDrafts.WithRawResponse drafts() {
            return Yggdrasil.this.drafts.withRawResponse();
        }

        /**
         * The {@code nodes} operations.
         *
         * @return the operations
         */
        public YggdrasilNodes.WithRawResponse nodes() {
            return Yggdrasil.this.nodes.withRawResponse();
        }

        /**
         * The {@code products} operations.
         *
         * @return the operations
         */
        public YggdrasilProducts.WithRawResponse products() {
            return Yggdrasil.this.products.withRawResponse();
        }

        /**
         * The {@code releases} operations.
         *
         * @return the operations
         */
        public YggdrasilReleases.WithRawResponse releases() {
            return Yggdrasil.this.releases.withRawResponse();
        }

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public YggdrasilRuns.WithRawResponse runs() {
            return Yggdrasil.this.runs.withRawResponse();
        }

        /**
         * The {@code settings} operations.
         *
         * @return the operations
         */
        public YggdrasilSettings.WithRawResponse settings() {
            return Yggdrasil.this.settings.withRawResponse();
        }

        /**
         * The {@code style} operations.
         *
         * @return the operations
         */
        public YggdrasilStyle.WithRawResponse style() {
            return Yggdrasil.this.style.withRawResponse();
        }

        /**
         * One attempt to wake an app of the organization (a Preview's, or Staging's or
         * Production's, which may run in another harbor) before it is opened: one request to the
         * address the operator reported for it, which wakes a Preview asleep. <code>awake</code>
         * once the app answers with something other than a 5xx; until then the page asks again, so
         * a person never lands on the <code>502</code> a cold start may answer. Nothing is written:
         * the request is the one a browser would send. The app is read as the caller may read it:
         * one they may not read is <code>unreadable</code>, never knocked on.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AppWake> wakeApp(
                final UUID organizationId, final UUID harborId, final UUID appId) {
            return wakeApp(organizationId, harborId, appId, RequestOptions.none());
        }

        /**
         * One attempt to wake an app of the organization (a Preview's, or Staging's or
         * Production's, which may run in another harbor) before it is opened: one request to the
         * address the operator reported for it, which wakes a Preview asleep. <code>awake</code>
         * once the app answers with something other than a 5xx; until then the page asks again, so
         * a person never lands on the <code>502</code> a cold start may answer. Nothing is written:
         * the request is the one a browser would send. The app is read as the caller may read it:
         * one they may not read is <code>unreadable</code>, never knocked on.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AppWake> wakeApp(
                final UUID organizationId,
                final UUID harborId,
                final UUID appId,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeWakeApp(organizationId, harborId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Home> retrieveHome(final UUID organizationId, final UUID harborId) {
            return retrieveHome(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Home> retrieveHome(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeRetrieveHome(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * What waits on the caller across the products of the catalog (the oldest first), each
         * product's next step whoever takes it (the catalog's "Next" column), and the Changes whose
         * state could not be read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Inbox> retrieveInbox(final UUID organizationId, final UUID harborId) {
            return retrieveInbox(organizationId, harborId, RequestOptions.none());
        }

        /**
         * What waits on the caller across the products of the catalog (the oldest first), each
         * product's next step whoever takes it (the catalog's "Next" column), and the Changes whose
         * state could not be read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Inbox> retrieveInbox(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeRetrieveInbox(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param taskId the {@code task_id} path parameter
         * @param updateTaskRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PlanView> updatePlanTask(
                final UUID organizationId,
                final UUID harborId,
                final UUID taskId,
                final UpdateTaskRequest updateTaskRequest) {
            return updatePlanTask(
                    organizationId, harborId, taskId, updateTaskRequest, RequestOptions.none());
        }

        /**
         * Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param taskId the {@code task_id} path parameter
         * @param updateTaskRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PlanView> updatePlanTask(
                final UUID organizationId,
                final UUID harborId,
                final UUID taskId,
                final UpdateTaskRequest updateTaskRequest,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeUpdatePlanTask(
                            organizationId, harborId, taskId, updateTaskRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Every app of the catalog: its owner team, the version in use (or what it waits for, and
         * for whom), who may reach it, the data it holds, what it uses, and how the version in use
         * runs. Production's apps are read with the caller's own container-app rights.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Portfolio> retrievePortfolio(
                final UUID organizationId, final UUID harborId) {
            return retrievePortfolio(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Every app of the catalog: its owner team, the version in use (or what it waits for, and
         * for whom), who may reach it, the data it holds, what it uses, and how the version in use
         * runs. Production's apps are read with the caller's own container-app rights.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Portfolio> retrievePortfolio(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeRetrievePortfolio(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * The caller's newest New product in progress in this catalog, when they have one. Kept for
         * a console that still reads the single draft: the journey reads <code>…/drafts/{draft_id}
         * </code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ProductDraftSlot> retrieveProductDraft(
                final UUID organizationId, final UUID harborId) {
            return retrieveProductDraft(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The caller's newest New product in progress in this catalog, when they have one. Kept for
         * a console that still reads the single draft: the journey reads <code>…/drafts/{draft_id}
         * </code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductDraftSlot> retrieveProductDraft(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeRetrieveProductDraft(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Saves over the caller's newest New product in progress, or starts one. Kept for a console
         * that still saves the single draft: the journey saves <code>…/drafts/{draft_id}</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveProductDraftRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SavedProductDraft> updateProductDraft(
                final UUID organizationId,
                final UUID harborId,
                final SaveProductDraftRequest saveProductDraftRequest) {
            return updateProductDraft(
                    organizationId, harborId, saveProductDraftRequest, RequestOptions.none());
        }

        /**
         * Saves over the caller's newest New product in progress, or starts one. Kept for a console
         * that still saves the single draft: the journey saves <code>…/drafts/{draft_id}</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveProductDraftRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SavedProductDraft> updateProductDraft(
                final UUID organizationId,
                final UUID harborId,
                final SaveProductDraftRequest saveProductDraftRequest,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeUpdateProductDraft(
                            organizationId, harborId, saveProductDraftRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Drops the caller's newest New product in progress. Kept for a console that still drops
         * the single draft: the journey drops <code>…/drafts/{draft_id}</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteProductDraft(
                final UUID organizationId, final UUID harborId) {
            return deleteProductDraft(organizationId, harborId, RequestOptions.none());
        }

        /**
         * Drops the caller's newest New product in progress. Kept for a console that still drops
         * the single draft: the journey drops <code>…/drafts/{draft_id}</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteProductDraft(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeDeleteProductDraft(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * What this environment still needs before the caller can take an app from a need to a
         * running build, each item with its code, a sentence, whether it blocks, and whether the
         * caller may fix it (and where): the AI model and whether its provider takes the key (the
         * last check, at most a few minutes old: the provider is not asked on every read), the code
         * host, the caller's right to create workstations, and a build runner or the right to
         * create one (the Builder's preflight). Empty and <code>ready</code> when nothing is
         * missing. A read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SetupReadiness> retrieveReadiness(
                final UUID organizationId, final UUID harborId) {
            return retrieveReadiness(organizationId, harborId, RequestOptions.none());
        }

        /**
         * What this environment still needs before the caller can take an app from a need to a
         * running build, each item with its code, a sentence, whether it blocks, and whether the
         * caller may fix it (and where): the AI model and whether its provider takes the key (the
         * last check, at most a few minutes old: the provider is not asked on every read), the code
         * host, the caller's right to create workstations, and a build runner or the right to
         * create one (the Builder's preflight). Empty and <code>ready</code> when nothing is
         * missing. A read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SetupReadiness> retrieveReadiness(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeRetrieveReadiness(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * The templates a new product can start from, with the parts, database and volume each
         * starts with.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<Template>> listTemplates(
                final UUID organizationId, final UUID harborId) {
            return listTemplates(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The templates a new product can start from, with the parts, database and volume each
         * starts with.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Template>> listTemplates(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Yggdrasil.this
                    .exchangeListTemplates(organizationId, harborId, requestOptions)
                    .sendRaw();
        }
    }
}
