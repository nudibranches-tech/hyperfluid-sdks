// this file is @generated

import {
  type CreateRegistryProjectRequestBody,
  CreateRegistryProjectRequestBodySerializer,
} from "../models/createRegistryProjectRequestBody.js";
import {
  type RegistryProjectResponse,
  RegistryProjectResponseSerializer,
} from "../models/registryProjectResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The registry projects operations, reached through the client's `registryProjects`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RegistryProjects {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects`. */
  public listOrganizationHarborRegistryProjects(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryProjectResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RegistryProjectResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects`. */
  public createOrganizationHarborRegistryProject(
    organizationId: string,
    harborId: string,
    createRegistryProjectRequestBody: CreateRegistryProjectRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryProjectResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateRegistryProjectRequestBodySerializer.serialize(
        createRegistryProjectRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      RegistryProjectResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}`. */
  public retrieveOrganizationHarborRegistryProject(
    organizationId: string,
    harborId: string,
    projectId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryProjectResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("project_id", projectId, "simple", false);
    return request.send(
      this.requestCtx,
      RegistryProjectResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}`. */
  public deleteOrganizationHarborRegistryProject(
    organizationId: string,
    harborId: string,
    projectId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("project_id", projectId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
