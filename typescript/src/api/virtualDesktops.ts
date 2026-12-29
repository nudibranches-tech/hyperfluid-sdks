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
  type OptOutOfDesktopChannelsBody,
  OptOutOfDesktopChannelsBodySerializer,
} from "../models/optOutOfDesktopChannelsBody.js";
import {
  type RenewVirtualDesktopBluewarpSessionResponse,
  RenewVirtualDesktopBluewarpSessionResponseSerializer,
} from "../models/renewVirtualDesktopBluewarpSessionResponse.js";
import {
  type VirtualMachineDesktopResponse,
  VirtualMachineDesktopResponseSerializer,
} from "../models/virtualMachineDesktopResponse.js";
import { VirtualDesktopsChannelRules } from "./virtualDesktopsChannelRules.js";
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
  private _channelRules?: VirtualDesktopsChannelRules;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The channel rules operations. */
  public get channelRules(): VirtualDesktopsChannelRules {
    this._channelRules ??= new VirtualDesktopsChannelRules(this.requestCtx);
    return this._channelRules;
  }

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
   * The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and is
   * verified by the desktop's host; there is no username and no password. Never cached.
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
   * Runs the same checks as the creation of the session. The new token keeps the session,
   * its end and its host, and its rights can only narrow. A refusal answers its code, and
   * the session ends when its lease runs out.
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
   * Turns channels off on an existing desktop, for good.
   *
   * `{"clipboard": false}`, `{"file_transfer": false}` (which also turns the
   * shared folder off) or both. A desktop can only turn a channel off: nothing
   * turns it back on, whatever the organization's channel rule says. The
   * desktop does not restart; its next session gets the change, and a running
   * session at its next renewal, within about two minutes. Turning off what is
   * already off changes nothing and answers the same. Audited
   * (`virtual_machine_change`, action `desktop_channels_opted_out`) before it is
   * made.
   */
  public updateOrganizationVirtualMachineDesktopChannels(
    organizationId: string,
    instanceId: string,
    optOutOfDesktopChannelsBody: OptOutOfDesktopChannelsBody,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachineDesktopResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop/channels"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      OptOutOfDesktopChannelsBodySerializer.serialize(optOutOfDesktopChannelsBody)
    );
    return request.send(
      this.requestCtx,
      VirtualMachineDesktopResponseSerializer.parse,
      requestOptions
    );
  }
}
