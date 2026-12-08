// this file is @generated

import {
  type ListSecurityDecisionsResponse,
  ListSecurityDecisionsResponseSerializer,
} from "../models/listSecurityDecisionsResponse.js";
import type { SecurityDecisionLogResponse } from "../models/securityDecisionLogResponse.js";
import {
  type SecuritySummaryResponse,
  SecuritySummaryResponseSerializer,
} from "../models/securitySummaryResponse.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface AuditLogsSecurityDecisionsListOptions {
  /** Filter by user ID */
  userId?: string | undefined;
  /** Filter by data dock ID */
  dataDockId?: string | undefined;
  /** Filter by resource path prefix */
  resourcePath?: string | undefined;
  /** Filter by decision (allow/deny) */
  decision?: string | undefined;
  /** Start timestamp (ISO 8601). Defaults to 7 days before `to` (or now) */
  from?: string | undefined;
  /** End timestamp (ISO 8601) */
  to?: string | undefined;
  /** Maximum results (default 100) */
  limit?: number | undefined;
  /** Pagination offset */
  offset?: number | undefined;
}

/** The query and header parameters of `retrieveSummary`. */
export interface AuditLogsSecurityDecisionsRetrieveSummaryOptions {
  /** Start timestamp (ISO 8601) */
  from: string;
  /** End timestamp (ISO 8601) */
  to: string;
}

/**
 * The audit logs security decisions operations, reached through the client's `auditLogs.securityDecisions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AuditLogsSecurityDecisions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Query security decision audit logs.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    organizationId: string,
    options?: AuditLogsSecurityDecisionsListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<ListSecurityDecisionsResponse, SecurityDecisionLogResponse> {
    return new PagePromise<ListSecurityDecisionsResponse, SecurityDecisionLogResponse>(
      {
        style: "offset",
        items: (page) => page.logs,
        fetch: (offset) =>
          this.#list(organizationId, { ...options, offset: offset }, requestOptions),
      },
      options?.offset
    );
  }

  #list(
    organizationId: string,
    options?: AuditLogsSecurityDecisionsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ListSecurityDecisionsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/audit-logs/security-decisions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("user_id", options?.userId);
    request.setQueryParam("data_dock_id", options?.dataDockId);
    request.setQueryParam("resource_path", options?.resourcePath);
    request.setQueryParam("decision", options?.decision);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      ListSecurityDecisionsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get security decision summary statistics. */
  public retrieveSummary(
    organizationId: string,
    options: AuditLogsSecurityDecisionsRetrieveSummaryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<SecuritySummaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/audit-logs/security-decisions/summary"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("from", options.from);
    request.setQueryParam("to", options.to);
    return request.send(
      this.requestCtx,
      SecuritySummaryResponseSerializer.parse,
      requestOptions
    );
  }
}
