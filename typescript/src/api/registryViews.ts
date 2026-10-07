// this file is @generated

import {
  type CatalogResponse,
  CatalogResponseSerializer,
} from "../models/catalogResponse.js";
import {
  type GcStatusResponse,
  GcStatusResponseSerializer,
} from "../models/gcStatusResponse.js";
import { type ImageScan, ImageScanSerializer } from "../models/imageScan.js";
import {
  type RegistryUsageResponse,
  RegistryUsageResponseSerializer,
} from "../models/registryUsageResponse.js";
import { type TagsResponse, TagsResponseSerializer } from "../models/tagsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveOrganizationHarborRegistryProjectImageScan`. */
export interface RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions {
  /**
   * Tag or digest to scan. A `sha256:…` value is used directly; anything else
   * is treated as a tag and resolved to its manifest digest. Defaults to
   * `latest`.
   */
  reference?: string | undefined;
}

/** The query and header parameters of `scanOrganizationHarborRegistryProjectImage`. */
export interface RegistryViewsScanOrganizationHarborRegistryProjectImageOptions {
  /**
   * Tag or digest to scan. A `sha256:…` value is used directly; anything else
   * is treated as a tag and resolved to its manifest digest. Defaults to
   * `latest`.
   */
  reference?: string | undefined;
}

/** The registry views operations, reached through the client's `registryViews`. */
export class RegistryViews {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * List the repositories under the harbor's registry, **filtered by the caller's
   * Hyperfluid org role**.
   *
   * Any org member (viewer / editor / owner) can see ALL projects in the org's
   * registry (access is now determined solely by org role, not per-project
   * membership). A caller with no org role sees an empty list. This mirrors how
   * caas / dbaas / buckets are gated — a single org-level role, no per-project
   * membership table.
   */
  public retrieveOrganizationHarborRegistryCatalog(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/catalog"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, CatalogResponseSerializer.parse, requestOptions);
  }

  /**
   * Get the GC schedule and last-run status for the harbor's registry. Reads
   * the Registry CR directly (no DB). Member role.
   */
  public retrieveOrganizationHarborRegistry(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GcStatusResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      GcStatusResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Trigger a manual GC run on the harbor's registry. Patches the Registry CR
   * annotation `hyperfluid.nudibranches.tech/gc-requested-at` to the current
   * RFC3339 time; the operator reconciler creates a one-shot Job. Editor role.
   */
  public registryOrganizationHarbor(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Delete a whole image: resolve every tag's digest and delete each manifest.
   * Editor role. Idempotent in spirit — an image with no tags is a no-op `204`.
   */
  public deleteOrganizationHarborRegistryProjectImage(
    organizationId: string,
    harborId: string,
    projectId: string,
    image: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("project_id", projectId, "simple", false);
    request.setPathParam("image", image);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Delete a single manifest by digest. Every tag pointing at this digest is
   * removed with it (registry v2 deletes by digest). Editor role.
   */
  public deleteOrganizationHarborRegistryProjectImageManifest(
    organizationId: string,
    harborId: string,
    projectId: string,
    image: string,
    digest: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/manifests/{digest}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("project_id", projectId, "simple", false);
    request.setPathParam("image", image);
    request.setPathParam("digest", digest);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Fetch the stored scan report for an image reference's digest. `404` when the
   * caller has no org role or the digest has no recorded scan.
   */
  public retrieveOrganizationHarborRegistryProjectImageScan(
    organizationId: string,
    harborId: string,
    projectId: string,
    image: string,
    options?: RegistryViewsRetrieveOrganizationHarborRegistryProjectImageScanOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ImageScan> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("project_id", projectId, "simple", false);
    request.setPathParam("image", image);
    request.setQueryParam("reference", options?.reference);
    return request.send(this.requestCtx, ImageScanSerializer.parse, requestOptions);
  }

  /**
   * Request a manual scan of an image reference. Records a `pending` row and
   * creates a `RegistryScan` CR (operator → Trivy Job → report). Editor role.
   * Idempotent: re-requesting the same digest resets the row to `pending` and the
   * CR create is a no-op on the deterministic name.
   */
  public scanOrganizationHarborRegistryProjectImage(
    organizationId: string,
    harborId: string,
    projectId: string,
    image: string,
    options?: RegistryViewsScanOrganizationHarborRegistryProjectImageOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ImageScan> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("project_id", projectId, "simple", false);
    request.setPathParam("image", image);
    request.setQueryParam("reference", options?.reference);
    return request.send(this.requestCtx, ImageScanSerializer.parse, requestOptions);
  }

  /**
   * List tags for `<harbor>/<project>/<image>`, with each tag's manifest digest and
   * best-effort size, **gated on the caller's Hyperfluid org role**.
   *
   * Any org member (viewer / editor / owner) can read tags for any project in
   * the harbor's registry. A caller with no org role gets `404` (indistinguishable
   * from "no such project" — no existence leak). This mirrors how caas / dbaas /
   * buckets are gated — a single org-level role, no per-project membership table.
   */
  public listOrganizationHarborRegistryProjectImageTags(
    organizationId: string,
    harborId: string,
    projectId: string,
    image: string,
    requestOptions?: RequestOptions
  ): APIPromise<TagsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/tags"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("project_id", projectId, "simple", false);
    request.setPathParam("image", image);
    return request.send(this.requestCtx, TagsResponseSerializer.parse, requestOptions);
  }

  /**
   * The usage / quota read view for the harbor's registry.
   *
   * Any org member (viewer / editor / owner) can see all project usage. A caller
   * with no org role receives an empty usage response. This mirrors how caas /
   * dbaas / buckets are gated — a single org-level role, no per-project
   * membership table.
   */
  public retrieveOrganizationHarborRegistryUsage(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RegistryUsageResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/usage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      RegistryUsageResponseSerializer.parse,
      requestOptions
    );
  }
}
