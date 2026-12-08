// this file is @generated

import {
  type ApplyManifestsRequest,
  ApplyManifestsRequestSerializer,
} from "../models/applyManifestsRequest.js";
import {
  type ApplyManifestsResponse,
  ApplyManifestsResponseSerializer,
} from "../models/applyManifestsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `apply`. */
export interface ManifestsApplyOptions {
  /** Plan and validate, create nothing. */
  dryRun?: boolean | undefined;
}

/**
 * The manifests operations, reached through the client's `manifests`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Manifests {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply`. */
  public apply(
    organizationId: string,
    harborId: string,
    applyManifestsRequest: ApplyManifestsRequest,
    options?: ManifestsApplyOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ApplyManifestsResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("dry_run", options?.dryRun);
    request.setBody(ApplyManifestsRequestSerializer.serialize(applyManifestsRequest));
    return request.send(
      this.requestCtx,
      ApplyManifestsResponseSerializer.parse,
      requestOptions
    );
  }
}
