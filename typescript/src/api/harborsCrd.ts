// this file is @generated

import {
  type CreateHarborCrdRequestBody,
  CreateHarborCrdRequestBodySerializer,
} from "../models/createHarborCrdRequestBody.js";
import { type Harbor, HarborSerializer } from "../models/harbor.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The harbors crd operations, reached through the client's `harbors.crd`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class HarborsCrd {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/harbors/crd`. */
  public create(
    organizationId: string,
    createHarborCrdRequestBody: CreateHarborCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Harbor> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateHarborCrdRequestBodySerializer.serialize(createHarborCrdRequestBody)
    );
    return request.send(this.requestCtx, HarborSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}`. */
  public delete(
    organizationId: string,
    harborSlug: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("harbor_slug", harborSlug);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
