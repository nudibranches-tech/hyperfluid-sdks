// this file is @generated

import {
  type AuthorizePreviewResponse,
  AuthorizePreviewResponseSerializer,
} from "../models/authorizePreviewResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations preview proxy operations, reached through the client's `devWorkstationsPreviewProxy`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsPreviewProxy {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/dev/workstations/{id}/preview-authorize/{port}`. */
  public authorizePreview(
    id: string,
    port: number,
    requestOptions?: RequestOptions
  ): APIPromise<AuthorizePreviewResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/preview-authorize/{port}"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setStyledPathParam("port", port, "simple", false);
    return request.send(
      this.requestCtx,
      AuthorizePreviewResponseSerializer.parse,
      requestOptions
    );
  }
}
