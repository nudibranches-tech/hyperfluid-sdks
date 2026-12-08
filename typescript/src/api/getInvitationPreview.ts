// this file is @generated

import {
  type InvitationPreview,
  InvitationPreviewSerializer,
} from "../models/invitationPreview.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The get invitation preview operations, reached through the client's `getInvitationPreview`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class GetInvitationPreview {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/invitations/{token}/preview`. */
  public previewInvitation(
    token: string,
    requestOptions?: RequestOptions
  ): APIPromise<InvitationPreview> {
    const request = new HyperfluidRequest("GET", "/api/v1/invitations/{token}/preview");

    request.setPathParam("token", token);
    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      InvitationPreviewSerializer.parse,
      requestOptions
    );
  }
}
