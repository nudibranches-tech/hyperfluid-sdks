// this file is @generated

import {
  type AddUserAttributeRequest,
  AddUserAttributeRequestSerializer,
} from "../models/addUserAttributeRequest.js";
import {
  type ListUserAttributesResponse,
  ListUserAttributesResponseSerializer,
} from "../models/listUserAttributesResponse.js";
import {
  type OrgUserAttributesResponse,
  OrgUserAttributesResponseSerializer,
} from "../models/orgUserAttributesResponse.js";
import {
  type SetUserAttributesRequest,
  SetUserAttributesRequestSerializer,
} from "../models/setUserAttributesRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The user attributes operations, reached through the client's `userAttributes`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class UserAttributes {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * List all user attributes for an organization.
   *
   * Returns all users and their attributes for the specified organization.
   * This is useful for administrative views showing all user access configurations.
   * Only organization viewers and above can access this endpoint.
   */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrgUserAttributesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/user-attributes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrgUserAttributesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * List all attributes for a user in an organization.
   *
   * Returns all RLS attributes assigned to the user in the specified organization.
   * Attributes are in `namespace::value` format (e.g., `region::occitanie`).
   */
  public listOrganizationUserAttributes(
    organizationId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ListUserAttributesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/users/{user_id}/attributes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    return request.send(
      this.requestCtx,
      ListUserAttributesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Set all attributes for a user (replaces existing).
   *
   * Replaces all existing attributes for the user with the provided list.
   * All attributes must be in valid `namespace::value` format.
   * Only organization owners can perform this operation.
   */
  public updateOrganizationUserAttributes(
    organizationId: string,
    userId: string,
    setUserAttributesRequest: SetUserAttributesRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/users/{user_id}/attributes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setBody(
      SetUserAttributesRequestSerializer.serialize(setUserAttributesRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Add a single attribute to a user.
   *
   * Adds a new attribute to the user's existing attributes.
   * The attribute must be in valid `namespace::value` format.
   * If the attribute already exists, this is a no-op.
   * Only organization owners can perform this operation.
   */
  public createOrganizationUserAttribute(
    organizationId: string,
    userId: string,
    addUserAttributeRequest: AddUserAttributeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/users/{user_id}/attributes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setBody(AddUserAttributeRequestSerializer.serialize(addUserAttributeRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Remove a single attribute from a user.
   *
   * Removes the specified attribute from the user.
   * The attribute path parameter must be URL-encoded (e.g., `region%3A%3Aoccitanie`).
   * Only organization owners can perform this operation.
   */
  public deleteOrganizationUserAttribute(
    organizationId: string,
    userId: string,
    attribute: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/users/{user_id}/attributes/{attribute}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("user_id", userId, "simple", false);
    request.setPathParam("attribute", attribute);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
