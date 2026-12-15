// this file is @generated

import { type DesignUpgrade, DesignUpgradeSerializer } from "../models/designUpgrade.js";
import {
  type DesignUpgradeRequest,
  DesignUpgradeRequestSerializer,
} from "../models/designUpgradeRequest.js";
import { type DesignView, DesignViewSerializer } from "../models/designView.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieve`. */
export interface YggdrasilProductsDesignRetrieveOptions {
  /** A recorded Spec version of `main`. */
  version?: number | undefined;
  /**
   * A release; wins over `version`. Neither: the release in Production, else on Staging, else
   * the head of `main`.
   */
  release?: string | undefined;
}

/**
 * The yggdrasil products design operations, reached through the client's `yggdrasil.products.design`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilProductsDesign {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The Screens of a product at a release or a Spec version: each state with its renders from the
   * Build of that commit, its test and its findings; the components seen; the design system and the
   * template; the checks. Renders are linked, never generated on read.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    productId: string,
    options?: YggdrasilProductsDesignRetrieveOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DesignView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setQueryParam("version", options?.version);
    request.setQueryParam("release", options?.release);
    return request.send(this.requestCtx, DesignViewSerializer.parse, requestOptions);
  }

  /**
   * "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or the
   * template) to the version the platform offers, run by the Builder.
   */
  public upgrade(
    organizationId: string,
    harborId: string,
    productId: string,
    designUpgradeRequest: DesignUpgradeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DesignUpgrade> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design/upgrade"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(DesignUpgradeRequestSerializer.serialize(designUpgradeRequest));
    return request.send(this.requestCtx, DesignUpgradeSerializer.parse, requestOptions);
  }
}
