// this file is @generated

import {
  type AddServiceAccountAttributeRequest,
  AddServiceAccountAttributeRequestSerializer,
} from "../models/addServiceAccountAttributeRequest.js";
import {
  type CreateServiceAccountCrdRequestBody,
  CreateServiceAccountCrdRequestBodySerializer,
} from "../models/createServiceAccountCrdRequestBody.js";
import {
  type DownloadServiceAccountResponse,
  DownloadServiceAccountResponseSerializer,
} from "../models/downloadServiceAccountResponse.js";
import {
  type ListServiceAccountsResponseData,
  ListServiceAccountsResponseDataSerializer,
} from "../models/listServiceAccountsResponseData.js";
import {
  type ServiceAccount,
  ServiceAccountSerializer,
} from "../models/serviceAccount.js";
import {
  type ServiceAccountAttributesResponse,
  ServiceAccountAttributesResponseSerializer,
} from "../models/serviceAccountAttributesResponse.js";
import {
  type ServiceAccountCrdConfig,
  ServiceAccountCrdConfigSerializer,
} from "../models/serviceAccountCrdConfig.js";
import {
  type SetServiceAccountAttributesRequest,
  SetServiceAccountAttributesRequestSerializer,
} from "../models/setServiceAccountAttributesRequest.js";
import {
  type UpdateServiceAccountCrdRequestBody,
  UpdateServiceAccountCrdRequestBodySerializer,
} from "../models/updateServiceAccountCrdRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface ServiceAccountsListOptions {
  name?: string | undefined;
}

/** The service accounts operations, reached through the client's `serviceAccounts`. */
export class ServiceAccounts {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/service-accounts/crd`. */
  public createCrd(
    organizationId: string,
    createServiceAccountCrdRequestBody: CreateServiceAccountCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ServiceAccount> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/service-accounts/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateServiceAccountCrdRequestBodySerializer.serialize(
        createServiceAccountCrdRequestBody
      )
    );
    return request.send(this.requestCtx, ServiceAccountSerializer.parse, requestOptions);
  }

  /**
   * Read the Keycloak-client settings of a service account.
   *
   * These live on the `ServiceAccount` CRD, not in the console database: the
   * database row holds identity and credential location, the CRD holds the
   * desired client configuration the operator reconciles into Keycloak.
   */
  public retrieveCrd(
    organizationId: string,
    clientId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ServiceAccountCrdConfig> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("client_id", clientId);
    return request.send(
      this.requestCtx,
      ServiceAccountCrdConfigSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}`. */
  public updateCrd(
    organizationId: string,
    clientId: string,
    updateServiceAccountCrdRequestBody: UpdateServiceAccountCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ServiceAccountCrdConfig> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("client_id", clientId);
    request.setBody(
      UpdateServiceAccountCrdRequestBodySerializer.serialize(
        updateServiceAccountCrdRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      ServiceAccountCrdConfigSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}`. */
  public deleteCrd(
    organizationId: string,
    clientId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("client_id", clientId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Request a new Keycloak client secret for a service account.
   *
   * Records the request on the CRD and returns immediately — the operator does
   * the rotation and republishes the credentials to the secret store. Poll the
   * client configuration endpoint and wait for `secret_rotation_pending` to clear
   * before downloading the new credentials.
   *
   * The previous secret stops working as soon as the operator applies this, so
   * every consumer has to be handed the new one.
   */
  public rotateSecretCrd(
    organizationId: string,
    clientId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ServiceAccountCrdConfig> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}/rotate-secret"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("client_id", clientId);
    return request.send(
      this.requestCtx,
      ServiceAccountCrdConfigSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`. */
  public listAttributes(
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
  public updateAttributes(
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
  public createAttribute(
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
  public deleteAttribute(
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

  /** `GET /api/v1/orgs/{organization_id}/service-accounts`. */
  public list(
    organizationId: string,
    options?: ServiceAccountsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ListServiceAccountsResponseData> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/service-accounts"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("name", options?.name);
    return request.send(
      this.requestCtx,
      ListServiceAccountsResponseDataSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`. */
  public download(
    organizationId: string,
    serviceAccountId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DownloadServiceAccountResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("service_account_id", serviceAccountId, "simple", false);
    return request.send(
      this.requestCtx,
      DownloadServiceAccountResponseSerializer.parse,
      requestOptions
    );
  }
}
