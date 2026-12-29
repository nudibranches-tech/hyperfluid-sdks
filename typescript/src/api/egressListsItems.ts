// this file is @generated

import {
  type AddEgressItemRequest,
  AddEgressItemRequestSerializer,
} from "../models/addEgressItemRequest.js";
import { type EgressItemDto, EgressItemDtoSerializer } from "../models/egressItemDto.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The egress lists items operations, reached through the client's `egress.lists.items`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class EgressListsItems {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Add one item to a list ("Add to a list" from a dropped flow): one
   * destination with exactly one port entry. Another port of a destination
   * already in the list is another item; an item the list holds is left as is.
   */
  public create(
    organizationId: string,
    harborId: string,
    listName: string,
    addEgressItemRequest: AddEgressItemRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EgressItemDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("list_name", listName);
    request.setBody(AddEgressItemRequestSerializer.serialize(addEgressItemRequest));
    return request.send(this.requestCtx, EgressItemDtoSerializer.parse, requestOptions);
  }

  /** Remove one destination from a list. */
  public delete(
    organizationId: string,
    harborId: string,
    listName: string,
    itemKey: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/lists/{list_name}/items/{item_key}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("list_name", listName);
    request.setPathParam("item_key", itemKey);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
