// this file is @generated

import {
  type CreateEgressListRequest,
  CreateEgressListRequestSerializer,
} from "../models/createEgressListRequest.js";
import { type EgressListDto, EgressListDtoSerializer } from "../models/egressListDto.js";
import {
  type EgressListImpactResponse,
  EgressListImpactResponseSerializer,
} from "../models/egressListImpactResponse.js";
import {
  type UpdateEgressListRequest,
  UpdateEgressListRequestSerializer,
} from "../models/updateEgressListRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { EgressListsItems } from "./egressListsItems.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The egress lists operations, reached through the client's `egress.lists`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class EgressLists {
  private _items?: EgressListsItems;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The items operations. */
  public get items(): EgressListsItems {
    this._items ??= new EgressListsItems(this.requestCtx);
    return this._items;
  }

  /**
   * The environment's egress lists, each with its items' status and who
   * attaches it.
   */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EgressListDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          EgressListDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Create an egress list. Each item is proposed until the organization's
   * list holds it; with `accept: true` a reviewer accepts what the platform
   * offers in the same step.
   */
  public create(
    organizationId: string,
    harborId: string,
    createEgressListRequest: CreateEgressListRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EgressListDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(CreateEgressListRequestSerializer.serialize(createEgressListRequest));
    return request.send(this.requestCtx, EgressListDtoSerializer.parse, requestOptions);
  }

  /** One egress list. */
  public retrieve(
    organizationId: string,
    harborId: string,
    listName: string,
    requestOptions?: RequestOptions
  ): APIPromise<EgressListDto> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("list_name", listName);
    return request.send(this.requestCtx, EgressListDtoSerializer.parse, requestOptions);
  }

  /**
   * Replace a list's items and texts. An edited item is a new item: a refusal of the old one no
   * longer applies, and it is proposed again.
   */
  public update(
    organizationId: string,
    harborId: string,
    listName: string,
    updateEgressListRequest: UpdateEgressListRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EgressListDto> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("list_name", listName);
    request.setBody(UpdateEgressListRequestSerializer.serialize(updateEgressListRequest));
    return request.send(this.requestCtx, EgressListDtoSerializer.parse, requestOptions);
  }

  /** Delete a list nothing attaches. */
  public delete(
    organizationId: string,
    harborId: string,
    listName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("list_name", listName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** What saving the list touches: every resource that attaches it. */
  public retrieveImpact(
    organizationId: string,
    harborId: string,
    listName: string,
    requestOptions?: RequestOptions
  ): APIPromise<EgressListImpactResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/impact"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("list_name", listName);
    return request.send(
      this.requestCtx,
      EgressListImpactResponseSerializer.parse,
      requestOptions
    );
  }
}
