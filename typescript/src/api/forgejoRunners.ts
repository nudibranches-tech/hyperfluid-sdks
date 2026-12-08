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
   * List all `ForgejoRunner` CRs for the harbor.
   *
   * Filters by the `hyperfluid.nudibranches.tech/harbor-id` label set on
   * creation, so runners from other harbors sharing the same org namespace are
   * excluded.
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
   * Create a `ForgejoRunner` CR for the harbor's forge.
   *
   * The forge coordinates are resolved automatically from `harbor_id` —
   * the caller never supplies `forge_namespace` or `forge_container_app`
   * directly.  Returns 201 on success; 409 if a runner with that name already
   * exists in the forge namespace.
   *
   * ## CI registry wiring (best-effort, console-internal)
   *
   * After the CR is created the console automatically:
   * 1. Creates (or rotates) a harbor-scoped service account with the `editor`
   *    role so CI jobs can pull, push, and delete images within the harbor's
   *    registry projects.
   * 2. Sets three org-level Forgejo Actions secrets (`REGISTRY_HOST`,
   *    `REGISTRY_USERNAME`, `REGISTRY_PASSWORD`) so workflow steps can
   *    `docker login` without any manual configuration.
   *
   * The registry host (`<org>.rg.<base-domain>`) is injected into
   * `spec.extra_egress_fqdns` so the operator's `CiliumNetworkPolicy` allows
   * outbound HTTPS to the registry from inside the Kata microVM.
   *
   * On clusters with a private platform CA (mkcert / corporate PKI) the
   * operator additionally mounts the CA cert into the `dind` sidecar at
   * `/etc/docker/certs.d/<registry_host>/ca.crt`; this is driven by
   * `spec.registry_host` (set here) and the operator's `platform_ca_cert_b64`.
   *
   * **Provisioning failures do not roll back the CR.** The runner itself is
   * functional regardless. If provisioning fails it is logged as a warning;
   * deleting and re-creating the runner retries it (idempotent via Vault).
   * The best-effort choice matches the operator's own pattern of decoupling
   * CR creation from reconciliation: the CR is the authority, wiring is async.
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
   * Get a single `ForgejoRunner` CR by name.
   *
   * Useful for polling status while the operator provisions the runner.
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
   * Delete a `ForgejoRunner` CR by name.
   *
   * Idempotent: returns 204 even when the CR does not exist (already deleted or
   * never created).  The operator's finalizer will clean up the Pod and
   * `CiliumNetworkPolicy` before the CR is fully removed.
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
   * Partially update a `ForgejoRunner` CR.
   *
   * Only the fields present in the body are written. Sizing and label changes
   * roll the runner Deployment; egress changes re-render the network policy in
   * place. The platform registry host stays in `extra_egress_fqdns` whatever the
   * caller sends, and every attached allow-list must exist in this harbor.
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
