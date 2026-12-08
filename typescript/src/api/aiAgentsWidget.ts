// this file is @generated

import {
  type AiAgentWidgetConfig,
  AiAgentWidgetConfigSerializer,
} from "../models/aiAgentWidgetConfig.js";
import {
  type AiAgentWidgetResponse,
  AiAgentWidgetResponseSerializer,
} from "../models/aiAgentWidgetResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ai agents widget operations, reached through the client's `aiAgents.widget`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AiAgentsWidget {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget`. */
  public retrieve(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentWidgetResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/widget"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentWidgetResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/widget`. */
  public enable(
    organizationId: string,
    id: string,
    aiAgentWidgetConfig: AiAgentWidgetConfig,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentWidgetResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/widget"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(AiAgentWidgetConfigSerializer.serialize(aiAgentWidgetConfig));
    return request.send(
      this.requestCtx,
      AiAgentWidgetResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}/widget`. */
  public update(
    organizationId: string,
    id: string,
    aiAgentWidgetConfig: AiAgentWidgetConfig,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentWidgetResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/widget"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(AiAgentWidgetConfigSerializer.serialize(aiAgentWidgetConfig));
    return request.send(
      this.requestCtx,
      AiAgentWidgetResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable`. */
  public disable(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentWidgetResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentWidgetResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate`. */
  public rotate(
    organizationId: string,
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<AiAgentWidgetResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      AiAgentWidgetResponseSerializer.parse,
      requestOptions
    );
  }
}
