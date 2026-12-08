// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The code sessions by name operations, reached through the client's `code.sessions.byName`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CodeSessionsByName {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}`. */
  public delete(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}/retry`. */
  public retry(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/by-name/{name}/retry"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
