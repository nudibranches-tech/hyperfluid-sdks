// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AuditActorKind, AuditActorKindSerializer } from "./auditActorKind.js";
import { type AuditEntryKind, AuditEntryKindSerializer } from "./auditEntryKind.js";
import { type AuditLogEvent, AuditLogEventSerializer } from "./auditLogEvent.js";
/** One row in the unified audit log; a query and an event share the same columns. */
export interface AuditLogPageAuditEntryDataItem {
  /** The OPA operation for an event (`GetObject`, …); `None` for a query row. */
  action?: string | null | undefined;
  actorKind: AuditActorKind | (string & {});
  /** Overall verdict; `None` when no boolean decision contributed one (filter-only). */
  allow?: boolean | null | undefined;
  /** `context.source` — the client that submitted the query (`trino-cli`, `bifrost`, …). */
  clientSource?: string | null | undefined;
  /**
   * The submitting Hyperfluid client's own id for the statement (tinyQuery
   * history id, Bifrost access-event `query_id`); `None` for other clients.
   */
  clientTraceTag?: string | null | undefined;
  /** `catalog.schema.table.column`, from `metadata.tables[].columns[]`. */
  columnsAccessed: string[];
  completedAt?: Date | null | undefined;
  cpuTimeMs?: number | null | undefined;
  dataDockId?: string | null | undefined;
  /** Number of OPA decisions compacted into a query row; `None` for events. */
  decisionCount?: number | null | undefined;
  errorCode?: string | null | undefined;
  event?: AuditLogEvent | null | undefined;
  /** The bronze `event_type` (`data_dock_opa_evaluation`, `console_authz_decision`, …). */
  eventType: string;
  failureMessage?: string | null | undefined;
  /** `query_id` for a query, `record_id` for an event — the drill-down key. */
  id: string;
  /**
   * When the platform received the (last) decision behind this row — the arrival-time twin of
   * `timestamp`, so a reader can tell a late-arriving row from a late-happening one.
   */
  ingestedAt?: Date | null | undefined;
  inputBytes?: number | null | undefined;
  inputRows?: number | null | undefined;
  kind: AuditEntryKind | (string & {});
  oauthId: string;
  /**
   * Always the row's real org, projected on every branch of the union — including on the
   * cross-org internal read, where it is what lets the cockpit label/filter the merged stream
   * client-side (the cockpit maps ids to names itself via its own org list, never the reverse).
   */
  organizationId: string;
  outputBytes?: number | null | undefined;
  outputRows?: number | null | undefined;
  peakMemoryBytes?: number | null | undefined;
  /**
   * Set only when `actor_kind` is `platform` — the provisioned client's
   * Keycloak `client_id` (`<dock>-bifrost-sa`, `<org>-storage-sa`, …).
   */
  platformClientId?: string | null | undefined;
  /** `FINISHED` / `FAILED` (Trino's own `QueryState`, passed through verbatim). */
  queryState?: string | null | undefined;
  queuedTimeMs?: number | null | undefined;
  /** Tables touched (query) or the single resource id (event), best-effort. */
  resources: string[];
  /** The query ran but a row filter or column mask shaped the result. Query rows only. */
  restricted?: boolean | null | undefined;
  /**
   * Set only when `actor_kind` is `service_account` — the console
   * `service_accounts.id`, so the UI can link to the account.
   */
  serviceAccountId?: string | null | undefined;
  serviceAccountName?: string | null | undefined;
  /** `trino` / `s3-gateway` / `console` — origin of the action. */
  source?: string | null | undefined;
  /**
   * The rest of this block is populated only once the Trino query-completion
   * listener's event has landed for this query (ADR-0040 roadmap item 4) —
   * `None`/empty on a query row until then, and always `None`/empty on an
   * event row (the `access_events` branch of the union projects NULLs).
   */
  sql?: string | null | undefined;
  sqlTruncated?: boolean | null | undefined;
  /** When the action happened (a query's start, an event's original timestamp). */
  timestamp: Date;
  updateType?: string | null | undefined;
  userEmail?: string | null | undefined;
  userName?: string | null | undefined;
  wallTimeMs?: number | null | undefined;
}

/** Converts `AuditLogPageAuditEntryDataItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogPageAuditEntryDataItemSerializer = {
  parse(json: any, path = "$"): AuditLogPageAuditEntryDataItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "actor_kind",
        "allow",
        "client_source",
        "client_trace_tag",
        "columns_accessed",
        "completed_at",
        "cpu_time_ms",
        "data_dock_id",
        "decision_count",
        "error_code",
        "event",
        "event_type",
        "failure_message",
        "id",
        "ingested_at",
        "input_bytes",
        "input_rows",
        "kind",
        "oauth_id",
        "organization_id",
        "output_bytes",
        "output_rows",
        "peak_memory_bytes",
        "platform_client_id",
        "query_state",
        "queued_time_ms",
        "resources",
        "restricted",
        "service_account_id",
        "service_account_name",
        "source",
        "sql",
        "sql_truncated",
        "timestamp",
        "update_type",
        "user_email",
        "user_name",
        "wall_time_ms",
      ]),
      action:
        json["action"] != null
          ? decodeString(json["action"], path, "action")
          : json["action"],
      actorKind: AuditActorKindSerializer.parse(
        json["actor_kind"],
        decodePath(path, "actor_kind")
      ),
      allow:
        json["allow"] != null
          ? decodeBoolean(json["allow"], path, "allow")
          : json["allow"],
      clientSource:
        json["client_source"] != null
          ? decodeString(json["client_source"], path, "client_source")
          : json["client_source"],
      clientTraceTag:
        json["client_trace_tag"] != null
          ? decodeString(json["client_trace_tag"], path, "client_trace_tag")
          : json["client_trace_tag"],
      columnsAccessed: decodeList(
        json["columns_accessed"],
        path,
        "columns_accessed",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      completedAt:
        json["completed_at"] != null
          ? decodeDateTime(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      cpuTimeMs:
        json["cpu_time_ms"] != null
          ? decodeInteger(json["cpu_time_ms"], path, "cpu_time_ms")
          : json["cpu_time_ms"],
      dataDockId:
        json["data_dock_id"] != null
          ? decodeString(json["data_dock_id"], path, "data_dock_id")
          : json["data_dock_id"],
      decisionCount:
        json["decision_count"] != null
          ? decodeInteger(json["decision_count"], path, "decision_count")
          : json["decision_count"],
      errorCode:
        json["error_code"] != null
          ? decodeString(json["error_code"], path, "error_code")
          : json["error_code"],
      event:
        json["event"] != null
          ? AuditLogEventSerializer.parse(json["event"], decodePath(path, "event"))
          : json["event"],
      eventType: decodeString(json["event_type"], path, "event_type"),
      failureMessage:
        json["failure_message"] != null
          ? decodeString(json["failure_message"], path, "failure_message")
          : json["failure_message"],
      id: decodeString(json["id"], path, "id"),
      ingestedAt:
        json["ingested_at"] != null
          ? decodeDateTime(json["ingested_at"], path, "ingested_at")
          : json["ingested_at"],
      inputBytes:
        json["input_bytes"] != null
          ? decodeInteger(json["input_bytes"], path, "input_bytes")
          : json["input_bytes"],
      inputRows:
        json["input_rows"] != null
          ? decodeInteger(json["input_rows"], path, "input_rows")
          : json["input_rows"],
      kind: AuditEntryKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      oauthId: decodeString(json["oauth_id"], path, "oauth_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outputBytes:
        json["output_bytes"] != null
          ? decodeInteger(json["output_bytes"], path, "output_bytes")
          : json["output_bytes"],
      outputRows:
        json["output_rows"] != null
          ? decodeInteger(json["output_rows"], path, "output_rows")
          : json["output_rows"],
      peakMemoryBytes:
        json["peak_memory_bytes"] != null
          ? decodeInteger(json["peak_memory_bytes"], path, "peak_memory_bytes")
          : json["peak_memory_bytes"],
      platformClientId:
        json["platform_client_id"] != null
          ? decodeString(json["platform_client_id"], path, "platform_client_id")
          : json["platform_client_id"],
      queryState:
        json["query_state"] != null
          ? decodeString(json["query_state"], path, "query_state")
          : json["query_state"],
      queuedTimeMs:
        json["queued_time_ms"] != null
          ? decodeInteger(json["queued_time_ms"], path, "queued_time_ms")
          : json["queued_time_ms"],
      resources: decodeList(
        json["resources"],
        path,
        "resources",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      restricted:
        json["restricted"] != null
          ? decodeBoolean(json["restricted"], path, "restricted")
          : json["restricted"],
      serviceAccountId:
        json["service_account_id"] != null
          ? decodeString(json["service_account_id"], path, "service_account_id")
          : json["service_account_id"],
      serviceAccountName:
        json["service_account_name"] != null
          ? decodeString(json["service_account_name"], path, "service_account_name")
          : json["service_account_name"],
      source:
        json["source"] != null
          ? decodeString(json["source"], path, "source")
          : json["source"],
      sql: json["sql"] != null ? decodeString(json["sql"], path, "sql") : json["sql"],
      sqlTruncated:
        json["sql_truncated"] != null
          ? decodeBoolean(json["sql_truncated"], path, "sql_truncated")
          : json["sql_truncated"],
      timestamp: decodeDateTime(json["timestamp"], path, "timestamp"),
      updateType:
        json["update_type"] != null
          ? decodeString(json["update_type"], path, "update_type")
          : json["update_type"],
      userEmail:
        json["user_email"] != null
          ? decodeString(json["user_email"], path, "user_email")
          : json["user_email"],
      userName:
        json["user_name"] != null
          ? decodeString(json["user_name"], path, "user_name")
          : json["user_name"],
      wallTimeMs:
        json["wall_time_ms"] != null
          ? decodeInteger(json["wall_time_ms"], path, "wall_time_ms")
          : json["wall_time_ms"],
    };
  },

  serialize(value: AuditLogPageAuditEntryDataItem): any {
    return {
      ...extraProperties(value, [
        "action",
        "actorKind",
        "allow",
        "clientSource",
        "clientTraceTag",
        "columnsAccessed",
        "completedAt",
        "cpuTimeMs",
        "dataDockId",
        "decisionCount",
        "errorCode",
        "event",
        "eventType",
        "failureMessage",
        "id",
        "ingestedAt",
        "inputBytes",
        "inputRows",
        "kind",
        "oauthId",
        "organizationId",
        "outputBytes",
        "outputRows",
        "peakMemoryBytes",
        "platformClientId",
        "queryState",
        "queuedTimeMs",
        "resources",
        "restricted",
        "serviceAccountId",
        "serviceAccountName",
        "source",
        "sql",
        "sqlTruncated",
        "timestamp",
        "updateType",
        "userEmail",
        "userName",
        "wallTimeMs",
      ]),
      action: value.action,
      actor_kind: AuditActorKindSerializer.serialize(value.actorKind),
      allow: value.allow,
      client_source: value.clientSource,
      client_trace_tag: value.clientTraceTag,
      columns_accessed: value.columnsAccessed,
      completed_at: value.completedAt,
      cpu_time_ms: value.cpuTimeMs,
      data_dock_id: value.dataDockId,
      decision_count: value.decisionCount,
      error_code: value.errorCode,
      event:
        value.event != null
          ? AuditLogEventSerializer.serialize(value.event)
          : value.event,
      event_type: value.eventType,
      failure_message: value.failureMessage,
      id: value.id,
      ingested_at: value.ingestedAt,
      input_bytes: value.inputBytes,
      input_rows: value.inputRows,
      kind: AuditEntryKindSerializer.serialize(value.kind),
      oauth_id: value.oauthId,
      organization_id: value.organizationId,
      output_bytes: value.outputBytes,
      output_rows: value.outputRows,
      peak_memory_bytes: value.peakMemoryBytes,
      platform_client_id: value.platformClientId,
      query_state: value.queryState,
      queued_time_ms: value.queuedTimeMs,
      resources: value.resources,
      restricted: value.restricted,
      service_account_id: value.serviceAccountId,
      service_account_name: value.serviceAccountName,
      source: value.source,
      sql: value.sql,
      sql_truncated: value.sqlTruncated,
      timestamp: value.timestamp,
      update_type: value.updateType,
      user_email: value.userEmail,
      user_name: value.userName,
      wall_time_ms: value.wallTimeMs,
    };
  },
};
