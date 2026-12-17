// this file is @generated

import {
  type ApiKeyResponse,
  ApiKeyResponseSerializer,
} from "../models/apiKeyResponse.js";
import {
  type CreateApiKeyRequest,
  CreateApiKeyRequestSerializer,
} from "../models/createApiKeyRequest.js";
import {
  type CreateApiKeyResponse,
  CreateApiKeyResponseSerializer,
} from "../models/createApiKeyResponse.js";
import {
  type UpdateApiKeyRequest,
  UpdateApiKeyRequestSerializer,
} from "../models/updateApiKeyRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The api keys operations, reached through the client's `apiKeys`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ApiKeys {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/api-keys`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ApiKeyResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/api-keys"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ApiKeyResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/api-keys`. */
  public create(
    organizationId: string,
    createApiKeyRequest: CreateApiKeyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CreateApiKeyResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/api-keys"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateApiKeyRequestSerializer.serialize(createApiKeyRequest));
    return request.send(
      this.requestCtx,
      CreateApiKeyResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}`. */
  public revoke(
    organizationId: string,
    keyId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/api-keys/{key_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("key_id", keyId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/api-keys/{key_id}`. */
  public update(
    organizationId: string,
    keyId: string,
    updateApiKeyRequest: UpdateApiKeyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ApiKeyResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/api-keys/{key_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("key_id", keyId, "simple", false);
    request.setBody(UpdateApiKeyRequestSerializer.serialize(updateApiKeyRequest));
    return request.send(this.requestCtx, ApiKeyResponseSerializer.parse, requestOptions);
  }
}
