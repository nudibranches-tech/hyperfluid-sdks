// this file is @generated

import {
  type IssueS3KeyRequest,
  IssueS3KeyRequestSerializer,
} from "../models/issueS3KeyRequest.js";
import { type IssuedS3Key, IssuedS3KeySerializer } from "../models/issuedS3Key.js";
import { type RevokedS3Key, RevokedS3KeySerializer } from "../models/revokedS3Key.js";
import {
  type S3KeyListEntry,
  S3KeyListEntrySerializer,
} from "../models/s3KeyListEntry.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface S3LongLivedKeysS3KeysListOptions {
  zoneId?: string | undefined;
}

/** The query and header parameters of `revoke`. */
export interface S3LongLivedKeysS3KeysRevokeOptions {
  zoneId?: string | undefined;
}

/**
 * The s3 long lived keys s3 keys operations, reached through the client's `s3LongLivedKeys.s3Keys`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class S3LongLivedKeysS3Keys {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/harbors/{harbor_id}/s3-keys`. */
  public list(
    harborId: string,
    options?: S3LongLivedKeysS3KeysListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<S3KeyListEntry[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/harbors/{harbor_id}/s3-keys");

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("zone_id", options?.zoneId);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          S3KeyListEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/s3-keys`. */
  public create(
    harborId: string,
    issueS3KeyRequest: IssueS3KeyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IssuedS3Key> {
    const request = new HyperfluidRequest("POST", "/api/v1/harbors/{harbor_id}/s3-keys");

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(IssueS3KeyRequestSerializer.serialize(issueS3KeyRequest));
    return request.send(this.requestCtx, IssuedS3KeySerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}`. */
  public revoke(
    harborId: string,
    keyId: string,
    options?: S3LongLivedKeysS3KeysRevokeOptions,
    requestOptions?: RequestOptions
  ): APIPromise<RevokedS3Key> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/s3-keys/{key_id}"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("key_id", keyId, "simple", false);
    request.setQueryParam("zone_id", options?.zoneId);
    return request.send(this.requestCtx, RevokedS3KeySerializer.parse, requestOptions);
  }
}
