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
   * Requires `registry:admin` on the harbor. Idempotent in spirit — an image with
   * no tags is a no-op `204`.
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
   * removed with it (registry v2 deletes by digest).
   * Requires `registry:admin` on the harbor.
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
   * digest has no recorded scan.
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
   * Request a manual scan of an image reference. Requesting the same image again resets its scan to
   * `pending`. Requires `registry:manage` on the harbor.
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
   * best-effort size, whatever the project. Requires `registry:read` on the
   * harbor.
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
