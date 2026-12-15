// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ApproveChangeRequest;
import cloud.hyperfluid.models.ChangeDesignView;
import cloud.hyperfluid.models.ChangeView;
import cloud.hyperfluid.models.CodeCompare;
import cloud.hyperfluid.models.CommentRequest;
import cloud.hyperfluid.models.DraftPreviewView;
import cloud.hyperfluid.models.PreviewEntry;
import cloud.hyperfluid.models.PreviewFrameView;
import cloud.hyperfluid.models.Readiness;
import cloud.hyperfluid.models.RequestChangesRequest;
import cloud.hyperfluid.models.ShipResult;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.changes} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilChangesAsync {
    private final YggdrasilChanges sync;
    private final WithRawResponse withRawResponse;

    private final YggdrasilChangesBuildAsync build;

    private final YggdrasilChangesDescribeAsync describe;

    private final YggdrasilChangesInstructionsAsync instructions;

    private final YggdrasilChangesPlanAsync plan;

    private final YggdrasilChangesProposalAsync proposal;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilChangesAsync(YggdrasilChanges sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.build = new YggdrasilChangesBuildAsync(sync.build());

        this.describe = new YggdrasilChangesDescribeAsync(sync.describe());

        this.instructions = new YggdrasilChangesInstructionsAsync(sync.instructions());

        this.plan = new YggdrasilChangesPlanAsync(sync.plan());

        this.proposal = new YggdrasilChangesProposalAsync(sync.proposal());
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
     * The {@code build} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesBuildAsync build() {
        return build;
    }

    /**
     * The {@code describe} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesDescribeAsync describe() {
        return describe;
    }

    /**
     * The {@code instructions} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesInstructionsAsync instructions() {
        return instructions;
    }

    /**
     * The {@code plan} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesPlanAsync plan() {
        return plan;
    }

    /**
     * The {@code proposal} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesProposalAsync proposal() {
        return proposal;
    }

    /**
     * A Change with its item deltas, its Plan, its approvals and what the caller may do.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> retrieve(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return retrieve(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * A Change with its item deltas, its Plan, its approvals and what the caller may do.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /**
     * Give one approval the catalog's rules ask of a Change in review (slice S7): the rule at the
     * version the caller saw, on the subject they saw. By who the rule names (the app's owner, a
     * team, the catalog admins), never by the Change's author. Two rules naming the same person are
     * two approvals.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param approveChangeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> approve(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final ApproveChangeRequest approveChangeRequest) {
        return approve(
                organizationId, harborId, changeId, approveChangeRequest, RequestOptions.none());
    }

    /**
     * Give one approval the catalog's rules ask of a Change in review (slice S7): the rule at the
     * version the caller saw, on the subject they saw. By who the rule names (the app's owner, a
     * team, the catalog admins), never by the Change's author. Two rules naming the same person are
     * two approvals.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param approveChangeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> approve(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final ApproveChangeRequest approveChangeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeApprove(
                        organizationId, harborId, changeId, approveChangeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Close a Change without merging it. Its author or the product's owner team may.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> close(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return close(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Close a Change without merging it. Its author or the product's owner team may.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> close(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeClose(organizationId, harborId, changeId, requestOptions).sendAsync();
    }

    /**
     * Comment on a live Change, one of its layers or one of its Spec items: a <code>comment</code>
     * line of its activity, by any person of the catalog.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param commentRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> createComment(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final CommentRequest commentRequest) {
        return createComment(
                organizationId, harborId, changeId, commentRequest, RequestOptions.none());
    }

    /**
     * Comment on a live Change, one of its layers or one of its Spec items: a <code>comment</code>
     * line of its activity, by any person of the catalog.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param commentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> createComment(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final CommentRequest commentRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateComment(
                        organizationId, harborId, changeId, commentRequest, requestOptions)
                .sendAsync();
    }

    /**
     * The commits and files a Change brings, from the commit of <code>main</code> it started from
     * to its head (to the commit it merged as, once applied); with <code>run_id</code>, what one of
     * its runs pushed. Each file's diff is read with the product's <code>code/diff</code> and the
     * <code>base</code> and <code>head</code> this answers with.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeCompare> retrieveCompare(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return retrieveCompare(
                organizationId,
                harborId,
                changeId,
                YggdrasilChangesRetrieveCompareOptions.none(),
                RequestOptions.none());
    }

    /**
     * The commits and files a Change brings, from the commit of <code>main</code> it started from
     * to its head (to the commit it merged as, once applied); with <code>run_id</code>, what one of
     * its runs pushed. Each file's diff is read with the product's <code>code/diff</code> and the
     * <code>base</code> and <code>head</code> this answers with.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CodeCompare> retrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final YggdrasilChangesRetrieveCompareOptions options) {
        return retrieveCompare(organizationId, harborId, changeId, options, RequestOptions.none());
    }

    /**
     * The commits and files a Change brings, from the commit of <code>main</code> it started from
     * to its head (to the commit it merged as, once applied); with <code>run_id</code>, what one of
     * its runs pushed. Each file's diff is read with the product's <code>code/diff</code> and the
     * <code>base</code> and <code>head</code> this answers with.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeCompare> retrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return retrieveCompare(
                organizationId,
                harborId,
                changeId,
                YggdrasilChangesRetrieveCompareOptions.none(),
                requestOptions);
    }

    /**
     * The commits and files a Change brings, from the commit of <code>main</code> it started from
     * to its head (to the commit it merged as, once applied); with <code>run_id</code>, what one of
     * its runs pushed. Each file's diff is read with the product's <code>code/diff</code> and the
     * <code>base</code> and <code>head</code> this answers with.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeCompare> retrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final YggdrasilChangesRetrieveCompareOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCompare(
                        organizationId, harborId, changeId, options, requestOptions)
                .sendAsync();
    }

    /**
     * A Change's screens before (<code>main</code> at its base) and after (its head), one row per
     * screen-state and width, with the findings each side adds or fixes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ChangeDesignView> retrieveDesign(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return retrieveDesign(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * A Change's screens before (<code>main</code> at its base) and after (its head), one row per
     * screen-state and width, with the findings each side adds or fixes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeDesignView> retrieveDesign(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDesign(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /**
     * Apply a Change (UI "Apply", ADR-0060 D13.4): queued on the product's apply lock. The job
     * brings the branch up to date when it is behind (a clean merge only), waits for that head's
     * Build and checks, and fast-forwards <code>main</code>, or sends the Change back with the
     * reason (<code>code_conflict</code>, <code>build_failed</code>, <code>checks_failed</code>,
     * <code>item_conflict</code>, <code>approvals_moved</code>). In continuous mode it then cuts
     * the release and puts it on Staging as the person who applied.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> merge(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return merge(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Apply a Change (UI "Apply", ADR-0060 D13.4): queued on the product's apply lock. The job
     * brings the branch up to date when it is behind (a clean merge only), waits for that head's
     * Build and checks, and fast-forwards <code>main</code>, or sends the Change back with the
     * reason (<code>code_conflict</code>, <code>build_failed</code>, <code>checks_failed</code>,
     * <code>item_conflict</code>, <code>approvals_moved</code>). In continuous mode it then cuts
     * the release and puts it on Staging as the person who applied.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> merge(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeMerge(organizationId, harborId, changeId, requestOptions).sendAsync();
    }

    /**
     * The live draft of a Change for the caller: the app the Builder keeps running in the Code
     * session of the caller's active run, its port, and whether the sandbox runs. Framed through
     * the session's preview (<code>POST …/code/sessions/{code_session_id}/preview-authorize/{port}
     * </code>), which only the session's owner may open; absent for anyone else, and once the run
     * ended.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DraftPreviewView> previewDraft(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return previewDraft(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * The live draft of a Change for the caller: the app the Builder keeps running in the Code
     * session of the caller's active run, its port, and whether the sandbox runs. Framed through
     * the session's preview (<code>POST …/code/sessions/{code_session_id}/preview-authorize/{port}
     * </code>), which only the session's owner may open; absent for anyone else, and once the run
     * ended.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DraftPreviewView> previewDraft(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangePreviewDraft(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /**
     * What the Change's Preview answers about being framed: its <code>X-Frame-Options</code> and
     * the <code>frame-ancestors</code> of its policy, read from one <code>GET /</code> of the
     * running app.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PreviewFrameView> previewFrame(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return previewFrame(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * What the Change's Preview answers about being framed: its <code>X-Frame-Options</code> and
     * the <code>frame-ancestors</code> of its policy, read from one <code>GET /</code> of the
     * running app.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PreviewFrameView> previewFrame(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangePreviewFrame(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /**
     * Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a request.
     * The same people as Stop. Recorded in the Change's activity.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PreviewEntry> previewStart(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return previewStart(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a request.
     * The same people as Stop. Recorded in the Change's activity.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PreviewEntry> previewStart(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangePreviewStart(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /**
     * Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
     * it). Whoever writes the Change, or the product's owner or steward team; the caller also needs
     * the update right on the app. Recorded in the Change's activity.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PreviewEntry> previewStop(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return previewStop(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
     * it). Whoever writes the Change, or the product's owner or steward team; the caller also needs
     * the update right on the app. Recorded in the Change's activity.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PreviewEntry> previewStop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangePreviewStop(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /**
     * Whether a live Change can be put in use now (slice S7): what the catalog's approval rules ask
     * of it against what Production runs, which approvals are given and by whom, the checks of the
     * Build of its head, and what still stops Apply or Ship. A read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Readiness> retrieveReadiness(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return retrieveReadiness(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Whether a live Change can be put in use now (slice S7): what the catalog's approval rules ask
     * of it against what Production runs, which approvals are given and by whom, the checks of the
     * Build of its head, and what still stops Apply or Ship. A read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Readiness> retrieveReadiness(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveReadiness(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /**
     * Request changes on one layer of a Change in review, at the hash the reviewer read: the Change
     * goes back to its author as a draft, the reason recorded in its activity. By someone who may
     * approve that layer.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestChangesRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> createRequestChange(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestChangesRequest requestChangesRequest) {
        return createRequestChange(
                organizationId, harborId, changeId, requestChangesRequest, RequestOptions.none());
    }

    /**
     * Request changes on one layer of a Change in review, at the hash the reviewer read: the Change
     * goes back to its author as a draft, the reason recorded in its activity. By someone who may
     * approve that layer.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestChangesRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> createRequestChange(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestChangesRequest requestChangesRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateRequestChange(
                        organizationId, harborId, changeId, requestChangesRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Ship (Solo only): Submit, the caller's approvals ("no second person"), Apply, then the
     * release, Staging, the sign-off and Production, in order and through the same gates. What can
     * be done now is done; the console carries the rest as the caller. Answers where it got and
     * what stopped it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ShipResult> ship(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return ship(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Ship (Solo only): Submit, the caller's approvals ("no second person"), Apply, then the
     * release, Staging, the sign-off and Production, in order and through the same gates. What can
     * be done now is done; the console carries the rest as the caller. Answers where it got and
     * what stopped it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ShipResult> ship(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeShip(organizationId, harborId, changeId, requestOptions).sendAsync();
    }

    /**
     * Ask for review: the draft is complete. Clears every current-draft pointer to it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> submit(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return submit(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Ask for review: the draft is complete. Clears every current-draft pointer to it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> submit(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeSubmit(organizationId, harborId, changeId, requestOptions).sendAsync();
    }

    /**
     * Bring the branch up to date: <code>main</code> is merged into it and the Change keeps its own
     * commits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> update(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return update(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Bring the branch up to date: <code>main</code> is merged into it and the Change keeps its own
     * commits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, harborId, changeId, requestOptions).sendAsync();
    }

    /**
     * Take a Change in review back to draft.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> withdraw(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return withdraw(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Take a Change in review back to draft.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> withdraw(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeWithdraw(organizationId, harborId, changeId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code build} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesBuildAsync.WithRawResponse build() {
            return YggdrasilChangesAsync.this.build.withRawResponse();
        }

        /**
         * The {@code describe} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesDescribeAsync.WithRawResponse describe() {
            return YggdrasilChangesAsync.this.describe.withRawResponse();
        }

        /**
         * The {@code instructions} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesInstructionsAsync.WithRawResponse instructions() {
            return YggdrasilChangesAsync.this.instructions.withRawResponse();
        }

        /**
         * The {@code plan} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesPlanAsync.WithRawResponse plan() {
            return YggdrasilChangesAsync.this.plan.withRawResponse();
        }

        /**
         * The {@code proposal} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesProposalAsync.WithRawResponse proposal() {
            return YggdrasilChangesAsync.this.proposal.withRawResponse();
        }

        /**
         * A Change with its item deltas, its Plan, its approvals and what the caller may do.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return retrieve(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * A Change with its item deltas, its Plan, its approvals and what the caller may do.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Give one approval the catalog's rules ask of a Change in review (slice S7): the rule at
         * the version the caller saw, on the subject they saw. By who the rule names (the app's
         * owner, a team, the catalog admins), never by the Change's author. Two rules naming the
         * same person are two approvals.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param approveChangeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> approve(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final ApproveChangeRequest approveChangeRequest) {
            return approve(
                    organizationId,
                    harborId,
                    changeId,
                    approveChangeRequest,
                    RequestOptions.none());
        }

        /**
         * Give one approval the catalog's rules ask of a Change in review (slice S7): the rule at
         * the version the caller saw, on the subject they saw. By who the rule names (the app's
         * owner, a team, the catalog admins), never by the Change's author. Two rules naming the
         * same person are two approvals.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param approveChangeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> approve(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final ApproveChangeRequest approveChangeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeApprove(
                            organizationId,
                            harborId,
                            changeId,
                            approveChangeRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Close a Change without merging it. Its author or the product's owner team may.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> close(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return close(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Close a Change without merging it. Its author or the product's owner team may.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> close(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeClose(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Comment on a live Change, one of its layers or one of its Spec items: a <code>comment
         * </code> line of its activity, by any person of the catalog.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param commentRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> createComment(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final CommentRequest commentRequest) {
            return createComment(
                    organizationId, harborId, changeId, commentRequest, RequestOptions.none());
        }

        /**
         * Comment on a live Change, one of its layers or one of its Spec items: a <code>comment
         * </code> line of its activity, by any person of the catalog.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param commentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> createComment(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final CommentRequest commentRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateComment(
                            organizationId, harborId, changeId, commentRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The commits and files a Change brings, from the commit of <code>main</code> it started
         * from to its head (to the commit it merged as, once applied); with <code>run_id</code>,
         * what one of its runs pushed. Each file's diff is read with the product's <code>code/diff
         * </code> and the <code>base</code> and <code>head</code> this answers with.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCompare>> retrieveCompare(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return retrieveCompare(
                    organizationId,
                    harborId,
                    changeId,
                    YggdrasilChangesRetrieveCompareOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The commits and files a Change brings, from the commit of <code>main</code> it started
         * from to its head (to the commit it merged as, once applied); with <code>run_id</code>,
         * what one of its runs pushed. Each file's diff is read with the product's <code>code/diff
         * </code> and the <code>base</code> and <code>head</code> this answers with.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCompare>> retrieveCompare(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final YggdrasilChangesRetrieveCompareOptions options) {
            return retrieveCompare(
                    organizationId, harborId, changeId, options, RequestOptions.none());
        }

        /**
         * The commits and files a Change brings, from the commit of <code>main</code> it started
         * from to its head (to the commit it merged as, once applied); with <code>run_id</code>,
         * what one of its runs pushed. Each file's diff is read with the product's <code>code/diff
         * </code> and the <code>base</code> and <code>head</code> this answers with.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCompare>> retrieveCompare(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return retrieveCompare(
                    organizationId,
                    harborId,
                    changeId,
                    YggdrasilChangesRetrieveCompareOptions.none(),
                    requestOptions);
        }

        /**
         * The commits and files a Change brings, from the commit of <code>main</code> it started
         * from to its head (to the commit it merged as, once applied); with <code>run_id</code>,
         * what one of its runs pushed. Each file's diff is read with the product's <code>code/diff
         * </code> and the <code>base</code> and <code>head</code> this answers with.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCompare>> retrieveCompare(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final YggdrasilChangesRetrieveCompareOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCompare(
                            organizationId, harborId, changeId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * A Change's screens before (<code>main</code> at its base) and after (its head), one row
         * per screen-state and width, with the findings each side adds or fixes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeDesignView>> retrieveDesign(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return retrieveDesign(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * A Change's screens before (<code>main</code> at its base) and after (its head), one row
         * per screen-state and width, with the findings each side adds or fixes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeDesignView>> retrieveDesign(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDesign(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Apply a Change (UI "Apply", ADR-0060 D13.4): queued on the product's apply lock. The job
         * brings the branch up to date when it is behind (a clean merge only), waits for that
         * head's Build and checks, and fast-forwards <code>main</code>, or sends the Change back
         * with the reason (<code>code_conflict</code>, <code>build_failed</code>, <code>
         * checks_failed</code>, <code>item_conflict</code>, <code>approvals_moved</code>). In
         * continuous mode it then cuts the release and puts it on Staging as the person who
         * applied.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> merge(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return merge(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Apply a Change (UI "Apply", ADR-0060 D13.4): queued on the product's apply lock. The job
         * brings the branch up to date when it is behind (a clean merge only), waits for that
         * head's Build and checks, and fast-forwards <code>main</code>, or sends the Change back
         * with the reason (<code>code_conflict</code>, <code>build_failed</code>, <code>
         * checks_failed</code>, <code>item_conflict</code>, <code>approvals_moved</code>). In
         * continuous mode it then cuts the release and puts it on Staging as the person who
         * applied.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> merge(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeMerge(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The live draft of a Change for the caller: the app the Builder keeps running in the Code
         * session of the caller's active run, its port, and whether the sandbox runs. Framed
         * through the session's preview (<code>
         * POST …/code/sessions/{code_session_id}/preview-authorize/{port}</code>), which only the
         * session's owner may open; absent for anyone else, and once the run ended.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DraftPreviewView>> previewDraft(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return previewDraft(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * The live draft of a Change for the caller: the app the Builder keeps running in the Code
         * session of the caller's active run, its port, and whether the sandbox runs. Framed
         * through the session's preview (<code>
         * POST …/code/sessions/{code_session_id}/preview-authorize/{port}</code>), which only the
         * session's owner may open; absent for anyone else, and once the run ended.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DraftPreviewView>> previewDraft(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangePreviewDraft(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * What the Change's Preview answers about being framed: its <code>X-Frame-Options</code>
         * and the <code>frame-ancestors</code> of its policy, read from one <code>GET /</code> of
         * the running app.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewFrameView>> previewFrame(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return previewFrame(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * What the Change's Preview answers about being framed: its <code>X-Frame-Options</code>
         * and the <code>frame-ancestors</code> of its policy, read from one <code>GET /</code> of
         * the running app.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewFrameView>> previewFrame(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangePreviewFrame(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a
         * request. The same people as Stop. Recorded in the Change's activity.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewEntry>> previewStart(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return previewStart(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a
         * request. The same people as Stop. Recorded in the Change's activity.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewEntry>> previewStart(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangePreviewStart(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
         * it). Whoever writes the Change, or the product's owner or steward team; the caller also
         * needs the update right on the app. Recorded in the Change's activity.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewEntry>> previewStop(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return previewStop(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
         * it). Whoever writes the Change, or the product's owner or steward team; the caller also
         * needs the update right on the app. Recorded in the Change's activity.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewEntry>> previewStop(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangePreviewStop(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Whether a live Change can be put in use now (slice S7): what the catalog's approval rules
         * ask of it against what Production runs, which approvals are given and by whom, the checks
         * of the Build of its head, and what still stops Apply or Ship. A read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Readiness>> retrieveReadiness(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return retrieveReadiness(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Whether a live Change can be put in use now (slice S7): what the catalog's approval rules
         * ask of it against what Production runs, which approvals are given and by whom, the checks
         * of the Build of its head, and what still stops Apply or Ship. A read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Readiness>> retrieveReadiness(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveReadiness(
                            organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Request changes on one layer of a Change in review, at the hash the reviewer read: the
         * Change goes back to its author as a draft, the reason recorded in its activity. By
         * someone who may approve that layer.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestChangesRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> createRequestChange(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestChangesRequest requestChangesRequest) {
            return createRequestChange(
                    organizationId,
                    harborId,
                    changeId,
                    requestChangesRequest,
                    RequestOptions.none());
        }

        /**
         * Request changes on one layer of a Change in review, at the hash the reviewer read: the
         * Change goes back to its author as a draft, the reason recorded in its activity. By
         * someone who may approve that layer.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestChangesRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> createRequestChange(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestChangesRequest requestChangesRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateRequestChange(
                            organizationId,
                            harborId,
                            changeId,
                            requestChangesRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Ship (Solo only): Submit, the caller's approvals ("no second person"), Apply, then the
         * release, Staging, the sign-off and Production, in order and through the same gates. What
         * can be done now is done; the console carries the rest as the caller. Answers where it got
         * and what stopped it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ShipResult>> ship(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return ship(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Ship (Solo only): Submit, the caller's approvals ("no second person"), Apply, then the
         * release, Staging, the sign-off and Production, in order and through the same gates. What
         * can be done now is done; the console carries the rest as the caller. Answers where it got
         * and what stopped it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ShipResult>> ship(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeShip(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Ask for review: the draft is complete. Clears every current-draft pointer to it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> submit(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return submit(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Ask for review: the draft is complete. Clears every current-draft pointer to it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> submit(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeSubmit(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Bring the branch up to date: <code>main</code> is merged into it and the Change keeps its
         * own commits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> update(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return update(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Bring the branch up to date: <code>main</code> is merged into it and the Change keeps its
         * own commits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Take a Change in review back to draft.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> withdraw(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return withdraw(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Take a Change in review back to draft.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> withdraw(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeWithdraw(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }
    }
}
