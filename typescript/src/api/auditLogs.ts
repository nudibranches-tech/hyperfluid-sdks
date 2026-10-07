// this file is @generated

import type { AuditLogEventType } from "../models/auditLogEventType.js";
import {
  type AuditLogFreshness,
  AuditLogFreshnessSerializer,
} from "../models/auditLogFreshness.js";
import type { DataDockType } from "../models/dataDockType.js";
import {
  type ListSecurityDecisionsResponse,
  ListSecurityDecisionsResponseSerializer,
} from "../models/listSecurityDecisionsResponse.js";
import { type LiveAuditLog, LiveAuditLogSerializer } from "../models/liveAuditLog.js";
import type { PaginatedResponseAuditEntryDataItem } from "../models/paginatedResponseAuditEntryDataItem.js";
import type { PaginatedResponseListAuditLogItemDataItem } from "../models/paginatedResponseListAuditLogItemDataItem.js";
import {
  type PaginatedResponseAuditEntry,
  PaginatedResponseAuditEntrySerializer,
} from "../models/paginatedResponseAuditEntry.js";
import {
  type PaginatedResponseListAuditLogItem,
  PaginatedResponseListAuditLogItemSerializer,
} from "../models/paginatedResponseListAuditLogItem.js";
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

/** The query and header parameters of `getAuditLogsHandler`. */
export interface AuditLogsGetAuditLogsHandlerOptions {
  /** Organization ID (required) */
  organizationId: string;
  /** Filter by event type */
  eventType?: AuditLogEventType | undefined;
  /** Filter by data-dock type */
  dataDockType?: DataDockType | undefined;
  /** Filter by data-dock ID */
  dataDockId?: string | undefined;
  /** Actor, as a console user id (not an OIDC subject) */
  userId?: string | undefined;
  /** Start of the time window (ISO 8601) */
  startDate?: string | undefined;
  /** End of the time window (ISO 8601) */
  endDate?: string | undefined;
  /** Filter to one targeted resource id */
  resourceId?: string | undefined;
  /** Drill through to one Trino query's raw decisions; reads bronze, so only within its retention window */
  queryId?: string | undefined;
  /** Zero-based page index (default 0) */
  page?: number | undefined;
  /** Page size (default 50, clamped to 1..=200) */
  limit?: number | undefined;
}

/** The query and header parameters of `getAuditLogHandler`. */
export interface AuditLogsGetAuditLogHandlerOptions {
  /** `query` or `event`; anything else is a 400 */
  kind?: string | undefined;
  /** `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400 */
  source?: string | undefined;
  /** Actor, as a console user id (not an OIDC subject) */
  userId?: string | undefined;
  /** Actor, as a console service_accounts id; ignored if `user_id` is also set */
  serviceAccountId?: string | undefined;
  /** Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set */
  platform?: boolean | undefined;
  /** Start of the time window (ISO 8601) */
  from?: string | undefined;
  /** End of the time window (ISO 8601) */
  to?: string | undefined;
  /** Zero-based page index (default 0) */
  page?: number | undefined;
  /** Page size (default 50, clamped to 1..=200) */
  limit?: number | undefined;
}

/** The query and header parameters of `retrieveLive`. */
export interface AuditLogsRetrieveLiveOptions {
  /** `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400 */
  source?: string | undefined;
  /** Actor, as a console user id (not an OIDC subject) */
  userId?: string | undefined;
  /** Actor, as a console service_accounts id; ignored if `user_id` is also set */
  serviceAccountId?: string | undefined;
  /** Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set */
  platform?: boolean | undefined;
  /** Newest rows to return (default 100, clamped to 1..=200) */
  limit?: number | undefined;
}

/** The query and header parameters of `listSecurityDecisions`. */
export interface AuditLogsListSecurityDecisionsOptions {
  /** Filter by user ID */
  userId?: string | undefined;
  /** Filter by data dock ID */
  dataDockId?: string | undefined;
  /** Filter by resource path prefix */
  resourcePath?: string | undefined;
  /** Filter by decision (allow/deny) */
  decision?: string | undefined;
  /** Start timestamp (ISO 8601) */
  from?: string | undefined;
  /** End timestamp (ISO 8601) */
  to?: string | undefined;
  /** Maximum results (default 100) */
  limit?: number | undefined;
  /** Pagination offset */
  offset?: number | undefined;
}

/** The query and header parameters of `retrieveSecurityDecisionsSummary`. */
export interface AuditLogsRetrieveSecurityDecisionsSummaryOptions {
  /** Start timestamp (ISO 8601) */
  from: string;
  /** End timestamp (ISO 8601) */
  to: string;
}

/** The audit logs operations, reached through the client's `auditLogs`. */
export class AuditLogs {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * List audit-log entries for an organization.
   *
   * Await it for the first page, or iterate it with `for await` over every item of every
   * page, fetched on demand.
   */
  public getAuditLogsHandler(
    options: AuditLogsGetAuditLogsHandlerOptions,
    requestOptions?: RequestOptions
  ): PagePromise<
    PaginatedResponseListAuditLogItem,
    PaginatedResponseListAuditLogItemDataItem
  > {
    return new PagePromise<
      PaginatedResponseListAuditLogItem,
      PaginatedResponseListAuditLogItemDataItem
    >(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#getAuditLogsHandler({ ...options, page: page }, requestOptions),
      },
      options?.page
    );
  }

  #getAuditLogsHandler(
    options: AuditLogsGetAuditLogsHandlerOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PaginatedResponseListAuditLogItem> {
    const request = new HyperfluidRequest("GET", "/api/v1/audit-logs");

    request.setQueryParam("organization_id", options.organizationId);
    request.setQueryParam("event_type", options?.eventType);
    request.setQueryParam("data_dock_type", options?.dataDockType);
    request.setQueryParam("data_dock_id", options?.dataDockId);
    request.setQueryParam("user_id", options?.userId);
    request.setQueryParam("start_date", options?.startDate);
    request.setQueryParam("end_date", options?.endDate);
    request.setQueryParam("resource_id", options?.resourceId);
    request.setQueryParam("query_id", options?.queryId);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      PaginatedResponseListAuditLogItemSerializer.parse,
      requestOptions
    );
  }

  /**
   * List the unified audit log for an organization.
   *
   * Await it for the first page, or iterate it with `for await` over every item of every
   * page, fetched on demand.
   */
  public getAuditLogHandler(
    organizationId: string,
    options?: AuditLogsGetAuditLogHandlerOptions,
    requestOptions?: RequestOptions
  ): PagePromise<PaginatedResponseAuditEntry, PaginatedResponseAuditEntryDataItem> {
    return new PagePromise<
      PaginatedResponseAuditEntry,
      PaginatedResponseAuditEntryDataItem
    >(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#getAuditLogHandler(
            organizationId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #getAuditLogHandler(
    organizationId: string,
    options?: AuditLogsGetAuditLogHandlerOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PaginatedResponseAuditEntry> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/audit-log"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("kind", options?.kind);
    request.setQueryParam("source", options?.source);
    request.setQueryParam("user_id", options?.userId);
    request.setQueryParam("service_account_id", options?.serviceAccountId);
    request.setQueryParam("platform", options?.platform);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      PaginatedResponseAuditEntrySerializer.parse,
      requestOptions
    );
  }

  /** How far the durable audit log has been rolled up. */
  public retrieveFreshness(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AuditLogFreshness> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/audit-log/freshness"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      AuditLogFreshnessSerializer.parse,
      requestOptions
    );
  }

  /** The live tail of the audit log: raw decisions not yet rolled up into the durable log. */
  public retrieveLive(
    organizationId: string,
    options?: AuditLogsRetrieveLiveOptions,
    requestOptions?: RequestOptions
  ): APIPromise<LiveAuditLog> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/audit-log/live"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("source", options?.source);
    request.setQueryParam("user_id", options?.userId);
    request.setQueryParam("service_account_id", options?.serviceAccountId);
    request.setQueryParam("platform", options?.platform);
    request.setQueryParam("limit", options?.limit);
    return request.send(this.requestCtx, LiveAuditLogSerializer.parse, requestOptions);
  }

  /**
   * Query security decision audit logs.
   *
   * Await it for the first page, or iterate it with `for await` over every item of every
   * page, fetched on demand.
   */
  public listSecurityDecisions(
    organizationId: string,
    options?: AuditLogsListSecurityDecisionsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<ListSecurityDecisionsResponse, SecurityDecisionLogResponse> {
    return new PagePromise<ListSecurityDecisionsResponse, SecurityDecisionLogResponse>(
      {
        style: "offset",
        items: (page) => page.logs,
        fetch: (offset) =>
          this.#listSecurityDecisions(
            organizationId,
            { ...options, offset: offset },
            requestOptions
          ),
      },
      options?.offset
    );
  }

  #listSecurityDecisions(
    organizationId: string,
    options?: AuditLogsListSecurityDecisionsOptions,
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
  public retrieveSecurityDecisionsSummary(
    organizationId: string,
    options: AuditLogsRetrieveSecurityDecisionsSummaryOptions,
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
