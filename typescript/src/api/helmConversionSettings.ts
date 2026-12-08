// this file is @generated

import {
  type HelmConversionSettingsResponse,
  HelmConversionSettingsResponseSerializer,
} from "../models/helmConversionSettingsResponse.js";
import {
  type UpdateHelmConversionSettingsRequest,
  UpdateHelmConversionSettingsRequestSerializer,
} from "../models/updateHelmConversionSettingsRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The helm conversion settings operations, reached through the client's `helmConversion.settings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class HelmConversionSettings {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionSettingsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      HelmConversionSettingsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings`. */
  public update(
    organizationId: string,
    harborId: string,
    updateHelmConversionSettingsRequest: UpdateHelmConversionSettingsRequest,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionSettingsResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      UpdateHelmConversionSettingsRequestSerializer.serialize(
        updateHelmConversionSettingsRequest
      )
    );
    return request.send(
      this.requestCtx,
      HelmConversionSettingsResponseSerializer.parse,
      requestOptions
    );
  }
}
