// this file is @generated

import { type AgentMode, AgentModeSerializer } from "../models/agentMode.js";
import { type AttachmentRef, AttachmentRefSerializer } from "../models/attachmentRef.js";
import {
  type AuthorizePreviewResponse,
  AuthorizePreviewResponseSerializer,
} from "../models/authorizePreviewResponse.js";
import {
  type CodeAbortResponse,
  CodeAbortResponseSerializer,
} from "../models/codeAbortResponse.js";
import { type CodeChanges, CodeChangesSerializer } from "../models/codeChanges.js";
import {
  type CodeCommandOutput,
  CodeCommandOutputSerializer,
} from "../models/codeCommandOutput.js";
import {
  type CodeContextUsage,
  CodeContextUsageSerializer,
} from "../models/codeContextUsage.js";
import {
  type CodePullRequestRequest,
  CodePullRequestRequestSerializer,
} from "../models/codePullRequestRequest.js";
import {
  type CodePullRequestResponse,
  CodePullRequestResponseSerializer,
} from "../models/codePullRequestResponse.js";
import {
  type CodeSessionNetwork,
  CodeSessionNetworkSerializer,
} from "../models/codeSessionNetwork.js";
import {
  type CodeSessionResources,
  CodeSessionResourcesSerializer,
} from "../models/codeSessionResources.js";
import {
  type CodeSessionResponse,
  CodeSessionResponseSerializer,
} from "../models/codeSessionResponse.js";
import type { CodeSessionScope } from "../models/codeSessionScope.js";
import {
  type CodeSessionSummary,
  CodeSessionSummarySerializer,
} from "../models/codeSessionSummary.js";
import {
  type CodeSlashCommand,
  CodeSlashCommandSerializer,
} from "../models/codeSlashCommand.js";
import {
  type CreateCodeSessionRequest,
  CreateCodeSessionRequestSerializer,
} from "../models/createCodeSessionRequest.js";
import {
  type ForkCodeSessionRequest,
  ForkCodeSessionRequestSerializer,
} from "../models/forkCodeSessionRequest.js";
import {
  type PreviewPortsResponse,
  PreviewPortsResponseSerializer,
} from "../models/previewPortsResponse.js";
import {
  type UpdateCodeSessionRequest,
  UpdateCodeSessionRequestSerializer,
} from "../models/updateCodeSessionRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { CodeSessionsAccessAsks } from "./codeSessionsAccessAsks.js";
import { CodeSessionsBackground } from "./codeSessionsBackground.js";
import { CodeSessionsByName } from "./codeSessionsByName.js";
import { CodeSessionsFiles } from "./codeSessionsFiles.js";
import { CodeSessionsMessages } from "./codeSessionsMessages.js";
import { CodeSessionsPermissions } from "./codeSessionsPermissions.js";
import { CodeSessionsQuestions } from "./codeSessionsQuestions.js";
import { CodeSessionsQueue } from "./codeSessionsQueue.js";
import { CodeSessionsSubagents } from "./codeSessionsSubagents.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { UploadBody } from "../streaming.js";

/** The query and header parameters of `codeListOrganizationSessions`. */
export interface CodeSessionsCodeListOrganizationSessionsOptions {
  scope?: CodeSessionScope | undefined;
}

/** The query and header parameters of `codeListSessions`. */
export interface CodeSessionsCodeListSessionsOptions {
  scope?: CodeSessionScope | undefined;
}

/** The query and header parameters of `createAttachment`. */
export interface CodeSessionsCreateAttachmentOptions {
  /**
   * The file's name as the user knows it. Cleaned of separators, control
   * and invisible characters and leading dots; the response gives the name
   * kept.
   */
  name: string;
}

/** The query and header parameters of `listChanges`. */
export interface CodeSessionsListChangesOptions {
  /** The repository name; absent = the primary (first) one. */
  repository?: string | undefined;
}

/** The query and header parameters of `retrieveNetwork`. */
export interface CodeSessionsRetrieveNetworkOptions {
  /** Lookback of `blocked`, in seconds. Default 900, at most 3600. */
  sinceSecs?: number | undefined;
}

/** The query and header parameters of `retrieveShellOutput`. */
export interface CodeSessionsRetrieveShellOutputOptions {
  /**
   * Read what was printed since: the `cursor` of the previous read. Absent =
   * from the start.
   */
  cursor?: number | undefined;
}

/**
 * The code sessions operations, reached through the client's `code.sessions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CodeSessions {
  private _accessAsks?: CodeSessionsAccessAsks;
  private _background?: CodeSessionsBackground;
  private _byName?: CodeSessionsByName;
  private _files?: CodeSessionsFiles;
  private _messages?: CodeSessionsMessages;
  private _permissions?: CodeSessionsPermissions;
  private _questions?: CodeSessionsQuestions;
  private _queue?: CodeSessionsQueue;
  private _subagents?: CodeSessionsSubagents;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The access asks operations. */
  public get accessAsks(): CodeSessionsAccessAsks {
    this._accessAsks ??= new CodeSessionsAccessAsks(this.requestCtx);
    return this._accessAsks;
  }

  /** The background operations. */
  public get background(): CodeSessionsBackground {
    this._background ??= new CodeSessionsBackground(this.requestCtx);
    return this._background;
  }

  /** The by name operations. */
  public get byName(): CodeSessionsByName {
    this._byName ??= new CodeSessionsByName(this.requestCtx);
    return this._byName;
  }

  /** The files operations. */
  public get files(): CodeSessionsFiles {
    this._files ??= new CodeSessionsFiles(this.requestCtx);
    return this._files;
  }

  /** The messages operations. */
  public get messages(): CodeSessionsMessages {
    this._messages ??= new CodeSessionsMessages(this.requestCtx);
    return this._messages;
  }

  /** The permissions operations. */
  public get permissions(): CodeSessionsPermissions {
    this._permissions ??= new CodeSessionsPermissions(this.requestCtx);
    return this._permissions;
  }

  /** The questions operations. */
  public get questions(): CodeSessionsQuestions {
    this._questions ??= new CodeSessionsQuestions(this.requestCtx);
    return this._questions;
  }

  /** The queue operations. */
  public get queue(): CodeSessionsQueue {
    this._queue ??= new CodeSessionsQueue(this.requestCtx);
    return this._queue;
  }

  /** The subagents operations. */
  public get subagents(): CodeSessionsSubagents {
    this._subagents ??= new CodeSessionsSubagents(this.requestCtx);
    return this._subagents;
  }

  /** `GET /api/v1/organizations/{organization_id}/code/sessions`. */
  public codeListOrganizationSessions(
    organizationId: string,
    options?: CodeSessionsCodeListOrganizationSessionsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSessionSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/code/sessions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("scope", options?.scope);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeSessionSummarySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions`. */
  public codeListSessions(
    organizationId: string,
    harborId: string,
    options?: CodeSessionsCodeListSessionsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSessionSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("scope", options?.scope);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeSessionSummarySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions`. */
  public create(
    organizationId: string,
    harborId: string,
    createCodeSessionRequest: CreateCodeSessionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSessionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateCodeSessionRequestSerializer.serialize(createCodeSessionRequest)
    );
    return request.send(
      this.requestCtx,
      CodeSessionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSessionResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      CodeSessionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`. */
  public delete(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`. */
  public update(
    organizationId: string,
    harborId: string,
    sessionId: string,
    updateCodeSessionRequest: UpdateCodeSessionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSessionResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setBody(
      UpdateCodeSessionRequestSerializer.serialize(updateCodeSessionRequest)
    );
    return request.send(
      this.requestCtx,
      CodeSessionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort`. */
  public abort(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeAbortResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      CodeAbortResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents`. */
  public listAgents(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AgentMode[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AgentModeSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Upload one file into the session's sandbox, to refer to it in a prompt.
   *
   * The request wakes a sleeping sandbox and waits up to two minutes for it to
   * accept prompts; a sandbox still not ready is a 409 `SESSION_NOT_READY`,
   * answered before the body is read, and the browser sends the file again.
   */
  public createAttachment(
    organizationId: string,
    harborId: string,
    sessionId: string,
    body: UploadBody,
    options: CodeSessionsCreateAttachmentOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AttachmentRef> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/attachments"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setQueryParam("name", options.name);
    request.setUploadBody(body);
    return request.send(this.requestCtx, AttachmentRefSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes`. */
  public listChanges(
    organizationId: string,
    harborId: string,
    sessionId: string,
    options?: CodeSessionsListChangesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeChanges> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setQueryParam("repository", options?.repository);
    return request.send(this.requestCtx, CodeChangesSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands`. */
  public listCommands(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSlashCommand[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CodeSlashCommandSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact`. */
  public compact(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context`. */
  public retrieveContext(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeContextUsage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      CodeContextUsageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork`. */
  public fork(
    organizationId: string,
    harborId: string,
    sessionId: string,
    forkCodeSessionRequest: ForkCodeSessionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSessionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setBody(ForkCodeSessionRequestSerializer.serialize(forkCodeSessionRequest));
    return request.send(
      this.requestCtx,
      CodeSessionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network`. */
  public retrieveNetwork(
    organizationId: string,
    harborId: string,
    sessionId: string,
    options?: CodeSessionsRetrieveNetworkOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSessionNetwork> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setQueryParam("since_secs", options?.sinceSecs);
    return request.send(
      this.requestCtx,
      CodeSessionNetworkSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports`. */
  public listPorts(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PreviewPortsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      PreviewPortsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}`. */
  public updatePreviewAuthorize(
    organizationId: string,
    harborId: string,
    sessionId: string,
    port: number,
    requestOptions?: RequestOptions
  ): APIPromise<AuthorizePreviewResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setStyledPathParam("port", port, "simple", false);
    return request.send(
      this.requestCtx,
      AuthorizePreviewResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request`. */
  public pullRequest(
    organizationId: string,
    harborId: string,
    sessionId: string,
    codePullRequestRequest: CodePullRequestRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CodePullRequestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setBody(CodePullRequestRequestSerializer.serialize(codePullRequestRequest));
    return request.send(
      this.requestCtx,
      CodePullRequestResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources`. */
  public listResources(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSessionResources> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      CodeSessionResourcesSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry`. */
  public retry(
    organizationId: string,
    harborId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CodeSessionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.send(
      this.requestCtx,
      CodeSessionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output`. */
  public retrieveShellOutput(
    organizationId: string,
    harborId: string,
    sessionId: string,
    commandId: string,
    options?: CodeSessionsRetrieveShellOutputOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeCommandOutput> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setPathParam("command_id", commandId);
    request.setQueryParam("cursor", options?.cursor);
    return request.send(
      this.requestCtx,
      CodeCommandOutputSerializer.parse,
      requestOptions
    );
  }
}
