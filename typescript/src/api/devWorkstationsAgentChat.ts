// this file is @generated

import { type AgentMode, AgentModeSerializer } from "../models/agentMode.js";
import {
  type AgentWorkspaces,
  AgentWorkspacesSerializer,
} from "../models/agentWorkspaces.js";
import { type CatalogItem, CatalogItemSerializer } from "../models/catalogItem.js";
import {
  type CreateSessionRequest,
  CreateSessionRequestSerializer,
} from "../models/createSessionRequest.js";
import {
  type CreateSessionResponse,
  CreateSessionResponseSerializer,
} from "../models/createSessionResponse.js";
import { type ModelOption, ModelOptionSerializer } from "../models/modelOption.js";
import {
  type NormalizedMessage,
  NormalizedMessageSerializer,
} from "../models/normalizedMessage.js";
import {
  type PendingPermission,
  PendingPermissionSerializer,
} from "../models/pendingPermission.js";
import {
  type PendingQuestion,
  PendingQuestionSerializer,
} from "../models/pendingQuestion.js";
import {
  type PermissionPolicyView,
  PermissionPolicyViewSerializer,
} from "../models/permissionPolicyView.js";
import {
  type PermissionReplyRequest,
  PermissionReplyRequestSerializer,
} from "../models/permissionReplyRequest.js";
import {
  type PostMessageRequest,
  PostMessageRequestSerializer,
} from "../models/postMessageRequest.js";
import {
  type QuestionReplyRequest,
  QuestionReplyRequestSerializer,
} from "../models/questionReplyRequest.js";
import {
  type SessionSummary,
  SessionSummarySerializer,
} from "../models/sessionSummary.js";
import {
  type SessionWorkspace,
  SessionWorkspaceSerializer,
} from "../models/sessionWorkspace.js";
import {
  type SessionWorkspaceRequest,
  SessionWorkspaceRequestSerializer,
} from "../models/sessionWorkspaceRequest.js";
import {
  type UpdatePermissionPolicyRequest,
  UpdatePermissionPolicyRequestSerializer,
} from "../models/updatePermissionPolicyRequest.js";
import {
  type WorkstationFile,
  WorkstationFileSerializer,
} from "../models/workstationFile.js";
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

/** The query and header parameters of `listDevWorkstationAgentWorkspaces`. */
export interface DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions {
  /**
   * Clone directory under `/workspace`, as returned by
   * `GET /api/dev/workstations/{id}/repositories`.
   */
  repo?: string | undefined;
}

/** The dev workstations agent chat operations, reached through the client's `devWorkstationsAgentChat`. */
export class DevWorkstationsAgentChat {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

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
      (json: any[]) => json.map((item) => CatalogItemSerializer.parse(item)),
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
      (json: any[]) => json.map((item) => WorkstationFileSerializer.parse(item)),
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
      (json: any[]) => json.map((item) => ModelOptionSerializer.parse(item)),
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
      (json: any[]) => json.map((item) => AgentModeSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}/agent/permission-policy`. */
  public retrieveDevWorkstationAgentPermissionPolicy(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<PermissionPolicyView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/permission-policy"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      PermissionPolicyViewSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/dev/workstations/{id}/agent/permission-policy`. */
  public updateDevWorkstationAgentPermissionPolicy(
    id: string,
    updatePermissionPolicyRequest: UpdatePermissionPolicyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<PermissionPolicyView> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/dev/workstations/{id}/agent/permission-policy"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      UpdatePermissionPolicyRequestSerializer.serialize(updatePermissionPolicyRequest)
    );
    return request.send(
      this.requestCtx,
      PermissionPolicyViewSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/agent/permission-policy/reset-session`. */
  public agentPermissionPolicyResetSessionDevWorkstation(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/permission-policy/reset-session"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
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
      (json: any[]) => json.map((item) => PendingPermissionSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}/agent/questions`. */
  public listDevWorkstationAgentQuestions(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<PendingQuestion[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/questions"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => PendingQuestionSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/agent/questions/{rid}/reject`. */
  public rejectDevWorkstationAgentQuestion(
    id: string,
    rid: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/questions/{rid}/reject"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("rid", rid);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/questions/{rid}/reply`. */
  public replyDevWorkstationAgentQuestion(
    id: string,
    rid: string,
    questionReplyRequest: QuestionReplyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/questions/{rid}/reply"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("rid", rid);
    request.setBody(QuestionReplyRequestSerializer.serialize(questionReplyRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/dev/workstations/{id}/agent/sessions`. */
  public listDevWorkstationAgentSessions(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<SessionSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/sessions"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => SessionSummarySerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions`. */
  public createDevWorkstationAgentSession(
    id: string,
    createSessionRequest: CreateSessionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CreateSessionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(CreateSessionRequestSerializer.serialize(createSessionRequest));
    return request.send(
      this.requestCtx,
      CreateSessionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/dev/workstations/{id}/agent/sessions/{sid}`. */
  public deleteDevWorkstationAgentSession(
    id: string,
    sid: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/dev/workstations/{id}/agent/sessions/{sid}"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort`. */
  public abortDevWorkstationAgentSession(
    id: string,
    sid: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/abort"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact`. */
  public compactDevWorkstationAgentSession(
    id: string,
    sid: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/compact"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages`. */
  public listDevWorkstationAgentSessionMessages(
    id: string,
    sid: string,
    requestOptions?: RequestOptions
  ): APIPromise<NormalizedMessage[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/messages"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => NormalizedMessageSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages`. */
  public createDevWorkstationAgentSessionMessage(
    id: string,
    sid: string,
    postMessageRequest: PostMessageRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/messages"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    request.setBody(PostMessageRequestSerializer.serialize(postMessageRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content`. */
  public retrieveDevWorkstationAgentSessionMessagePartContent(
    id: string,
    sid: string,
    mid: string,
    pid: string,
    requestOptions?: RequestOptions
  ): APIPromise<Uint8Array> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    request.setPathParam("mid", mid);
    request.setPathParam("pid", pid);
    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply`. */
  public replyDevWorkstationAgentSessionPermission(
    id: string,
    sid: string,
    rid: string,
    permissionReplyRequest: PermissionReplyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("sid", sid);
    request.setPathParam("rid", rid);
    request.setBody(PermissionReplyRequestSerializer.serialize(permissionReplyRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/dev/workstations/{id}/agent/workspaces`. */
  public listDevWorkstationAgentWorkspaces(
    id: string,
    options?: DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions,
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
  public agentWorkspacesPrepareDevWorkstation(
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
