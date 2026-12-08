// this file is @generated

import {
  type PublicSignupPageSettings,
  PublicSignupPageSettingsSerializer,
} from "../models/publicSignupPageSettings.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The get signup page settings operations, reached through the client's `getSignupPageSettings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class GetSignupPageSettings {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * What the public pages show besides their copy: the partner logos, the
   * background, how the signup form asks each field with the choices it offers,
   * and the environment sizes offered.
   *
   * Unauthenticated: an anonymous visitor reads it before any account exists.
   * It never says which plan backs a size.
   */
  public listSignupPageSettings(
    requestOptions?: RequestOptions
  ): APIPromise<PublicSignupPageSettings> {
    const request = new HyperfluidRequest("GET", "/api/v1/signup-page-settings");

    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      PublicSignupPageSettingsSerializer.parse,
      requestOptions
    );
  }
}
