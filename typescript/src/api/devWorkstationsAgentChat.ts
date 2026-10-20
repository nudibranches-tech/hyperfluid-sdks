// this file is @generated

import { type AgentMode, AgentModeSerializer } from "../models/agentMode.js";
import { type CatalogItem, CatalogItemSerializer } from "../models/catalogItem.js";
import { type ModelOption, ModelOptionSerializer } from "../models/modelOption.js";
import {
  type PendingPermission,
  PendingPermissionSerializer,
} from "../models/pendingPermission.js";
import {
  type WorkstationFile,
  WorkstationFileSerializer,
} from "../models/workstationFile.js";
import { decodeList, decodePath } from "../decode.js";
import { DevWorkstationsAgentChatPermissionPolicy } from "./devWorkstationsAgentChatPermissionPolicy.js";
import { DevWorkstationsAgentChatQuestions } from "./devWorkstationsAgentChatQuestions.js";
import { DevWorkstationsAgentChatSessions } from "./devWorkstationsAgentChatSessions.js";
import { DevWorkstationsAgentChatWorkspaces } from "./devWorkstationsAgentChatWorkspaces.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDevWorkstationAgentFiles`. */
export interface DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions {
  query?: string | undefined;
  /**
   * Clone directory of the repository to browse/search, as returned by
   * `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
   * repository. Returned paths are always relative to THIS repository, so they
   * can be handed straight to the file and git endpoints with the same `repo`.
   */
  repo?: string | undefined;
}

/** The dev workstations agent chat operations, reached through the client's `devWorkstationsAgentChat`. */
export class DevWorkstationsAgentChat {
  private _permissionPolicy?: DevWorkstationsAgentChatPermissionPolicy;
  private _questions?: DevWorkstationsAgentChatQuestions;
  private _sessions?: DevWorkstationsAgentChatSessions;
  private _workspaces?: DevWorkstationsAgentChatWorkspaces;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The permission policy operations. */
  public get permissionPolicy(): DevWorkstationsAgentChatPermissionPolicy {
    this._permissionPolicy ??= new DevWorkstationsAgentChatPermissionPolicy(
      this.requestCtx
    );
    return this._permissionPolicy;
  }

  /** The questions operations. */
  public get questions(): DevWorkstationsAgentChatQuestions {
    this._questions ??= new DevWorkstationsAgentChatQuestions(this.requestCtx);
    return this._questions;
  }

  /** The sessions operations. */
  public get sessions(): DevWorkstationsAgentChatSessions {
    this._sessions ??= new DevWorkstationsAgentChatSessions(this.requestCtx);
    return this._sessions;
  }

  /** The workspaces operations. */
  public get workspaces(): DevWorkstationsAgentChatWorkspaces {
    this._workspaces ??= new DevWorkstationsAgentChatWorkspaces(this.requestCtx);
    return this._workspaces;
  }

  /** `GET /api/dev/workstations/{id}/agent/catalog`. */
  public listDevWorkstationAgentCatalog(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogItem[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/catalog"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CatalogItemSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}/agent/files`. */
  public listDevWorkstationAgentFiles(
    id: string,
    options?: DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions,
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

  /** `GET /api/dev/workstations/{id}/agent/models`. */
  public listDevWorkstationAgentModels(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<ModelOption[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/models"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ModelOptionSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}/agent/modes`. */
  public listDevWorkstationAgentModes(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AgentMode[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/modes"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AgentModeSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}/agent/permissions`. */
  public listDevWorkstationAgentPermissions(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<PendingPermission[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/permissions"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          PendingPermissionSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
