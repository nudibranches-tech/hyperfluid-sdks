// this file is @generated

import {
  type CreateFolderRequest,
  CreateFolderRequestSerializer,
} from "../models/createFolderRequest.js";
import { type FileContent, FileContentSerializer } from "../models/fileContent.js";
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

/** The query and header parameters of `retrieveDevWorkstationAgentFile`. */
export interface DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions {
  /** Repo-relative path. */
  path: string;
  /**
   * Clone directory of the repository the path is relative to, as returned by
   * `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
   * repository, which is what a single-repo workstation always resolves to.
   */
  repo?: string | undefined;
}

/** The query and header parameters of `deleteDevWorkstationAgentFile`. */
export interface DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions {
  /** Repo-relative path. */
  path: string;
  /**
   * Clone directory of the repository the path is relative to, as returned by
   * `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
   * repository, which is what a single-repo workstation always resolves to.
   */
  repo?: string | undefined;
}

/** The dev workstations files operations, reached through the client's `devWorkstationsFiles`. */
export class DevWorkstationsFiles {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/agent/file`. */
  public retrieveDevWorkstationAgentFile(
    id: string,
    options: DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions,
    requestOptions?: RequestOptions
  ): APIPromise<FileContent> {
    const request = new HyperfluidRequest("GET", "/api/dev/workstations/{id}/agent/file");

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("path", options.path);
    request.setQueryParam("repo", options?.repo);
    return request.send(this.requestCtx, FileContentSerializer.parse, requestOptions);
  }

  /** `PUT /api/dev/workstations/{id}/agent/file`. */
  public updateDevWorkstationAgentFile(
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
  public deleteDevWorkstationAgentFile(
    id: string,
    options: DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions,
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
}
