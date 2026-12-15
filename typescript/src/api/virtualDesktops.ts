// this file is @generated

import {
  type ListMyVirtualDesktopsResponse,
  ListMyVirtualDesktopsResponseSerializer,
} from "../models/listMyVirtualDesktopsResponse.js";
import {
  type OpenVirtualDesktopBluewarpSessionBody,
  OpenVirtualDesktopBluewarpSessionBodySerializer,
} from "../models/openVirtualDesktopBluewarpSessionBody.js";
import {
  type OpenVirtualDesktopBluewarpSessionResponse,
  OpenVirtualDesktopBluewarpSessionResponseSerializer,
} from "../models/openVirtualDesktopBluewarpSessionResponse.js";
import {
  type OpenVirtualDesktopSessionResponse,
  OpenVirtualDesktopSessionResponseSerializer,
} from "../models/openVirtualDesktopSessionResponse.js";
import {
  type RenewVirtualDesktopBluewarpSessionResponse,
  RenewVirtualDesktopBluewarpSessionResponseSerializer,
} from "../models/renewVirtualDesktopBluewarpSessionResponse.js";
import {
  type SetVirtualDesktopTransportBody,
  SetVirtualDesktopTransportBodySerializer,
} from "../models/setVirtualDesktopTransportBody.js";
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
   * Opens a Bluewarp session on the caller's own desktop.
   *
   * Every check runs first, in the RDP mint's order with the transport steps
   * (build contract 1.9). The session is written and its `Authorized` audit
   * row acknowledged, the relay ticket registered, and only then the
   * 60-second token signed. The token is bound to the key whose thumbprint the
   * body names and is verified by the desktop's host; there is no username and
   * no password. Never cached.
   */
  public createOrganizationVirtualMachineBluewarpSession(
    organizationId: string,
    instanceId: string,
    openVirtualDesktopBluewarpSessionBody: OpenVirtualDesktopBluewarpSessionBody,
    requestOptions?: RequestOptions
  ): APIPromise<OpenVirtualDesktopBluewarpSessionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      OpenVirtualDesktopBluewarpSessionBodySerializer.serialize(
        openVirtualDesktopBluewarpSessionBody
      )
    );
    return request.send(
      this.requestCtx,
      OpenVirtualDesktopBluewarpSessionResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Renews the caller's running Bluewarp session.
   *
   * Re-runs the mint's checks (membership and permission by the route's
   * guards; feature, desktop, owner, transport, recording, quarantine here) and
   * signs a token with the same session, key, hard end and host, whose grants
   * can only narrow. A refusal answers its code and the host then ends the
   * session when its lease runs out. Never cached.
   */
  public renewOrganizationVirtualMachineBluewarpSession(
    organizationId: string,
    instanceId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RenewVirtualDesktopBluewarpSessionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions/{session_id}/renew"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      RenewVirtualDesktopBluewarpSessionResponseSerializer.parse,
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

  /**
   * Sets or removes a desktop's transport override.
   *
   * The desktop's owner, or anyone holding `virtual_machine:desktop_break_glass`
   * on it with a `reason`. The override must name a transport the rules allow;
   * `null` removes it. Audited (`virtual_desktop_transport`) before the write.
   * A running desktop is restarted by the operator to apply it: the same
   * conditional write sets a fresh `spec.restartRequest` (the caller does not
   * restart it). A stopped desktop moves at its next start; meanwhile the
   * change is reported as `pending`.
   */
  public updateOrganizationVirtualMachineDesktopTransport(
    organizationId: string,
    instanceId: string,
    setVirtualDesktopTransportBody: SetVirtualDesktopTransportBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop-transport"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      SetVirtualDesktopTransportBodySerializer.serialize(setVirtualDesktopTransportBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
