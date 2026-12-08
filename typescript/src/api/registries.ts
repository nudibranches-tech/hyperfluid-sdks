// this file is @generated

import {
  type RegistryResponse,
  RegistryResponseSerializer,
} from "../models/registryResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The registries operations, reached through the client's `registries`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Registries {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * List the harbor's registries (zero or one in v1 — one-per-harbor). Reads
   * from the console DB; status fields (`is_ready`, `external_endpoint`) are
   * operator-synced via the internal `update_registry_status` endpoint.
   */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RegistryResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Create the harbor's single `Registry` CR and block on the CR↔DB bridge.
   *
   * Lifecycle (mirrors `container_apps/create_crd.rs`):
   * 1. resolve the org → slug (for the CR namespace `hf-<org-slug>`),
   * 2. resolve the harbor → slug (for the CR name `<harbor-slug>-registry`),
   * 3. validate the harbor belongs to the org,
   * 4. validate the harbor slug / resulting CR name fits RFC1123 63 chars,
   * 5. if the harbor already has a registry row, return it (one-per-harbor, idempotent),
   * 6. build the `Registry` CR spec — `registry_base_domain` is templated from
   *    the console's configured ingress base domain (`registry_base_domain`
   *    config, falling back to `console_base_domain`), **never hardcoded**;
   *    `bucket_prefix` uses the CRD's `registry/` default,
   * 7. create the CR (the console never touches K8s infra — the operator
   *    reconciles it),
   * 8. `wait_for_registry_id` until the reconciler stamps the DB-row id; on
   *    timeout, DELETE the CR so we don't leave an orphan,
   * 9. fetch the row from the DB and return it.
   */
  public createCrd(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      RegistryResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Delete the harbor's `Registry` CR. The operator's finalizer cascades the
   * in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and
   * `registries` row CASCADEs away with the harbor-scoped FK; the harbor's Ceph
   * RGW tenant + data are intentionally retained (the tenant outlives the registry).
   */
  public deleteCrd(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Get the harbor's single registry. Reads from the console DB; status fields
   * (`is_ready`, `external_endpoint`) are operator-synced via the internal
   * `update_registry_status` endpoint.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      RegistryResponseSerializer.parse,
      requestOptions
    );
  }
}
