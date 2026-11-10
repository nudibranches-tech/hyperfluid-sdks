// this file is @generated

/// A query-completion event, distilled from Trino's `QueryCompletedEvent`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TrinoQueryCompletedLog {
    pub client_source: Option<String>,

    /// The `hf_trace:` tag the submitting Hyperfluid client put in the
    /// statement — tinyQuery's history entry id, or Bifrost's access-event
    /// `query_id` — so the audit trace joins back to that client's own record.
    /// Absent for any other client (`trino-cli`, a JDBC driver, …).
    pub client_trace_tag: Option<String>,

    /// `catalog.schema.table.column`, from `metadata.tables[].columns[]`.
    pub columns_accessed: Vec<String>,

    pub completed_at: chrono::DateTime<chrono::Utc>,

    pub cpu_time_ms: Option<i64>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The console DB data-dock id — resolved from the URL path by the
    /// handler, NEVER trusted from the body (Trino has no notion of it).
    pub data_dock_id: uuid::Uuid,

    pub error_code: Option<String>,

    /// The Trino event, hygiene-stripped (huge plan/operator-summary/GC-stats
    /// fields removed, warnings collapsed to `{code, message}`) but otherwise
    /// verbatim.
    pub event: std::collections::HashMap<String, serde_json::Value>,

    pub failure_message: Option<String>,

    pub input_bytes: Option<i64>,

    pub input_rows: Option<i64>,

    pub output_bytes: Option<i64>,

    pub output_rows: Option<i64>,

    pub peak_memory_bytes: Option<i64>,

    pub query_id: String,

    /// `FINISHED` / `FAILED` (Trino's `QueryState` enum, passed through verbatim).
    pub query_state: String,

    /// Trino's `QueryType` (`SELECT`, `INSERT`, `DATA_DEFINITION`, …) from
    /// `context.queryType`; absent on rows ingested before it was distilled.
    pub query_type: Option<String>,

    pub queued_time_ms: Option<i64>,

    /// Always present: `metadata.query` is mandatory (see
    /// [`build_trino_query_completed_log`]), just possibly capped. The
    /// `/* hf_trace:… */` comment Hyperfluid's own clients attach is peeled
    /// off into [`Self::client_trace_tag`] first, so this is the statement as
    /// the caller wrote it.
    pub sql: String,

    /// [`hf_lib_query_engine::sql_fingerprint::sql_fingerprint_hash`] of the
    /// tag-stripped statement: literals and whitespace collapsed, then hashed,
    /// so re-runs of one dashboard query share a value to group on.
    pub sql_fingerprint: String,

    pub sql_truncated: bool,

    pub tables_touched: Vec<String>,

    pub update_type: Option<String>,

    pub wall_time_ms: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoQueryCompletedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns_accessed: Vec<String>,
        completed_at: chrono::DateTime<chrono::Utc>,
        created_at: chrono::DateTime<chrono::Utc>,
        data_dock_id: uuid::Uuid,
        event: std::collections::HashMap<String, serde_json::Value>,
        query_id: impl Into<String>,
        query_state: impl Into<String>,
        sql: impl Into<String>,
        sql_fingerprint: impl Into<String>,
        sql_truncated: bool,
        tables_touched: Vec<String>,
    ) -> Self {
        Self {
            client_source: None,
            client_trace_tag: None,
            columns_accessed,
            completed_at,
            cpu_time_ms: None,
            created_at,
            data_dock_id,
            error_code: None,
            event,
            failure_message: None,
            input_bytes: None,
            input_rows: None,
            output_bytes: None,
            output_rows: None,
            peak_memory_bytes: None,
            query_id: query_id.into(),
            query_state: query_state.into(),
            query_type: None,
            queued_time_ms: None,
            sql: sql.into(),
            sql_fingerprint: sql_fingerprint.into(),
            sql_truncated,
            tables_touched,
            update_type: None,
            wall_time_ms: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TrinoQueryCompletedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("client_source")?;
        let field_1 = fields.optional("client_trace_tag")?;
        let field_2 = fields.required("columns_accessed")?;
        let field_3 = fields.required("completed_at")?;
        let field_4 = fields.optional("cpu_time_ms")?;
        let field_5 = fields.required("created_at")?;
        let field_6 = fields.required("data_dock_id")?;
        let field_7 = fields.optional("error_code")?;
        let field_8 = fields.required("event")?;
        let field_9 = fields.optional("failure_message")?;
        let field_10 = fields.optional("input_bytes")?;
        let field_11 = fields.optional("input_rows")?;
        let field_12 = fields.optional("output_bytes")?;
        let field_13 = fields.optional("output_rows")?;
        let field_14 = fields.optional("peak_memory_bytes")?;
        let field_15 = fields.required("query_id")?;
        let field_16 = fields.required("query_state")?;
        let field_17 = fields.optional("query_type")?;
        let field_18 = fields.optional("queued_time_ms")?;
        let field_19 = fields.required("sql")?;
        let field_20 = fields.required("sql_fingerprint")?;
        let field_21 = fields.required("sql_truncated")?;
        let field_22 = fields.required("tables_touched")?;
        let field_23 = fields.optional("update_type")?;
        let field_24 = fields.optional("wall_time_ms")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_source: field_0,
            client_trace_tag: field_1,
            columns_accessed: field_2,
            completed_at: field_3,
            cpu_time_ms: field_4,
            created_at: field_5,
            data_dock_id: field_6,
            error_code: field_7,
            event: field_8,
            failure_message: field_9,
            input_bytes: field_10,
            input_rows: field_11,
            output_bytes: field_12,
            output_rows: field_13,
            peak_memory_bytes: field_14,
            query_id: field_15,
            query_state: field_16,
            query_type: field_17,
            queued_time_ms: field_18,
            sql: field_19,
            sql_fingerprint: field_20,
            sql_truncated: field_21,
            tables_touched: field_22,
            update_type: field_23,
            wall_time_ms: field_24,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrinoQueryCompletedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "client_source", &self.client_source)?;
        crate::models::codec::put_some(out, "client_trace_tag", &self.client_trace_tag)?;
        out.put("columns_accessed", &self.columns_accessed)?;
        out.put("completed_at", &self.completed_at)?;
        crate::models::codec::put_some(out, "cpu_time_ms", &self.cpu_time_ms)?;
        out.put("created_at", &self.created_at)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "error_code", &self.error_code)?;
        out.put("event", &self.event)?;
        crate::models::codec::put_some(out, "failure_message", &self.failure_message)?;
        crate::models::codec::put_some(out, "input_bytes", &self.input_bytes)?;
        crate::models::codec::put_some(out, "input_rows", &self.input_rows)?;
        crate::models::codec::put_some(out, "output_bytes", &self.output_bytes)?;
        crate::models::codec::put_some(out, "output_rows", &self.output_rows)?;
        crate::models::codec::put_some(out, "peak_memory_bytes", &self.peak_memory_bytes)?;
        out.put("query_id", &self.query_id)?;
        out.put("query_state", &self.query_state)?;
        crate::models::codec::put_some(out, "query_type", &self.query_type)?;
        crate::models::codec::put_some(out, "queued_time_ms", &self.queued_time_ms)?;
        out.put("sql", &self.sql)?;
        out.put("sql_fingerprint", &self.sql_fingerprint)?;
        out.put("sql_truncated", &self.sql_truncated)?;
        out.put("tables_touched", &self.tables_touched)?;
        crate::models::codec::put_some(out, "update_type", &self.update_type)?;
        crate::models::codec::put_some(out, "wall_time_ms", &self.wall_time_ms)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrinoQueryCompletedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrinoQueryCompletedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
