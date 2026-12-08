// this file is @generated

import {
  type DataDockSecuritySettingsResponse,
  DataDockSecuritySettingsResponseSerializer,
} from "../models/dataDockSecuritySettingsResponse.js";
import {
  type OrgSecuritySettingsResponse,
  OrgSecuritySettingsResponseSerializer,
} from "../models/orgSecuritySettingsResponse.js";
import {
  type UpdateDataDockSecuritySettingsBody,
  UpdateDataDockSecuritySettingsBodySerializer,
} from "../models/updateDataDockSecuritySettingsBody.js";
import {
  type UpdateOrgSecuritySettingsBody,
  UpdateOrgSecuritySettingsBodySerializer,
} from "../models/updateOrgSecuritySettingsBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The security api settings operations, reached through the client's `securityApi.settings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SecuritySettings {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Get datadock security settings. */
  public getDataDockSecuritySettingsHandler(
    dataDockId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockSecuritySettingsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-docks/{data_dock_id}/security/settings"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.send(
      this.requestCtx,
      DataDockSecuritySettingsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Update datadock security settings. */
  public updateDataDockSecuritySettingsHandler(
    dataDockId: string,
    updateDataDockSecuritySettingsBody: UpdateDataDockSecuritySettingsBody,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockSecuritySettingsResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/data-docks/{data_dock_id}/security/settings"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setBody(
      UpdateDataDockSecuritySettingsBodySerializer.serialize(
        updateDataDockSecuritySettingsBody
      )
    );
    return request.send(
      this.requestCtx,
      DataDockSecuritySettingsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get organization security settings. */
  public getOrgSecuritySettingsHandler(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrgSecuritySettingsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/security/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrgSecuritySettingsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Update organization security settings. */
  public updateOrgSecuritySettingsHandler(
    organizationId: string,
    updateOrgSecuritySettingsBody: UpdateOrgSecuritySettingsBody,
    requestOptions?: RequestOptions
  ): APIPromise<OrgSecuritySettingsResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/orgs/{organization_id}/security/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      UpdateOrgSecuritySettingsBodySerializer.serialize(updateOrgSecuritySettingsBody)
    );
    return request.send(
      this.requestCtx,
      OrgSecuritySettingsResponseSerializer.parse,
      requestOptions
    );
  }
}
