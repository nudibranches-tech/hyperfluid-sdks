// this file is @generated

import {
  type AiAgentChannelsResponse,
  AiAgentChannelsResponseSerializer,
} from "../models/aiAgentChannelsResponse.js";
import {
  type AiAgentDiscordChannelConfig,
  AiAgentDiscordChannelConfigSerializer,
} from "../models/aiAgentDiscordChannelConfig.js";
import { AiAgentsChannelsMatrix } from "./aiAgentsChannelsMatrix.js";
import { AiAgentsChannelsSlack } from "./aiAgentsChannelsSlack.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ai agents channels operations, reached through the client's `aiAgents.channels`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AiAgentsChannels {
  private _matrix?: AiAgentsChannelsMatrix;
  private _slack?: AiAgentsChannelsSlack;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The matrix operations. */
  public get matrix(): AiAgentsChannelsMatrix {
    this._matrix ??= new AiAgentsChannelsMatrix(this.requestCtx);
    return this._matrix;
  }

  /** The slack operations. */
  public get slack(): AiAgentsChannelsSlack {
    this._slack ??= new AiAgentsChannelsSlack(this.requestCtx);
    return this._slack;
  }

  /** `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels`. */
  public list(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentChannelsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord`. */
  public updateDiscord(
    organizationId: string,
    id: string,
    aiAgentDiscordChannelConfig: AiAgentDiscordChannelConfig,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      AiAgentDiscordChannelConfigSerializer.serialize(aiAgentDiscordChannelConfig)
    );
    return request.send(
      this.requestCtx,
      AiAgentChannelsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord`. */
  public deleteDiscord(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentChannelsResponseSerializer.parse,
      requestOptions
    );
  }
}
