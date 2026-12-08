// this file is @generated

import {
  type AiAgentCapabilitiesResponse,
  AiAgentCapabilitiesResponseSerializer,
} from "../models/aiAgentCapabilitiesResponse.js";
import {
  type AiAgentMailStatsResponse,
  AiAgentMailStatsResponseSerializer,
} from "../models/aiAgentMailStatsResponse.js";
import {
  type AiAgentMemoryResponse,
  AiAgentMemoryResponseSerializer,
} from "../models/aiAgentMemoryResponse.js";
import {
  type AiAgentResponse,
  AiAgentResponseSerializer,
} from "../models/aiAgentResponse.js";
import {
  type AskAiAgentRequest,
  AskAiAgentRequestSerializer,
} from "../models/askAiAgentRequest.js";
import {
  type AskAiAgentResponse,
  AskAiAgentResponseSerializer,
} from "../models/askAiAgentResponse.js";
import {
  type CreateAiAgentRequest,
  CreateAiAgentRequestSerializer,
} from "../models/createAiAgentRequest.js";
import {
  type UpdateAiAgentRequest,
  UpdateAiAgentRequestSerializer,
} from "../models/updateAiAgentRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { AiAgentsChannelLimits } from "./aiAgentsChannelLimits.js";
import { AiAgentsChannels } from "./aiAgentsChannels.js";
import { AiAgentsSessions } from "./aiAgentsSessions.js";
import { AiAgentsWidget } from "./aiAgentsWidget.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ai agents operations, reached through the client's `aiAgents`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AiAgents {
  private _channelLimits?: AiAgentsChannelLimits;
  private _channels?: AiAgentsChannels;
  private _sessions?: AiAgentsSessions;
  private _widget?: AiAgentsWidget;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The channel limits operations. */
  public get channelLimits(): AiAgentsChannelLimits {
    this._channelLimits ??= new AiAgentsChannelLimits(this.requestCtx);
    return this._channelLimits;
  }

  /** The channels operations. */
  public get channels(): AiAgentsChannels {
    this._channels ??= new AiAgentsChannels(this.requestCtx);
    return this._channels;
  }

  /** The sessions operations. */
  public get sessions(): AiAgentsSessions {
    this._sessions ??= new AiAgentsSessions(this.requestCtx);
    return this._sessions;
  }

  /** The widget operations. */
  public get widget(): AiAgentsWidget {
    this._widget ??= new AiAgentsWidget(this.requestCtx);
    return this._widget;
  }

  /** `GET /api/v1/organizations/{organization_id}/ai-agents`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AiAgentResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Create an agent, or one of its capabilities.
   *
   * A capability is an agent too: it names its router in `subagent_of` and what it
   * answers in `speciality`, and omits everything the platform decides about that
   * capability — its preamble, its tool subset, and the name it is known by, all
   * filled in here (see `compose_from_catalogue`) so that no client carries a copy of
   * a prompt and two clients cannot create the same capability differently.
   */
  public create(
    organizationId: string,
    createAiAgentRequest: CreateAiAgentRequest,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/ai-agents"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateAiAgentRequestSerializer.serialize(createAiAgentRequest));
    return request.send(this.requestCtx, AiAgentResponseSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/ai-agents/capabilities`. */
  public listCapabilities(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentCapabilitiesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents/capabilities"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentCapabilitiesResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/ai-agents/{id}`. */
  public retrieve(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(this.requestCtx, AiAgentResponseSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}`. */
  public delete(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}`. */
  public update(
    organizationId: string,
    id: string,
    updateAiAgentRequest: UpdateAiAgentRequest,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(UpdateAiAgentRequestSerializer.serialize(updateAiAgentRequest));
    return request.send(this.requestCtx, AiAgentResponseSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/ai-agents/{id}/ask`. */
  public ask(
    organizationId: string,
    id: string,
    askAiAgentRequest: AskAiAgentRequest,
    requestOptions?: RequestOptions
  ): APIPromise<AskAiAgentResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/ask"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(AskAiAgentRequestSerializer.serialize(askAiAgentRequest));
    return request.send(
      this.requestCtx,
      AskAiAgentResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats`. */
  public listMailStats(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentMailStatsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentMailStatsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/memory`. */
  public retrieveMemory(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentMemoryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/memory"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentMemoryResponseSerializer.parse,
      requestOptions
    );
  }
}
