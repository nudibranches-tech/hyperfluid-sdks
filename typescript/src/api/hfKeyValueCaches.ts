// this file is @generated

import {
  type CreateHfKeyValueCacheCrdRequestBody,
  CreateHfKeyValueCacheCrdRequestBodySerializer,
} from "../models/createHfKeyValueCacheCrdRequestBody.js";
import {
  type HfKeyValueCacheCrdSpecResponse,
  HfKeyValueCacheCrdSpecResponseSerializer,
} from "../models/hfKeyValueCacheCrdSpecResponse.js";
import {
  type HfKeyValueCacheResponse,
  HfKeyValueCacheResponseSerializer,
} from "../models/hfKeyValueCacheResponse.js";
import {
  type PatchHfKeyValueCacheCrdRequestBody,
  PatchHfKeyValueCacheCrdRequestBodySerializer,
} from "../models/patchHfKeyValueCacheCrdRequestBody.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface HfKeyValueCachesListOptions {
  /**
   * Keep only the resource with this exact slug (case-sensitive). Absent:
   * no slug filter.
   */
  slug?: string | undefined;
}

/**
 * The hf key value caches operations, reached through the client's `hfKeyValueCaches`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class HfKeyValueCaches {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: HfKeyValueCachesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<HfKeyValueCacheResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          HfKeyValueCacheResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createHfKeyValueCacheCrdRequestBody: CreateHfKeyValueCacheCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<HfKeyValueCacheResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateHfKeyValueCacheCrdRequestBodySerializer.serialize(
        createHfKeyValueCacheCrdRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      HfKeyValueCacheResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}`. */
  public retrieve(
    organizationId: string,
    cacheId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HfKeyValueCacheResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cache_id", cacheId, "simple", false);
    return request.send(
      this.requestCtx,
      HfKeyValueCacheResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    cacheId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HfKeyValueCacheCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cache_id", cacheId, "simple", false);
    return request.send(
      this.requestCtx,
      HfKeyValueCacheCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    cacheId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cache_id", cacheId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`. */
  public updateCrd(
    organizationId: string,
    cacheId: string,
    patchHfKeyValueCacheCrdRequestBody: PatchHfKeyValueCacheCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cache_id", cacheId, "simple", false);
    request.setBody(
      PatchHfKeyValueCacheCrdRequestBodySerializer.serialize(
        patchHfKeyValueCacheCrdRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
