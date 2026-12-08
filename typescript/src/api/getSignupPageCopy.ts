// this file is @generated

import {
  type PublicSignupPageCopy,
  PublicSignupPageCopySerializer,
} from "../models/publicSignupPageCopy.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The get signup page copy operations, reached through the client's `getSignupPageCopy`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class GetSignupPageCopy {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The platform's copy overrides for the public pages, shaped as i18next
   * resource bundles the SPA merges over its own.
   *
   * Unauthenticated by construction: this is what an anonymous visitor reads
   * before any account exists. It returns nothing but copy a platform admin
   * deliberately published, and an empty object on a deployment that never
   * customised it — in which case the pages render the wording shipped in the
   * bundle, which is also what happens if this call fails.
   */
  public retrieveSignupPageCopy(
    locale: string,
    requestOptions?: RequestOptions
  ): APIPromise<PublicSignupPageCopy> {
    const request = new HyperfluidRequest("GET", "/api/v1/signup-page-copy/{locale}");

    request.setPathParam("locale", locale);
    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      PublicSignupPageCopySerializer.parse,
      requestOptions
    );
  }
}
