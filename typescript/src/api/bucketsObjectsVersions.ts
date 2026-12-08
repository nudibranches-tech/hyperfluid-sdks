// this file is @generated

import {
  type BucketObjectVersionListing,
  BucketObjectVersionListingSerializer,
} from "../models/bucketObjectVersionListing.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface BucketsObjectsVersionsListOptions {
  prefix?: string | undefined;
  delimiter?: string | undefined;
  keyMarker?: string | undefined;
  versionIdMarker?: string | undefined;
}

/** The query and header parameters of `delete`. */
export interface BucketsObjectsVersionsDeleteOptions {
  key: string;
  versionId: string;
}

/** The query and header parameters of `restore`. */
export interface BucketsObjectsVersionsRestoreOptions {
  key: string;
  versionId: string;
}

/**
 * The buckets objects versions operations, reached through the client's `buckets.objects.versions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class BucketsObjectsVersions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions`. */
  public list(
    harborId: string,
    bucketName: string,
    options?: BucketsObjectsVersionsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BucketObjectVersionListing> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("prefix", options?.prefix);
    request.setQueryParam("delimiter", options?.delimiter);
    request.setQueryParam("key_marker", options?.keyMarker);
    request.setQueryParam("version_id_marker", options?.versionIdMarker);
    return request.send(
      this.requestCtx,
      BucketObjectVersionListingSerializer.parse,
      requestOptions
    );
  }

  /**
   * Deletes one version for good, or removes a delete marker (which makes the
   * version under it current again). Nothing brings a deleted version back.
   */
  public delete(
    harborId: string,
    bucketName: string,
    options: BucketsObjectsVersionsDeleteOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("key", options.key);
    request.setQueryParam("version_id", options.versionId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Makes an old version the current one again by copying it onto its key: the
   * history keeps every version, the restored one included. Objects over 5 GiB
   * cannot be restored this way (the single-request copy limit).
   */
  public restore(
    harborId: string,
    bucketName: string,
    options: BucketsObjectsVersionsRestoreOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions/restore"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("key", options.key);
    request.setQueryParam("version_id", options.versionId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
