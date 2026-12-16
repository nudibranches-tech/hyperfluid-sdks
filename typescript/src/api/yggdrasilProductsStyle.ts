// this file is @generated

import { type ApplyStyle, ApplyStyleSerializer } from "../models/applyStyle.js";
import { type ProductStyle, ProductStyleSerializer } from "../models/productStyle.js";
import { type StyleApplied, StyleAppliedSerializer } from "../models/styleApplied.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil products style operations, reached through the client's `yggdrasil.products.style`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilProductsStyle {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Where a product stands against the catalog Style: the version on its `main` (byte for byte),
   * whether `theme.css` was edited by hand, the newest version, its design system and the open Apply
   * Change.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ProductStyle> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(this.requestCtx, ProductStyleSerializer.parse, requestOptions);
  }

  /**
   * Apply a published version of the catalog Style to a product: one Change that writes
   * `web/app/static/ui/theme.css` (and moves a product on Yggdrasil UI 1.0 to 1.1), with its Build
   * queued. A person only, with no model needed. 201 for a new Change, 200 for the open one of that
   * version.
   */
  public apply(
    organizationId: string,
    harborId: string,
    productId: string,
    applyStyle: ApplyStyle,
    requestOptions?: RequestOptions
  ): APIPromise<StyleApplied> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style/apply"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(ApplyStyleSerializer.serialize(applyStyle));
    return request.send(this.requestCtx, StyleAppliedSerializer.parse, requestOptions);
  }
}
