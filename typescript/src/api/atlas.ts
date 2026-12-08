// this file is @generated

import { type AtlasArticle, AtlasArticleSerializer } from "../models/atlasArticle.js";
import {
  type AtlasAssistantRequest,
  AtlasAssistantRequestSerializer,
} from "../models/atlasAssistantRequest.js";
import {
  type AtlasAssistantResponse,
  AtlasAssistantResponseSerializer,
} from "../models/atlasAssistantResponse.js";
import { type AtlasManifest, AtlasManifestSerializer } from "../models/atlasManifest.js";
import {
  type AtlasSearchRequest,
  AtlasSearchRequestSerializer,
} from "../models/atlasSearchRequest.js";
import {
  type AtlasSearchResponse,
  AtlasSearchResponseSerializer,
} from "../models/atlasSearchResponse.js";
import {
  type AtlasWorkspace,
  AtlasWorkspaceSerializer,
} from "../models/atlasWorkspace.js";
import { AtlasEntries } from "./atlasEntries.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse } from "../streaming.js";

/** The query and header parameters of `retrieveOrganizationDocArticle`. */
export interface AtlasRetrieveOrganizationDocArticleOptions {
  locale?: string | undefined;
}

/** The query and header parameters of `retrieveOrganizationDocsManifest`. */
export interface AtlasRetrieveOrganizationDocsManifestOptions {
  locale?: string | undefined;
}

/**
 * The atlas operations, reached through the client's `atlas`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Atlas {
  private _entries?: AtlasEntries;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The entries operations. */
  public get entries(): AtlasEntries {
    this._entries ??= new AtlasEntries(this.requestCtx);
    return this._entries;
  }

  /** `GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}`. */
  public retrieveOrganizationDocArticle(
    organizationId: string,
    docId: string,
    options?: AtlasRetrieveOrganizationDocArticleOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AtlasArticle> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/docs/articles/{doc_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("doc_id", docId);
    request.setQueryParam("locale", options?.locale);
    return request.send(this.requestCtx, AtlasArticleSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}`. */
  public retrieveOrganizationDocAsset(
    organizationId: string,
    assetId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BinaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/docs/assets/{asset_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("asset_id", assetId);
    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/docs/assistant`. */
  public docsAssistantOrganization(
    organizationId: string,
    atlasAssistantRequest: AtlasAssistantRequest,
    requestOptions?: RequestOptions
  ): APIPromise<AtlasAssistantResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/docs/assistant"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(AtlasAssistantRequestSerializer.serialize(atlasAssistantRequest));
    return request.send(
      this.requestCtx,
      AtlasAssistantResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/docs/manifest`. */
  public retrieveOrganizationDocsManifest(
    organizationId: string,
    options?: AtlasRetrieveOrganizationDocsManifestOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AtlasManifest> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/docs/manifest"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("locale", options?.locale);
    return request.send(this.requestCtx, AtlasManifestSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/docs/me`. */
  public listOrganizationDocs(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AtlasWorkspace> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/docs/me"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(this.requestCtx, AtlasWorkspaceSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/docs/search`. */
  public docsSearchOrganization(
    organizationId: string,
    atlasSearchRequest: AtlasSearchRequest,
    requestOptions?: RequestOptions
  ): APIPromise<AtlasSearchResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/docs/search"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(AtlasSearchRequestSerializer.serialize(atlasSearchRequest));
    return request.send(
      this.requestCtx,
      AtlasSearchResponseSerializer.parse,
      requestOptions
    );
  }
}
