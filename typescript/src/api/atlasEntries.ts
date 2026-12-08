// this file is @generated

import { type AtlasEntry, AtlasEntrySerializer } from "../models/atlasEntry.js";
import {
  type AtlasProcedureRevision,
  AtlasProcedureRevisionSerializer,
} from "../models/atlasProcedureRevision.js";
import {
  type AtlasSaveEntry,
  AtlasSaveEntrySerializer,
} from "../models/atlasSaveEntry.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `delete`. */
export interface AtlasEntriesDeleteOptions {
  revision: number;
}

/** The query and header parameters of `listHistory`. */
export interface AtlasEntriesListHistoryOptions {
  before?: number | undefined;
}

/**
 * The atlas entries operations, reached through the client's `atlas.entries`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AtlasEntries {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`. */
  public update(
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
  public delete(
    organizationId: string,
    entryId: string,
    options: AtlasEntriesDeleteOptions,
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
  public listHistory(
    organizationId: string,
    entryId: string,
    options?: AtlasEntriesListHistoryOptions,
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AtlasProcedureRevisionSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
