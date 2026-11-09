// this file is @generated
use super::{
    audit_actor_kind::AuditActorKind, audit_entry_kind::AuditEntryKind,
    audit_log_event::AuditLogEvent,
};

/// One row in the unified audit log; a query and an event share the same columns.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogPageAuditEntryDataItem {
    /// The OPA operation for an event (`GetObject`, …); `None` for a query row.
    pub action: Option<String>,

    pub actor_kind: AuditActorKind,

    /// Overall verdict; `None` when no boolean decision contributed one (filter-only).
    pub allow: Option<bool>,

    /// `context.source` — the client that submitted the query (`trino-cli`, `bifrost`, …).
    pub client_source: Option<String>,

    /// The submitting Hyperfluid client's own id for the statement (tinyQuery
    /// history id, Bifrost access-event `query_id`); `None` for other clients.
    pub client_trace_tag: Option<String>,

    /// `catalog.schema.table.column`, from `metadata.tables[].columns[]`.
    pub columns_accessed: Vec<String>,

    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub cpu_time_ms: Option<i64>,

    pub data_dock_id: Option<String>,

    /// Number of OPA decisions compacted into a query row; `None` for events.
    pub decision_count: Option<i64>,

    pub error_code: Option<String>,

    pub event: Option<AuditLogEvent>,

    /// The bronze `event_type` (`data_dock_opa_evaluation`, `console_authz_decision`, …).
    pub event_type: String,

    pub failure_message: Option<String>,

    /// `query_id` for a query, `record_id` for an event — the drill-down key.
    pub id: String,

    /// When the platform received the (last) decision behind this row — the arrival-time twin of
    /// `timestamp`, so a reader can tell a late-arriving row from a late-happening one.
    pub ingested_at: Option<chrono::DateTime<chrono::Utc>>,

    pub input_bytes: Option<i64>,

    pub input_rows: Option<i64>,

    pub kind: AuditEntryKind,

    pub oauth_id: String,

    /// Always the row's real org, projected on every branch of the union — including on the
    /// cross-org internal read, where it is what lets the cockpit label/filter the merged stream
    /// client-side (the cockpit maps ids to names itself via its own org list, never the reverse).
    pub organization_id: uuid::Uuid,

    pub output_bytes: Option<i64>,

    pub output_rows: Option<i64>,

    pub peak_memory_bytes: Option<i64>,

    /// Set only when `actor_kind` is `platform` — the provisioned client's
    /// Keycloak `client_id` (`<dock>-bifrost-sa`, `<org>-storage-sa`, …).
    pub platform_client_id: Option<String>,

    /// `FINISHED` / `FAILED` (Trino's own `QueryState`, passed through verbatim).
    pub query_state: Option<String>,

    pub queued_time_ms: Option<i64>,

    /// Tables touched (query) or the single resource id (event), best-effort.
    pub resources: Vec<String>,

    /// The query ran but a row filter or column mask shaped the result. Query rows only.
    pub restricted: Option<bool>,

    /// Set only when `actor_kind` is `service_account` — the console
    /// `service_accounts.id`, so the UI can link to the account.
    pub service_account_id: Option<uuid::Uuid>,

    pub service_account_name: Option<String>,

    /// `trino` / `s3-gateway` / `console` — origin of the action.
    pub source: Option<String>,

    /// The rest of this block is populated only once the Trino query-completion
    /// listener's event has landed for this query (ADR-0040 roadmap item 4) —
    /// `None`/empty on a query row until then, and always `None`/empty on an
    /// event row (the `access_events` branch of the union projects NULLs).
    pub sql: Option<String>,

    pub sql_truncated: Option<bool>,

    /// When the action happened (a query's start, an event's original timestamp).
    pub timestamp: chrono::DateTime<chrono::Utc>,

    pub update_type: Option<String>,

    pub user_email: Option<String>,

    pub user_name: Option<String>,

    pub wall_time_ms: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogPageAuditEntryDataItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_kind: impl Into<AuditActorKind>,
        columns_accessed: Vec<String>,
        event_type: impl Into<String>,
        id: impl Into<String>,
        kind: impl Into<AuditEntryKind>,
        oauth_id: impl Into<String>,
        organization_id: uuid::Uuid,
        resources: Vec<String>,
        timestamp: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            action: None,
            actor_kind: actor_kind.into(),
            allow: None,
            client_source: None,
            client_trace_tag: None,
            columns_accessed,
            completed_at: None,
            cpu_time_ms: None,
            data_dock_id: None,
            decision_count: None,
            error_code: None,
            event: None,
            event_type: event_type.into(),
            failure_message: None,
            id: id.into(),
            ingested_at: None,
            input_bytes: None,
            input_rows: None,
            kind: kind.into(),
            oauth_id: oauth_id.into(),
            organization_id,
            output_bytes: None,
            output_rows: None,
            peak_memory_bytes: None,
            platform_client_id: None,
            query_state: None,
            queued_time_ms: None,
            resources,
            restricted: None,
            service_account_id: None,
            service_account_name: None,
            source: None,
            sql: None,
            sql_truncated: None,
            timestamp,
            update_type: None,
            user_email: None,
            user_name: None,
            wall_time_ms: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogPageAuditEntryDataItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("action")?;
        let field_1 = fields.required("actor_kind")?;
        let field_2 = fields.optional("allow")?;
        let field_3 = fields.optional("client_source")?;
        let field_4 = fields.optional("client_trace_tag")?;
        let field_5 = fields.required("columns_accessed")?;
        let field_6 = fields.optional("completed_at")?;
        let field_7 = fields.optional("cpu_time_ms")?;
        let field_8 = fields.optional("data_dock_id")?;
        let field_9 = fields.optional("decision_count")?;
        let field_10 = fields.optional("error_code")?;
        let field_11 = fields.optional("event")?;
        let field_12 = fields.required("event_type")?;
        let field_13 = fields.optional("failure_message")?;
        let field_14 = fields.required("id")?;
        let field_15 = fields.optional("ingested_at")?;
        let field_16 = fields.optional("input_bytes")?;
        let field_17 = fields.optional("input_rows")?;
        let field_18 = fields.required("kind")?;
        let field_19 = fields.required("oauth_id")?;
        let field_20 = fields.required("organization_id")?;
        let field_21 = fields.optional("output_bytes")?;
        let field_22 = fields.optional("output_rows")?;
        let field_23 = fields.optional("peak_memory_bytes")?;
        let field_24 = fields.optional("platform_client_id")?;
        let field_25 = fields.optional("query_state")?;
        let field_26 = fields.optional("queued_time_ms")?;
        let field_27 = fields.required("resources")?;
        let field_28 = fields.optional("restricted")?;
        let field_29 = fields.optional("service_account_id")?;
        let field_30 = fields.optional("service_account_name")?;
        let field_31 = fields.optional("source")?;
        let field_32 = fields.optional("sql")?;
        let field_33 = fields.optional("sql_truncated")?;
        let field_34 = fields.required("timestamp")?;
        let field_35 = fields.optional("update_type")?;
        let field_36 = fields.optional("user_email")?;
        let field_37 = fields.optional("user_name")?;
        let field_38 = fields.optional("wall_time_ms")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            actor_kind: field_1,
            allow: field_2,
            client_source: field_3,
            client_trace_tag: field_4,
            columns_accessed: field_5,
            completed_at: field_6,
            cpu_time_ms: field_7,
            data_dock_id: field_8,
            decision_count: field_9,
            error_code: field_10,
            event: field_11,
            event_type: field_12,
            failure_message: field_13,
            id: field_14,
            ingested_at: field_15,
            input_bytes: field_16,
            input_rows: field_17,
            kind: field_18,
            oauth_id: field_19,
            organization_id: field_20,
            output_bytes: field_21,
            output_rows: field_22,
            peak_memory_bytes: field_23,
            platform_client_id: field_24,
            query_state: field_25,
            queued_time_ms: field_26,
            resources: field_27,
            restricted: field_28,
            service_account_id: field_29,
            service_account_name: field_30,
            source: field_31,
            sql: field_32,
            sql_truncated: field_33,
            timestamp: field_34,
            update_type: field_35,
            user_email: field_36,
            user_name: field_37,
            wall_time_ms: field_38,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditLogPageAuditEntryDataItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "action", &self.action)?;
        out.put("actor_kind", &self.actor_kind)?;
        crate::models::codec::put_some(out, "allow", &self.allow)?;
        crate::models::codec::put_some(out, "client_source", &self.client_source)?;
        crate::models::codec::put_some(out, "client_trace_tag", &self.client_trace_tag)?;
        out.put("columns_accessed", &self.columns_accessed)?;
        crate::models::codec::put_some(out, "completed_at", &self.completed_at)?;
        crate::models::codec::put_some(out, "cpu_time_ms", &self.cpu_time_ms)?;
        crate::models::codec::put_some(out, "data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "decision_count", &self.decision_count)?;
        crate::models::codec::put_some(out, "error_code", &self.error_code)?;
        crate::models::codec::put_some(out, "event", &self.event)?;
        out.put("event_type", &self.event_type)?;
        crate::models::codec::put_some(out, "failure_message", &self.failure_message)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "ingested_at", &self.ingested_at)?;
        crate::models::codec::put_some(out, "input_bytes", &self.input_bytes)?;
        crate::models::codec::put_some(out, "input_rows", &self.input_rows)?;
        out.put("kind", &self.kind)?;
        out.put("oauth_id", &self.oauth_id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "output_bytes", &self.output_bytes)?;
        crate::models::codec::put_some(out, "output_rows", &self.output_rows)?;
        crate::models::codec::put_some(out, "peak_memory_bytes", &self.peak_memory_bytes)?;
        crate::models::codec::put_some(out, "platform_client_id", &self.platform_client_id)?;
        crate::models::codec::put_some(out, "query_state", &self.query_state)?;
        crate::models::codec::put_some(out, "queued_time_ms", &self.queued_time_ms)?;
        out.put("resources", &self.resources)?;
        crate::models::codec::put_some(out, "restricted", &self.restricted)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        crate::models::codec::put_some(out, "service_account_name", &self.service_account_name)?;
        crate::models::codec::put_some(out, "source", &self.source)?;
        crate::models::codec::put_some(out, "sql", &self.sql)?;
        crate::models::codec::put_some(out, "sql_truncated", &self.sql_truncated)?;
        out.put("timestamp", &self.timestamp)?;
        crate::models::codec::put_some(out, "update_type", &self.update_type)?;
        crate::models::codec::put_some(out, "user_email", &self.user_email)?;
        crate::models::codec::put_some(out, "user_name", &self.user_name)?;
        crate::models::codec::put_some(out, "wall_time_ms", &self.wall_time_ms)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogPageAuditEntryDataItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogPageAuditEntryDataItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
