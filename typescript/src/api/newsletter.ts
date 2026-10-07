// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The newsletter operations, reached through the client's `newsletter`. */
export class Newsletter {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Render the confirmation page.
   *
   * Deliberately does **not** opt anyone out. Corporate mail scanners, link
   * checkers and chat link-preview bots follow every URL in a message before a
   * human sees it; acting on the GET would unsubscribe people who never clicked.
   * The page's button issues the POST below.
   *
   * Answers 200 for an unknown token too. Telling a caller whether a token
   * exists turns this route into an oracle for guessing them, and there is
   * nothing a real recipient can do with the distinction anyway.
   */
  public retrieveUnsubscribe(
    token: string,
    requestOptions?: RequestOptions
  ): APIPromise<string> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/newsletter/unsubscribe/{token}"
    );

    request.setPathParam("token", token);
    return request.sendText(this.requestCtx, requestOptions);
  }

  /**
   * Record the opt-out.
   *
   * Serves two callers with one handler: the confirmation form above, and the
   * mail provider's RFC 8058 one-click POST (body `List-Unsubscribe=One-Click`,
   * which needs no parsing — the URL identifies the person, and there is only
   * one thing to do).
   *
   * Idempotent, and 200 whether or not the token matched: a recipient who
   * clicks twice, or whose provider POSTs after they already used the link, has
   * done nothing wrong and should see the same confirmation.
   */
  public updateUnsubscribe(
    token: string,
    requestOptions?: RequestOptions
  ): APIPromise<string> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/newsletter/unsubscribe/{token}"
    );

    request.setPathParam("token", token);
    return request.sendText(this.requestCtx, requestOptions);
  }
}
