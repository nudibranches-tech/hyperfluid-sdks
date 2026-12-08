// this file is @generated

import {
  type ContextProviderResponse,
  ContextProviderResponseSerializer,
} from "../models/contextProviderResponse.js";
import {
  type ContextualRestrictionResponse,
  ContextualRestrictionResponseSerializer,
} from "../models/contextualRestrictionResponse.js";
import {
  type CreateContextProviderBody,
  CreateContextProviderBodySerializer,
} from "../models/createContextProviderBody.js";
import {
  type CreateContextualRestrictionBody,
  CreateContextualRestrictionBodySerializer,
} from "../models/createContextualRestrictionBody.js";
import {
  type EffectiveSecuritySettingsResponse,
  EffectiveSecuritySettingsResponseSerializer,
} from "../models/effectiveSecuritySettingsResponse.js";
import {
  type ListContextProvidersResponse,
  ListContextProvidersResponseSerializer,
} from "../models/listContextProvidersResponse.js";
import {
  type ListContextualRestrictionsResponse,
  ListContextualRestrictionsResponseSerializer,
} from "../models/listContextualRestrictionsResponse.js";
import {
  type UpdateContextProviderBody,
  UpdateContextProviderBodySerializer,
} from "../models/updateContextProviderBody.js";
import {
  type UpdateContextualRestrictionBody,
  UpdateContextualRestrictionBodySerializer,
} from "../models/updateContextualRestrictionBody.js";
import {
  type UserContextResponse,
  UserContextResponseSerializer,
} from "../models/userContextResponse.js";
import { SecuritySettings } from "./securitySettings.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listOrgContextualRestrictions`. */
export interface SecurityApiListOrgContextualRestrictionsOptions {
  /** Filter by DataDock ID */
  dataDockId?: string | undefined;
}

/** The query and header parameters of `createOrgContextualRestriction`. */
export interface SecurityApiCreateOrgContextualRestrictionOptions {
  /** DataDock ID (optional for org-level) */
  dataDockId?: string | undefined;
}

/**
 * The security api operations, reached through the client's `securityApi`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SecurityApi {
  private _settings?: SecuritySettings;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The settings operations. */
  public get settings(): SecuritySettings {
    this._settings ??= new SecuritySettings(this.requestCtx);
    return this._settings;
  }

  /** Get a context provider by ID. */
  public retrieveContextProvider(
    providerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContextProviderResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/context-providers/{provider_id}"
    );

    request.setStyledPathParam("provider_id", providerId, "simple", false);
    return request.send(
      this.requestCtx,
      ContextProviderResponseSerializer.parse,
      requestOptions
    );
  }

  /** Update a context provider. */
  public updateContextProvider(
    providerId: string,
    updateContextProviderBody: UpdateContextProviderBody,
    requestOptions?: RequestOptions
  ): APIPromise<ContextProviderResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/context-providers/{provider_id}"
    );

    request.setStyledPathParam("provider_id", providerId, "simple", false);
    request.setBody(
      UpdateContextProviderBodySerializer.serialize(updateContextProviderBody)
    );
    return request.send(
      this.requestCtx,
      ContextProviderResponseSerializer.parse,
      requestOptions
    );
  }

  /** Delete a context provider. */
  public deleteContextProvider(
    providerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/context-providers/{provider_id}"
    );

    request.setStyledPathParam("provider_id", providerId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** Trigger a manual sync for a context provider. */
  public syncContextProvider(
    providerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/context-providers/{provider_id}/sync"
    );

    request.setStyledPathParam("provider_id", providerId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** Get a contextual restriction by ID. */
  public retrieveContextualRestriction(
    restrictionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContextualRestrictionResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/contextual-restrictions/{restriction_id}"
    );

    request.setStyledPathParam("restriction_id", restrictionId, "simple", false);
    return request.send(
      this.requestCtx,
      ContextualRestrictionResponseSerializer.parse,
      requestOptions
    );
  }

  /** Update a contextual restriction. */
  public updateContextualRestriction(
    restrictionId: string,
    updateContextualRestrictionBody: UpdateContextualRestrictionBody,
    requestOptions?: RequestOptions
  ): APIPromise<ContextualRestrictionResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/contextual-restrictions/{restriction_id}"
    );

    request.setStyledPathParam("restriction_id", restrictionId, "simple", false);
    request.setBody(
      UpdateContextualRestrictionBodySerializer.serialize(updateContextualRestrictionBody)
    );
    return request.send(
      this.requestCtx,
      ContextualRestrictionResponseSerializer.parse,
      requestOptions
    );
  }

  /** Delete a contextual restriction. */
  public deleteContextualRestriction(
    restrictionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/contextual-restrictions/{restriction_id}"
    );

    request.setStyledPathParam("restriction_id", restrictionId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** List context providers for an organization. */
  public listOrgContextProviders(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ListContextProvidersResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/context-providers"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      ListContextProvidersResponseSerializer.parse,
      requestOptions
    );
  }

  /** Create a new context provider. */
  public createOrgContextProvider(
    organizationId: string,
    createContextProviderBody: CreateContextProviderBody,
    requestOptions?: RequestOptions
  ): APIPromise<ContextProviderResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/context-providers"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateContextProviderBodySerializer.serialize(createContextProviderBody)
    );
    return request.send(
      this.requestCtx,
      ContextProviderResponseSerializer.parse,
      requestOptions
    );
  }

  /** List contextual restrictions for an organization. */
  public listOrgContextualRestrictions(
    organizationId: string,
    options?: SecurityApiListOrgContextualRestrictionsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ListContextualRestrictionsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/contextual-restrictions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("data_dock_id", options?.dataDockId);
    return request.send(
      this.requestCtx,
      ListContextualRestrictionsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Create a new contextual restriction. */
  public createOrgContextualRestriction(
    organizationId: string,
    createContextualRestrictionBody: CreateContextualRestrictionBody,
    options?: SecurityApiCreateOrgContextualRestrictionOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ContextualRestrictionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/contextual-restrictions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("data_dock_id", options?.dataDockId);
    request.setBody(
      CreateContextualRestrictionBodySerializer.serialize(createContextualRestrictionBody)
    );
    return request.send(
      this.requestCtx,
      ContextualRestrictionResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get effective security settings (org + datadock combined). */
  public retrieveEffective(
    organizationId: string,
    dataDockId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EffectiveSecuritySettingsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/security/effective"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.send(
      this.requestCtx,
      EffectiveSecuritySettingsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get aggregated user context. */
  public retrieveOrgUserContext(
    organizationId: string,
    userId: string,
    requestOptions?: RequestOptions
  ): APIPromise<UserContextResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/users/{user_id}/context"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("user_id", userId);
    return request.send(
      this.requestCtx,
      UserContextResponseSerializer.parse,
      requestOptions
    );
  }
}
