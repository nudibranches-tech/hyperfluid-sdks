// this file is @generated

import {
  type AbortMultipartUploadRequest,
  AbortMultipartUploadRequestSerializer,
} from "../models/abortMultipartUploadRequest.js";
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
  type BucketLifecycleResponse,
  BucketLifecycleResponseSerializer,
} from "../models/bucketLifecycleResponse.js";
import {
  type BucketObjectLockResponse,
  BucketObjectLockResponseSerializer,
} from "../models/bucketObjectLockResponse.js";
import {
  type BucketVersioningResponse,
  BucketVersioningResponseSerializer,
} from "../models/bucketVersioningResponse.js";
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
import {
  type SetBucketLifecycleRequest,
  SetBucketLifecycleRequestSerializer,
} from "../models/setBucketLifecycleRequest.js";
import {
  type SetBucketObjectLockRequest,
  SetBucketObjectLockRequestSerializer,
} from "../models/setBucketObjectLockRequest.js";
import {
  type SetBucketVersioningRequest,
  SetBucketVersioningRequestSerializer,
} from "../models/setBucketVersioningRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { BucketsArchiveOperations } from "./bucketsArchiveOperations.js";
import { BucketsObjects } from "./bucketsObjects.js";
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

/**
 * The buckets operations, reached through the client's `buckets`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Buckets {
  private _archiveOperations?: BucketsArchiveOperations;
  private _objects?: BucketsObjects;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The archive operations operations. */
  public get archiveOperations(): BucketsArchiveOperations {
    this._archiveOperations ??= new BucketsArchiveOperations(this.requestCtx);
    return this._archiveOperations;
  }

  /** The objects operations. */
  public get objects(): BucketsObjects {
    this._objects ??= new BucketsObjects(this.requestCtx);
    return this._objects;
  }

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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          HfBucketViewSerializer.parse(item, decodePath(p, i))
        ),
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

  /**
   * Returns a bucket-scoped s0 gateway key: a stable, platform-provisioned
   * identity (`PlatformS3Consumer::BucketCredentialsReveal`) holding the full
   * data-plane verb set on this ONE bucket, in place of the harbor-wide RGW
   * tenant-owner key this replaced. Requires `bucket:credentials_read` (Owner
   * tier) — deliberately stricter than `bucket:read`, which only gates
   * metadata.
   *
   * Idempotent, like the static secret it replaces: the identity and its key
   * are ensured, not recreated, so a repeat call returns the SAME credential
   * until it is rotated or revoked.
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

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle`. */
  public retrieveLifecycle(
    harborId: string,
    bucketName: string,
    requestOptions?: RequestOptions
  ): APIPromise<BucketLifecycleResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    return request.send(
      this.requestCtx,
      BucketLifecycleResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Replaces the bucket's lifecycle rules. A rule that deletes previous
   * versions, or expires anything on a locked bucket, also needs
   * `bucket:protection_update`. The answer comes once the backend holds the
   * rules.
   */
  public updateLifecycle(
    harborId: string,
    bucketName: string,
    setBucketLifecycleRequest: SetBucketLifecycleRequest,
    requestOptions?: RequestOptions
  ): APIPromise<BucketLifecycleResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(
      SetBucketLifecycleRequestSerializer.serialize(setBucketLifecycleRequest)
    );
    return request.send(
      this.requestCtx,
      BucketLifecycleResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Removes every lifecycle rule of the bucket. Allowed while the
   * organization's storage is frozen: removing a rule only keeps data. With
   * the zone's lifecycle unavailable or the rules refused, the setting is
   * removed altogether, so the bucket's other changes stop waiting on it.
   */
  public deleteLifecycle(
    harborId: string,
    bucketName: string,
    requestOptions?: RequestOptions
  ): APIPromise<BucketLifecycleResponse> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    return request.send(
      this.requestCtx,
      BucketLifecycleResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock`. */
  public retrieveObjectLock(
    harborId: string,
    bucketName: string,
    requestOptions?: RequestOptions
  ): APIPromise<BucketObjectLockResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    return request.send(
      this.requestCtx,
      BucketObjectLockResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Sets or clears the default retention of a locked bucket. The lock itself
   * cannot be removed: there is no DELETE.
   */
  public updateObjectLock(
    harborId: string,
    bucketName: string,
    setBucketObjectLockRequest: SetBucketObjectLockRequest,
    requestOptions?: RequestOptions
  ): APIPromise<BucketObjectLockResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(
      SetBucketObjectLockRequestSerializer.serialize(setBucketObjectLockRequest)
    );
    return request.send(
      this.requestCtx,
      BucketObjectLockResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Removes the bucket's tags. With the zone's tagging available the tag set
   * is emptied; with it unavailable (a create-time tag set the zone refused)
   * the setting is removed altogether, so the bucket's other changes stop
   * waiting on it.
   */
  public deleteTags(
    harborId: string,
    bucketName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning`. */
  public retrieveVersioning(
    harborId: string,
    bucketName: string,
    requestOptions?: RequestOptions
  ): APIPromise<BucketVersioningResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    return request.send(
      this.requestCtx,
      BucketVersioningResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Enables or suspends versioning, or (`unset`) removes a versioning setting
   * the backend never held. The answer comes once the storage backend holds
   * the new state, so the returned status is the applied one.
   */
  public updateVersioning(
    harborId: string,
    bucketName: string,
    setBucketVersioningRequest: SetBucketVersioningRequest,
    requestOptions?: RequestOptions
  ): APIPromise<BucketVersioningResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(
      SetBucketVersioningRequestSerializer.serialize(setBucketVersioningRequest)
    );
    return request.send(
      this.requestCtx,
      BucketVersioningResponseSerializer.parse,
      requestOptions
    );
  }
}
