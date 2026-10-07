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
import { type AtlasEntry, AtlasEntrySerializer } from "../models/atlasEntry.js";
import { type AtlasManifest, AtlasManifestSerializer } from "../models/atlasManifest.js";
import {
  type AtlasProcedureRevision,
  AtlasProcedureRevisionSerializer,
} from "../models/atlasProcedureRevision.js";
import {
  type AtlasSaveEntry,
  AtlasSaveEntrySerializer,
} from "../models/atlasSaveEntry.js";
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
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveOrganizationDocArticle`. */
export interface AtlasRetrieveOrganizationDocArticleOptions {
  locale?: string | undefined;
}

/** The query and header parameters of `deleteOrganizationDocEntry`. */
export interface AtlasDeleteOrganizationDocEntryOptions {
  revision: number;
}

/** The query and header parameters of `listOrganizationDocEntryHistory`. */
export interface AtlasListOrganizationDocEntryHistoryOptions {
  before?: number | undefined;
}

/** The query and header parameters of `retrieveOrganizationDocsManifest`. */
export interface AtlasRetrieveOrganizationDocsManifestOptions {
  locale?: string | undefined;
}

/** The atlas operations, reached through the client's `atlas`. */
export class Atlas {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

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
  ): APIPromise<Uint8Array> {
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

  /** `PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`. */
  public updateOrganizationDocEntry(
    organizationId: string,
    entryId: string,
    atlasSaveEntry: AtlasSaveEntry,
    requestOptions?: RequestOptions
  ): APIPromise<AtlasEntry> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/docs/entries/{entry_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("entry_id", entryId, "simple", false);
    request.setBody(AtlasSaveEntrySerializer.serialize(atlasSaveEntry));
    return request.send(this.requestCtx, AtlasEntrySerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`. */
  public deleteOrganizationDocEntry(
    organizationId: string,
    entryId: string,
    options: AtlasDeleteOrganizationDocEntryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/docs/entries/{entry_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("entry_id", entryId, "simple", false);
    request.setQueryParam("revision", options.revision);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history`. */
  public listOrganizationDocEntryHistory(
    organizationId: string,
    entryId: string,
    options?: AtlasListOrganizationDocEntryHistoryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AtlasProcedureRevision[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("entry_id", entryId, "simple", false);
    request.setQueryParam("before", options?.before);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => AtlasProcedureRevisionSerializer.parse(item)),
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
