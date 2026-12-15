// this file is @generated

import {
  type CustomerOrganization,
  CustomerOrganizationSerializer,
} from "../models/customerOrganization.js";
import {
  type CustomerOrganizationUpdate,
  CustomerOrganizationUpdateSerializer,
} from "../models/customerOrganizationUpdate.js";
import {
  type OrganizationConnectionSpec,
  OrganizationConnectionSpecSerializer,
} from "../models/organizationConnectionSpec.js";
import {
  type OrganizationCreate,
  OrganizationCreateSerializer,
} from "../models/organizationCreate.js";
import {
  type PageCustomerOrganization,
  PageCustomerOrganizationSerializer,
} from "../models/pageCustomerOrganization.js";
import { UserPoolsOrganizationsInvitations } from "./userPoolsOrganizationsInvitations.js";
import { UserPoolsOrganizationsMembers } from "./userPoolsOrganizationsMembers.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface UserPoolsOrganizationsListOptions {
  search?: string | undefined;
  first?: number | undefined;
  max?: number | undefined;
}

/**
 * The user pools organizations operations, reached through the client's `userPools.organizations`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class UserPoolsOrganizations {
  private _invitations?: UserPoolsOrganizationsInvitations;
  private _members?: UserPoolsOrganizationsMembers;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The invitations operations. */
  public get invitations(): UserPoolsOrganizationsInvitations {
    this._invitations ??= new UserPoolsOrganizationsInvitations(this.requestCtx);
    return this._invitations;
  }

  /** The members operations. */
  public get members(): UserPoolsOrganizationsMembers {
    this._members ??= new UserPoolsOrganizationsMembers(this.requestCtx);
    return this._members;
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations`. */
  public list(
    organizationId: string,
    harborId: string,
    poolName: string,
    options?: UserPoolsOrganizationsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PageCustomerOrganization> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("first", options?.first);
    request.setQueryParam("max", options?.max);
    return request.send(
      this.requestCtx,
      PageCustomerOrganizationSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations`. */
  public create(
    organizationId: string,
    harborId: string,
    poolName: string,
    organizationCreate: OrganizationCreate,
    requestOptions?: RequestOptions
  ): APIPromise<CustomerOrganization> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setBody(OrganizationCreateSerializer.serialize(organizationCreate));
    return request.send(
      this.requestCtx,
      CustomerOrganizationSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CustomerOrganization> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    return request.send(
      this.requestCtx,
      CustomerOrganizationSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}`. */
  public delete(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}`. */
  public update(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    customerOrganizationUpdate: CustomerOrganizationUpdate,
    requestOptions?: RequestOptions
  ): APIPromise<CustomerOrganization> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    request.setBody(
      CustomerOrganizationUpdateSerializer.serialize(customerOrganizationUpdate)
    );
    return request.send(
      this.requestCtx,
      CustomerOrganizationSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection`. */
  public updateConnection(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    organizationConnectionSpec: OrganizationConnectionSpec,
    requestOptions?: RequestOptions
  ): APIPromise<CustomerOrganization> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    request.setBody(
      OrganizationConnectionSpecSerializer.serialize(organizationConnectionSpec)
    );
    return request.send(
      this.requestCtx,
      CustomerOrganizationSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection`. */
  public deleteConnection(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CustomerOrganization> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/connection"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    return request.send(
      this.requestCtx,
      CustomerOrganizationSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify`. */
  public verifyDomain(
    organizationId: string,
    harborId: string,
    poolName: string,
    orgId: string,
    domain: string,
    requestOptions?: RequestOptions
  ): APIPromise<CustomerOrganization> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/organizations/{org_id}/domains/{domain}/verify"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("pool_name", poolName);
    request.setPathParam("org_id", orgId);
    request.setPathParam("domain", domain);
    return request.send(
      this.requestCtx,
      CustomerOrganizationSerializer.parse,
      requestOptions
    );
  }
}
