// this file is @generated

import {
  type PermissionPolicyView,
  PermissionPolicyViewSerializer,
} from "../models/permissionPolicyView.js";
import {
  type UpdatePermissionPolicyRequest,
  UpdatePermissionPolicyRequestSerializer,
} from "../models/updatePermissionPolicyRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations agent chat permission policy operations, reached through the client's `devWorkstationsAgentChat.permissionPolicy`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsAgentChatPermissionPolicy {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/agent/permission-policy`. */
  public retrieve(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<PermissionPolicyView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/permission-policy"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      PermissionPolicyViewSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/dev/workstations/{id}/agent/permission-policy`. */
  public update(
    id: string,
    updatePermissionPolicyRequest: UpdatePermissionPolicyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<PermissionPolicyView> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/dev/workstations/{id}/agent/permission-policy"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      UpdatePermissionPolicyRequestSerializer.serialize(updatePermissionPolicyRequest)
    );
    return request.send(
      this.requestCtx,
      PermissionPolicyViewSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/agent/permission-policy/reset-session`. */
  public resetSession(id: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/permission-policy/reset-session"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
