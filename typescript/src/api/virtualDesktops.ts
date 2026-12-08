// this file is @generated

import {
  type ListMyVirtualDesktopsResponse,
  ListMyVirtualDesktopsResponseSerializer,
} from "../models/listMyVirtualDesktopsResponse.js";
import {
  type OpenVirtualDesktopSessionResponse,
  OpenVirtualDesktopSessionResponseSerializer,
} from "../models/openVirtualDesktopSessionResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The virtual desktops operations, reached through the client's `virtualDesktops`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class VirtualDesktops {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The virtual desktops the caller owns in one environment, with whether each
   * can be opened now.
   */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ListMyVirtualDesktopsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-desktops"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      ListMyVirtualDesktopsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Opens a session on the caller's own desktop.
   *
   * Every check runs first (README 1.8). The session is written and its
   * `Authorized` audit row acknowledged before the 60-second token is signed;
   * the response carries the one-session guest password and is never cached.
   */
  public createOrganizationVirtualMachineDesktopSession(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OpenVirtualDesktopSessionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop-sessions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      OpenVirtualDesktopSessionResponseSerializer.parse,
      requestOptions
    );
  }
}
