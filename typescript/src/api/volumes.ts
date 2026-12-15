// this file is @generated

import {
  type CreateVolumeCrdRequestBody,
  CreateVolumeCrdRequestBodySerializer,
} from "../models/createVolumeCrdRequestBody.js";
import {
  type PatchVolumeCrdRequestBody,
  PatchVolumeCrdRequestBodySerializer,
} from "../models/patchVolumeCrdRequestBody.js";
import type { SortDir } from "../models/sortDir.js";
import {
  type VolumeResponse,
  VolumeResponseSerializer,
} from "../models/volumeResponse.js";
import type { VolumeSort } from "../models/volumeSort.js";
import { type VolumesPage, VolumesPageSerializer } from "../models/volumesPage.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface VolumesListOptions {
  /** Zero-based page index. Absent defaults to the first page. */
  page?: number | undefined;
  /** Page size, clamped to `[1, 200]`. Absent defaults to 50. */
  limit?: number | undefined;
  /**
   * Case-insensitive substring match on the volume name. Absent matches
   * every name.
   */
  search?: string | undefined;
  /**
   * Column to order by. Absent keeps the default, newest volume first
   * (`created_at` descending).
   */
  sort?: VolumeSort | undefined;
  /** Sort direction; ignored when `sort` is absent. Defaults to `asc`. */
  dir?: SortDir | undefined;
}

/**
 * The volumes operations, reached through the client's `volumes`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Volumes {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    organizationId: string,
    harborId: string,
    options?: VolumesListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<VolumesPage, VolumeResponse> {
    return new PagePromise<VolumesPage, VolumeResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#list(
            organizationId,
            harborId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #list(
    organizationId: string,
    harborId: string,
    options?: VolumesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VolumesPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("sort", options?.sort);
    request.setQueryParam("dir", options?.dir);
    return request.send(this.requestCtx, VolumesPageSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createVolumeCrdRequestBody: CreateVolumeCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/volumes/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateVolumeCrdRequestBodySerializer.serialize(createVolumeCrdRequestBody)
    );
    return request.send(this.requestCtx, VolumeResponseSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/volumes/{volume_id}`. */
  public retrieve(
    organizationId: string,
    volumeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/volumes/{volume_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("volume_id", volumeId, "simple", false);
    return request.send(this.requestCtx, VolumeResponseSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    volumeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/volumes/{volume_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("volume_id", volumeId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/volumes/{volume_id}/crd`. */
  public updateCrd(
    organizationId: string,
    volumeId: string,
    patchVolumeCrdRequestBody: PatchVolumeCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<VolumeResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/volumes/{volume_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("volume_id", volumeId, "simple", false);
    request.setBody(
      PatchVolumeCrdRequestBodySerializer.serialize(patchVolumeCrdRequestBody)
    );
    return request.send(this.requestCtx, VolumeResponseSerializer.parse, requestOptions);
  }
}
