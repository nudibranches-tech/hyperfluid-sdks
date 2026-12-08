// this file is @generated

import {
  type DigestSignaturesRequest,
  DigestSignaturesRequestSerializer,
} from "../models/digestSignaturesRequest.js";
import {
  type DigestSignaturesResponse,
  DigestSignaturesResponseSerializer,
} from "../models/digestSignaturesResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The image trust operations, reached through the client's `imageTrust`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ImageTrust {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Whether each digest is signed by a signer trusted for the organization,
   * and by whom.
   */
  public createDigest(
    organizationId: string,
    digestSignaturesRequest: DigestSignaturesRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DigestSignaturesResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/image-trust/digests"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(DigestSignaturesRequestSerializer.serialize(digestSignaturesRequest));
    return request.send(
      this.requestCtx,
      DigestSignaturesResponseSerializer.parse,
      requestOptions
    );
  }
}
