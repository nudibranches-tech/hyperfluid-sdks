// this file is @generated

import {
  type ArchiveDownloadResponse,
  ArchiveDownloadResponseSerializer,
} from "../models/archiveDownloadResponse.js";
import {
  type BucketArchiveOperation,
  BucketArchiveOperationSerializer,
} from "../models/bucketArchiveOperation.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface BucketsArchiveOperationsListOptions {
  limit?: number | undefined;
  offset?: number | undefined;
}

/** The query and header parameters of `download`. */
export interface BucketsArchiveOperationsDownloadOptions {
  /**
   * URL expiration in seconds. An explicit staging bucket: default 3600,
   * max 86400. Transit: default 300, max 3600 and never past the export's
   * expiry.
   */
  expiresIn?: number | undefined;
}

/**
 * The buckets archive operations operations, reached through the client's `buckets.archiveOperations`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class BucketsArchiveOperations {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations`. */
  public list(
    harborId: string,
    bucketName: string,
    options?: BucketsArchiveOperationsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BucketArchiveOperation[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          BucketArchiveOperationSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}`. */
  public retrieve(
    harborId: string,
    bucketName: string,
    operationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BucketArchiveOperation> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setStyledPathParam("operation_id", operationId, "simple", false);
    return request.send(
      this.requestCtx,
      BucketArchiveOperationSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download`. */
  public download(
    harborId: string,
    bucketName: string,
    operationId: string,
    options?: BucketsArchiveOperationsDownloadOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ArchiveDownloadResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setStyledPathParam("operation_id", operationId, "simple", false);
    request.setQueryParam("expires_in", options?.expiresIn);
    return request.send(
      this.requestCtx,
      ArchiveDownloadResponseSerializer.parse,
      requestOptions
    );
  }
}
