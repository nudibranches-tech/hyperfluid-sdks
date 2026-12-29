// this file is @generated

import {
  type CreateRegistryProxyRequestBody,
  CreateRegistryProxyRequestBodySerializer,
} from "../models/createRegistryProxyRequestBody.js";
import {
  type PatchRegistryProxyRequestBody,
  PatchRegistryProxyRequestBodySerializer,
} from "../models/patchRegistryProxyRequestBody.js";
import {
  type RegistryProxiesResponse,
  RegistryProxiesResponseSerializer,
} from "../models/registryProxiesResponse.js";
import {
  type RegistryProxyImagesResponse,
  RegistryProxyImagesResponseSerializer,
} from "../models/registryProxyImagesResponse.js";
import {
  type RegistryProxyResponse,
  RegistryProxyResponseSerializer,
} from "../models/registryProxyResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The registry views proxies operations, reached through the client's `registryViews.proxies`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RegistryViewsProxies {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * List the harbor's registry proxies with their state. Requires `registry:read`
   * on the harbor.
   */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryProxiesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      RegistryProxiesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Declare a registry proxy. Requires `registry:manage` on the environment.
   *
   * Returns as soon as the proxy is declared; it is set up in the background.
   */
  public create(
    organizationId: string,
    harborId: string,
    createRegistryProxyRequestBody: CreateRegistryProxyRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryProxyResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateRegistryProxyRequestBodySerializer.serialize(createRegistryProxyRequestBody)
    );
    return request.send(
      this.requestCtx,
      RegistryProxyResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Remove a registry proxy. What it cached is no longer reachable; its
   * traceability record stays until the registry is deleted. Requires
   * `registry:manage` on the environment.
   */
  public delete(
    organizationId: string,
    harborId: string,
    upstream: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("upstream", upstream);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** Edit a registry proxy: replaces the egress lists attached to it. Requires the editor role. */
  public update(
    organizationId: string,
    harborId: string,
    upstream: string,
    patchRegistryProxyRequestBody: PatchRegistryProxyRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryProxyResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("upstream", upstream);
    request.setBody(
      PatchRegistryProxyRequestBodySerializer.serialize(patchRegistryProxyRequestBody)
    );
    return request.send(
      this.requestCtx,
      RegistryProxyResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The images a proxy cached, most recently synced first, with their upstream
   * reference, digest, sync times and scan state. Requires `registry:read` on the
   * harbor.
   */
  public listImages(
    organizationId: string,
    harborId: string,
    upstream: string,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryProxyImagesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}/images"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("upstream", upstream);
    return request.send(
      this.requestCtx,
      RegistryProxyImagesResponseSerializer.parse,
      requestOptions
    );
  }
}
