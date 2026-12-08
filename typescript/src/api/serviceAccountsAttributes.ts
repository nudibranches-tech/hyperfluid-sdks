// this file is @generated

import {
  type AddServiceAccountAttributeRequest,
  AddServiceAccountAttributeRequestSerializer,
} from "../models/addServiceAccountAttributeRequest.js";
import {
  type ServiceAccountAttributesResponse,
  ServiceAccountAttributesResponseSerializer,
} from "../models/serviceAccountAttributesResponse.js";
import {
  type SetServiceAccountAttributesRequest,
  SetServiceAccountAttributesRequestSerializer,
} from "../models/setServiceAccountAttributesRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The service accounts attributes operations, reached through the client's `serviceAccounts.attributes`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ServiceAccountsAttributes {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`. */
  public list(
    organizationId: string,
    serviceAccountId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ServiceAccountAttributesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    return request.send(
      this.requestCtx,
      ServiceAccountAttributesResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`. */
  public update(
    organizationId: string,
    serviceAccountId: string,
    setServiceAccountAttributesRequest: SetServiceAccountAttributesRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    request.setBody(
      SetServiceAccountAttributesRequestSerializer.serialize(
        setServiceAccountAttributesRequest
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`. */
  public create(
    organizationId: string,
    serviceAccountId: string,
    addServiceAccountAttributeRequest: AddServiceAccountAttributeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    request.setBody(
      AddServiceAccountAttributeRequestSerializer.serialize(
        addServiceAccountAttributeRequest
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}`. */
  public delete(
    organizationId: string,
    serviceAccountId: string,
    attribute: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    request.setPathParam("attribute", attribute);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
