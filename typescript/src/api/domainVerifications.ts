// this file is @generated

import {
  type CreateDomainVerificationRequestBody,
  CreateDomainVerificationRequestBodySerializer,
} from "../models/createDomainVerificationRequestBody.js";
import {
  type DomainVerificationResponse,
  DomainVerificationResponseSerializer,
} from "../models/domainVerificationResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The domain verifications operations, reached through the client's `domainVerifications`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DomainVerifications {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/domains`. */
  public listOrganizationDomains(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DomainVerificationResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/domains"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DomainVerificationResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/domains`. */
  public createOrganizationDomain(
    organizationId: string,
    createDomainVerificationRequestBody: CreateDomainVerificationRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<DomainVerificationResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/domains"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateDomainVerificationRequestBodySerializer.serialize(
        createDomainVerificationRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      DomainVerificationResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/domains/{id}`. */
  public retrieveOrganizationDomain(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<DomainVerificationResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/domains/{id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      DomainVerificationResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/domains/{id}`. */
  public deleteOrganizationDomain(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/domains/{id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token`. */
  public rotateTokenOrganizationDomain(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<DomainVerificationResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/domains/{id}/rotate-token"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      DomainVerificationResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now`. */
  public verifyNowOrganizationDomain(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<DomainVerificationResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/domains/{id}/verify-now"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      DomainVerificationResponseSerializer.parse,
      requestOptions
    );
  }
}
