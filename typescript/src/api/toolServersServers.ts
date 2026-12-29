// this file is @generated

import {
  type EnableMcpServerBody,
  EnableMcpServerBodySerializer,
} from "../models/enableMcpServerBody.js";
import type { McpServerCall } from "../models/mcpServerCall.js";
import {
  type McpServerCallsView,
  McpServerCallsViewSerializer,
} from "../models/mcpServerCallsView.js";
import {
  type McpServerDetail,
  McpServerDetailSerializer,
} from "../models/mcpServerDetail.js";
import {
  type McpServersView,
  McpServersViewSerializer,
} from "../models/mcpServersView.js";
import {
  type SetMcpCredentialBody,
  SetMcpCredentialBodySerializer,
} from "../models/setMcpCredentialBody.js";
import {
  type UpdateMcpServerBody,
  UpdateMcpServerBodySerializer,
} from "../models/updateMcpServerBody.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listCalls`. */
export interface ToolServersServersListCallsOptions {
  /** How many hours back to look: 24 when left out, at most 168. */
  hours?: number | undefined;
  /** Lines per page: 20 when left out, at most 100. */
  limit?: number | undefined;
  /** `next_cursor` of the page before. */
  cursor?: string | undefined;
}

/**
 * The tool servers servers operations, reached through the client's `toolServers.servers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ToolServersServers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The tool servers offered to the organization, with their approved tools, and those it
   * enabled.
   */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<McpServersView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(this.requestCtx, McpServersViewSerializer.parse, requestOptions);
  }

  /**
   * Enables an offered server. No tool is enabled unless it is chosen. The name is in the
   * server's address and in key scopes: it never changes and is never used twice.
   */
  public enableMcp(
    organizationId: string,
    enableMcpServerBody: EnableMcpServerBody,
    requestOptions?: RequestOptions
  ): APIPromise<McpServerDetail> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(EnableMcpServerBodySerializer.serialize(enableMcpServerBody));
    return request.send(this.requestCtx, McpServerDetailSerializer.parse, requestOptions);
  }

  /** One server: its state, tools, limits, credential state and address. */
  public retrieve(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<McpServerDetail> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.send(this.requestCtx, McpServerDetailSerializer.parse, requestOptions);
  }

  /** Replaces the chosen tools and limits. */
  public update(
    organizationId: string,
    name: string,
    updateMcpServerBody: UpdateMcpServerBody,
    requestOptions?: RequestOptions
  ): APIPromise<McpServerDetail> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(UpdateMcpServerBodySerializer.serialize(updateMcpServerBody));
    return request.send(this.requestCtx, McpServerDetailSerializer.parse, requestOptions);
  }

  /** Removes a server: calls stop, then the credential is erased. The name stays taken. */
  public delete(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * The recent calls of one server, newest first: who called which tool, how it ended, why and
   * for how long. What was sent and received is recorded nowhere.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listCalls(
    organizationId: string,
    name: string,
    options?: ToolServersServersListCallsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<McpServerCallsView, McpServerCall> {
    return new PagePromise<McpServerCallsView, McpServerCall>(
      {
        style: "cursor",
        items: (page) => page.calls,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#listCalls(
            organizationId,
            name,
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #listCalls(
    organizationId: string,
    name: string,
    options?: ToolServersServersListCallsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<McpServerCallsView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/calls"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setQueryParam("hours", options?.hours);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("cursor", options?.cursor);
    return request.send(
      this.requestCtx,
      McpServerCallsViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * Stores the organization's credential, for the address on screen. Written and never answered
   * back.
   */
  public updateCredential(
    organizationId: string,
    name: string,
    setMcpCredentialBody: SetMcpCredentialBody,
    requestOptions?: RequestOptions
  ): APIPromise<McpServerDetail> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(SetMcpCredentialBodySerializer.serialize(setMcpCredentialBody));
    return request.send(this.requestCtx, McpServerDetailSerializer.parse, requestOptions);
  }

  /** Erases the organization's credential. */
  public deleteCredential(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<McpServerDetail> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.send(this.requestCtx, McpServerDetailSerializer.parse, requestOptions);
  }

  /** Lets the enabled tools be called again. */
  public resume(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<McpServerDetail> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/resume"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.send(this.requestCtx, McpServerDetailSerializer.parse, requestOptions);
  }

  /** Stops every call of the organization to this server. */
  public suspend(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<McpServerDetail> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/suspend"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.send(this.requestCtx, McpServerDetailSerializer.parse, requestOptions);
  }
}
