// this file is @generated

import {
  type AccessExplanation,
  AccessExplanationSerializer,
} from "../models/accessExplanation.js";
import {
  type AccessRequestImpact,
  AccessRequestImpactSerializer,
} from "../models/accessRequestImpact.js";
import {
  type AccessRequestListResponse,
  AccessRequestListResponseSerializer,
} from "../models/accessRequestListResponse.js";
import {
  type AccessRequestPreview,
  AccessRequestPreviewSerializer,
} from "../models/accessRequestPreview.js";
import type { AccessRequestRegisterItem } from "../models/accessRequestRegisterItem.js";
import {
  type AccessRequestRegisterPage,
  AccessRequestRegisterPageSerializer,
} from "../models/accessRequestRegisterPage.js";
import {
  type AccessRequestResponse,
  AccessRequestResponseSerializer,
} from "../models/accessRequestResponse.js";
import {
  type AccessRequestSummary,
  AccessRequestSummarySerializer,
} from "../models/accessRequestSummary.js";
import {
  type CreateAccessRequestBody,
  CreateAccessRequestBodySerializer,
} from "../models/createAccessRequestBody.js";
import {
  type DecideAccessRequestBody,
  DecideAccessRequestBodySerializer,
} from "../models/decideAccessRequestBody.js";
import {
  type ExplainAccessBody,
  ExplainAccessBodySerializer,
} from "../models/explainAccessBody.js";
import {
  type NarrowAccessRequestBody,
  NarrowAccessRequestBodySerializer,
} from "../models/narrowAccessRequestBody.js";
import type { RegisterRoute } from "../models/registerRoute.js";
import {
  type RejectAccessRequestBody,
  RejectAccessRequestBodySerializer,
} from "../models/rejectAccessRequestBody.js";
import {
  type RenewAccessRequestBody,
  RenewAccessRequestBodySerializer,
} from "../models/renewAccessRequestBody.js";
import type { RequestKind } from "../models/requestKind.js";
import type { RequestState } from "../models/requestState.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listMine`. */
export interface AccessRequestsRequestsListMineOptions {
  /** Only the requests in this state. */
  state?: RequestState | undefined;
}

/** The query and header parameters of `listRegister`. */
export interface AccessRequestsRequestsListRegisterOptions {
  /** The `next_cursor` of the previous page. */
  cursor?: string | undefined;
  /** Entries per page: 50 by default, 100 at most. */
  limit?: number | undefined;
  /** Entries created at or after this time. */
  from?: Date | undefined;
  /** Entries created at or before this time. */
  to?: Date | undefined;
  /** Only requests of this kind; leaves out the direct changes. */
  kind?: RequestKind | undefined;
  /** Only requests in this state; leaves out the direct changes. */
  state?: RequestState | undefined;
  /** Only requests, or only the changes made outside a request. */
  route?: RegisterRoute | undefined;
}

/**
 * The access requests requests operations, reached through the client's `accessRequests.requests`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AccessRequestsRequests {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Opens an access request.
   *
   * A request for a permission or a role, optionally limited in scope and in
   * time, for a product, for a higher limit, or for a change of an approval
   * rule. A product or a limit is endorsed by the organization's admins, then
   * decided by the platform team. The caller can only ask for themselves. When an equal request is already open it is returned instead,
   * with `folded` set and status 200. A request nobody could approve is refused
   * at once (`NOT_ENOUGH_APPROVERS`) instead of being left to expire.
   */
  public create(
    organizationId: string,
    createAccessRequestBody: CreateAccessRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateAccessRequestBodySerializer.serialize(createAccessRequestBody));
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Whether you may do each of up to 50 things, and why not.
   *
   * For each `(action, resource)`: the answer of the authorization engine for
   * you (`allowed`, and `reason`: no grant, an explicit deny, a guardrail, or
   * the engine unavailable), the roles you hold there, the role tier the
   * permission belongs to, whether asking for it is possible, how many members
   * could approve (0, 1, 2, or 3 for "3 or more"; absent on an environment you
   * cannot read, whether or not it exists), and your own open request for it.
   * It reports and never grants, and is not audited. Each item counts against
   * 100 checks a minute per member, across all replicas.
   */
  public explain(
    organizationId: string,
    explainAccessBody: ExplainAccessBody,
    requestOptions?: RequestOptions
  ): APIPromise<AccessExplanation[]> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/explain"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(ExplainAccessBodySerializer.serialize(explainAccessBody));
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AccessExplanationSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** The requests the caller opened. */
  public listMine(
    organizationId: string,
    options?: AccessRequestsRequestsListMineOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestListResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/requests/mine"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("state", options?.state);
    return request.send(
      this.requestCtx,
      AccessRequestListResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * What opening a request would do, without opening it.
   *
   * Runs the same plan as the creation, so the answer is the one creating the
   * request would give: how many approvers it needs, how many members could
   * approve it (0, 1, 2 or 3 for "3 or more", counted at the chip duration at or
   * above the one asked), what the keys risk, what you already hold. For an
   * environment you cannot read the answer is the same whether or not it exists:
   * only what depends on the request and the organization's rule is returned.
   * A duration above the organization's maximum or a request with no end the
   * organization does not allow is `refused` (`DURATION_ABOVE_ORG_MAX`,
   * `PERMANENT_NOT_ALLOWED`), as `create` refuses it with a 422.
   * At most 30 per minute per member, across all replicas.
   */
  public preview(
    organizationId: string,
    createAccessRequestBody: CreateAccessRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestPreview> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/preview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateAccessRequestBodySerializer.serialize(createAccessRequestBody));
    return request.send(
      this.requestCtx,
      AccessRequestPreviewSerializer.parse,
      requestOptions
    );
  }

  /**
   * The register of access evidence: every request and every change of access
   * made outside one, newest first.
   *
   * For a holder of `request:audit`, who can read and change nothing else
   * through it. An entry keeps the name and address of the people it names as
   * they were when they acted, and the organization's name, so it survives the
   * deletion of a member or of the organization. `kind` and `state` belong to
   * requests: asking for one leaves out the direct changes. Pages are keyed on
   * `(created_at, id)`: pass `next_cursor` as `cursor`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listRegister(
    organizationId: string,
    options?: AccessRequestsRequestsListRegisterOptions,
    requestOptions?: RequestOptions
  ): PagePromise<AccessRequestRegisterPage, AccessRequestRegisterItem> {
    return new PagePromise<AccessRequestRegisterPage, AccessRequestRegisterItem>(
      {
        style: "cursor",
        items: (page) => page.items,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#listRegister(
            organizationId,
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #listRegister(
    organizationId: string,
    options?: AccessRequestsRequestsListRegisterOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestRegisterPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/requests/register"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("cursor", options?.cursor);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("kind", options?.kind);
    request.setQueryParam("state", options?.state);
    request.setQueryParam("route", options?.route);
    return request.send(
      this.requestCtx,
      AccessRequestRegisterPageSerializer.parse,
      requestOptions
    );
  }

  /**
   * What the top-bar button of the caller shows: how many requests wait on them,
   * how many are sensitive or close within 48 hours, how many wait on someone with
   * more access, their own open requests and the access of theirs that ends soon.
   *
   * Counts only: nothing here names a requester, a reason or an approver.
   * Other people's requests are counted only while `request:read` is not denied
   * to the caller; their own are always. `to_review_hidden_need_owner` counts
   * the open requests on a scope the caller can grant on that they are not
   * eligible to decide, so the console can say that an owner has to.
   */
  public retrieveSummary(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestSummary> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/requests/summary"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      AccessRequestSummarySerializer.parse,
      requestOptions
    );
  }

  /**
   * The open requests the caller could decide.
   *
   * Filtered by eligibility: only the requests whose grant the caller holds
   * themselves, and never their own.
   */
  public listToReview(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestListResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/requests/to-review"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      AccessRequestListResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * One request, with its approvals.
   *
   * Visible to its requester whatever their roles; to a member who could decide it
   * and to a member who approved it, provided `request:read` is not denied to them;
   * anyone else gets 404.
   */
  public retrieve(
    organizationId: string,
    requestId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/requests/{request_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Approves a request.
   *
   * The caller must hold everything the request would grant (`NOT_ELIGIBLE_APPROVER`
   * otherwise) and cannot be the requester (`SELF_APPROVAL`). Each approver counts
   * once (`ALREADY_APPROVED`). Once the number of approvers the rule asks for is
   * reached, the request is applied within seconds.
   *
   * A decision needs a recent login (`STEP_UP_REQUIRED` when the token's
   * `auth_time` is older than the window the impact states) and, for a request
   * for access, the `impact_hash` of the impact the caller read (`IMPACT_CHANGED`
   * when it is stale).
   */
  public approve(
    organizationId: string,
    requestId: string,
    decideAccessRequestBody: DecideAccessRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/approve"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    request.setBody(DecideAccessRequestBodySerializer.serialize(decideAccessRequestBody));
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Withdraws a request. Only its requester can, and only before it is approved,
   * whatever roles they hold.
   */
  public cancel(
    organizationId: string,
    requestId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/cancel"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * What approving a request would do, and what a decider needs to know.
   *
   * Visible like the request itself: to its requester, and to a member who
   * approved it or could decide it while `request:read` is not denied to them;
   * anyone else, and a request that does not exist, get the same 404. It
   * states the grant or binding approving would write (new, lengthened, made
   * permanent, already held, or refused because the slot is held at another
   * resource pin), the keys it confers with their risk tags, and the rule it
   * falls under now. The panels that help to decide (what the requester holds,
   * who already holds the access, why you may decide, how the requester and you
   * approved each other) are present only for a member who could decide the
   * request, and the names of the holders also need `grant:read` on the scope.
   * For a requester whose environment they cannot read, the answer is the same
   * whether or not it exists: the environment and the number of other approvers
   * are absent. Only a request for access has an impact (400 otherwise).
   */
  public retrieveImpact(
    organizationId: string,
    requestId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestImpact> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/impact"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    return request.send(
      this.requestCtx,
      AccessRequestImpactSerializer.parse,
      requestOptions
    );
  }

  /**
   * Approves a request for less than was asked.
   *
   * The value is checked against what the request says now: the same permission
   * or role, or a key the role gives at that scope; the same scope or deeper; the
   * same resource type or one beneath it, never dropped; the resource it was
   * pinned to; no longer than asked, and never without the end that was asked
   * (`NARROWING_NOT_SUBSET`). A value equal to what was asked is refused
   * (`NOTHING_TO_NARROW`). The caller must hold what the narrower value would
   * grant and cannot be the requester. Every approval already given stops counting
   * (it stays in the record, `invalidated_approvals`) and the caller's is the
   * first for the narrower value; the class and the number of approvers never go
   * down. What is applied is the narrower value; the asked one stays in
   * `asked_payload`.
   */
  public narrow(
    organizationId: string,
    requestId: string,
    narrowAccessRequestBody: NarrowAccessRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/narrow"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    request.setBody(NarrowAccessRequestBodySerializer.serialize(narrowAccessRequestBody));
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Rejects a request, or an approved one whose application failed. A
   * `suggestion` proposes what the approver would approve instead; it only
   * pre-fills the requester's next ask.
   */
  public reject(
    organizationId: string,
    requestId: string,
    rejectAccessRequestBody: RejectAccessRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/reject"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    request.setBody(RejectAccessRequestBodySerializer.serialize(rejectAccessRequestBody));
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Gives back the access a request wrote.
   *
   * In one step the renewals of this request that are still open or approved are
   * cancelled, so an approved renewal cannot bring the access back, and what the
   * request and its renewals wrote is undone: when an earlier writer outside the
   * chain (a direct grant, another request) still holds the access its end comes
   * back, otherwise the grant is deleted. Giving back twice answers
   * `NOT_RELINQUISHABLE`. Only the member's own applied request for access.
   */
  public relinquish(
    organizationId: string,
    requestId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/relinquish"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Reminds the approvers of your open request.
   *
   * Sends the approvers who have not decided the same notice they got when it was
   * opened. Allowed a day after the request was opened and a day after each
   * reminder, and for at most 5 reminders a day across your requests; `429
   * REMIND_TOO_SOON` otherwise, with `available_at` in the message. Only while the
   * request waits on the organization's approvers.
   */
  public remind(
    organizationId: string,
    requestId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/remind"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Asks for a request's access again, for a new duration.
   *
   * Opens a new request for the same access, linked to this one by
   * `parent_request_id`: it is checked like any ask (the open and per-hour
   * limits, the organization's duration rule) and by the slot's extension cap,
   * 3 extensions or 720 hours of temporary access in 90 days. Nothing approved on
   * this request carries over, and the current end stays until the renewal is
   * approved and applied. Only for the member's own applied request for access.
   */
  public renew(
    organizationId: string,
    requestId: string,
    renewAccessRequestBody: RenewAccessRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/renew"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    request.setBody(RenewAccessRequestBodySerializer.serialize(renewAccessRequestBody));
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Replaces one of your open requests with a new one.
   *
   * For a request whose terms were wrong (another scope, a shorter duration, a
   * better reason): the new request is checked exactly like a new ask (the open
   * and per-hour limits apply, the old request counts as one of the open ones
   * until it closes) and takes its place in one step. The old request closes as
   * cancelled with `superseded_by` pointing at the new one; nothing approved on it
   * carries over, and the approvers who had acted are told. If the new request
   * cannot be opened, the old one stays open.
   */
  public replace(
    organizationId: string,
    requestId: string,
    createAccessRequestBody: CreateAccessRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/replace"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    request.setBody(CreateAccessRequestBodySerializer.serialize(createAccessRequestBody));
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /** Queues an approved request whose application failed to be applied again. */
  public retry(
    organizationId: string,
    requestId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AccessRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/requests/{request_id}/retry"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("request_id", requestId, "simple", false);
    return request.send(
      this.requestCtx,
      AccessRequestResponseSerializer.parse,
      requestOptions
    );
  }
}
