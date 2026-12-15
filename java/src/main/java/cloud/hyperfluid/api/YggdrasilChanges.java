// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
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

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.changes} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilChanges {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final YggdrasilChangesBuild build;

    private final YggdrasilChangesDescribe describe;

    private final YggdrasilChangesInstructions instructions;

    private final YggdrasilChangesPlan plan;

    private final YggdrasilChangesProposal proposal;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilChanges(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.build = new YggdrasilChangesBuild(client);

        this.describe = new YggdrasilChangesDescribe(client);

        this.instructions = new YggdrasilChangesInstructions(client);

        this.plan = new YggdrasilChangesPlan(client);

        this.proposal = new YggdrasilChangesProposal(client);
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
    public YggdrasilChangesBuild build() {
        return build;
    }

    /**
     * The {@code describe} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesDescribe describe() {
        return describe;
    }

    /**
     * The {@code instructions} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesInstructions instructions() {
        return instructions;
    }

    /**
     * The {@code plan} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesPlan plan() {
        return plan;
    }

    /**
     * The {@code proposal} operations.
     *
     * @return the operations
     */
    public YggdrasilChangesProposal proposal() {
        return proposal;
    }

    /**
     * A Change with its item deltas, its Plan, its approvals and what the caller may do.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public ChangeView retrieve(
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
     * @return the response body
     */
    public ChangeView retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(ChangeView.class);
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
     * @return the response body
     */
    public ChangeView approve(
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
     * @return the response body
     */
    public ChangeView approve(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final ApproveChangeRequest approveChangeRequest,
            final RequestOptions requestOptions) {
        return exchangeApprove(
                        organizationId, harborId, changeId, approveChangeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeApprove(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final ApproveChangeRequest approveChangeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(approveChangeRequest, "body");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("approvals")
                        .build();
        return client.call("POST", url)
                .json(approveChangeRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(ChangeView.class);
    }

    /**
     * Close a Change without merging it. Its author or the product's owner team may.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public ChangeView close(final UUID organizationId, final UUID harborId, final UUID changeId) {
        return close(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Close a Change without merging it. Its author or the product's owner team may.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeView close(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeClose(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeClose(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("close")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(ChangeView.class);
    }

    /**
     * Comment on a live Change, one of its layers or one of its Spec items: a <code>comment</code>
     * line of its activity, by any person of the catalog.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param commentRequest the request body
     * @return the response body
     */
    public ChangeView createComment(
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
     * @return the response body
     */
    public ChangeView createComment(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final CommentRequest commentRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateComment(
                        organizationId, harborId, changeId, commentRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeCreateComment(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final CommentRequest commentRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(commentRequest, "body");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("comments")
                        .build();
        return client.call("POST", url)
                .json(commentRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(ChangeView.class);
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
     * @return the response body
     */
    public CodeCompare retrieveCompare(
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
     * @return the response body
     */
    public CodeCompare retrieveCompare(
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
     * @return the response body
     */
    public CodeCompare retrieveCompare(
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
     * @return the response body
     */
    public CodeCompare retrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final YggdrasilChangesRetrieveCompareOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveCompare(organizationId, harborId, changeId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeCompare> exchangeRetrieveCompare(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final YggdrasilChangesRetrieveCompareOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("compare");
        UUID value1 = options.runId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("run_id", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(CodeCompare.class);
    }

    /**
     * A Change's screens before (<code>main</code> at its base) and after (its head), one row per
     * screen-state and width, with the findings each side adds or fixes.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public ChangeDesignView retrieveDesign(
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
     * @return the response body
     */
    public ChangeDesignView retrieveDesign(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveDesign(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ChangeDesignView> exchangeRetrieveDesign(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("design")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(ChangeDesignView.class);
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
     * @return the response body
     */
    public ChangeView merge(final UUID organizationId, final UUID harborId, final UUID changeId) {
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
     * @return the response body
     */
    public ChangeView merge(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeMerge(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeMerge(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("merge")
                        .build();
        return client.call("POST", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(ChangeView.class);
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
     * @return the response body
     */
    public DraftPreviewView previewDraft(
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
     * @return the response body
     */
    public DraftPreviewView previewDraft(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangePreviewDraft(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DraftPreviewView> exchangePreviewDraft(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("preview/draft")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(DraftPreviewView.class);
    }

    /**
     * What the Change's Preview answers about being framed: its <code>X-Frame-Options</code> and
     * the <code>frame-ancestors</code> of its policy, read from one <code>GET /</code> of the
     * running app.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public PreviewFrameView previewFrame(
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
     * @return the response body
     */
    public PreviewFrameView previewFrame(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangePreviewFrame(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PreviewFrameView> exchangePreviewFrame(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("preview/frame")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(PreviewFrameView.class);
    }

    /**
     * Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a request.
     * The same people as Stop. Recorded in the Change's activity.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public PreviewEntry previewStart(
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
     * @return the response body
     */
    public PreviewEntry previewStart(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangePreviewStart(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PreviewEntry> exchangePreviewStart(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("preview/start")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(PreviewEntry.class);
    }

    /**
     * Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
     * it). Whoever writes the Change, or the product's owner or steward team; the caller also needs
     * the update right on the app. Recorded in the Change's activity.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public PreviewEntry previewStop(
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
     * @return the response body
     */
    public PreviewEntry previewStop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangePreviewStop(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PreviewEntry> exchangePreviewStop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("preview/stop")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(PreviewEntry.class);
    }

    /**
     * Whether a live Change can be put in use now (slice S7): what the catalog's approval rules ask
     * of it against what Production runs, which approvals are given and by whom, the checks of the
     * Build of its head, and what still stops Apply or Ship. A read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public Readiness retrieveReadiness(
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
     * @return the response body
     */
    public Readiness retrieveReadiness(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveReadiness(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Readiness> exchangeRetrieveReadiness(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("readiness")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(Readiness.class);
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
     * @return the response body
     */
    public ChangeView createRequestChange(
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
     * @return the response body
     */
    public ChangeView createRequestChange(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestChangesRequest requestChangesRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateRequestChange(
                        organizationId, harborId, changeId, requestChangesRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeCreateRequestChange(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestChangesRequest requestChangesRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(requestChangesRequest, "body");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("request-changes")
                        .build();
        return client.call("POST", url)
                .json(requestChangesRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(ChangeView.class);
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
     * @return the response body
     */
    public ShipResult ship(final UUID organizationId, final UUID harborId, final UUID changeId) {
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
     * @return the response body
     */
    public ShipResult ship(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeShip(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ShipResult> exchangeShip(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("ship")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(ShipResult.class);
    }

    /**
     * Ask for review: the draft is complete. Clears every current-draft pointer to it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public ChangeView submit(final UUID organizationId, final UUID harborId, final UUID changeId) {
        return submit(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Ask for review: the draft is complete. Clears every current-draft pointer to it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeView submit(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeSubmit(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeSubmit(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("submit")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(ChangeView.class);
    }

    /**
     * Bring the branch up to date: <code>main</code> is merged into it and the Change keeps its own
     * commits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public ChangeView update(final UUID organizationId, final UUID harborId, final UUID changeId) {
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
     * @return the response body
     */
    public ChangeView update(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("update")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "502")
                .options(requestOptions)
                .returning(ChangeView.class);
    }

    /**
     * Take a Change in review back to draft.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public ChangeView withdraw(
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
     * @return the response body
     */
    public ChangeView withdraw(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeWithdraw(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeWithdraw(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("withdraw")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(ChangeView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code build} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesBuild.WithRawResponse build() {
            return YggdrasilChanges.this.build.withRawResponse();
        }

        /**
         * The {@code describe} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesDescribe.WithRawResponse describe() {
            return YggdrasilChanges.this.describe.withRawResponse();
        }

        /**
         * The {@code instructions} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesInstructions.WithRawResponse instructions() {
            return YggdrasilChanges.this.instructions.withRawResponse();
        }

        /**
         * The {@code plan} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesPlan.WithRawResponse plan() {
            return YggdrasilChanges.this.plan.withRawResponse();
        }

        /**
         * The {@code proposal} operations.
         *
         * @return the operations
         */
        public YggdrasilChangesProposal.WithRawResponse proposal() {
            return YggdrasilChanges.this.proposal.withRawResponse();
        }

        /**
         * A Change with its item deltas, its Plan, its approvals and what the caller may do.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeRetrieve(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> approve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> approve(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final ApproveChangeRequest approveChangeRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeApprove(
                            organizationId,
                            harborId,
                            changeId,
                            approveChangeRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Close a Change without merging it. Its author or the product's owner team may.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> close(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> close(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeClose(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Comment on a live Change, one of its layers or one of its Spec items: a <code>comment
         * </code> line of its activity, by any person of the catalog.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param commentRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> createComment(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> createComment(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final CommentRequest commentRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeCreateComment(
                            organizationId, harborId, changeId, commentRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeCompare> retrieveCompare(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeCompare> retrieveCompare(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeCompare> retrieveCompare(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeCompare> retrieveCompare(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final YggdrasilChangesRetrieveCompareOptions options,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeRetrieveCompare(
                            organizationId, harborId, changeId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * A Change's screens before (<code>main</code> at its base) and after (its head), one row
         * per screen-state and width, with the findings each side adds or fixes.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ChangeDesignView> retrieveDesign(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeDesignView> retrieveDesign(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeRetrieveDesign(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> merge(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> merge(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeMerge(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<DraftPreviewView> previewDraft(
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
         * @return the status, headers and body
         */
        public ApiResponse<DraftPreviewView> previewDraft(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangePreviewDraft(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * What the Change's Preview answers about being framed: its <code>X-Frame-Options</code>
         * and the <code>frame-ancestors</code> of its policy, read from one <code>GET /</code> of
         * the running app.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PreviewFrameView> previewFrame(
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
         * @return the status, headers and body
         */
        public ApiResponse<PreviewFrameView> previewFrame(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangePreviewFrame(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a
         * request. The same people as Stop. Recorded in the Change's activity.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PreviewEntry> previewStart(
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
         * @return the status, headers and body
         */
        public ApiResponse<PreviewEntry> previewStart(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangePreviewStart(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
         * it). Whoever writes the Change, or the product's owner or steward team; the caller also
         * needs the update right on the app. Recorded in the Change's activity.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PreviewEntry> previewStop(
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
         * @return the status, headers and body
         */
        public ApiResponse<PreviewEntry> previewStop(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangePreviewStop(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Whether a live Change can be put in use now (slice S7): what the catalog's approval rules
         * ask of it against what Production runs, which approvals are given and by whom, the checks
         * of the Build of its head, and what still stops Apply or Ship. A read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Readiness> retrieveReadiness(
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
         * @return the status, headers and body
         */
        public ApiResponse<Readiness> retrieveReadiness(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeRetrieveReadiness(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> createRequestChange(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> createRequestChange(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestChangesRequest requestChangesRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeCreateRequestChange(
                            organizationId,
                            harborId,
                            changeId,
                            requestChangesRequest,
                            requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ShipResult> ship(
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
         * @return the status, headers and body
         */
        public ApiResponse<ShipResult> ship(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeShip(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Ask for review: the draft is complete. Clears every current-draft pointer to it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> submit(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> submit(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeSubmit(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Bring the branch up to date: <code>main</code> is merged into it and the Change keeps its
         * own commits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeUpdate(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }

        /**
         * Take a Change in review back to draft.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> withdraw(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> withdraw(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChanges.this
                    .exchangeWithdraw(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }
    }
}
