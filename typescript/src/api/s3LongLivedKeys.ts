// this file is @generated

import {
  type IssueS3KeyRequest,
  IssueS3KeyRequestSerializer,
} from "../models/issueS3KeyRequest.js";
import {
  type IssueScopedS3KeyRequest,
  IssueScopedS3KeyRequestSerializer,
} from "../models/issueScopedS3KeyRequest.js";
import { type IssuedS3Key, IssuedS3KeySerializer } from "../models/issuedS3Key.js";
import {
  type IssuedScopedS3Key,
  IssuedScopedS3KeySerializer,
} from "../models/issuedScopedS3Key.js";
import { type RevokedS3Key, RevokedS3KeySerializer } from "../models/revokedS3Key.js";
import {
  type S3KeyListEntry,
  S3KeyListEntrySerializer,
} from "../models/s3KeyListEntry.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listHarborS3Keys`. */
export interface S3LongLivedKeysListHarborS3KeysOptions {
  zoneId?: string | undefined;
}

/** The query and header parameters of `revokeS3Key`. */
export interface S3LongLivedKeysRevokeS3KeyOptions {
  zoneId?: string | undefined;
}

/** The s3 long lived keys operations, reached through the client's `s3LongLivedKeys`. */
export class S3LongLivedKeys {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/harbors/{harbor_id}/s3-keys`. */
  public listHarborS3Keys(
    harborId: string,
    options?: S3LongLivedKeysListHarborS3KeysOptions,
    requestOptions?: RequestOptions
  ): APIPromise<S3KeyListEntry[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/harbors/{harbor_id}/s3-keys");

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("zone_id", options?.zoneId);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => S3KeyListEntrySerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/harbors/{harbor_id}/s3-keys`. */
  public createHarborS3Key(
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
  public revokeS3Key(
    harborId: string,
    keyId: string,
    options?: S3LongLivedKeysRevokeS3KeyOptions,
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

  /**
   * Issue a long-lived S3 key confined to one or more buckets (optionally to
   * prefixes under each) and a chosen set of data-plane verbs shared across all
   * of them.
   *
   * This is the "generate a scoped key" flow: rather than the caller bringing a
   * service account, the console creates a dedicated, customer-owned one carrying
   * exactly the requested grants and mints the key for it. The account is a normal
   * service account — visible in IAM, deletable by the customer — so revoking the
   * key is either revoking it or deleting the account. The grants are unanchored
   * (not platform-owned), so the customer keeps full control of them.
   *
   * The route resolves exactly ONE gateway target (one zone, hence one Ceph
   * `target.tenant`) for the whole request, so every bucket in `scopes` is
   * granted under that same tenant. This is correct only because all requested
   * buckets belong to that one resolved zone — the frontend must only ever offer
   * same-zone buckets in the picker. See [`scoped_bucket_paths`].
   *
   * If anything after the account is created fails, the account is torn down
   * best-effort so a half-provisioned identity is not left behind.
   */
  public createHarborScopedS3Key(
    harborId: string,
    issueScopedS3KeyRequest: IssueScopedS3KeyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IssuedScopedS3Key> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/scoped-s3-keys"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(IssueScopedS3KeyRequestSerializer.serialize(issueScopedS3KeyRequest));
    return request.send(
      this.requestCtx,
      IssuedScopedS3KeySerializer.parse,
      requestOptions
    );
  }
}
