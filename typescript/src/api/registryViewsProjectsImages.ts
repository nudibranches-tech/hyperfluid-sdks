// this file is @generated

import { type ImageScan, ImageScanSerializer } from "../models/imageScan.js";
import { type TagsResponse, TagsResponseSerializer } from "../models/tagsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveScan`. */
export interface RegistryViewsProjectsImagesRetrieveScanOptions {
  /**
   * Tag or digest to scan. A `sha256:…` value is used directly; anything else
   * is treated as a tag and resolved to its manifest digest. Defaults to
   * `latest`.
   */
  reference?: string | undefined;
}

/** The query and header parameters of `scan`. */
export interface RegistryViewsProjectsImagesScanOptions {
  /**
   * Tag or digest to scan. A `sha256:…` value is used directly; anything else
   * is treated as a tag and resolved to its manifest digest. Defaults to
   * `latest`.
   */
  reference?: string | undefined;
}

/**
 * The registry views projects images operations, reached through the client's `registryViews.projects.images`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RegistryViewsProjectsImages {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Delete a whole image: resolve every tag's digest and delete each manifest.
   * Editor role. Idempotent in spirit — an image with no tags is a no-op `204`.
   */
  public delete(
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
  public deleteManifest(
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
  public retrieveScan(
    organizationId: string,
    harborId: string,
    projectId: string,
    image: string,
    options?: RegistryViewsProjectsImagesRetrieveScanOptions,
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
  public scan(
    organizationId: string,
    harborId: string,
    projectId: string,
    image: string,
    options?: RegistryViewsProjectsImagesScanOptions,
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
  public listTags(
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
}
