// this file is @generated

import {
  type CreateIdentityProviderRequest,
  CreateIdentityProviderRequestSerializer,
} from "../models/createIdentityProviderRequest.js";
import {
  type IdentityProvider,
  IdentityProviderSerializer,
} from "../models/identityProvider.js";
import {
  type IdentityProviderList,
  IdentityProviderListSerializer,
} from "../models/identityProviderList.js";
import {
  type ImportSamlMetadataRequest,
  ImportSamlMetadataRequestSerializer,
} from "../models/importSamlMetadataRequest.js";
import { type SamlMetadata, SamlMetadataSerializer } from "../models/samlMetadata.js";
import {
  type UpdateIdentityProviderRequest,
  UpdateIdentityProviderRequestSerializer,
} from "../models/updateIdentityProviderRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The identity providers operations, reached through the client's `identityProviders`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IdentityProviders {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/identity-providers`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IdentityProviderList> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/identity-providers"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      IdentityProviderListSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/identity-providers`. */
  public create(
    organizationId: string,
    createIdentityProviderRequest: CreateIdentityProviderRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IdentityProvider> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/identity-providers"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateIdentityProviderRequestSerializer.serialize(createIdentityProviderRequest)
    );
    return request.send(
      this.requestCtx,
      IdentityProviderSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/identity-providers/saml-metadata`. */
  public samlMetadata(
    organizationId: string,
    importSamlMetadataRequest: ImportSamlMetadataRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SamlMetadata> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/identity-providers/saml-metadata"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      ImportSamlMetadataRequestSerializer.serialize(importSamlMetadataRequest)
    );
    return request.send(this.requestCtx, SamlMetadataSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/identity-providers/{alias}`. */
  public retrieve(
    organizationId: string,
    alias: string,
    requestOptions?: RequestOptions
  ): APIPromise<IdentityProvider> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/identity-providers/{alias}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("alias", alias);
    return request.send(
      this.requestCtx,
      IdentityProviderSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/identity-providers/{alias}`. */
  public update(
    organizationId: string,
    alias: string,
    updateIdentityProviderRequest: UpdateIdentityProviderRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IdentityProvider> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/identity-providers/{alias}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("alias", alias);
    request.setBody(
      UpdateIdentityProviderRequestSerializer.serialize(updateIdentityProviderRequest)
    );
    return request.send(
      this.requestCtx,
      IdentityProviderSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/identity-providers/{alias}`. */
  public delete(
    organizationId: string,
    alias: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/identity-providers/{alias}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("alias", alias);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
