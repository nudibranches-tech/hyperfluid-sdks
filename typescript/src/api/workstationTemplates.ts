// this file is @generated

import {
  type CreateWorkstationTemplateRequest,
  CreateWorkstationTemplateRequestSerializer,
} from "../models/createWorkstationTemplateRequest.js";
import {
  type UpdateWorkstationTemplateRequest,
  UpdateWorkstationTemplateRequestSerializer,
} from "../models/updateWorkstationTemplateRequest.js";
import {
  type VettedBaseResponse,
  VettedBaseResponseSerializer,
} from "../models/vettedBaseResponse.js";
import {
  type WorkstationTemplateResponse,
  WorkstationTemplateResponseSerializer,
} from "../models/workstationTemplateResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The workstation templates operations, reached through the client's `workstationTemplates`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class WorkstationTemplates {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * List all workstation templates the authenticated user is entitled to see:
   * platform templates (visible to all) + org-scoped templates in any of the
   * user's orgs + user-scoped templates owned by the user.
   */
  public list(
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationTemplateResponse[]> {
    const request = new HyperfluidRequest("GET", "/api/workstation-templates");

    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          WorkstationTemplateResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Create a new org- or user-scoped workstation template.
   * Platform-scoped templates are managed via the Helm chart.
   */
  public create(
    createWorkstationTemplateRequest: CreateWorkstationTemplateRequest,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationTemplateResponse> {
    const request = new HyperfluidRequest("POST", "/api/workstation-templates");

    request.setBody(
      CreateWorkstationTemplateRequestSerializer.serialize(
        createWorkstationTemplateRequest
      )
    );
    return request.send(
      this.requestCtx,
      WorkstationTemplateResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * List the base images the template authoring form may offer: the images
   * allowed by the `DEV_WORKSTATION_VETTED_BASE_IMAGES` environment variable
   * plus the platform default, minus the ones `DEV_WORKSTATION_RETIRED_BASE_IMAGES`
   * retired. A retired base stays vetted — a template already on it keeps
   * working and stays editable — it is just no longer offered for a new one.
   */
  public listVettedBases(
    requestOptions?: RequestOptions
  ): APIPromise<VettedBaseResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/workstation-templates/vetted-bases"
    );

    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          VettedBaseResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** Get a single workstation template by its CRD name. */
  public retrieve(
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationTemplateResponse> {
    const request = new HyperfluidRequest("GET", "/api/workstation-templates/{name}");

    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      WorkstationTemplateResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Update an existing workstation template. Only the owning org/user may edit;
   * platform templates are immutable via the API.
   */
  public update(
    name: string,
    updateWorkstationTemplateRequest: UpdateWorkstationTemplateRequest,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationTemplateResponse> {
    const request = new HyperfluidRequest("PUT", "/api/workstation-templates/{name}");

    request.setPathParam("name", name);
    request.setBody(
      UpdateWorkstationTemplateRequestSerializer.serialize(
        updateWorkstationTemplateRequest
      )
    );
    return request.send(
      this.requestCtx,
      WorkstationTemplateResponseSerializer.parse,
      requestOptions
    );
  }

  /** Delete a workstation template. Only the owning org/user may delete. */
  public delete(name: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest("DELETE", "/api/workstation-templates/{name}");

    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
