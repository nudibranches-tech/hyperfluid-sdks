// this file is @generated

import {
  type WorkstationFile,
  WorkstationFileSerializer,
} from "../models/workstationFile.js";
import {
  type WorkstationFileFindResponse,
  WorkstationFileFindResponseSerializer,
} from "../models/workstationFileFindResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface DevWorkstationsAgentChatFilesListOptions {
  query?: string | undefined;
  /**
   * Clone directory of the repository to browse/search, as returned by
   * `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
   * repository. Returned paths are always relative to THIS repository, so they
   * can be handed straight to the file and git endpoints with the same `repo`.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `find`. */
export interface DevWorkstationsAgentChatFilesFindOptions {
  /**
   * What the user typed: its characters must appear in this order in the
   * path, case-insensitively (VS Code's fuzzy file match). Never a regex:
   * 1 to 128 characters, no control character.
   */
  q: string;
  /**
   * Clone directory of the repository to search, as returned by
   * `GET /api/dev/workstations/{id}/repositories`. Absent = the primary one.
   */
  repo?: string | undefined;
  /** Most matches to return: 200 by default, 500 at most. */
  limit?: number | undefined;
}

/**
 * The dev workstations agent chat files operations, reached through the client's `devWorkstationsAgentChat.files`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsAgentChatFiles {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/agent/files`. */
  public list(
    id: string,
    options?: DevWorkstationsAgentChatFilesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationFile[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/files"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("query", options?.query);
    request.setQueryParam("repo", options?.repo);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          WorkstationFileSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * The quick-open fallback: the files of one clone whose path contains the
   * query's characters in order (`git ls-files -co --exclude-standard`, so
   * `.gitignore` is honoured).
   *
   * The browser ranks the listing it already holds and calls this only for a
   * root whose listing came back truncated (D10.4). The query is data: it is
   * turned into a case-insensitive subsequence pattern here, every character
   * escaped, so nothing the user types is ever a regex. The permit, the origin
   * check and the hardened git are the listing's.
   */
  public find(
    id: string,
    options: DevWorkstationsAgentChatFilesFindOptions,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationFileFindResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/files/find"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("q", options.q);
    request.setQueryParam("repo", options?.repo);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      WorkstationFileFindResponseSerializer.parse,
      requestOptions
    );
  }
}
