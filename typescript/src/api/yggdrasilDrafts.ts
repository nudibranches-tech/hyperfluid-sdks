// this file is @generated

import {
  type ProductDraftSummary,
  ProductDraftSummarySerializer,
} from "../models/productDraftSummary.js";
import {
  type SaveProductDraftRequest,
  SaveProductDraftRequestSerializer,
} from "../models/saveProductDraftRequest.js";
import {
  type SavedProductDraft,
  SavedProductDraftSerializer,
} from "../models/savedProductDraft.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil drafts operations, reached through the client's `yggdrasil.drafts`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilDrafts {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The caller's New products in progress in this catalog ("My apps"), newest saved first. A draft
   * an app was created from is not listed: the app is.
   */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ProductDraftSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/drafts"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ProductDraftSummarySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** Starts a New product ("What do you need?"): a draft of the caller's, with its own id. */
  public create(
    organizationId: string,
    harborId: string,
    saveProductDraftRequest: SaveProductDraftRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SavedProductDraft> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/drafts"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(SaveProductDraftRequestSerializer.serialize(saveProductDraftRequest));
    return request.send(
      this.requestCtx,
      SavedProductDraftSerializer.parse,
      requestOptions
    );
  }

  /**
   * One of the caller's New products. A draft an app was created from is answered too, with the
   * app (`product_id`): its pages send on to the app's.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    draftId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SavedProductDraft> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/drafts/{draft_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("draft_id", draftId, "simple", false);
    return request.send(
      this.requestCtx,
      SavedProductDraftSerializer.parse,
      requestOptions
    );
  }

  /** Saves one of the caller's New products in progress as it stands. */
  public update(
    organizationId: string,
    harborId: string,
    draftId: string,
    saveProductDraftRequest: SaveProductDraftRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SavedProductDraft> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/drafts/{draft_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("draft_id", draftId, "simple", false);
    request.setBody(SaveProductDraftRequestSerializer.serialize(saveProductDraftRequest));
    return request.send(
      this.requestCtx,
      SavedProductDraftSerializer.parse,
      requestOptions
    );
  }

  /**
   * Drops one of the caller's New products in progress (they left it). A draft an app was created
   * from stays.
   */
  public delete(
    organizationId: string,
    harborId: string,
    draftId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/drafts/{draft_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("draft_id", draftId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
