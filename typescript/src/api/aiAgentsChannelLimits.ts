// this file is @generated

import {
  type AiAgentChannelLimitsDto,
  AiAgentChannelLimitsDtoSerializer,
} from "../models/aiAgentChannelLimitsDto.js";
import {
  type AiAgentChannelsResponse,
  AiAgentChannelsResponseSerializer,
} from "../models/aiAgentChannelsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ai agents channel limits operations, reached through the client's `aiAgents.channelLimits`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AiAgentsChannelLimits {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits`. */
  public update(
    organizationId: string,
    id: string,
    aiAgentChannelLimitsDto: AiAgentChannelLimitsDto,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(AiAgentChannelLimitsDtoSerializer.serialize(aiAgentChannelLimitsDto));
    return request.send(
      this.requestCtx,
      AiAgentChannelsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits`. */
  public delete(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits"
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
