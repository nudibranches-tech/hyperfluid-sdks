// this file is @generated

import {
  type CreateReleaseRequest,
  CreateReleaseRequestSerializer,
} from "../models/createReleaseRequest.js";
import {
  type ReleaseSummary,
  ReleaseSummarySerializer,
} from "../models/releaseSummary.js";
import { type ReleaseView, ReleaseViewSerializer } from "../models/releaseView.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil products releases operations, reached through the client's `yggdrasil.products.releases`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilProductsReleases {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The releases of a product, the newest first, each with its stage. */
  public list(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ReleaseSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/releases"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ReleaseSummarySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Cut a release of `main` up to a commit of it (default: its head): every applied Change not yet
   * released, the Build of that commit (reused when one stands for it), its notes drafted from the
   * Spec deltas. It supersedes a release not yet in Production, and lists the commits no Change
   * carried. The job finishes it once its Build is green and tags the commit `<slug>/r<N>`.
   */
  public create(
    organizationId: string,
    harborId: string,
    productId: string,
    createReleaseRequest: CreateReleaseRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ReleaseView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/releases"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(CreateReleaseRequestSerializer.serialize(createReleaseRequest));
    return request.send(this.requestCtx, ReleaseViewSerializer.parse, requestOptions);
  }
}
