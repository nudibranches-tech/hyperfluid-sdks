// this file is @generated

import {
  type PreviewPortsResponse,
  PreviewPortsResponseSerializer,
} from "../models/previewPortsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations preview ports operations, reached through the client's `devWorkstationsPreviewPorts`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsPreviewPorts {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/ports`. */
  public listDevWorkstationPorts(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<PreviewPortsResponse> {
    const request = new HyperfluidRequest("GET", "/api/dev/workstations/{id}/ports");

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      PreviewPortsResponseSerializer.parse,
      requestOptions
    );
  }
}
