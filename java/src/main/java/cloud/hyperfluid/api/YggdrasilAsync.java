// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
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

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilAsync {
    private final Yggdrasil sync;
    private final WithRawResponse withRawResponse;

    private final YggdrasilApprovalRulesAsync approvalRules;

    private final YggdrasilAssistAsync assist;

    private final YggdrasilBuildsAsync builds;

    private final YggdrasilChangesAsync changes;

    private final YggdrasilDraftsAsync drafts;

    private final YggdrasilNodesAsync nodes;

    private final YggdrasilProductsAsync products;

    private final YggdrasilReleasesAsync releases;

    private final YggdrasilRunsAsync runs;

    private final YggdrasilSettingsAsync settings;

    private final YggdrasilStyleAsync style;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilAsync(Yggdrasil sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.approvalRules = new YggdrasilApprovalRulesAsync(sync.approvalRules());

        this.assist = new YggdrasilAssistAsync(sync.assist());

        this.builds = new YggdrasilBuildsAsync(sync.builds());

        this.changes = new YggdrasilChangesAsync(sync.changes());

        this.drafts = new YggdrasilDraftsAsync(sync.drafts());

        this.nodes = new YggdrasilNodesAsync(sync.nodes());

        this.products = new YggdrasilProductsAsync(sync.products());

        this.releases = new YggdrasilReleasesAsync(sync.releases());

        this.runs = new YggdrasilRunsAsync(sync.runs());

        this.settings = new YggdrasilSettingsAsync(sync.settings());

        this.style = new YggdrasilStyleAsync(sync.style());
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
    public YggdrasilApprovalRulesAsync approvalRules() {
        return approvalRules;
    }

    /**
     * The {@code assist} operations.
     *
     * @return the operations
     */
    public YggdrasilAssistAsync assist() {
        return assist;
    }

    /**
     * The {@code builds} operations.
     *
     * @return the operations
     */
    public YggdrasilBuildsAsync builds() {
        return builds;
    }

    /**
     * The {@code changes} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesAsync changes() {
        return changes;
    }

    /**
     * The {@code drafts} operations.
     *
     * @return the operations
     */
    public YggdrasilDraftsAsync drafts() {
        return drafts;
    }

    /**
     * The {@code nodes} operations.
     *
     * @return the operations
     */
    public YggdrasilNodesAsync nodes() {
        return nodes;
    }

    /**
     * The {@code products} operations.
     *
     * @return the operations
     */
    public YggdrasilProductsAsync products() {
        return products;
    }

    /**
     * The {@code releases} operations.
     *
     * @return the operations
     */
    public YggdrasilReleasesAsync releases() {
        return releases;
    }

    /**
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public YggdrasilRunsAsync runs() {
        return runs;
    }

    /**
     * The {@code settings} operations.
     *
     * @return the operations
     */
    public YggdrasilSettingsAsync settings() {
        return settings;
    }

    /**
     * The {@code style} operations.
     *
     * @return the operations
     */
    public YggdrasilStyleAsync style() {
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
     * @return the response body, once received
     */
    public CompletableFuture<AppWake> wakeApp(
            final UUID organizationId, final UUID harborId, final UUID appId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<AppWake> wakeApp(
            final UUID organizationId,
            final UUID harborId,
            final UUID appId,
            final RequestOptions requestOptions) {
        return sync.exchangeWakeApp(organizationId, harborId, appId, requestOptions).sendAsync();
    }

    /**
     * The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Home> retrieveHome(final UUID organizationId, final UUID harborId) {
        return retrieveHome(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Home> retrieveHome(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveHome(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * What waits on the caller across the products of the catalog (the oldest first), each
     * product's next step whoever takes it (the catalog's "Next" column), and the Changes whose
     * state could not be read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Inbox> retrieveInbox(final UUID organizationId, final UUID harborId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Inbox> retrieveInbox(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveInbox(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param taskId the {@code task_id} path parameter
     * @param updateTaskRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PlanView> updatePlanTask(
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
     * @return the response body, once received
     */
    public CompletableFuture<PlanView> updatePlanTask(
            final UUID organizationId,
            final UUID harborId,
            final UUID taskId,
            final UpdateTaskRequest updateTaskRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdatePlanTask(
                        organizationId, harborId, taskId, updateTaskRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Every app of the catalog: its owner team, the version in use (or what it waits for, and for
     * whom), who may reach it, the data it holds, what it uses, and how the version in use runs.
     * Production's apps are read with the caller's own container-app rights.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Portfolio> retrievePortfolio(
            final UUID organizationId, final UUID harborId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Portfolio> retrievePortfolio(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrievePortfolio(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * The caller's newest New product in progress in this catalog, when they have one. Kept for a
     * console that still reads the single draft: the journey reads <code>…/drafts/{draft_id}</code>
     * .
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ProductDraftSlot> retrieveProductDraft(
            final UUID organizationId, final UUID harborId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductDraftSlot> retrieveProductDraft(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveProductDraft(organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * Saves over the caller's newest New product in progress, or starts one. Kept for a console
     * that still saves the single draft: the journey saves <code>…/drafts/{draft_id}</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param saveProductDraftRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SavedProductDraft> updateProductDraft(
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
     * @return the response body, once received
     */
    public CompletableFuture<SavedProductDraft> updateProductDraft(
            final UUID organizationId,
            final UUID harborId,
            final SaveProductDraftRequest saveProductDraftRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateProductDraft(
                        organizationId, harborId, saveProductDraftRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Drops the caller's newest New product in progress. Kept for a console that still drops the
     * single draft: the journey drops <code>…/drafts/{draft_id}</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteProductDraft(
            final UUID organizationId, final UUID harborId) {
        return deleteProductDraft(organizationId, harborId, RequestOptions.none());
    }

    /**
     * Drops the caller's newest New product in progress. Kept for a console that still drops the
     * single draft: the journey drops <code>…/drafts/{draft_id}</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteProductDraft(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteProductDraft(organizationId, harborId, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<SetupReadiness> retrieveReadiness(
            final UUID organizationId, final UUID harborId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<SetupReadiness> retrieveReadiness(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveReadiness(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * The templates a new product can start from, with the parts, database and volume each starts
     * with.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<Template>> listTemplates(
            final UUID organizationId, final UUID harborId) {
        return listTemplates(organizationId, harborId, RequestOptions.none());
    }

    /**
     * The templates a new product can start from, with the parts, database and volume each starts
     * with.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Template>> listTemplates(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListTemplates(organizationId, harborId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code approval_rules} operations.
         *
         * @return the operations
         */
        public YggdrasilApprovalRulesAsync.WithRawResponse approvalRules() {
            return YggdrasilAsync.this.approvalRules.withRawResponse();
        }

        /**
         * The {@code assist} operations.
         *
         * @return the operations
         */
        public YggdrasilAssistAsync.WithRawResponse assist() {
            return YggdrasilAsync.this.assist.withRawResponse();
        }

        /**
         * The {@code builds} operations.
         *
         * @return the operations
         */
        public YggdrasilBuildsAsync.WithRawResponse builds() {
            return YggdrasilAsync.this.builds.withRawResponse();
        }

        /**
         * The {@code changes} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesAsync.WithRawResponse changes() {
            return YggdrasilAsync.this.changes.withRawResponse();
        }

        /**
         * The {@code drafts} operations.
         *
         * @return the operations
         */
        public YggdrasilDraftsAsync.WithRawResponse drafts() {
            return YggdrasilAsync.this.drafts.withRawResponse();
        }

        /**
         * The {@code nodes} operations.
         *
         * @return the operations
         */
        public YggdrasilNodesAsync.WithRawResponse nodes() {
            return YggdrasilAsync.this.nodes.withRawResponse();
        }

        /**
         * The {@code products} operations.
         *
         * @return the operations
         */
        public YggdrasilProductsAsync.WithRawResponse products() {
            return YggdrasilAsync.this.products.withRawResponse();
        }

        /**
         * The {@code releases} operations.
         *
         * @return the operations
         */
        public YggdrasilReleasesAsync.WithRawResponse releases() {
            return YggdrasilAsync.this.releases.withRawResponse();
        }

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public YggdrasilRunsAsync.WithRawResponse runs() {
            return YggdrasilAsync.this.runs.withRawResponse();
        }

        /**
         * The {@code settings} operations.
         *
         * @return the operations
         */
        public YggdrasilSettingsAsync.WithRawResponse settings() {
            return YggdrasilAsync.this.settings.withRawResponse();
        }

        /**
         * The {@code style} operations.
         *
         * @return the operations
         */
        public YggdrasilStyleAsync.WithRawResponse style() {
            return YggdrasilAsync.this.style.withRawResponse();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppWake>> wakeApp(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppWake>> wakeApp(
                final UUID organizationId,
                final UUID harborId,
                final UUID appId,
                final RequestOptions requestOptions) {
            return sync.exchangeWakeApp(organizationId, harborId, appId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Home>> retrieveHome(
                final UUID organizationId, final UUID harborId) {
            return retrieveHome(organizationId, harborId, RequestOptions.none());
        }

        /**
         * The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Home>> retrieveHome(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveHome(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * What waits on the caller across the products of the catalog (the oldest first), each
         * product's next step whoever takes it (the catalog's "Next" column), and the Changes whose
         * state could not be read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Inbox>> retrieveInbox(
                final UUID organizationId, final UUID harborId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Inbox>> retrieveInbox(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveInbox(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param taskId the {@code task_id} path parameter
         * @param updateTaskRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlanView>> updatePlanTask(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlanView>> updatePlanTask(
                final UUID organizationId,
                final UUID harborId,
                final UUID taskId,
                final UpdateTaskRequest updateTaskRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdatePlanTask(
                            organizationId, harborId, taskId, updateTaskRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Every app of the catalog: its owner team, the version in use (or what it waits for, and
         * for whom), who may reach it, the data it holds, what it uses, and how the version in use
         * runs. Production's apps are read with the caller's own container-app rights.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Portfolio>> retrievePortfolio(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Portfolio>> retrievePortfolio(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrievePortfolio(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The caller's newest New product in progress in this catalog, when they have one. Kept for
         * a console that still reads the single draft: the journey reads <code>…/drafts/{draft_id}
         * </code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductDraftSlot>> retrieveProductDraft(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductDraftSlot>> retrieveProductDraft(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveProductDraft(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Saves over the caller's newest New product in progress, or starts one. Kept for a console
         * that still saves the single draft: the journey saves <code>…/drafts/{draft_id}</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param saveProductDraftRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedProductDraft>> updateProductDraft(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedProductDraft>> updateProductDraft(
                final UUID organizationId,
                final UUID harborId,
                final SaveProductDraftRequest saveProductDraftRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateProductDraft(
                            organizationId, harborId, saveProductDraftRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Drops the caller's newest New product in progress. Kept for a console that still drops
         * the single draft: the journey drops <code>…/drafts/{draft_id}</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteProductDraft(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteProductDraft(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteProductDraft(organizationId, harborId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SetupReadiness>> retrieveReadiness(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SetupReadiness>> retrieveReadiness(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveReadiness(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The templates a new product can start from, with the parts, database and volume each
         * starts with.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Template>>> listTemplates(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Template>>> listTemplates(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListTemplates(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }
    }
}
