// this file is @generated

import {
  type PendingPermission,
  PendingPermissionSerializer,
} from "../models/pendingPermission.js";
import {
  type PermissionReplyRequest,
  PermissionReplyRequestSerializer,
} from "../models/permissionReplyRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The code sessions permissions operations, reached through the client's `code.sessions.permissions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CodeSessionsPermissions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions`. */
  public list(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PendingPermission[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          PendingPermissionSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply`. */
  public reply(
    organizationId: string,
    harborId: string,
    sessionId: string,
    rid: string,
    permissionReplyRequest: PermissionReplyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setPathParam("rid", rid);
    request.setBody(PermissionReplyRequestSerializer.serialize(permissionReplyRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
