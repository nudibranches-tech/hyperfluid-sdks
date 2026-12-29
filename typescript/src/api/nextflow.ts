// this file is @generated

import {
  type CreateNextflowCrdRequestBody,
  CreateNextflowCrdRequestBodySerializer,
} from "../models/createNextflowCrdRequestBody.js";
import {
  type NextflowCrdResponse,
  NextflowCrdResponseSerializer,
} from "../models/nextflowCrdResponse.js";
import {
  type NextflowDefaultsResponse,
  NextflowDefaultsResponseSerializer,
} from "../models/nextflowDefaultsResponse.js";
import {
  type NextflowResponse,
  NextflowResponseSerializer,
} from "../models/nextflowResponse.js";
import {
  type PatchNextflowCrdRequestBody,
  PatchNextflowCrdRequestBodySerializer,
} from "../models/patchNextflowCrdRequestBody.js";
import { decodeList, decodePath } from "../decode.js";
import { NextflowRuns } from "./nextflowRuns.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface NextflowListOptions {
  /**
   * Keep only the resource with this exact slug (case-sensitive). Absent:
   * no slug filter.
   */
  slug?: string | undefined;
}

/**
 * The nextflow operations, reached through the client's `nextflow`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Nextflow {
  private _runs?: NextflowRuns;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The runs operations. */
  public get runs(): NextflowRuns {
    this._runs ??= new NextflowRuns(this.requestCtx);
    return this._runs;
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: NextflowListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          NextflowResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createNextflowCrdRequestBody: CreateNextflowCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateNextflowCrdRequestBodySerializer.serialize(createNextflowCrdRequestBody)
    );
    return request.send(
      this.requestCtx,
      NextflowResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults`. */
  public listDefaults(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowDefaultsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      NextflowDefaultsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}`. */
  public retrieve(
    organizationId: string,
    nextflowId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    return request.send(
      this.requestCtx,
      NextflowResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    nextflowId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowCrdResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    return request.send(
      this.requestCtx,
      NextflowCrdResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    nextflowId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`. */
  public updateCrd(
    organizationId: string,
    nextflowId: string,
    patchNextflowCrdRequestBody: PatchNextflowCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setBody(
      PatchNextflowCrdRequestBodySerializer.serialize(patchNextflowCrdRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
