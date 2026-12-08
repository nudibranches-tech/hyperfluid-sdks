// this file is @generated

import {
  type CreateFolderRequest,
  CreateFolderRequestSerializer,
} from "../models/createFolderRequest.js";
import {
  type WorkstationSearchResponse,
  WorkstationSearchResponseSerializer,
} from "../models/workstationSearchResponse.js";
import { DevWorkstationsFilesFile } from "./devWorkstationsFilesFile.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `searchWorkstation`. */
export interface DevWorkstationsFilesSearchWorkstationOptions {
  /**
   * The text to find: 1 to 256 characters, no line break. A plain string
   * unless `regex` is set.
   */
  q: string;
  /**
   * Clone directory of the repository to search, as returned by
   * `GET /api/dev/workstations/{id}/repositories`. Absent = the primary one.
   */
  repo?: string | undefined;
  /**
   * Read `q` as an extended regular expression (POSIX ERE). Back-references
   * (`\1`-`\9`) are refused.
   */
  regex?: boolean | undefined;
  /** Match the case exactly. Off by default. */
  caseSensitive?: boolean | undefined;
  /** Match whole words only. */
  wholeWord?: boolean | undefined;
  /**
   * Comma-separated globs a file must match to be searched (at most 8, 128
   * characters each). A glob without `/` matches at any depth, one ending in
   * `/` the whole folder: `*.ts`, `src/`, `src/**\/*.rs`.
   */
  include?: string | undefined;
  /** Comma-separated globs of files to leave out, same rules as `include`. */
  exclude?: string | undefined;
  /** Most matches to return: 500 by default, 2000 at most. */
  limit?: number | undefined;
}

/**
 * The dev workstations files operations, reached through the client's `devWorkstationsFiles`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsFiles {
  private _file?: DevWorkstationsFilesFile;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The file operations. */
  public get file(): DevWorkstationsFilesFile {
    this._file ??= new DevWorkstationsFilesFile(this.requestCtx);
    return this._file;
  }

  /** `POST /api/dev/workstations/{id}/agent/folder`. */
  public createFolder(
    id: string,
    createFolderRequest: CreateFolderRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/folder"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(CreateFolderRequestSerializer.serialize(createFolderRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Search the text of the files of one clone.
   *
   * One read-exec permit per workstation is held for the whole search; a
   * request waits up to 5 s for it before it is answered 429, so a fan-out over
   * several clones queues instead of failing. The clone must still be the
   * registered repository.
   */
  public searchWorkstation(
    id: string,
    options: DevWorkstationsFilesSearchWorkstationOptions,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationSearchResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/search"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("q", options.q);
    request.setQueryParam("repo", options?.repo);
    request.setQueryParam("regex", options?.regex);
    request.setQueryParam("case_sensitive", options?.caseSensitive);
    request.setQueryParam("whole_word", options?.wholeWord);
    request.setQueryParam("include", options?.include);
    request.setQueryParam("exclude", options?.exclude);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      WorkstationSearchResponseSerializer.parse,
      requestOptions
    );
  }
}
