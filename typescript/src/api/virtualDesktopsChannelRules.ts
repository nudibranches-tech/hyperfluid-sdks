// this file is @generated

import {
  type PutVirtualDesktopChannelRulesBody,
  PutVirtualDesktopChannelRulesBodySerializer,
} from "../models/putVirtualDesktopChannelRulesBody.js";
import {
  type VirtualDesktopChannelRulesResponse,
  VirtualDesktopChannelRulesResponseSerializer,
} from "../models/virtualDesktopChannelRulesResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The virtual desktops channel rules operations, reached through the client's `virtualDesktops.channelRules`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class VirtualDesktopsChannelRules {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The organization's rule on the session channels of its virtual desktops.
   *
   * Returns the stored rule (no rights when the organization never set one:
   * nothing is allowed), the ceiling of the installation and the platform for
   * this organization, and the effective rights and limits within it. Each
   * desktop (its flags) and its host may narrow them further. `updated_by` is
   * only there for a caller who may change the rule (`organization:update`).
   */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualDesktopChannelRulesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/virtual-desktops/channel-rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      VirtualDesktopChannelRulesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Replaces the organization's rule on the session channels of its virtual
   * desktops.
   *
   * Rights are grant names, direction by direction (`clipboard_to_host` is
   * the user's paste into the desktop, `clipboard_from_host` the desktop's
   * text leaving it…); `drive_from_host` needs `drive_to_host`. A right or a
   * limit above the ceiling of the installation or the platform is refused
   * with the layer that closes it. The body carries the `revision` the form
   * was loaded with (0 when the organization had no rule): when the rule
   * changed since, nothing is saved and the answer is `409`
   * `CHANNEL_RULE_CHANGED`, so that a form opened earlier never puts back a
   * right another administrator turned off. The change is audited
   * (`virtual_desktop_channel_rules`, before and after) before it is stored,
   * and refused when the audit pipeline cannot take it in `failClosed` mode.
   * New sessions get the rule; a right turned off reaches running sessions at
   * their next renewal, within about two minutes.
   */
  public update(
    organizationId: string,
    putVirtualDesktopChannelRulesBody: PutVirtualDesktopChannelRulesBody,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualDesktopChannelRulesResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/orgs/{organization_id}/virtual-desktops/channel-rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      PutVirtualDesktopChannelRulesBodySerializer.serialize(
        putVirtualDesktopChannelRulesBody
      )
    );
    return request.send(
      this.requestCtx,
      VirtualDesktopChannelRulesResponseSerializer.parse,
      requestOptions
    );
  }
}
