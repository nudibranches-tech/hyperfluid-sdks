// this file is @generated

import {
  type CodeFileContent,
  CodeFileContentSerializer,
} from "../models/codeFileContent.js";
import { type CodeFileEntry, CodeFileEntrySerializer } from "../models/codeFileEntry.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieve`. */
export interface CodeSessionsFilesRetrieveOptions {
  /** Path relative to the repository (empty = its root). */
  path?: string | undefined;
  /**
   * The repository name. Absent = `/workspace` (every clone, credential
   * files left out) for the owner; the primary clone for anyone else, or,
   * in a scratch session, `/workspace` without its hidden paths.
   */
  repository?: string | undefined;
}

/** The query and header parameters of `list`. */
export interface CodeSessionsFilesListOptions {
  /** Path relative to the repository (empty = its root). */
  path?: string | undefined;
  /**
   * The repository name. Absent = `/workspace` (every clone, credential
   * files left out) for the owner; the primary clone for anyone else, or,
   * in a scratch session, `/workspace` without its hidden paths.
   */
  repository?: string | undefined;
}

/**
 * The code sessions files operations, reached through the client's `code.sessions.files`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CodeSessionsFiles {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    sessionId: string,
    options?: CodeSessionsFilesRetrieveOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeFileContent> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setQueryParam("path", options?.path);
    request.setQueryParam("repository", options?.repository);
    return request.send(this.requestCtx, CodeFileContentSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files`. */
  public list(
    organizationId: string,
    harborId: string,
    sessionId: string,
    options?: CodeSessionsFilesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeFileEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setQueryParam("path", options?.path);
    request.setQueryParam("repository", options?.repository);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeFileEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
