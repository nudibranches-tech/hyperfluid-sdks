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
   * Unauthenticated. Returns an empty object when the copy was never customised.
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
