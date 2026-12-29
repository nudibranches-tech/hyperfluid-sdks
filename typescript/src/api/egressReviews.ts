// this file is @generated

import {
  type AcceptEgressItemRequest,
  AcceptEgressItemRequestSerializer,
} from "../models/acceptEgressItemRequest.js";
import { type EgressItemDto, EgressItemDtoSerializer } from "../models/egressItemDto.js";
import {
  type EgressReviewItemDto,
  EgressReviewItemDtoSerializer,
} from "../models/egressReviewItemDto.js";
import {
  type EscalateEgressItemRequest,
  EscalateEgressItemRequestSerializer,
} from "../models/escalateEgressItemRequest.js";
import {
  type RefuseEgressItemRequest,
  RefuseEgressItemRequestSerializer,
} from "../models/refuseEgressItemRequest.js";
import type { ReviewStatusFilterDto } from "../models/reviewStatusFilterDto.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface EgressReviewsListOptions {
  /** Default `proposed`. */
  status?: ReviewStatusFilterDto | undefined;
}

/**
 * The egress reviews operations, reached through the client's `egress.reviews`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class EgressReviews {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The items of the organization's environments in a review state
   * (`proposed` by default: waiting for the organization's reviewers).
   */
  public list(
    organizationId: string,
    options?: EgressReviewsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EgressReviewItemDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/egress/reviews"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("status", options?.status);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          EgressReviewItemDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Accept an item the platform offers: an entry is appended to the
   * organization's list (the item's rule, or with `as_reference` the
   * platform rule that covers it), and the decision recorded.
   */
  public accept(
    organizationId: string,
    harborId: string,
    listName: string,
    itemKey: string,
    acceptEgressItemRequest: AcceptEgressItemRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EgressItemDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/accept"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("list_name", listName);
    request.setPathParam("item_key", itemKey);
    request.setBody(AcceptEgressItemRequestSerializer.serialize(acceptEgressItemRequest));
    return request.send(this.requestCtx, EgressItemDtoSerializer.parse, requestOptions);
  }

  /** Escalate an item the platform does not offer to the cockpit. */
  public escalate(
    organizationId: string,
    harborId: string,
    listName: string,
    itemKey: string,
    escalateEgressItemRequest: EscalateEgressItemRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EgressItemDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/escalate"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("list_name", listName);
    request.setPathParam("item_key", itemKey);
    request.setBody(
      EscalateEgressItemRequestSerializer.serialize(escalateEgressItemRequest)
    );
    return request.send(this.requestCtx, EgressItemDtoSerializer.parse, requestOptions);
  }

  /** Refuse an item, with a comment the list's managers read. */
  public refuse(
    organizationId: string,
    harborId: string,
    listName: string,
    itemKey: string,
    refuseEgressItemRequest: RefuseEgressItemRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EgressItemDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/refuse"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("list_name", listName);
    request.setPathParam("item_key", itemKey);
    request.setBody(RefuseEgressItemRequestSerializer.serialize(refuseEgressItemRequest));
    return request.send(this.requestCtx, EgressItemDtoSerializer.parse, requestOptions);
  }
}
