// this file is @generated

import {
  type AiAgentChannelsResponse,
  AiAgentChannelsResponseSerializer,
} from "../models/aiAgentChannelsResponse.js";
import {
  type AiAgentSlackChannelConfig,
  AiAgentSlackChannelConfigSerializer,
} from "../models/aiAgentSlackChannelConfig.js";
import {
  type AiAgentSlackManifestResponse,
  AiAgentSlackManifestResponseSerializer,
} from "../models/aiAgentSlackManifestResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ai agents channels slack operations, reached through the client's `aiAgents.channels.slack`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AiAgentsChannelsSlack {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack`. */
  public update(
    organizationId: string,
    id: string,
    aiAgentSlackChannelConfig: AiAgentSlackChannelConfig,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      AiAgentSlackChannelConfigSerializer.serialize(aiAgentSlackChannelConfig)
    );
    return request.send(
      this.requestCtx,
      AiAgentChannelsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack`. */
  public delete(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentChannelsResponse> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentChannelsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack/manifest`. */
  public retrieveManifest(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentSlackManifestResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack/manifest"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentSlackManifestResponseSerializer.parse,
      requestOptions
    );
  }
}
