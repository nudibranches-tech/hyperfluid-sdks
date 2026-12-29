// this file is @generated

import type { CallOutcome } from "../models/callOutcome.js";
import { type McpUsageView, McpUsageViewSerializer } from "../models/mcpUsageView.js";
import { ToolServersServers } from "./toolServersServers.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveOrganizationMcpGatewayUsage`. */
export interface ToolServersRetrieveOrganizationMcpGatewayUsageOptions {
  /** RFC 3339. Seven days before `to` when left out. A period is at most 92 days. */
  from?: Date | undefined;
  /** RFC 3339, exclusive. Now when left out. */
  to?: Date | undefined;
  /** Name of a server. */
  server?: string | undefined;
  /** Name of a tool. */
  tool?: string | undefined;
  /** Id of a caller, as answered. */
  caller?: string | undefined;
  outcome?: CallOutcome | undefined;
}

/**
 * The tool servers operations, reached through the client's `toolServers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ToolServers {
  private _servers?: ToolServersServers;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The servers operations. */
  public get servers(): ToolServersServers {
    this._servers ??= new ToolServersServers(this.requestCtx);
    return this._servers;
  }

  /**
   * The tool calls of the organization over a period, by server, tool, caller and outcome.
   * `coverage` says which part of the period the numbers stand for: outside of it nothing is
   * known.
   */
  public retrieveOrganizationMcpGatewayUsage(
    organizationId: string,
    options?: ToolServersRetrieveOrganizationMcpGatewayUsageOptions,
    requestOptions?: RequestOptions
  ): APIPromise<McpUsageView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/mcp-gateway/usage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("server", options?.server);
    request.setQueryParam("tool", options?.tool);
    request.setQueryParam("caller", options?.caller);
    request.setQueryParam("outcome", options?.outcome);
    return request.send(this.requestCtx, McpUsageViewSerializer.parse, requestOptions);
  }
}
