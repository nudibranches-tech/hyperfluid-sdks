// this file is @generated

import {
  type S3SessionCredentials,
  S3SessionCredentialsSerializer,
} from "../models/s3SessionCredentials.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `create`. */
export interface S3SessionsCreateOptions {
  zoneId?: string | undefined;
}

/**
 * The s3 sessions operations, reached through the client's `s3Sessions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class S3Sessions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/harbors/{harbor_id}/s3-sessions`. */
  public create(
    harborId: string,
    options?: S3SessionsCreateOptions,
    requestOptions?: RequestOptions
  ): APIPromise<S3SessionCredentials> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/harbors/{harbor_id}/s3-sessions"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("zone_id", options?.zoneId);
    return request.send(
      this.requestCtx,
      S3SessionCredentialsSerializer.parse,
      requestOptions
    );
  }
}
