// this file is @generated

import {
  type IssueScopedS3KeyRequest,
  IssueScopedS3KeyRequestSerializer,
} from "../models/issueScopedS3KeyRequest.js";
import {
  type IssuedScopedS3Key,
  IssuedScopedS3KeySerializer,
} from "../models/issuedScopedS3Key.js";
import { S3LongLivedKeysS3Keys } from "./s3LongLivedKeysS3Keys.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The s3 long lived keys operations, reached through the client's `s3LongLivedKeys`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class S3LongLivedKeys {
  private _s3Keys?: S3LongLivedKeysS3Keys;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The s3 keys operations. */
  public get s3Keys(): S3LongLivedKeysS3Keys {
    this._s3Keys ??= new S3LongLivedKeysS3Keys(this.requestCtx);
    return this._s3Keys;
  }

  /**
   * Issue a long-lived S3 key confined to one or more buckets (optionally to
   * prefixes under each) and a chosen set of data-plane verbs shared across all
   * of them.
   *
   * A dedicated service account is created with exactly the requested grants, and the key
   * is issued for it. The account belongs to the organization: revoke the key, or delete
   * the account, to end the access.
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
