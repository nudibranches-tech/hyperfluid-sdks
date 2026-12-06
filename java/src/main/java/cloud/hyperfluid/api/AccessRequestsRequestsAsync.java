// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AccessExplanation;
import cloud.hyperfluid.models.AccessRequestImpact;
import cloud.hyperfluid.models.AccessRequestListResponse;
import cloud.hyperfluid.models.AccessRequestPreview;
import cloud.hyperfluid.models.AccessRequestRegisterItem;
import cloud.hyperfluid.models.AccessRequestRegisterPage;
import cloud.hyperfluid.models.AccessRequestResponse;
import cloud.hyperfluid.models.AccessRequestSummary;
import cloud.hyperfluid.models.CreateAccessRequestBody;
import cloud.hyperfluid.models.DecideAccessRequestBody;
import cloud.hyperfluid.models.ExplainAccessBody;
import cloud.hyperfluid.models.NarrowAccessRequestBody;
import cloud.hyperfluid.models.RejectAccessRequestBody;
import cloud.hyperfluid.models.RenewAccessRequestBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code access_requests.requests} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AccessRequestsRequestsAsync {
    private final AccessRequestsRequests sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AccessRequestsRequestsAsync(AccessRequestsRequests sync) {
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
     * Opens an access request.
     *
     * <p>A request for a permission or a role, optionally limited in scope and in time, for a
     * product, for a higher limit, or for a change of an approval rule. A product or a limit is
     * endorsed by the organization's admins, then decided by the platform team. The caller can only
     * ask for themselves. When an equal request is already open it is returned instead, with <code>
     * folded</code> set and status 200. A request nobody could approve is refused at once (<code>
     * NOT_ENOUGH_APPROVERS</code>) instead of being left to expire.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> create(
            final UUID organizationId, final CreateAccessRequestBody createAccessRequestBody) {
        return create(organizationId, createAccessRequestBody, RequestOptions.none());
    }

    /**
     * Opens an access request.
     *
     * <p>A request for a permission or a role, optionally limited in scope and in time, for a
     * product, for a higher limit, or for a change of an approval rule. A product or a limit is
     * endorsed by the organization's admins, then decided by the platform team. The caller can only
     * ask for themselves. When an equal request is already open it is returned instead, with <code>
     * folded</code> set and status 200. A request nobody could approve is refused at once (<code>
     * NOT_ENOUGH_APPROVERS</code>) instead of being left to expire.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> create(
            final UUID organizationId,
            final CreateAccessRequestBody createAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Whether you may do each of up to 50 things, and why not.
     *
     * <p>For each <code>(action, resource)</code>: the answer of the authorization engine for you (
     * <code>allowed</code>, and <code>reason</code>: no grant, an explicit deny, a guardrail, or
     * the engine unavailable), the roles you hold there, the role tier the permission belongs to,
     * whether asking for it is possible, how many members could approve (0, 1, 2, or 3 for "3 or
     * more"; absent on an environment you cannot read, whether or not it exists), and your own open
     * request for it. It reports and never grants, and is not audited. Each item counts against 100
     * checks a minute per member, across all replicas.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param explainAccessBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessExplanation>> explain(
            final UUID organizationId, final ExplainAccessBody explainAccessBody) {
        return explain(organizationId, explainAccessBody, RequestOptions.none());
    }

    /**
     * Whether you may do each of up to 50 things, and why not.
     *
     * <p>For each <code>(action, resource)</code>: the answer of the authorization engine for you (
     * <code>allowed</code>, and <code>reason</code>: no grant, an explicit deny, a guardrail, or
     * the engine unavailable), the roles you hold there, the role tier the permission belongs to,
     * whether asking for it is possible, how many members could approve (0, 1, 2, or 3 for "3 or
     * more"; absent on an environment you cannot read, whether or not it exists), and your own open
     * request for it. It reports and never grants, and is not audited. Each item counts against 100
     * checks a minute per member, across all replicas.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param explainAccessBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessExplanation>> explain(
            final UUID organizationId,
            final ExplainAccessBody explainAccessBody,
            final RequestOptions requestOptions) {
        return sync.exchangeExplain(organizationId, explainAccessBody, requestOptions).sendAsync();
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listMine(final UUID organizationId) {
        return listMine(
                organizationId,
                AccessRequestsRequestsListMineOptions.none(),
                RequestOptions.none());
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listMine(
            final UUID organizationId, final AccessRequestsRequestsListMineOptions options) {
        return listMine(organizationId, options, RequestOptions.none());
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listMine(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listMine(
                organizationId, AccessRequestsRequestsListMineOptions.none(), requestOptions);
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listMine(
            final UUID organizationId,
            final AccessRequestsRequestsListMineOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMine(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * What opening a request would do, without opening it.
     *
     * <p>Runs the same plan as the creation, so the answer is the one creating the request would
     * give: how many approvers it needs, how many members could approve it (0, 1, 2 or 3 for "3 or
     * more", counted at the chip duration at or above the one asked), what the keys risk, what you
     * already hold. For an environment you cannot read the answer is the same whether or not it
     * exists: only what depends on the request and the organization's rule is returned. A duration
     * above the organization's maximum or a request with no end the organization does not allow is
     * <code>refused</code> (<code>DURATION_ABOVE_ORG_MAX</code>, <code>PERMANENT_NOT_ALLOWED</code>
     * ), as <code>create</code> refuses it with a 422. At most 30 per minute per member, across all
     * replicas.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestPreview> preview(
            final UUID organizationId, final CreateAccessRequestBody createAccessRequestBody) {
        return preview(organizationId, createAccessRequestBody, RequestOptions.none());
    }

    /**
     * What opening a request would do, without opening it.
     *
     * <p>Runs the same plan as the creation, so the answer is the one creating the request would
     * give: how many approvers it needs, how many members could approve it (0, 1, 2 or 3 for "3 or
     * more", counted at the chip duration at or above the one asked), what the keys risk, what you
     * already hold. For an environment you cannot read the answer is the same whether or not it
     * exists: only what depends on the request and the organization's rule is returned. A duration
     * above the organization's maximum or a request with no end the organization does not allow is
     * <code>refused</code> (<code>DURATION_ABOVE_ORG_MAX</code>, <code>PERMANENT_NOT_ALLOWED</code>
     * ), as <code>create</code> refuses it with a 422. At most 30 per minute per member, across all
     * replicas.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestPreview> preview(
            final UUID organizationId,
            final CreateAccessRequestBody createAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangePreview(organizationId, createAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * The register of access evidence: every request and every change of access made outside one,
     * newest first.
     *
     * <p>For a holder of <code>request:audit</code>, who can read and change nothing else through
     * it. An entry keeps the name and address of the people it names as they were when they acted,
     * and the organization's name, so it survives the deletion of a member or of the organization.
     * <code>kind</code> and <code>state</code> belong to requests: asking for one leaves out the
     * direct changes. Pages are keyed on <code>(created_at, id)</code>: pass <code>next_cursor
     * </code> as <code>cursor</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsRequestsListRegisterAsyncPage> listRegister(
            final UUID organizationId) {
        return listRegister(
                organizationId,
                AccessRequestsRequestsListRegisterOptions.none(),
                RequestOptions.none());
    }

    /**
     * The register of access evidence: every request and every change of access made outside one,
     * newest first.
     *
     * <p>For a holder of <code>request:audit</code>, who can read and change nothing else through
     * it. An entry keeps the name and address of the people it names as they were when they acted,
     * and the organization's name, so it survives the deletion of a member or of the organization.
     * <code>kind</code> and <code>state</code> belong to requests: asking for one leaves out the
     * direct changes. Pages are keyed on <code>(created_at, id)</code>: pass <code>next_cursor
     * </code> as <code>cursor</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsRequestsListRegisterAsyncPage> listRegister(
            final UUID organizationId, final AccessRequestsRequestsListRegisterOptions options) {
        return listRegister(organizationId, options, RequestOptions.none());
    }

    /**
     * The register of access evidence: every request and every change of access made outside one,
     * newest first.
     *
     * <p>For a holder of <code>request:audit</code>, who can read and change nothing else through
     * it. An entry keeps the name and address of the people it names as they were when they acted,
     * and the organization's name, so it survives the deletion of a member or of the organization.
     * <code>kind</code> and <code>state</code> belong to requests: asking for one leaves out the
     * direct changes. Pages are keyed on <code>(created_at, id)</code>: pass <code>next_cursor
     * </code> as <code>cursor</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsRequestsListRegisterAsyncPage> listRegister(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listRegister(
                organizationId, AccessRequestsRequestsListRegisterOptions.none(), requestOptions);
    }

    /**
     * The register of access evidence: every request and every change of access made outside one,
     * newest first.
     *
     * <p>For a holder of <code>request:audit</code>, who can read and change nothing else through
     * it. An entry keeps the name and address of the people it names as they were when they acted,
     * and the organization's name, so it survives the deletion of a member or of the organization.
     * <code>kind</code> and <code>state</code> belong to requests: asking for one leaves out the
     * direct changes. Pages are keyed on <code>(created_at, id)</code>: pass <code>next_cursor
     * </code> as <code>cursor</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsRequestsListRegisterAsyncPage> listRegister(
            final UUID organizationId,
            final AccessRequestsRequestsListRegisterOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListRegister(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListRegister(
                                        response, organizationId, options, requestOptions));
    }

    private AccessRequestsRequestsListRegisterAsyncPage pageOfListRegister(
            AccessRequestRegisterPage response,
            final UUID organizationId,
            final AccessRequestsRequestsListRegisterOptions options,
            final RequestOptions requestOptions) {
        List<AccessRequestRegisterItem> items =
                AccessRequestsRequests.itemsOfListRegister(response);
        String next =
                AccessRequestsRequests.nextOfListRegister(
                        response, items, options.cursor().orElse(null));
        return new AccessRequestsRequestsListRegisterAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listRegister(
                                        organizationId,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
    }

    /**
     * What the top-bar button of the caller shows: how many requests wait on them, how many are
     * sensitive or close within 48 hours, how many wait on someone with more access, their own open
     * requests and the access of theirs that ends soon.
     *
     * <p>Counts only: nothing here names a requester, a reason or an approver. Other people's
     * requests are counted only while <code>request:read</code> is not denied to the caller; their
     * own are always. <code>to_review_hidden_need_owner</code> counts the open requests on a scope
     * the caller can grant on that they are not eligible to decide, so the console can say that an
     * owner has to.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestSummary> retrieveSummary(final UUID organizationId) {
        return retrieveSummary(organizationId, RequestOptions.none());
    }

    /**
     * What the top-bar button of the caller shows: how many requests wait on them, how many are
     * sensitive or close within 48 hours, how many wait on someone with more access, their own open
     * requests and the access of theirs that ends soon.
     *
     * <p>Counts only: nothing here names a requester, a reason or an approver. Other people's
     * requests are counted only while <code>request:read</code> is not denied to the caller; their
     * own are always. <code>to_review_hidden_need_owner</code> counts the open requests on a scope
     * the caller can grant on that they are not eligible to decide, so the console can say that an
     * owner has to.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestSummary> retrieveSummary(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSummary(organizationId, requestOptions).sendAsync();
    }

    /**
     * The open requests the caller could decide.
     *
     * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves, and
     * never their own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listToReview(final UUID organizationId) {
        return listToReview(organizationId, RequestOptions.none());
    }

    /**
     * The open requests the caller could decide.
     *
     * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves, and
     * never their own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listToReview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListToReview(organizationId, requestOptions).sendAsync();
    }

    /**
     * One request, with its approvals.
     *
     * <p>Visible to its requester whatever their roles; to a member who could decide it and to a
     * member who approved it, provided <code>request:read</code> is not denied to them; anyone else
     * gets 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> retrieve(
            final UUID organizationId, final UUID requestId) {
        return retrieve(organizationId, requestId, RequestOptions.none());
    }

    /**
     * One request, with its approvals.
     *
     * <p>Visible to its requester whatever their roles; to a member who could decide it and to a
     * member who approved it, provided <code>request:read</code> is not denied to them; anyone else
     * gets 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> retrieve(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, requestId, requestOptions).sendAsync();
    }

    /**
     * Approves a request.
     *
     * <p>The caller must hold everything the request would grant (<code>NOT_ELIGIBLE_APPROVER
     * </code> otherwise) and cannot be the requester (<code>SELF_APPROVAL</code>). Each approver
     * counts once (<code>ALREADY_APPROVED</code>). Once the number of approvers the rule asks for
     * is reached, the request is applied within seconds.
     *
     * <p>A decision needs a recent login (<code>STEP_UP_REQUIRED</code> when the token's <code>
     * auth_time</code> is older than the window the impact states) and, for a request for access,
     * the <code>impact_hash</code> of the impact the caller read (<code>IMPACT_CHANGED</code> when
     * it is stale).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param decideAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> approve(
            final UUID organizationId,
            final UUID requestId,
            final DecideAccessRequestBody decideAccessRequestBody) {
        return approve(organizationId, requestId, decideAccessRequestBody, RequestOptions.none());
    }

    /**
     * Approves a request.
     *
     * <p>The caller must hold everything the request would grant (<code>NOT_ELIGIBLE_APPROVER
     * </code> otherwise) and cannot be the requester (<code>SELF_APPROVAL</code>). Each approver
     * counts once (<code>ALREADY_APPROVED</code>). Once the number of approvers the rule asks for
     * is reached, the request is applied within seconds.
     *
     * <p>A decision needs a recent login (<code>STEP_UP_REQUIRED</code> when the token's <code>
     * auth_time</code> is older than the window the impact states) and, for a request for access,
     * the <code>impact_hash</code> of the impact the caller read (<code>IMPACT_CHANGED</code> when
     * it is stale).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param decideAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> approve(
            final UUID organizationId,
            final UUID requestId,
            final DecideAccessRequestBody decideAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeApprove(
                        organizationId, requestId, decideAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Withdraws a request. Only its requester can, and only before it is approved, whatever roles
     * they hold.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> cancel(
            final UUID organizationId, final UUID requestId) {
        return cancel(organizationId, requestId, RequestOptions.none());
    }

    /**
     * Withdraws a request. Only its requester can, and only before it is approved, whatever roles
     * they hold.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> cancel(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return sync.exchangeCancel(organizationId, requestId, requestOptions).sendAsync();
    }

    /**
     * What approving a request would do, and what a decider needs to know.
     *
     * <p>Visible like the request itself: to its requester, and to a member who approved it or
     * could decide it while <code>request:read</code> is not denied to them; anyone else, and a
     * request that does not exist, get the same 404. It states the grant or binding approving would
     * write (new, lengthened, made permanent, already held, or refused because the slot is held at
     * another resource pin), the keys it confers with their risk tags, and the rule it falls under
     * now. The panels that help to decide (what the requester holds, who already holds the access,
     * why you may decide, how the requester and you approved each other) are present only for a
     * member who could decide the request, and the names of the holders also need <code>grant:read
     * </code> on the scope. For a requester whose environment they cannot read, the answer is the
     * same whether or not it exists: the environment and the number of other approvers are absent.
     * Only a request for access has an impact (400 otherwise).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestImpact> retrieveImpact(
            final UUID organizationId, final UUID requestId) {
        return retrieveImpact(organizationId, requestId, RequestOptions.none());
    }

    /**
     * What approving a request would do, and what a decider needs to know.
     *
     * <p>Visible like the request itself: to its requester, and to a member who approved it or
     * could decide it while <code>request:read</code> is not denied to them; anyone else, and a
     * request that does not exist, get the same 404. It states the grant or binding approving would
     * write (new, lengthened, made permanent, already held, or refused because the slot is held at
     * another resource pin), the keys it confers with their risk tags, and the rule it falls under
     * now. The panels that help to decide (what the requester holds, who already holds the access,
     * why you may decide, how the requester and you approved each other) are present only for a
     * member who could decide the request, and the names of the holders also need <code>grant:read
     * </code> on the scope. For a requester whose environment they cannot read, the answer is the
     * same whether or not it exists: the environment and the number of other approvers are absent.
     * Only a request for access has an impact (400 otherwise).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestImpact> retrieveImpact(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveImpact(organizationId, requestId, requestOptions).sendAsync();
    }

    /**
     * Approves a request for less than was asked.
     *
     * <p>The value is checked against what the request says now: the same permission or role, or a
     * key the role gives at that scope; the same scope or deeper; the same resource type or one
     * beneath it, never dropped; the resource it was pinned to; no longer than asked, and never
     * without the end that was asked (<code>NARROWING_NOT_SUBSET</code>). A value equal to what was
     * asked is refused (<code>NOTHING_TO_NARROW</code>). The caller must hold what the narrower
     * value would grant and cannot be the requester. Every approval already given stops counting
     * (it stays in the record, <code>invalidated_approvals</code>) and the caller's is the first
     * for the narrower value; the class and the number of approvers never go down. What is applied
     * is the narrower value; the asked one stays in <code>asked_payload</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param narrowAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> narrow(
            final UUID organizationId,
            final UUID requestId,
            final NarrowAccessRequestBody narrowAccessRequestBody) {
        return narrow(organizationId, requestId, narrowAccessRequestBody, RequestOptions.none());
    }

    /**
     * Approves a request for less than was asked.
     *
     * <p>The value is checked against what the request says now: the same permission or role, or a
     * key the role gives at that scope; the same scope or deeper; the same resource type or one
     * beneath it, never dropped; the resource it was pinned to; no longer than asked, and never
     * without the end that was asked (<code>NARROWING_NOT_SUBSET</code>). A value equal to what was
     * asked is refused (<code>NOTHING_TO_NARROW</code>). The caller must hold what the narrower
     * value would grant and cannot be the requester. Every approval already given stops counting
     * (it stays in the record, <code>invalidated_approvals</code>) and the caller's is the first
     * for the narrower value; the class and the number of approvers never go down. What is applied
     * is the narrower value; the asked one stays in <code>asked_payload</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param narrowAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> narrow(
            final UUID organizationId,
            final UUID requestId,
            final NarrowAccessRequestBody narrowAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeNarrow(
                        organizationId, requestId, narrowAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Rejects a request, or an approved one whose application failed. A <code>suggestion</code>
     * proposes what the approver would approve instead; it only pre-fills the requester's next ask.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param rejectAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> reject(
            final UUID organizationId,
            final UUID requestId,
            final RejectAccessRequestBody rejectAccessRequestBody) {
        return reject(organizationId, requestId, rejectAccessRequestBody, RequestOptions.none());
    }

    /**
     * Rejects a request, or an approved one whose application failed. A <code>suggestion</code>
     * proposes what the approver would approve instead; it only pre-fills the requester's next ask.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param rejectAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> reject(
            final UUID organizationId,
            final UUID requestId,
            final RejectAccessRequestBody rejectAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeReject(
                        organizationId, requestId, rejectAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Gives back the access a request wrote.
     *
     * <p>In one step the renewals of this request that are still open or approved are cancelled, so
     * an approved renewal cannot bring the access back, and what the request and its renewals wrote
     * is undone: when an earlier writer outside the chain (a direct grant, another request) still
     * holds the access its end comes back, otherwise the grant is deleted. Giving back twice
     * answers <code>NOT_RELINQUISHABLE</code>. Only the member's own applied request for access.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> relinquish(
            final UUID organizationId, final UUID requestId) {
        return relinquish(organizationId, requestId, RequestOptions.none());
    }

    /**
     * Gives back the access a request wrote.
     *
     * <p>In one step the renewals of this request that are still open or approved are cancelled, so
     * an approved renewal cannot bring the access back, and what the request and its renewals wrote
     * is undone: when an earlier writer outside the chain (a direct grant, another request) still
     * holds the access its end comes back, otherwise the grant is deleted. Giving back twice
     * answers <code>NOT_RELINQUISHABLE</code>. Only the member's own applied request for access.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> relinquish(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return sync.exchangeRelinquish(organizationId, requestId, requestOptions).sendAsync();
    }

    /**
     * Reminds the approvers of your open request.
     *
     * <p>Sends the approvers who have not decided the same notice they got when it was opened.
     * Allowed a day after the request was opened and a day after each reminder, and for at most 5
     * reminders a day across your requests; <code>429
     * REMIND_TOO_SOON</code> otherwise, with <code>available_at</code> in the message. Only while
     * the request waits on the organization's approvers.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> remind(final UUID organizationId, final UUID requestId) {
        return remind(organizationId, requestId, RequestOptions.none());
    }

    /**
     * Reminds the approvers of your open request.
     *
     * <p>Sends the approvers who have not decided the same notice they got when it was opened.
     * Allowed a day after the request was opened and a day after each reminder, and for at most 5
     * reminders a day across your requests; <code>429
     * REMIND_TOO_SOON</code> otherwise, with <code>available_at</code> in the message. Only while
     * the request waits on the organization's approvers.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> remind(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return sync.exchangeRemind(organizationId, requestId, requestOptions).sendAsync();
    }

    /**
     * Asks for a request's access again, for a new duration.
     *
     * <p>Opens a new request for the same access, linked to this one by <code>parent_request_id
     * </code>: it is checked like any ask (the open and per-hour limits, the organization's
     * duration rule) and by the slot's extension cap, 3 extensions or 720 hours of temporary access
     * in 90 days. Nothing approved on this request carries over, and the current end stays until
     * the renewal is approved and applied. Only for the member's own applied request for access.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param renewAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> renew(
            final UUID organizationId,
            final UUID requestId,
            final RenewAccessRequestBody renewAccessRequestBody) {
        return renew(organizationId, requestId, renewAccessRequestBody, RequestOptions.none());
    }

    /**
     * Asks for a request's access again, for a new duration.
     *
     * <p>Opens a new request for the same access, linked to this one by <code>parent_request_id
     * </code>: it is checked like any ask (the open and per-hour limits, the organization's
     * duration rule) and by the slot's extension cap, 3 extensions or 720 hours of temporary access
     * in 90 days. Nothing approved on this request carries over, and the current end stays until
     * the renewal is approved and applied. Only for the member's own applied request for access.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param renewAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> renew(
            final UUID organizationId,
            final UUID requestId,
            final RenewAccessRequestBody renewAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeRenew(organizationId, requestId, renewAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Replaces one of your open requests with a new one.
     *
     * <p>For a request whose terms were wrong (another scope, a shorter duration, a better reason):
     * the new request is checked exactly like a new ask (the open and per-hour limits apply, the
     * old request counts as one of the open ones until it closes) and takes its place in one step.
     * The old request closes as cancelled with <code>superseded_by</code> pointing at the new one;
     * nothing approved on it carries over, and the approvers who had acted are told. If the new
     * request cannot be opened, the old one stays open.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param createAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> replace(
            final UUID organizationId,
            final UUID requestId,
            final CreateAccessRequestBody createAccessRequestBody) {
        return replace(organizationId, requestId, createAccessRequestBody, RequestOptions.none());
    }

    /**
     * Replaces one of your open requests with a new one.
     *
     * <p>For a request whose terms were wrong (another scope, a shorter duration, a better reason):
     * the new request is checked exactly like a new ask (the open and per-hour limits apply, the
     * old request counts as one of the open ones until it closes) and takes its place in one step.
     * The old request closes as cancelled with <code>superseded_by</code> pointing at the new one;
     * nothing approved on it carries over, and the approvers who had acted are told. If the new
     * request cannot be opened, the old one stays open.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param createAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> replace(
            final UUID organizationId,
            final UUID requestId,
            final CreateAccessRequestBody createAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeReplace(
                        organizationId, requestId, createAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Queues an approved request whose application failed to be applied again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> retry(
            final UUID organizationId, final UUID requestId) {
        return retry(organizationId, requestId, RequestOptions.none());
    }

    /**
     * Queues an approved request whose application failed to be applied again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> retry(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return sync.exchangeRetry(organizationId, requestId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Opens an access request.
         *
         * <p>A request for a permission or a role, optionally limited in scope and in time, for a
         * product, for a higher limit, or for a change of an approval rule. A product or a limit is
         * endorsed by the organization's admins, then decided by the platform team. The caller can
         * only ask for themselves. When an equal request is already open it is returned instead,
         * with <code>folded</code> set and status 200. A request nobody could approve is refused at
         * once (<code>NOT_ENOUGH_APPROVERS</code>) instead of being left to expire.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> create(
                final UUID organizationId, final CreateAccessRequestBody createAccessRequestBody) {
            return create(organizationId, createAccessRequestBody, RequestOptions.none());
        }

        /**
         * Opens an access request.
         *
         * <p>A request for a permission or a role, optionally limited in scope and in time, for a
         * product, for a higher limit, or for a change of an approval rule. A product or a limit is
         * endorsed by the organization's admins, then decided by the platform team. The caller can
         * only ask for themselves. When an equal request is already open it is returned instead,
         * with <code>folded</code> set and status 200. A request nobody could approve is refused at
         * once (<code>NOT_ENOUGH_APPROVERS</code>) instead of being left to expire.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> create(
                final UUID organizationId,
                final CreateAccessRequestBody createAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Whether you may do each of up to 50 things, and why not.
         *
         * <p>For each <code>(action, resource)</code>: the answer of the authorization engine for
         * you (<code>allowed</code>, and <code>reason</code>: no grant, an explicit deny, a
         * guardrail, or the engine unavailable), the roles you hold there, the role tier the
         * permission belongs to, whether asking for it is possible, how many members could approve
         * (0, 1, 2, or 3 for "3 or more"; absent on an environment you cannot read, whether or not
         * it exists), and your own open request for it. It reports and never grants, and is not
         * audited. Each item counts against 100 checks a minute per member, across all replicas.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param explainAccessBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessExplanation>>> explain(
                final UUID organizationId, final ExplainAccessBody explainAccessBody) {
            return explain(organizationId, explainAccessBody, RequestOptions.none());
        }

        /**
         * Whether you may do each of up to 50 things, and why not.
         *
         * <p>For each <code>(action, resource)</code>: the answer of the authorization engine for
         * you (<code>allowed</code>, and <code>reason</code>: no grant, an explicit deny, a
         * guardrail, or the engine unavailable), the roles you hold there, the role tier the
         * permission belongs to, whether asking for it is possible, how many members could approve
         * (0, 1, 2, or 3 for "3 or more"; absent on an environment you cannot read, whether or not
         * it exists), and your own open request for it. It reports and never grants, and is not
         * audited. Each item counts against 100 checks a minute per member, across all replicas.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param explainAccessBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessExplanation>>> explain(
                final UUID organizationId,
                final ExplainAccessBody explainAccessBody,
                final RequestOptions requestOptions) {
            return sync.exchangeExplain(organizationId, explainAccessBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listMine(
                final UUID organizationId) {
            return listMine(
                    organizationId,
                    AccessRequestsRequestsListMineOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listMine(
                final UUID organizationId, final AccessRequestsRequestsListMineOptions options) {
            return listMine(organizationId, options, RequestOptions.none());
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listMine(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listMine(
                    organizationId, AccessRequestsRequestsListMineOptions.none(), requestOptions);
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listMine(
                final UUID organizationId,
                final AccessRequestsRequestsListMineOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMine(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * What opening a request would do, without opening it.
         *
         * <p>Runs the same plan as the creation, so the answer is the one creating the request
         * would give: how many approvers it needs, how many members could approve it (0, 1, 2 or 3
         * for "3 or more", counted at the chip duration at or above the one asked), what the keys
         * risk, what you already hold. For an environment you cannot read the answer is the same
         * whether or not it exists: only what depends on the request and the organization's rule is
         * returned. A duration above the organization's maximum or a request with no end the
         * organization does not allow is <code>refused</code> (<code>DURATION_ABOVE_ORG_MAX</code>,
         * <code>PERMANENT_NOT_ALLOWED</code>), as <code>create</code> refuses it with a 422. At
         * most 30 per minute per member, across all replicas.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestPreview>> preview(
                final UUID organizationId, final CreateAccessRequestBody createAccessRequestBody) {
            return preview(organizationId, createAccessRequestBody, RequestOptions.none());
        }

        /**
         * What opening a request would do, without opening it.
         *
         * <p>Runs the same plan as the creation, so the answer is the one creating the request
         * would give: how many approvers it needs, how many members could approve it (0, 1, 2 or 3
         * for "3 or more", counted at the chip duration at or above the one asked), what the keys
         * risk, what you already hold. For an environment you cannot read the answer is the same
         * whether or not it exists: only what depends on the request and the organization's rule is
         * returned. A duration above the organization's maximum or a request with no end the
         * organization does not allow is <code>refused</code> (<code>DURATION_ABOVE_ORG_MAX</code>,
         * <code>PERMANENT_NOT_ALLOWED</code>), as <code>create</code> refuses it with a 422. At
         * most 30 per minute per member, across all replicas.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestPreview>> preview(
                final UUID organizationId,
                final CreateAccessRequestBody createAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangePreview(organizationId, createAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The register of access evidence: every request and every change of access made outside
         * one, newest first.
         *
         * <p>For a holder of <code>request:audit</code>, who can read and change nothing else
         * through it. An entry keeps the name and address of the people it names as they were when
         * they acted, and the organization's name, so it survives the deletion of a member or of
         * the organization. <code>kind</code> and <code>state</code> belong to requests: asking for
         * one leaves out the direct changes. Pages are keyed on <code>(created_at, id)</code>: pass
         * <code>next_cursor</code> as <code>cursor</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsRequestsListRegisterAsyncPage>>
                listRegister(final UUID organizationId) {
            return listRegister(
                    organizationId,
                    AccessRequestsRequestsListRegisterOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The register of access evidence: every request and every change of access made outside
         * one, newest first.
         *
         * <p>For a holder of <code>request:audit</code>, who can read and change nothing else
         * through it. An entry keeps the name and address of the people it names as they were when
         * they acted, and the organization's name, so it survives the deletion of a member or of
         * the organization. <code>kind</code> and <code>state</code> belong to requests: asking for
         * one leaves out the direct changes. Pages are keyed on <code>(created_at, id)</code>: pass
         * <code>next_cursor</code> as <code>cursor</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsRequestsListRegisterAsyncPage>>
                listRegister(
                        final UUID organizationId,
                        final AccessRequestsRequestsListRegisterOptions options) {
            return listRegister(organizationId, options, RequestOptions.none());
        }

        /**
         * The register of access evidence: every request and every change of access made outside
         * one, newest first.
         *
         * <p>For a holder of <code>request:audit</code>, who can read and change nothing else
         * through it. An entry keeps the name and address of the people it names as they were when
         * they acted, and the organization's name, so it survives the deletion of a member or of
         * the organization. <code>kind</code> and <code>state</code> belong to requests: asking for
         * one leaves out the direct changes. Pages are keyed on <code>(created_at, id)</code>: pass
         * <code>next_cursor</code> as <code>cursor</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsRequestsListRegisterAsyncPage>>
                listRegister(final UUID organizationId, final RequestOptions requestOptions) {
            return listRegister(
                    organizationId,
                    AccessRequestsRequestsListRegisterOptions.none(),
                    requestOptions);
        }

        /**
         * The register of access evidence: every request and every change of access made outside
         * one, newest first.
         *
         * <p>For a holder of <code>request:audit</code>, who can read and change nothing else
         * through it. An entry keeps the name and address of the people it names as they were when
         * they acted, and the organization's name, so it survives the deletion of a member or of
         * the organization. <code>kind</code> and <code>state</code> belong to requests: asking for
         * one leaves out the direct changes. Pages are keyed on <code>(created_at, id)</code>: pass
         * <code>next_cursor</code> as <code>cursor</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsRequestsListRegisterAsyncPage>>
                listRegister(
                        final UUID organizationId,
                        final AccessRequestsRequestsListRegisterOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListRegister(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListRegister(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * What the top-bar button of the caller shows: how many requests wait on them, how many are
         * sensitive or close within 48 hours, how many wait on someone with more access, their own
         * open requests and the access of theirs that ends soon.
         *
         * <p>Counts only: nothing here names a requester, a reason or an approver. Other people's
         * requests are counted only while <code>request:read</code> is not denied to the caller;
         * their own are always. <code>to_review_hidden_need_owner</code> counts the open requests
         * on a scope the caller can grant on that they are not eligible to decide, so the console
         * can say that an owner has to.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestSummary>> retrieveSummary(
                final UUID organizationId) {
            return retrieveSummary(organizationId, RequestOptions.none());
        }

        /**
         * What the top-bar button of the caller shows: how many requests wait on them, how many are
         * sensitive or close within 48 hours, how many wait on someone with more access, their own
         * open requests and the access of theirs that ends soon.
         *
         * <p>Counts only: nothing here names a requester, a reason or an approver. Other people's
         * requests are counted only while <code>request:read</code> is not denied to the caller;
         * their own are always. <code>to_review_hidden_need_owner</code> counts the open requests
         * on a scope the caller can grant on that they are not eligible to decide, so the console
         * can say that an owner has to.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestSummary>> retrieveSummary(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSummary(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * The open requests the caller could decide.
         *
         * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves,
         * and never their own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listToReview(
                final UUID organizationId) {
            return listToReview(organizationId, RequestOptions.none());
        }

        /**
         * The open requests the caller could decide.
         *
         * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves,
         * and never their own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listToReview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListToReview(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * One request, with its approvals.
         *
         * <p>Visible to its requester whatever their roles; to a member who could decide it and to
         * a member who approved it, provided <code>request:read</code> is not denied to them;
         * anyone else gets 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> retrieve(
                final UUID organizationId, final UUID requestId) {
            return retrieve(organizationId, requestId, RequestOptions.none());
        }

        /**
         * One request, with its approvals.
         *
         * <p>Visible to its requester whatever their roles; to a member who could decide it and to
         * a member who approved it, provided <code>request:read</code> is not denied to them;
         * anyone else gets 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> retrieve(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, requestId, requestOptions).sendRawAsync();
        }

        /**
         * Approves a request.
         *
         * <p>The caller must hold everything the request would grant (<code>NOT_ELIGIBLE_APPROVER
         * </code> otherwise) and cannot be the requester (<code>SELF_APPROVAL</code>). Each
         * approver counts once (<code>ALREADY_APPROVED</code>). Once the number of approvers the
         * rule asks for is reached, the request is applied within seconds.
         *
         * <p>A decision needs a recent login (<code>STEP_UP_REQUIRED</code> when the token's <code>
         * auth_time</code> is older than the window the impact states) and, for a request for
         * access, the <code>impact_hash</code> of the impact the caller read (<code>IMPACT_CHANGED
         * </code> when it is stale).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param decideAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> approve(
                final UUID organizationId,
                final UUID requestId,
                final DecideAccessRequestBody decideAccessRequestBody) {
            return approve(
                    organizationId, requestId, decideAccessRequestBody, RequestOptions.none());
        }

        /**
         * Approves a request.
         *
         * <p>The caller must hold everything the request would grant (<code>NOT_ELIGIBLE_APPROVER
         * </code> otherwise) and cannot be the requester (<code>SELF_APPROVAL</code>). Each
         * approver counts once (<code>ALREADY_APPROVED</code>). Once the number of approvers the
         * rule asks for is reached, the request is applied within seconds.
         *
         * <p>A decision needs a recent login (<code>STEP_UP_REQUIRED</code> when the token's <code>
         * auth_time</code> is older than the window the impact states) and, for a request for
         * access, the <code>impact_hash</code> of the impact the caller read (<code>IMPACT_CHANGED
         * </code> when it is stale).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param decideAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> approve(
                final UUID organizationId,
                final UUID requestId,
                final DecideAccessRequestBody decideAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeApprove(
                            organizationId, requestId, decideAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Withdraws a request. Only its requester can, and only before it is approved, whatever
         * roles they hold.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> cancel(
                final UUID organizationId, final UUID requestId) {
            return cancel(organizationId, requestId, RequestOptions.none());
        }

        /**
         * Withdraws a request. Only its requester can, and only before it is approved, whatever
         * roles they hold.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> cancel(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return sync.exchangeCancel(organizationId, requestId, requestOptions).sendRawAsync();
        }

        /**
         * What approving a request would do, and what a decider needs to know.
         *
         * <p>Visible like the request itself: to its requester, and to a member who approved it or
         * could decide it while <code>request:read</code> is not denied to them; anyone else, and a
         * request that does not exist, get the same 404. It states the grant or binding approving
         * would write (new, lengthened, made permanent, already held, or refused because the slot
         * is held at another resource pin), the keys it confers with their risk tags, and the rule
         * it falls under now. The panels that help to decide (what the requester holds, who already
         * holds the access, why you may decide, how the requester and you approved each other) are
         * present only for a member who could decide the request, and the names of the holders also
         * need <code>grant:read</code> on the scope. For a requester whose environment they cannot
         * read, the answer is the same whether or not it exists: the environment and the number of
         * other approvers are absent. Only a request for access has an impact (400 otherwise).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestImpact>> retrieveImpact(
                final UUID organizationId, final UUID requestId) {
            return retrieveImpact(organizationId, requestId, RequestOptions.none());
        }

        /**
         * What approving a request would do, and what a decider needs to know.
         *
         * <p>Visible like the request itself: to its requester, and to a member who approved it or
         * could decide it while <code>request:read</code> is not denied to them; anyone else, and a
         * request that does not exist, get the same 404. It states the grant or binding approving
         * would write (new, lengthened, made permanent, already held, or refused because the slot
         * is held at another resource pin), the keys it confers with their risk tags, and the rule
         * it falls under now. The panels that help to decide (what the requester holds, who already
         * holds the access, why you may decide, how the requester and you approved each other) are
         * present only for a member who could decide the request, and the names of the holders also
         * need <code>grant:read</code> on the scope. For a requester whose environment they cannot
         * read, the answer is the same whether or not it exists: the environment and the number of
         * other approvers are absent. Only a request for access has an impact (400 otherwise).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestImpact>> retrieveImpact(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveImpact(organizationId, requestId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Approves a request for less than was asked.
         *
         * <p>The value is checked against what the request says now: the same permission or role,
         * or a key the role gives at that scope; the same scope or deeper; the same resource type
         * or one beneath it, never dropped; the resource it was pinned to; no longer than asked,
         * and never without the end that was asked (<code>NARROWING_NOT_SUBSET</code>). A value
         * equal to what was asked is refused (<code>NOTHING_TO_NARROW</code>). The caller must hold
         * what the narrower value would grant and cannot be the requester. Every approval already
         * given stops counting (it stays in the record, <code>invalidated_approvals</code>) and the
         * caller's is the first for the narrower value; the class and the number of approvers never
         * go down. What is applied is the narrower value; the asked one stays in <code>
         * asked_payload</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param narrowAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> narrow(
                final UUID organizationId,
                final UUID requestId,
                final NarrowAccessRequestBody narrowAccessRequestBody) {
            return narrow(
                    organizationId, requestId, narrowAccessRequestBody, RequestOptions.none());
        }

        /**
         * Approves a request for less than was asked.
         *
         * <p>The value is checked against what the request says now: the same permission or role,
         * or a key the role gives at that scope; the same scope or deeper; the same resource type
         * or one beneath it, never dropped; the resource it was pinned to; no longer than asked,
         * and never without the end that was asked (<code>NARROWING_NOT_SUBSET</code>). A value
         * equal to what was asked is refused (<code>NOTHING_TO_NARROW</code>). The caller must hold
         * what the narrower value would grant and cannot be the requester. Every approval already
         * given stops counting (it stays in the record, <code>invalidated_approvals</code>) and the
         * caller's is the first for the narrower value; the class and the number of approvers never
         * go down. What is applied is the narrower value; the asked one stays in <code>
         * asked_payload</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param narrowAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> narrow(
                final UUID organizationId,
                final UUID requestId,
                final NarrowAccessRequestBody narrowAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeNarrow(
                            organizationId, requestId, narrowAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Rejects a request, or an approved one whose application failed. A <code>suggestion</code>
         * proposes what the approver would approve instead; it only pre-fills the requester's next
         * ask.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param rejectAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> reject(
                final UUID organizationId,
                final UUID requestId,
                final RejectAccessRequestBody rejectAccessRequestBody) {
            return reject(
                    organizationId, requestId, rejectAccessRequestBody, RequestOptions.none());
        }

        /**
         * Rejects a request, or an approved one whose application failed. A <code>suggestion</code>
         * proposes what the approver would approve instead; it only pre-fills the requester's next
         * ask.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param rejectAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> reject(
                final UUID organizationId,
                final UUID requestId,
                final RejectAccessRequestBody rejectAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeReject(
                            organizationId, requestId, rejectAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Gives back the access a request wrote.
         *
         * <p>In one step the renewals of this request that are still open or approved are
         * cancelled, so an approved renewal cannot bring the access back, and what the request and
         * its renewals wrote is undone: when an earlier writer outside the chain (a direct grant,
         * another request) still holds the access its end comes back, otherwise the grant is
         * deleted. Giving back twice answers <code>NOT_RELINQUISHABLE</code>. Only the member's own
         * applied request for access.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> relinquish(
                final UUID organizationId, final UUID requestId) {
            return relinquish(organizationId, requestId, RequestOptions.none());
        }

        /**
         * Gives back the access a request wrote.
         *
         * <p>In one step the renewals of this request that are still open or approved are
         * cancelled, so an approved renewal cannot bring the access back, and what the request and
         * its renewals wrote is undone: when an earlier writer outside the chain (a direct grant,
         * another request) still holds the access its end comes back, otherwise the grant is
         * deleted. Giving back twice answers <code>NOT_RELINQUISHABLE</code>. Only the member's own
         * applied request for access.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> relinquish(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return sync.exchangeRelinquish(organizationId, requestId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Reminds the approvers of your open request.
         *
         * <p>Sends the approvers who have not decided the same notice they got when it was opened.
         * Allowed a day after the request was opened and a day after each reminder, and for at most
         * 5 reminders a day across your requests; <code>429
         * REMIND_TOO_SOON</code> otherwise, with <code>available_at</code> in the message. Only
         * while the request waits on the organization's approvers.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> remind(
                final UUID organizationId, final UUID requestId) {
            return remind(organizationId, requestId, RequestOptions.none());
        }

        /**
         * Reminds the approvers of your open request.
         *
         * <p>Sends the approvers who have not decided the same notice they got when it was opened.
         * Allowed a day after the request was opened and a day after each reminder, and for at most
         * 5 reminders a day across your requests; <code>429
         * REMIND_TOO_SOON</code> otherwise, with <code>available_at</code> in the message. Only
         * while the request waits on the organization's approvers.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> remind(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return sync.exchangeRemind(organizationId, requestId, requestOptions).sendRawAsync();
        }

        /**
         * Asks for a request's access again, for a new duration.
         *
         * <p>Opens a new request for the same access, linked to this one by <code>parent_request_id
         * </code>: it is checked like any ask (the open and per-hour limits, the organization's
         * duration rule) and by the slot's extension cap, 3 extensions or 720 hours of temporary
         * access in 90 days. Nothing approved on this request carries over, and the current end
         * stays until the renewal is approved and applied. Only for the member's own applied
         * request for access.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param renewAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> renew(
                final UUID organizationId,
                final UUID requestId,
                final RenewAccessRequestBody renewAccessRequestBody) {
            return renew(organizationId, requestId, renewAccessRequestBody, RequestOptions.none());
        }

        /**
         * Asks for a request's access again, for a new duration.
         *
         * <p>Opens a new request for the same access, linked to this one by <code>parent_request_id
         * </code>: it is checked like any ask (the open and per-hour limits, the organization's
         * duration rule) and by the slot's extension cap, 3 extensions or 720 hours of temporary
         * access in 90 days. Nothing approved on this request carries over, and the current end
         * stays until the renewal is approved and applied. Only for the member's own applied
         * request for access.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param renewAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> renew(
                final UUID organizationId,
                final UUID requestId,
                final RenewAccessRequestBody renewAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeRenew(
                            organizationId, requestId, renewAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Replaces one of your open requests with a new one.
         *
         * <p>For a request whose terms were wrong (another scope, a shorter duration, a better
         * reason): the new request is checked exactly like a new ask (the open and per-hour limits
         * apply, the old request counts as one of the open ones until it closes) and takes its
         * place in one step. The old request closes as cancelled with <code>superseded_by</code>
         * pointing at the new one; nothing approved on it carries over, and the approvers who had
         * acted are told. If the new request cannot be opened, the old one stays open.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param createAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> replace(
                final UUID organizationId,
                final UUID requestId,
                final CreateAccessRequestBody createAccessRequestBody) {
            return replace(
                    organizationId, requestId, createAccessRequestBody, RequestOptions.none());
        }

        /**
         * Replaces one of your open requests with a new one.
         *
         * <p>For a request whose terms were wrong (another scope, a shorter duration, a better
         * reason): the new request is checked exactly like a new ask (the open and per-hour limits
         * apply, the old request counts as one of the open ones until it closes) and takes its
         * place in one step. The old request closes as cancelled with <code>superseded_by</code>
         * pointing at the new one; nothing approved on it carries over, and the approvers who had
         * acted are told. If the new request cannot be opened, the old one stays open.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param createAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> replace(
                final UUID organizationId,
                final UUID requestId,
                final CreateAccessRequestBody createAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeReplace(
                            organizationId, requestId, createAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Queues an approved request whose application failed to be applied again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> retry(
                final UUID organizationId, final UUID requestId) {
            return retry(organizationId, requestId, RequestOptions.none());
        }

        /**
         * Queues an approved request whose application failed to be applied again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> retry(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetry(organizationId, requestId, requestOptions).sendRawAsync();
        }
    }
}
