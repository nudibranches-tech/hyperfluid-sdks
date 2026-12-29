// this file is @generated

import {
  type BucketObjectDetails,
  BucketObjectDetailsSerializer,
} from "../models/bucketObjectDetails.js";
import {
  type BucketObjectListing,
  BucketObjectListingSerializer,
} from "../models/bucketObjectListing.js";
import {
  type DeletePrefixResult,
  DeletePrefixResultSerializer,
} from "../models/deletePrefixResult.js";
import { BucketsObjectsVersions } from "./bucketsObjectsVersions.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse, UploadBody } from "../streaming.js";

/** The query and header parameters of `list`. */
export interface BucketsObjectsListOptions {
  prefix?: string | undefined;
  delimiter?: string | undefined;
  continuationToken?: string | undefined;
}

/** The query and header parameters of `delete`. */
export interface BucketsObjectsDeleteOptions {
  key: string;
}

/** The query and header parameters of `listDetails`. */
export interface BucketsObjectsListDetailsOptions {
  key: string;
}

/** The query and header parameters of `download`. */
export interface BucketsObjectsDownloadOptions {
  key: string;
  /** One version of the object rather than the current one. */
  versionId?: string | undefined;
}

/** The query and header parameters of `deletePrefix`. */
export interface BucketsObjectsDeletePrefixOptions {
  /** The folder to empty: non-empty and ending with `/`. */
  prefix: string;
}

/** The query and header parameters of `upload`. */
export interface BucketsObjectsUploadOptions {
  key: string;
}

/**
 * The buckets objects operations, reached through the client's `buckets.objects`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class BucketsObjects {
  private _versions?: BucketsObjectsVersions;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The versions operations. */
  public get versions(): BucketsObjectsVersions {
    this._versions ??= new BucketsObjectsVersions(this.requestCtx);
    return this._versions;
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`. */
  public list(
    harborId: string,
    bucketName: string,
    options?: BucketsObjectsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BucketObjectListing> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("prefix", options?.prefix);
    request.setQueryParam("delimiter", options?.delimiter);
    request.setQueryParam("continuation_token", options?.continuationToken);
    return request.send(
      this.requestCtx,
      BucketObjectListingSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`. */
  public delete(
    harborId: string,
    bucketName: string,
    options: BucketsObjectsDeleteOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("key", options.key);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details`. */
  public listDetails(
    harborId: string,
    bucketName: string,
    options: BucketsObjectsListDetailsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BucketObjectDetails> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("key", options.key);
    return request.send(
      this.requestCtx,
      BucketObjectDetailsSerializer.parse,
      requestOptions
    );
  }

  /** Streams an object. A `Range` header (`bytes=0-1023`) reads only these bytes. */
  public download(
    harborId: string,
    bucketName: string,
    options: BucketsObjectsDownloadOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BinaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("key", options.key);
    request.setQueryParam("version_id", options?.versionId);
    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix`. */
  public deletePrefix(
    harborId: string,
    bucketName: string,
    options: BucketsObjectsDeletePrefixOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DeletePrefixResult> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("prefix", options.prefix);
    return request.send(
      this.requestCtx,
      DeletePrefixResultSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload`. */
  public upload(
    harborId: string,
    bucketName: string,
    body: UploadBody,
    options: BucketsObjectsUploadOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("key", options.key);
    request.setUploadBody(body);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
