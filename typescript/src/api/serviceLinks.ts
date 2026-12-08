// this file is @generated

import {
  type CreateServiceLinkRequestBody,
  CreateServiceLinkRequestBodySerializer,
} from "../models/createServiceLinkRequestBody.js";
import {
  type EnvironmentMapResponse,
  EnvironmentMapResponseSerializer,
} from "../models/environmentMapResponse.js";
import {
  type ServiceLinkResponse,
  ServiceLinkResponseSerializer,
} from "../models/serviceLinkResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The service links operations, reached through the client's `serviceLinks`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ServiceLinks {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map`. */
  public retrieveOrganizationHarborEnvironmentMap(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EnvironmentMapResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      EnvironmentMapResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ServiceLinkResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ServiceLinkResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links`. */
  public create(
    organizationId: string,
    harborId: string,
    createServiceLinkRequestBody: CreateServiceLinkRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ServiceLinkResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateServiceLinkRequestBodySerializer.serialize(createServiceLinkRequestBody)
    );
    return request.send(
      this.requestCtx,
      ServiceLinkResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}`. */
  public delete(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
