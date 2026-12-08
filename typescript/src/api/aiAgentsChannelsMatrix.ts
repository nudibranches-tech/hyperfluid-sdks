// this file is @generated

import {
  type AiAgentChannelsResponse,
  AiAgentChannelsResponseSerializer,
} from "../models/aiAgentChannelsResponse.js";
import {
  type AiAgentMatrixChannelConfig,
  AiAgentMatrixChannelConfigSerializer,
} from "../models/aiAgentMatrixChannelConfig.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ai agents channels matrix operations, reached through the client's `aiAgents.channels.matrix`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AiAgentsChannelsMatrix {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix`. */
  public update(
    organizationId: string,
    id: string,
    aiAgentMatrixChannelConfig: AiAgentMatrixChannelConfig,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      AiAgentMatrixChannelConfigSerializer.serialize(aiAgentMatrixChannelConfig)
    );
    return request.send(
      this.requestCtx,
      AiAgentChannelsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix`. */
  public delete(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentChannelsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin`. */
  public relogin(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin"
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
