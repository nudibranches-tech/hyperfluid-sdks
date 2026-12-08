// this file is @generated

import type { AuditLogEventType } from "../models/auditLogEventType.js";
import {
  type AuditLogFreshness,
  AuditLogFreshnessSerializer,
} from "../models/auditLogFreshness.js";
import type { AuditLogPageAuditEntryDataItem } from "../models/auditLogPageAuditEntryDataItem.js";
import type { AuditLogPageListAuditLogItemDataItem } from "../models/auditLogPageListAuditLogItemDataItem.js";
import {
  type AuditLogPageAuditEntry,
  AuditLogPageAuditEntrySerializer,
} from "../models/auditLogPageAuditEntry.js";
import {
  type AuditLogPageListAuditLogItem,
  AuditLogPageListAuditLogItemSerializer,
} from "../models/auditLogPageListAuditLogItem.js";
import type { AuditLogProtocol } from "../models/auditLogProtocol.js";
import type { DataDockType } from "../models/dataDockType.js";
import { type LiveAuditLog, LiveAuditLogSerializer } from "../models/liveAuditLog.js";
import { AuditLogsSecurityDecisions } from "./auditLogsSecurityDecisions.js";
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
  /** Start of the time window (ISO 8601). Defaults to 7 days before `end_date` (or now); the response's `window_start` says what was applied */
  startDate?: string | undefined;
  /** End of the time window (ISO 8601) */
  endDate?: string | undefined;
  /** Filter to one targeted resource id */
  resourceId?: string | undefined;
  /** Drill through to one Trino query's raw decisions; reads bronze, so only within its retention window */
  queryId?: string | undefined;
  /** The `next_cursor` of the previous page, unchanged; omit for the newest page */
  cursor?: string | undefined;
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
  /** Only rows of this event type; any type but `data_dock_opa_evaluation` excludes query rows */
  eventType?: AuditLogEventType | undefined;
  /** Only object-storage gateway decisions served over this protocol (`s3` or `sftp`) */
  protocol?: AuditLogProtocol | undefined;
  /** Only SFTP session events and SFTP decisions of this login (as recorded, verified or not); empty is a 400 */
  login?: string | undefined;
  /** Only SFTP session events and SFTP decisions of this session; empty is a 400 */
  sessionId?: string | undefined;
  /** Start of the time window (ISO 8601). Defaults to 7 days before `to` (or now); the response's `window_start` says what was applied */
  from?: string | undefined;
  /** End of the time window (ISO 8601) */
  to?: string | undefined;
  /** The `next_cursor` of the previous page, unchanged; omit for the newest page */
  cursor?: string | undefined;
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

/**
 * The audit logs operations, reached through the client's `auditLogs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AuditLogs {
  private _securityDecisions?: AuditLogsSecurityDecisions;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The security decisions operations. */
  public get securityDecisions(): AuditLogsSecurityDecisions {
    this._securityDecisions ??= new AuditLogsSecurityDecisions(this.requestCtx);
    return this._securityDecisions;
  }

  /**
   * List audit-log entries for an organization.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public getAuditLogsHandler(
    options: AuditLogsGetAuditLogsHandlerOptions,
    requestOptions?: RequestOptions
  ): PagePromise<AuditLogPageListAuditLogItem, AuditLogPageListAuditLogItemDataItem> {
    return new PagePromise<
      AuditLogPageListAuditLogItem,
      AuditLogPageListAuditLogItemDataItem
    >(
      {
        style: "cursor",
        items: (page) => page.data,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#getAuditLogsHandler(
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #getAuditLogsHandler(
    options: AuditLogsGetAuditLogsHandlerOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AuditLogPageListAuditLogItem> {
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
    request.setQueryParam("cursor", options?.cursor);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      AuditLogPageListAuditLogItemSerializer.parse,
      requestOptions
    );
  }

  /**
   * List the unified audit log for an organization.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public getAuditLogHandler(
    organizationId: string,
    options?: AuditLogsGetAuditLogHandlerOptions,
    requestOptions?: RequestOptions
  ): PagePromise<AuditLogPageAuditEntry, AuditLogPageAuditEntryDataItem> {
    return new PagePromise<AuditLogPageAuditEntry, AuditLogPageAuditEntryDataItem>(
      {
        style: "cursor",
        items: (page) => page.data,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#getAuditLogHandler(
            organizationId,
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #getAuditLogHandler(
    organizationId: string,
    options?: AuditLogsGetAuditLogHandlerOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AuditLogPageAuditEntry> {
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
    request.setQueryParam("event_type", options?.eventType);
    request.setQueryParam("protocol", options?.protocol);
    request.setQueryParam("login", options?.login);
    request.setQueryParam("session_id", options?.sessionId);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    request.setQueryParam("cursor", options?.cursor);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      AuditLogPageAuditEntrySerializer.parse,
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
}
