// this file is @generated

import {
  type CreateServiceAccountCrdRequestBody,
  CreateServiceAccountCrdRequestBodySerializer,
} from "../models/createServiceAccountCrdRequestBody.js";
import {
  type ServiceAccount,
  ServiceAccountSerializer,
} from "../models/serviceAccount.js";
import {
  type ServiceAccountCrdConfig,
  ServiceAccountCrdConfigSerializer,
} from "../models/serviceAccountCrdConfig.js";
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

/**
 * The service accounts crd operations, reached through the client's `serviceAccounts.crd`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ServiceAccountsCrd {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/service-accounts/crd`. */
  public create(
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
  public retrieve(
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
  public update(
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
  public delete(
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
  public rotateSecret(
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
}
