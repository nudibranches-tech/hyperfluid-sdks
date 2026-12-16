// this file is @generated

import { type StyleVersion, StyleVersionSerializer } from "../models/styleVersion.js";
import {
  type StyleVersionSummary,
  StyleVersionSummarySerializer,
} from "../models/styleVersionSummary.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil style versions operations, reached through the client's `yggdrasil.style.versions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilStyleVersions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The published versions, newest first. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<StyleVersionSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/versions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          StyleVersionSummarySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** One published version, with its values and its contrast report. */
  public retrieve(
    organizationId: string,
    harborId: string,
    version: number,
    requestOptions?: RequestOptions
  ): APIPromise<StyleVersion> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/versions/{version}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("version", version, "simple", false);
    return request.send(this.requestCtx, StyleVersionSerializer.parse, requestOptions);
  }

  /**
   * Delete a version nobody needs. A catalog admin only; never the latest version, nor one that was
   * applied to a product.
   */
  public delete(
    organizationId: string,
    harborId: string,
    version: number,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/versions/{version}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("version", version, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
