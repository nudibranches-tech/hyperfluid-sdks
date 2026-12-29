// this file is @generated

import {
  type EnrollIdentityLoginRequest,
  EnrollIdentityLoginRequestSerializer,
} from "../models/enrollIdentityLoginRequest.js";
import {
  type IdentityLoginInfo,
  IdentityLoginInfoSerializer,
} from "../models/identityLoginInfo.js";
import {
  type IssueTemporaryPasswordRequest,
  IssueTemporaryPasswordRequestSerializer,
} from "../models/issueTemporaryPasswordRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `revokeManagedPostgresqlTemporaryPassword`. */
export interface ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions {
  /**
   * Only the one asked for with this `password_id`. Whichever there is when
   * absent.
   */
  passwordId?: string | undefined;
}

/**
 * The managed postgresql identity login operations, reached through the client's `managedPostgresqlIdentityLogin`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ManagedPostgresqlIdentityLogin {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** What the caller needs to sign in to this database with the organization account. */
  public retrieveOrganizationManagedPostgresqlIdentityLogin(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IdentityLoginInfo> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      IdentityLoginInfoSerializer.parse,
      requestOptions
    );
  }

  /** Ask for a database role for the caller, named after their account. */
  public updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
    organizationId: string,
    instanceId: string,
    enrollIdentityLoginRequest: EnrollIdentityLoginRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IdentityLoginInfo> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      EnrollIdentityLoginRequestSerializer.serialize(enrollIdentityLoginRequest)
    );
    return request.send(
      this.requestCtx,
      IdentityLoginInfoSerializer.parse,
      requestOptions
    );
  }

  /** Give up the caller's own database role. */
  public deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Give the caller a temporary password for this database, in place of the one
   * they had. Enrols them if they were not.
   */
  public updateOrganizationManagedPostgresqlIdentityLoginPassword(
    organizationId: string,
    instanceId: string,
    issueTemporaryPasswordRequest: IssueTemporaryPasswordRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IdentityLoginInfo> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      IssueTemporaryPasswordRequestSerializer.serialize(issueTemporaryPasswordRequest)
    );
    return request.send(
      this.requestCtx,
      IdentityLoginInfoSerializer.parse,
      requestOptions
    );
  }

  /** Give up the caller's temporary password before its end. */
  public revokeManagedPostgresqlTemporaryPassword(
    organizationId: string,
    instanceId: string,
    options?: ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setQueryParam("password_id", options?.passwordId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
