// this file is @generated

import {
  type AccountOverview,
  AccountOverviewSerializer,
} from "../models/accountOverview.js";
import {
  type AccountSession,
  AccountSessionSerializer,
} from "../models/accountSession.js";
import { type ConnectedApp, ConnectedAppSerializer } from "../models/connectedApp.js";
import {
  type RevokeSessionsResponse,
  RevokeSessionsResponseSerializer,
} from "../models/revokeSessionsResponse.js";
import {
  type UpdateAccountProfile,
  UpdateAccountProfileSerializer,
} from "../models/updateAccountProfile.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The account operations, reached through the client's `account`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Account {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Get the caller's account: profile, sign-in methods and linked identity providers. */
  public retrieve(requestOptions?: RequestOptions): APIPromise<AccountOverview> {
    const request = new HyperfluidRequest("GET", "/api/v1/users/me/account");

    return request.send(this.requestCtx, AccountOverviewSerializer.parse, requestOptions);
  }

  /** List the apps signed in as the caller or approved by them: `hfctl` and AI agents. */
  public listUsersConnectedApps(
    requestOptions?: RequestOptions
  ): APIPromise<ConnectedApp[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/users/me/connected-apps");

    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ConnectedAppSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Disconnect an app everywhere it is signed in as the caller. Browsers stay
   * signed in, and the app has to be approved again at its next sign-in.
   */
  public disconnectMyApp(
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/users/me/connected-apps/{app_id}"
    );

    request.setPathParam("app_id", appId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Sign an app out of one of the caller's sessions, unless something else is
   * signed in through that session.
   */
  public deleteUserConnectedAppSession(
    appId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/users/me/connected-apps/{app_id}/sessions/{session_id}"
    );

    request.setPathParam("app_id", appId);
    request.setPathParam("session_id", sessionId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** Unlink one of the caller's identity providers. */
  public unlinkMyIdentityProvider(
    alias: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/users/me/identity-providers/{alias}"
    );

    request.setPathParam("alias", alias);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Update the caller's first and last name.
   *
   * The console picks the new name up from the next token the user is issued.
   */
  public updateUsersProfile(
    updateAccountProfile: UpdateAccountProfile,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("PUT", "/api/v1/users/me/profile");

    request.setBody(UpdateAccountProfileSerializer.serialize(updateAccountProfile));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** List the caller's signed-in sessions, most recently used first. */
  public listUsersSessions(
    requestOptions?: RequestOptions
  ): APIPromise<AccountSession[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/users/me/sessions");

    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AccountSessionSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** Sign out every session of the caller except the current one. */
  public revokeMyOtherSessions(
    requestOptions?: RequestOptions
  ): APIPromise<RevokeSessionsResponse> {
    const request = new HyperfluidRequest("DELETE", "/api/v1/users/me/sessions");

    return request.send(
      this.requestCtx,
      RevokeSessionsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Sign out one of the caller's other sessions. */
  public revokeMySession(
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/users/me/sessions/{session_id}"
    );

    request.setPathParam("session_id", sessionId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
