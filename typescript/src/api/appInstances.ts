// this file is @generated

import {
  type AppInstanceResponse,
  AppInstanceResponseSerializer,
} from "../models/appInstanceResponse.js";
import {
  type CreateAppInstanceCrdRequestBody,
  CreateAppInstanceCrdRequestBodySerializer,
} from "../models/createAppInstanceCrdRequestBody.js";
import {
  type PatchAppInstanceRequestBody,
  PatchAppInstanceRequestBodySerializer,
} from "../models/patchAppInstanceRequestBody.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface AppInstancesListOptions {
  /**
   * Keep only the resource with this exact slug (case-sensitive). Absent:
   * no slug filter.
   */
  slug?: string | undefined;
}

/**
 * The app instances operations, reached through the client's `appInstances`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AppInstances {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: AppInstancesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AppInstanceResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AppInstanceResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createAppInstanceCrdRequestBody: CreateAppInstanceCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AppInstanceResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateAppInstanceCrdRequestBodySerializer.serialize(createAppInstanceCrdRequestBody)
    );
    return request.send(
      this.requestCtx,
      AppInstanceResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    slug: string,
    requestOptions?: RequestOptions
  ): APIPromise<AppInstanceResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("slug", slug);
    return request.send(
      this.requestCtx,
      AppInstanceResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}`. */
  public update(
    organizationId: string,
    harborId: string,
    slug: string,
    patchAppInstanceRequestBody: PatchAppInstanceRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AppInstanceResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("slug", slug);
    request.setBody(
      PatchAppInstanceRequestBodySerializer.serialize(patchAppInstanceRequestBody)
    );
    return request.send(
      this.requestCtx,
      AppInstanceResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd`. */
  public deleteCrd(
    organizationId: string,
    harborId: string,
    slug: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("slug", slug);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
