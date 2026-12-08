// this file is @generated

import {
  type RedTeamSettingsResponse,
  RedTeamSettingsResponseSerializer,
} from "../models/redTeamSettingsResponse.js";
import {
  type UpdateRedTeamSettingsRequest,
  UpdateRedTeamSettingsRequestSerializer,
} from "../models/updateRedTeamSettingsRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The red team settings operations, reached through the client's `redTeam.settings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RedTeamSettings {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamSettingsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamSettingsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings`. */
  public update(
    organizationId: string,
    harborId: string,
    updateRedTeamSettingsRequest: UpdateRedTeamSettingsRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamSettingsResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      UpdateRedTeamSettingsRequestSerializer.serialize(updateRedTeamSettingsRequest)
    );
    return request.send(
      this.requestCtx,
      RedTeamSettingsResponseSerializer.parse,
      requestOptions
    );
  }
}
