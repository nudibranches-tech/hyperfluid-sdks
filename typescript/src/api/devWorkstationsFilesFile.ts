// this file is @generated

import { type FileContent, FileContentSerializer } from "../models/fileContent.js";
import {
  type MoveWorkstationPathRequest,
  MoveWorkstationPathRequestSerializer,
} from "../models/moveWorkstationPathRequest.js";
import {
  type WriteFileRequest,
  WriteFileRequestSerializer,
} from "../models/writeFileRequest.js";
import {
  type WriteFileResponse,
  WriteFileResponseSerializer,
} from "../models/writeFileResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse, UploadBody } from "../streaming.js";

/** The query and header parameters of `retrieve`. */
export interface DevWorkstationsFilesFileRetrieveOptions {
  /** Repo-relative path. */
  path: string;
  /**
   * Clone directory of the repository the path is relative to, as returned by
   * `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
   * repository, which is what a single-repo workstation always resolves to.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `delete`. */
export interface DevWorkstationsFilesFileDeleteOptions {
  /** Repo-relative path. */
  path: string;
  /**
   * Clone directory of the repository the path is relative to, as returned by
   * `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
   * repository, which is what a single-repo workstation always resolves to.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `download`. */
export interface DevWorkstationsFilesFileDownloadOptions {
  /** Repo-relative path of the file or folder. */
  path: string;
  /** Clone directory `path` is relative to. Absent = the primary repository. */
  repo?: string | undefined;
}

/** The query and header parameters of `upload`. */
export interface DevWorkstationsFilesFileUploadOptions {
  /** Repo-relative path the file is written to (its name included). */
  path: string;
  /** Clone directory `path` is relative to. Absent = the primary repository. */
  repo?: string | undefined;
  /**
   * Replace the file when one is already there. Off by default: anything at
   * `path` is then a 409.
   */
  overwrite?: boolean | undefined;
}

/**
 * The dev workstations files file operations, reached through the client's `devWorkstationsFiles.file`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsFilesFile {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/agent/file`. */
  public retrieve(
    id: string,
    options: DevWorkstationsFilesFileRetrieveOptions,
    requestOptions?: RequestOptions
  ): APIPromise<FileContent> {
    const request = new HyperfluidRequest("GET", "/api/dev/workstations/{id}/agent/file");

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("path", options.path);
    request.setQueryParam("repo", options?.repo);
    return request.send(this.requestCtx, FileContentSerializer.parse, requestOptions);
  }

  /** `PUT /api/dev/workstations/{id}/agent/file`. */
  public update(
    id: string,
    writeFileRequest: WriteFileRequest,
    requestOptions?: RequestOptions
  ): APIPromise<WriteFileResponse> {
    const request = new HyperfluidRequest("PUT", "/api/dev/workstations/{id}/agent/file");

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(WriteFileRequestSerializer.serialize(writeFileRequest));
    return request.send(
      this.requestCtx,
      WriteFileResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/dev/workstations/{id}/agent/file`. */
  public delete(
    id: string,
    options: DevWorkstationsFilesFileDeleteOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/dev/workstations/{id}/agent/file"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("path", options.path);
    request.setQueryParam("repo", options?.repo);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Download a file, or a folder as a `.tar.gz`.
   *
   * Buffered (the answer carries its `Content-Length`), under the same read
   * confinement as a file view: a symlinked file or directory that leaves the
   * clone is refused. Never served as `text/*`, so the bytes cannot run as script
   * on the console's origin.
   */
  public download(
    id: string,
    options: DevWorkstationsFilesFileDownloadOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BinaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/file/download"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("path", options.path);
    request.setQueryParam("repo", options?.repo);
    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** Rename or move a file or folder, inside one clone or into another. */
  public move(
    id: string,
    moveWorkstationPathRequest: MoveWorkstationPathRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/file/move"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      MoveWorkstationPathRequestSerializer.serialize(moveWorkstationPathRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Upload one file into a clone, streamed.
   *
   * Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin
   * closes): the body streams into a temp file whose sha256 is computed on the
   * way, then a stdin-less exec verifies it, applies the same confinement and
   * conflict rules as a create or a save, and moves it into place.
   */
  public upload(
    id: string,
    body: UploadBody,
    options: DevWorkstationsFilesFileUploadOptions,
    requestOptions?: RequestOptions
  ): APIPromise<WriteFileResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/file/upload"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("path", options.path);
    request.setQueryParam("repo", options?.repo);
    request.setQueryParam("overwrite", options?.overwrite);
    request.setUploadBody(body);
    return request.send(
      this.requestCtx,
      WriteFileResponseSerializer.parse,
      requestOptions
    );
  }
}
