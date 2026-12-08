// this file is @generated

import {
  type CreateOrUpdateEgressAllowlistRequest,
  CreateOrUpdateEgressAllowlistRequestSerializer,
} from "../models/createOrUpdateEgressAllowlistRequest.js";
import {
  type EgressAllowlistResponse,
  EgressAllowlistResponseSerializer,
} from "../models/egressAllowlistResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations egress allowlists operations, reached through the client's `devWorkstationsEgressAllowlists`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsEgressAllowlists {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** List every `EgressAllowlist` in a harbor's workstation namespace. */
  public listDevHarborEgressAllowlists(
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EgressAllowlistResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/harbors/{harbor_id}/egress-allowlists"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          EgressAllowlistResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** Create a new `EgressAllowlist` in a harbor's workstation namespace. */
  public createDevHarborEgressAllowlist(
    harborId: string,
    createOrUpdateEgressAllowlistRequest: CreateOrUpdateEgressAllowlistRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EgressAllowlistResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/harbors/{harbor_id}/egress-allowlists"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateOrUpdateEgressAllowlistRequestSerializer.serialize(
        createOrUpdateEgressAllowlistRequest
      )
    );
    return request.send(
      this.requestCtx,
      EgressAllowlistResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get a single `EgressAllowlist` by name. */
  public retrieveDevHarborEgressAllowlist(
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<EgressAllowlistResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/harbors/{harbor_id}/egress-allowlists/{name}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      EgressAllowlistResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Replace an existing `EgressAllowlist`'s `display_name`/`description`/`fqdns`.
   * The name (`{name}` path segment) is immutable.
   */
  public updateDevHarborEgressAllowlist(
    harborId: string,
    name: string,
    createOrUpdateEgressAllowlistRequest: CreateOrUpdateEgressAllowlistRequest,
    requestOptions?: RequestOptions
  ): APIPromise<EgressAllowlistResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/dev/harbors/{harbor_id}/egress-allowlists/{name}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(
      CreateOrUpdateEgressAllowlistRequestSerializer.serialize(
        createOrUpdateEgressAllowlistRequest
      )
    );
    return request.send(
      this.requestCtx,
      EgressAllowlistResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Delete an `EgressAllowlist` by name. Not idempotent: 404 if it does not
   * exist (unlike most CRD deletes in this module) so a caller removing a
   * workstation's reference can distinguish "already gone" from a typo.
   *
   * Refuses (409) when a `DevWorkstation` or `ForgejoRunner` still references
   * this name: deleting it out from under them used to be silent — the CR kept
   * the dangling name, the operator narrowed the egress policy without
   * telling anyone, and PATCHing the workload to fix it hit the very
   * existence check this delete should have applied. The 409 body's `fields`
   * names every still-referencing resource as `"workstation:<name>"` /
   * `"runner:<name>"`.
   */
  public deleteDevHarborEgressAllowlist(
    harborId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/dev/harbors/{harbor_id}/egress-allowlists/{name}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
