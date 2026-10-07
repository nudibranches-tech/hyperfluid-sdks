// this file is @generated

import {
  type AbortMultipartUploadRequest,
  AbortMultipartUploadRequestSerializer,
} from "../models/abortMultipartUploadRequest.js";
import {
  type ArchiveDownloadResponse,
  ArchiveDownloadResponseSerializer,
} from "../models/archiveDownloadResponse.js";
import {
  type ArchiveExportRequest,
  ArchiveExportRequestSerializer,
} from "../models/archiveExportRequest.js";
import {
  type ArchiveImportRequest,
  ArchiveImportRequestSerializer,
} from "../models/archiveImportRequest.js";
import {
  type BucketArchiveOperation,
  BucketArchiveOperationSerializer,
} from "../models/bucketArchiveOperation.js";
import {
  type BucketCredentials,
  BucketCredentialsSerializer,
} from "../models/bucketCredentials.js";
import {
  type BucketObjectListing,
  BucketObjectListingSerializer,
} from "../models/bucketObjectListing.js";
import {
  type CompleteMultipartUploadRequest,
  CompleteMultipartUploadRequestSerializer,
} from "../models/completeMultipartUploadRequest.js";
import {
  type CreateHfBucketRequest,
  CreateHfBucketRequestSerializer,
} from "../models/createHfBucketRequest.js";
import {
  type HfBucketDetail,
  HfBucketDetailSerializer,
} from "../models/hfBucketDetail.js";
import { type HfBucketView, HfBucketViewSerializer } from "../models/hfBucketView.js";
import {
  type PatchHfBucketRequest,
  PatchHfBucketRequestSerializer,
} from "../models/patchHfBucketRequest.js";
import {
  type PrepareArchiveImportRequest,
  PrepareArchiveImportRequestSerializer,
} from "../models/prepareArchiveImportRequest.js";
import {
  type PrepareArchiveImportResponse,
  PrepareArchiveImportResponseSerializer,
} from "../models/prepareArchiveImportResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface BucketsListOptions {
  /** Filter by exact bucket name (unique within a harbor). */
  name?: string | undefined;
}

/** The query and header parameters of `archiveOperations`. */
export interface BucketsArchiveOperationsOptions {
  limit?: number | undefined;
  offset?: number | undefined;
}

/** The query and header parameters of `downloadArchiveOperation`. */
export interface BucketsDownloadArchiveOperationOptions {
  /** URL expiration in seconds (default 3600, max 86400). */
  expiresIn?: number | undefined;
}

/** The query and header parameters of `listObjects`. */
export interface BucketsListObjectsOptions {
  prefix?: string | undefined;
  delimiter?: string | undefined;
  continuationToken?: string | undefined;
}

/** The query and header parameters of `deleteObjects`. */
export interface BucketsDeleteObjectsOptions {
  key: string;
}

/** The query and header parameters of `downloadObject`. */
export interface BucketsDownloadObjectOptions {
  key: string;
}

/** The query and header parameters of `uploadObject`. */
export interface BucketsUploadObjectOptions {
  key: string;
}

/** The buckets operations, reached through the client's `buckets`. */
export class Buckets {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/harbors/{harbor_id}/buckets`. */
  public list(
    harborId: string,
    options?: BucketsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<HfBucketView[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/harbors/{harbor_id}/buckets");

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("name", options?.name);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => HfBucketViewSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/buckets`. */
  public create(
    harborId: string,
    createHfBucketRequest: CreateHfBucketRequest,
    requestOptions?: RequestOptions
  ): APIPromise<HfBucketView> {
    const request = new HyperfluidRequest("POST", "/api/v1/harbors/{harbor_id}/buckets");

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(CreateHfBucketRequestSerializer.serialize(createHfBucketRequest));
    return request.send(this.requestCtx, HfBucketViewSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`. */
  public retrieve(
    harborId: string,
    bucketName: string,
    requestOptions?: RequestOptions
  ): APIPromise<HfBucketDetail> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    return request.send(this.requestCtx, HfBucketDetailSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`. */
  public delete(
    harborId: string,
    bucketName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`. */
  public update(
    harborId: string,
    bucketName: string,
    patchHfBucketRequest: PatchHfBucketRequest,
    requestOptions?: RequestOptions
  ): APIPromise<HfBucketView> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(PatchHfBucketRequestSerializer.serialize(patchHfBucketRequest));
    return request.send(this.requestCtx, HfBucketViewSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export`. */
  public archiveExport(
    harborId: string,
    bucketName: string,
    archiveExportRequest: ArchiveExportRequest,
    requestOptions?: RequestOptions
  ): APIPromise<BucketArchiveOperation> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(ArchiveExportRequestSerializer.serialize(archiveExportRequest));
    return request.send(
      this.requestCtx,
      BucketArchiveOperationSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import`. */
  public archiveImport(
    harborId: string,
    bucketName: string,
    archiveImportRequest: ArchiveImportRequest,
    requestOptions?: RequestOptions
  ): APIPromise<BucketArchiveOperation> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(ArchiveImportRequestSerializer.serialize(archiveImportRequest));
    return request.send(
      this.requestCtx,
      BucketArchiveOperationSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart`. */
  public archiveImportAbortMultipart(
    harborId: string,
    bucketName: string,
    abortMultipartUploadRequest: AbortMultipartUploadRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(
      AbortMultipartUploadRequestSerializer.serialize(abortMultipartUploadRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart`. */
  public archiveImportCompleteMultipart(
    harborId: string,
    bucketName: string,
    completeMultipartUploadRequest: CompleteMultipartUploadRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(
      CompleteMultipartUploadRequestSerializer.serialize(completeMultipartUploadRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare`. */
  public archiveImportPrepare(
    harborId: string,
    bucketName: string,
    prepareArchiveImportRequest: PrepareArchiveImportRequest,
    requestOptions?: RequestOptions
  ): APIPromise<PrepareArchiveImportResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(
      PrepareArchiveImportRequestSerializer.serialize(prepareArchiveImportRequest)
    );
    return request.send(
      this.requestCtx,
      PrepareArchiveImportResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations`. */
  public archiveOperations(
    harborId: string,
    bucketName: string,
    options?: BucketsArchiveOperationsOptions,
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
      (json: any[]) => json.map((item) => BucketArchiveOperationSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}`. */
  public retrieveArchiveOperation(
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
  public downloadArchiveOperation(
    harborId: string,
    bucketName: string,
    operationId: string,
    options?: BucketsDownloadArchiveOperationOptions,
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

  /**
   * Returns the harbor RGW **tenant-owner** access/secret key
   * (`s3:*` on every bucket in the tenant, not just this one). Requires
   * `bucket:credentials_read` (Owner tier) — deliberately stricter than
   * `bucket:read`, which only gates metadata.
   */
  public listCredentials(
    harborId: string,
    bucketName: string,
    requestOptions?: RequestOptions
  ): APIPromise<BucketCredentials> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/credentials"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    return request.send(
      this.requestCtx,
      BucketCredentialsSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`. */
  public listObjects(
    harborId: string,
    bucketName: string,
    options?: BucketsListObjectsOptions,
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
  public deleteObjects(
    harborId: string,
    bucketName: string,
    options: BucketsDeleteObjectsOptions,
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

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download`. */
  public downloadObject(
    harborId: string,
    bucketName: string,
    options: BucketsDownloadObjectOptions,
    requestOptions?: RequestOptions
  ): APIPromise<Uint8Array> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("key", options.key);
    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload`. */
  public uploadObject(
    harborId: string,
    bucketName: string,
    options: BucketsUploadObjectOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setQueryParam("key", options.key);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
