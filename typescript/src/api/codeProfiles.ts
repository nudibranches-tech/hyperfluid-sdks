// this file is @generated

import {
  type CodeProfileResponse,
  CodeProfileResponseSerializer,
} from "../models/codeProfileResponse.js";
import {
  type UpsertCodeProfileRequest,
  UpsertCodeProfileRequestSerializer,
} from "../models/upsertCodeProfileRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface CodeProfilesListOptions {
  /**
   * Also list the profiles a platform feature keeps in sync itself
   * (`managed_by`); they stay out of the list, and so of the profile
   * pickers, otherwise.
   */
  includeManaged?: boolean | undefined;
}

/**
 * The code profiles operations, reached through the client's `code.profiles`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CodeProfiles {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: CodeProfilesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeProfileResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("include_managed", options?.includeManaged);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeProfileResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles`. */
  public create(
    organizationId: string,
    harborId: string,
    upsertCodeProfileRequest: UpsertCodeProfileRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodeProfileResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      UpsertCodeProfileRequestSerializer.serialize(upsertCodeProfileRequest)
    );
    return request.send(
      this.requestCtx,
      CodeProfileResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeProfileResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      CodeProfileResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`. */
  public update(
    organizationId: string,
    harborId: string,
    name: string,
    upsertCodeProfileRequest: UpsertCodeProfileRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodeProfileResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(
      UpsertCodeProfileRequestSerializer.serialize(upsertCodeProfileRequest)
    );
    return request.send(
      this.requestCtx,
      CodeProfileResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`. */
  public delete(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
