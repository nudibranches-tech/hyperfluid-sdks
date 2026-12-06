// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>access_requests.requests</c> operations, as <see cref="IAccessRequestsApi.Requests"/> exposes them; mock it in tests.</summary>
public interface IAccessRequestsRequestsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAccessRequestsRequestsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Opens an access request.
    /// </summary>
    /// <remarks>
    /// A request for a permission or a role, optionally limited in scope and in
    /// time, for a product, for a higher limit, or for a change of an approval
    /// rule. A product or a limit is endorsed by the organization's admins, then
    /// decided by the platform team. The caller can only ask for themselves. When an equal request is already open it is returned instead,
    /// with <c>folded</c> set and status 200. A request nobody could approve is refused
    /// at once (<c>NOT_ENOUGH_APPROVERS</c>) instead of being left to expire.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> CreateAsync(
        Guid organizationId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Whether you may do each of up to 50 things, and why not.
    /// </summary>
    /// <remarks>
    /// For each <c>(action, resource)</c>: the answer of the authorization engine for
    /// you (<c>allowed</c>, and <c>reason</c>: no grant, an explicit deny, a guardrail, or
    /// the engine unavailable), the roles you hold there, the role tier the
    /// permission belongs to, whether asking for it is possible, how many members
    /// could approve (0, 1, 2, or 3 for "3 or more"; absent on an environment you
    /// cannot read, whether or not it exists), and your own open request for it.
    /// It reports and never grants, and is not audited. Each item counts against
    /// 100 checks a minute per member, across all replicas.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="explainAccessBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AccessExplanation>> ExplainAsync(
        Guid organizationId,
        ExplainAccessBody explainAccessBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The requests the caller opened.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestListResponse> ListMineAsync(
        Guid organizationId,
        AccessRequestsRequestsListMineOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// What opening a request would do, without opening it.
    /// </summary>
    /// <remarks>
    /// Runs the same plan as the creation, so the answer is the one creating the
    /// request would give: how many approvers it needs, how many members could
    /// approve it (0, 1, 2 or 3 for "3 or more", counted at the chip duration at or
    /// above the one asked), what the keys risk, what you already hold. For an
    /// environment you cannot read the answer is the same whether or not it exists:
    /// only what depends on the request and the organization's rule is returned.
    /// A duration above the organization's maximum or a request with no end the
    /// organization does not allow is <c>refused</c> (<c>DURATION_ABOVE_ORG_MAX</c>,
    /// <c>PERMANENT_NOT_ALLOWED</c>), as <c>create</c> refuses it with a 422.
    /// At most 30 per minute per member, across all replicas.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestPreview> PreviewAsync(
        Guid organizationId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The register of access evidence: every request and every change of access
    /// made outside one, newest first.
    /// </summary>
    /// <remarks>
    /// For a holder of <c>request:audit</c>, who can read and change nothing else
    /// through it. An entry keeps the name and address of the people it names as
    /// they were when they acted, and the organization's name, so it survives the
    /// deletion of a member or of the organization. <c>kind</c> and <c>state</c> belong to
    /// requests: asking for one leaves out the direct changes. Pages are keyed on
    /// <c>(created_at, id)</c>: pass <c>next_cursor</c> as <c>cursor</c>.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="AccessRequestsRequestsListRegisterPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<AccessRequestsRequestsListRegisterPage, AccessRequestRegisterItem> ListRegisterAsync(
        Guid organizationId,
        AccessRequestsRequestsListRegisterOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// What the top-bar button of the caller shows: how many requests wait on them,
    /// how many are sensitive or close within 48 hours, how many wait on someone with
    /// more access, their own open requests and the access of theirs that ends soon.
    /// </summary>
    /// <remarks>
    /// Counts only: nothing here names a requester, a reason or an approver.
    /// Other people's requests are counted only while <c>request:read</c> is not denied
    /// to the caller; their own are always. <c>to_review_hidden_need_owner</c> counts
    /// the open requests on a scope the caller can grant on that they are not
    /// eligible to decide, so the console can say that an owner has to.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestSummary> RetrieveSummaryAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The open requests the caller could decide.
    /// </summary>
    /// <remarks>
    /// Filtered by eligibility: only the requests whose grant the caller holds
    /// themselves, and never their own.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestListResponse> ListToReviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One request, with its approvals.
    /// </summary>
    /// <remarks>
    /// Visible to its requester whatever their roles; to a member who could decide it
    /// and to a member who approved it, provided <c>request:read</c> is not denied to them;
    /// anyone else gets 404.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> RetrieveAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Approves a request.
    /// </summary>
    /// <remarks>
    /// <para>
    /// The caller must hold everything the request would grant (<c>NOT_ELIGIBLE_APPROVER</c>
    /// otherwise) and cannot be the requester (<c>SELF_APPROVAL</c>). Each approver counts
    /// once (<c>ALREADY_APPROVED</c>). Once the number of approvers the rule asks for is
    /// reached, the request is applied within seconds.
    /// </para>
    /// <para>
    /// A decision needs a recent login (<c>STEP_UP_REQUIRED</c> when the token's
    /// <c>auth_time</c> is older than the window the impact states) and, for a request
    /// for access, the <c>impact_hash</c> of the impact the caller read (<c>IMPACT_CHANGED</c>
    /// when it is stale).
    /// </para>
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="decideAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> ApproveAsync(
        Guid organizationId,
        Guid requestId,
        DecideAccessRequestBody decideAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Withdraws a request. Only its requester can, and only before it is approved,
    /// whatever roles they hold.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> CancelAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// What approving a request would do, and what a decider needs to know.
    /// </summary>
    /// <remarks>
    /// Visible like the request itself: to its requester, and to a member who
    /// approved it or could decide it while <c>request:read</c> is not denied to them;
    /// anyone else, and a request that does not exist, get the same 404. It
    /// states the grant or binding approving would write (new, lengthened, made
    /// permanent, already held, or refused because the slot is held at another
    /// resource pin), the keys it confers with their risk tags, and the rule it
    /// falls under now. The panels that help to decide (what the requester holds,
    /// who already holds the access, why you may decide, how the requester and you
    /// approved each other) are present only for a member who could decide the
    /// request, and the names of the holders also need <c>grant:read</c> on the scope.
    /// For a requester whose environment they cannot read, the answer is the same
    /// whether or not it exists: the environment and the number of other approvers
    /// are absent. Only a request for access has an impact (400 otherwise).
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestImpact> RetrieveImpactAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Approves a request for less than was asked.
    /// </summary>
    /// <remarks>
    /// The value is checked against what the request says now: the same permission
    /// or role, or a key the role gives at that scope; the same scope or deeper; the
    /// same resource type or one beneath it, never dropped; the resource it was
    /// pinned to; no longer than asked, and never without the end that was asked
    /// (<c>NARROWING_NOT_SUBSET</c>). A value equal to what was asked is refused
    /// (<c>NOTHING_TO_NARROW</c>). The caller must hold what the narrower value would
    /// grant and cannot be the requester. Every approval already given stops counting
    /// (it stays in the record, <c>invalidated_approvals</c>) and the caller's is the
    /// first for the narrower value; the class and the number of approvers never go
    /// down. What is applied is the narrower value; the asked one stays in
    /// <c>asked_payload</c>.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="narrowAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> NarrowAsync(
        Guid organizationId,
        Guid requestId,
        NarrowAccessRequestBody narrowAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Rejects a request, or an approved one whose application failed. A
    /// <c>suggestion</c> proposes what the approver would approve instead; it only
    /// pre-fills the requester's next ask.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="rejectAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> RejectAsync(
        Guid organizationId,
        Guid requestId,
        RejectAccessRequestBody rejectAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Gives back the access a request wrote.
    /// </summary>
    /// <remarks>
    /// In one step the renewals of this request that are still open or approved are
    /// cancelled, so an approved renewal cannot bring the access back, and what the
    /// request and its renewals wrote is undone: when an earlier writer outside the
    /// chain (a direct grant, another request) still holds the access its end comes
    /// back, otherwise the grant is deleted. Giving back twice answers
    /// <c>NOT_RELINQUISHABLE</c>. Only the member's own applied request for access.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> RelinquishAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Reminds the approvers of your open request.
    /// </summary>
    /// <remarks>
    /// Sends the approvers who have not decided the same notice they got when it was
    /// opened. Allowed a day after the request was opened and a day after each
    /// reminder, and for at most 5 reminders a day across your requests; <c>429
    /// REMIND_TOO_SOON</c> otherwise, with <c>available_at</c> in the message. Only while the
    /// request waits on the organization's approvers.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RemindAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Asks for a request's access again, for a new duration.
    /// </summary>
    /// <remarks>
    /// Opens a new request for the same access, linked to this one by
    /// <c>parent_request_id</c>: it is checked like any ask (the open and per-hour
    /// limits, the organization's duration rule) and by the slot's extension cap,
    /// 3 extensions or 720 hours of temporary access in 90 days. Nothing approved on
    /// this request carries over, and the current end stays until the renewal is
    /// approved and applied. Only for the member's own applied request for access.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="renewAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> RenewAsync(
        Guid organizationId,
        Guid requestId,
        RenewAccessRequestBody renewAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Replaces one of your open requests with a new one.
    /// </summary>
    /// <remarks>
    /// For a request whose terms were wrong (another scope, a shorter duration, a
    /// better reason): the new request is checked exactly like a new ask (the open
    /// and per-hour limits apply, the old request counts as one of the open ones
    /// until it closes) and takes its place in one step. The old request closes as
    /// cancelled with <c>superseded_by</c> pointing at the new one; nothing approved on it
    /// carries over, and the approvers who had acted are told. If the new request
    /// cannot be opened, the old one stays open.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="createAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> ReplaceAsync(
        Guid organizationId,
        Guid requestId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Queues an approved request whose application failed to be applied again.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AccessRequestResponse> RetryAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>access_requests.requests</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAccessRequestsRequestsApiWithRawResponse
{
    /// <summary><see cref="IAccessRequestsRequestsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> CreateAsync(
        Guid organizationId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.ExplainAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="explainAccessBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AccessExplanation>>> ExplainAsync(
        Guid organizationId,
        ExplainAccessBody explainAccessBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.ListMineAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestListResponse>> ListMineAsync(
        Guid organizationId,
        AccessRequestsRequestsListMineOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.PreviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestPreview>> PreviewAsync(
        Guid organizationId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IAccessRequestsRequestsApi.ListRegisterAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestRegisterPage>> ListRegisterAsync(
        Guid organizationId,
        AccessRequestsRequestsListRegisterOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.RetrieveSummaryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestSummary>> RetrieveSummaryAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.ListToReviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestListResponse>> ListToReviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> RetrieveAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.ApproveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="decideAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> ApproveAsync(
        Guid organizationId,
        Guid requestId,
        DecideAccessRequestBody decideAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.CancelAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> CancelAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.RetrieveImpactAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestImpact>> RetrieveImpactAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.NarrowAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="narrowAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> NarrowAsync(
        Guid organizationId,
        Guid requestId,
        NarrowAccessRequestBody narrowAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.RejectAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="rejectAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> RejectAsync(
        Guid organizationId,
        Guid requestId,
        RejectAccessRequestBody rejectAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.RelinquishAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> RelinquishAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.RemindAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RemindAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.RenewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="renewAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> RenewAsync(
        Guid organizationId,
        Guid requestId,
        RenewAccessRequestBody renewAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.ReplaceAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="createAccessRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> ReplaceAsync(
        Guid organizationId,
        Guid requestId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAccessRequestsRequestsApi.RetryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestId">The <c>request_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AccessRequestResponse>> RetryAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>access_requests.requests</c> operations. Get it from <see cref="AccessRequestsApi.Requests"/>.</summary>
public sealed partial class AccessRequestsRequestsApi : IAccessRequestsRequestsApi
{
    internal AccessRequestsRequestsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAccessRequestsRequestsApi.WithRawResponse"/>
    public AccessRequestsRequestsApiWithRawResponse WithRawResponse { get; }

    IAccessRequestsRequestsApiWithRawResponse IAccessRequestsRequestsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> CreateAsync(
        Guid organizationId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, createAccessRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<AccessExplanation>> ExplainAsync(
        Guid organizationId,
        ExplainAccessBody explainAccessBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ExplainAsync(organizationId, explainAccessBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestListResponse> ListMineAsync(
        Guid organizationId,
        AccessRequestsRequestsListMineOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListMineAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestPreview> PreviewAsync(
        Guid organizationId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .PreviewAsync(organizationId, createAccessRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<AccessRequestsRequestsListRegisterPage, AccessRequestRegisterItem> ListRegisterAsync(
        Guid organizationId,
        AccessRequestsRequestsListRegisterOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Cursor<
            AccessRequestsRequestsListRegisterPage,
            AccessRequestRegisterPage,
            AccessRequestRegisterItem
        >(
            options?.Cursor,
            (cursor, ct) =>
                WithRawResponse.ListRegisterAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Cursor = cursor,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Items,
            null,
            (body, _) => body.NextCursor,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<AccessRequestSummary> RetrieveSummaryAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveSummaryAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestListResponse> ListToReviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListToReviewAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> RetrieveAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, requestId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> ApproveAsync(
        Guid organizationId,
        Guid requestId,
        DecideAccessRequestBody decideAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ApproveAsync(organizationId, requestId, decideAccessRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> CancelAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CancelAsync(organizationId, requestId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestImpact> RetrieveImpactAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveImpactAsync(organizationId, requestId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> NarrowAsync(
        Guid organizationId,
        Guid requestId,
        NarrowAccessRequestBody narrowAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .NarrowAsync(organizationId, requestId, narrowAccessRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> RejectAsync(
        Guid organizationId,
        Guid requestId,
        RejectAccessRequestBody rejectAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RejectAsync(organizationId, requestId, rejectAccessRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> RelinquishAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RelinquishAsync(organizationId, requestId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task RemindAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RemindAsync(organizationId, requestId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> RenewAsync(
        Guid organizationId,
        Guid requestId,
        RenewAccessRequestBody renewAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RenewAsync(organizationId, requestId, renewAccessRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> ReplaceAsync(
        Guid organizationId,
        Guid requestId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ReplaceAsync(organizationId, requestId, createAccessRequestBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AccessRequestResponse> RetryAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetryAsync(organizationId, requestId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>access_requests.requests</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AccessRequestsRequestsApiWithRawResponse : IAccessRequestsRequestsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AccessRequestsRequestsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> CreateAsync(
        Guid organizationId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createAccessRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests",
            "access_requests_requests.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createAccessRequestBody, HyperfluidJsonContext.Default.CreateAccessRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AccessExplanation>>> ExplainAsync(
        Guid organizationId,
        ExplainAccessBody explainAccessBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(explainAccessBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/explain",
            "access_requests_requests.explain"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(explainAccessBody, HyperfluidJsonContext.Default.ExplainAccessBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAccessExplanation,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestListResponse>> ListMineAsync(
        Guid organizationId,
        AccessRequestsRequestsListMineOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/requests/mine",
            "access_requests_requests.list_mine"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("state", options?.State);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestListResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestPreview>> PreviewAsync(
        Guid organizationId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createAccessRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/preview",
            "access_requests_requests.preview"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createAccessRequestBody, HyperfluidJsonContext.Default.CreateAccessRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestPreview,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestRegisterPage>> ListRegisterAsync(
        Guid organizationId,
        AccessRequestsRequestsListRegisterOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/requests/register",
            "access_requests_requests.list_register"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("cursor", options?.Cursor);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("kind", options?.Kind);
        request.AddQuery("state", options?.State);
        request.AddQuery("route", options?.Route);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestRegisterPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestSummary>> RetrieveSummaryAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/requests/summary",
            "access_requests_requests.retrieve_summary"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestListResponse>> ListToReviewAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/requests/to-review",
            "access_requests_requests.list_to_review"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestListResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> RetrieveAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}",
            "access_requests_requests.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> ApproveAsync(
        Guid organizationId,
        Guid requestId,
        DecideAccessRequestBody decideAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(decideAccessRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/approve",
            "access_requests_requests.approve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(decideAccessRequestBody, HyperfluidJsonContext.Default.DecideAccessRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> CancelAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/cancel",
            "access_requests_requests.cancel"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestImpact>> RetrieveImpactAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/impact",
            "access_requests_requests.retrieve_impact"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestImpact,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> NarrowAsync(
        Guid organizationId,
        Guid requestId,
        NarrowAccessRequestBody narrowAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(narrowAccessRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/narrow",
            "access_requests_requests.narrow"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(narrowAccessRequestBody, HyperfluidJsonContext.Default.NarrowAccessRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> RejectAsync(
        Guid organizationId,
        Guid requestId,
        RejectAccessRequestBody rejectAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(rejectAccessRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/reject",
            "access_requests_requests.reject"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(rejectAccessRequestBody, HyperfluidJsonContext.Default.RejectAccessRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> RelinquishAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/relinquish",
            "access_requests_requests.relinquish"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RemindAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/remind",
            "access_requests_requests.remind"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> RenewAsync(
        Guid organizationId,
        Guid requestId,
        RenewAccessRequestBody renewAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(renewAccessRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/renew",
            "access_requests_requests.renew"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(renewAccessRequestBody, HyperfluidJsonContext.Default.RenewAccessRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> ReplaceAsync(
        Guid organizationId,
        Guid requestId,
        CreateAccessRequestBody createAccessRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createAccessRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/replace",
            "access_requests_requests.replace"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createAccessRequestBody, HyperfluidJsonContext.Default.CreateAccessRequestBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AccessRequestResponse>> RetryAsync(
        Guid organizationId,
        Guid requestId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var requestIdSegment = ApiRequest.EncodePathParam(
            "request_id",
            requestId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/requests/{requestIdSegment}/retry",
            "access_requests_requests.retry"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AccessRequestResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="AccessRequestsRequestsApi.ListRegisterAsync"/>: its <see cref="AccessRequestRegisterPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class AccessRequestsRequestsListRegisterPage
    : Page<AccessRequestsRequestsListRegisterPage, AccessRequestRegisterPage, AccessRequestRegisterItem>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public AccessRequestsRequestsListRegisterPage(
        AccessRequestRegisterPage body,
        IReadOnlyList<AccessRequestRegisterItem> items,
        Func<CancellationToken, Task<AccessRequestsRequestsListRegisterPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="AccessRequestRegisterPage.NextCursor"/>
    public string? NextCursor => Body.NextCursor;
}
