// this file is @generated

import {
  type CreateForgejoRunnerRequest,
  CreateForgejoRunnerRequestSerializer,
} from "../models/createForgejoRunnerRequest.js";
import {
  type ForgejoRunnerResponse,
  ForgejoRunnerResponseSerializer,
} from "../models/forgejoRunnerResponse.js";
import {
  type UpdateForgejoRunnerRequest,
  UpdateForgejoRunnerRequestSerializer,
} from "../models/updateForgejoRunnerRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The forgejo runners operations, reached through the client's `forgejoRunners`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ForgejoRunners {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * List the environment's Forgejo runners.
   *
   * The runners of other environments are not listed.
   */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ForgejoRunnerResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ForgejoRunnerResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Create a runner for the environment's forge. 409 if a runner with that name
   * already exists.
   *
   * The forge coordinates are resolved automatically from `harbor_id` —
   * the caller never supplies `forge_namespace` or `forge_container_app`
   * directly.
   */
  public create(
    organizationId: string,
    harborId: string,
    createForgejoRunnerRequest: CreateForgejoRunnerRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ForgejoRunnerResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateForgejoRunnerRequestSerializer.serialize(createForgejoRunnerRequest)
    );
    return request.send(
      this.requestCtx,
      ForgejoRunnerResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get a Forgejo runner by name.
   *
   * Useful for polling status while the platform provisions the runner.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<ForgejoRunnerResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      ForgejoRunnerResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Delete a Forgejo runner by name.
   *
   * Idempotent: returns 204 even when the runner does not exist.
   */
  public delete(
    organizationId: string,
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Partially update a Forgejo runner.
   *
   * Only the fields present in the body are written. A sizing or label change restarts the
   * runner; an egress change applies in place. Every newly attached egress list must exist
   * in this environment.
   */
  public update(
    organizationId: string,
    harborId: string,
    name: string,
    updateForgejoRunnerRequest: UpdateForgejoRunnerRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ForgejoRunnerResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(
      UpdateForgejoRunnerRequestSerializer.serialize(updateForgejoRunnerRequest)
    );
    return request.send(
      this.requestCtx,
      ForgejoRunnerResponseSerializer.parse,
      requestOptions
    );
  }
}
