// this file is @generated

import {
  type AgentWorkspaces,
  AgentWorkspacesSerializer,
} from "../models/agentWorkspaces.js";
import {
  type SessionWorkspace,
  SessionWorkspaceSerializer,
} from "../models/sessionWorkspace.js";
import {
  type SessionWorkspaceRequest,
  SessionWorkspaceRequestSerializer,
} from "../models/sessionWorkspaceRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface DevWorkstationsAgentChatWorkspacesListOptions {
  /**
   * Clone directory under `/workspace`, as returned by
   * `GET /api/dev/workstations/{id}/repositories`.
   */
  repo?: string | undefined;
}

/**
 * The dev workstations agent chat workspaces operations, reached through the client's `devWorkstationsAgentChat.workspaces`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsAgentChatWorkspaces {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/agent/workspaces`. */
  public list(
    id: string,
    options?: DevWorkstationsAgentChatWorkspacesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AgentWorkspaces> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/workspaces"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("repo", options?.repo);
    return request.send(this.requestCtx, AgentWorkspacesSerializer.parse, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/workspaces/prepare`. */
  public prepare(
    id: string,
    sessionWorkspaceRequest: SessionWorkspaceRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SessionWorkspace> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/workspaces/prepare"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(SessionWorkspaceRequestSerializer.serialize(sessionWorkspaceRequest));
    return request.send(
      this.requestCtx,
      SessionWorkspaceSerializer.parse,
      requestOptions
    );
  }
}
