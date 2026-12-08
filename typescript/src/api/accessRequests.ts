// this file is @generated

import {
  type ServiceAccountAccess,
  ServiceAccountAccessSerializer,
} from "../models/serviceAccountAccess.js";
import { AccessRequestsAccess } from "./accessRequestsAccess.js";
import { AccessRequestsApprovalRules } from "./accessRequestsApprovalRules.js";
import { AccessRequestsRequests } from "./accessRequestsRequests.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The access requests operations, reached through the client's `accessRequests`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AccessRequests {
  private _access?: AccessRequestsAccess;
  private _approvalRules?: AccessRequestsApprovalRules;
  private _requests?: AccessRequestsRequests;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The access operations. */
  public get access(): AccessRequestsAccess {
    this._access ??= new AccessRequestsAccess(this.requestCtx);
    return this._access;
  }

  /** The approval rules operations. */
  public get approvalRules(): AccessRequestsApprovalRules {
    this._approvalRules ??= new AccessRequestsApprovalRules(this.requestCtx);
    return this._approvalRules;
  }

  /** The requests operations. */
  public get requests(): AccessRequestsRequests {
    this._requests ??= new AccessRequestsRequests(this.requestCtx);
    return this._requests;
  }

  /**
   * The access of a service account and who can act as it.
   *
   * For a holder of `grant:read`: every line, and the members who hold
   * `service_account:manage_credentials` or `service_account:update` on the
   * account. An account of another organization answers 404.
   */
  public listOrganizationServiceAccountAccess(
    organizationId: string,
    serviceAccountId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ServiceAccountAccess> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/access"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    return request.send(
      this.requestCtx,
      ServiceAccountAccessSerializer.parse,
      requestOptions
    );
  }
}
