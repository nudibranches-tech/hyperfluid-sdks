// this file is @generated

import {
  type AccessRequestListResponse,
  AccessRequestListResponseSerializer,
} from "../models/accessRequestListResponse.js";
import {
  type AccessRequestResponse,
  AccessRequestResponseSerializer,
} from "../models/accessRequestResponse.js";
import {
  type CreateAccessRequestBody,
  CreateAccessRequestBodySerializer,
} from "../models/createAccessRequestBody.js";
import {
  type DecideAccessRequestBody,
  DecideAccessRequestBodySerializer,
} from "../models/decideAccessRequestBody.js";
import {
  type RejectAccessRequestBody,
  RejectAccessRequestBodySerializer,
} from "../models/rejectAccessRequestBody.js";
import type { RequestState } from "../models/requestState.js";
import type { APIPromise } from "../apiPromise.js";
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

/** The access requests requests operations, reached through the client's `accessRequests.requests`. */
export class AccessRequestsRequests {
  /** @internal */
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
   * Visible to its requester, to a member who could decide it and to a member who
   * approved it; anyone else gets 404.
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

  /** Withdraws a request. Only its requester can, and only before it is approved. */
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

  /** Rejects a request, or an approved one whose application failed. */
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
