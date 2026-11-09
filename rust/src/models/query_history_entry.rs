// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct QueryHistoryEntry {
    pub analysis_time_ms: Option<i64>,

    pub bytes_scanned: Option<i64>,

    pub cpu_time_ms: Option<i64>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_dock_id: uuid::Uuid,

    pub error_message: Option<String>,

    /// The service account whose token actually executed this run, and which
    /// Trino/OPA therefore authorized it as.
    ///
    /// Distinct from `user_id`, which is who the run is attributed to. For an
    /// interactive run they are the same person and this is `None`. For a
    /// scheduled run they differ by design (see ADR-0041): the query belongs
    /// to its author, but it reads the data as the account assigned to it.
    /// Recorded per run rather than derived from the schedule, because a
    /// schedule's account can be reassigned and the audit question is about
    /// the identity that held the token at run time.
    pub executed_as_service_account_id: Option<uuid::Uuid>,

    pub execution_time_ms: Option<i64>,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub output_bytes: Option<i64>,

    pub output_rows: Option<i64>,

    pub peak_memory_bytes: Option<i64>,

    pub physical_input_bytes: Option<i64>,

    pub physical_input_rows: Option<i64>,

    pub planning_time_ms: Option<i64>,

    pub queued_time_ms: Option<i64>,

    /// The run's actual output — `{columns, rows, total_rows, truncated}` —
    /// populated only for scheduled runs (`scheduled_query_id.is_some()`),
    /// capped to `MAX_STORED_RESULT_ROWS`. `None` on every row returned by
    /// `list()` (kept out of that query to stay light for the interactive
    /// History tab); only a single-entry fetch selects it.
    pub result_data: Option<serde_json::Value>,

    pub rows_returned: Option<i64>,

    pub saved_query_id: Option<uuid::Uuid>,

    /// Set when a scheduler triggered this run, to the id of the saved query
    /// whose `schedule` came due — `saved_query_id` alone cannot tell a
    /// scheduled run from a user clicking Run on the same saved query.
    ///
    /// Reserved by the original SQL Runner design (PRD-001), which modelled a
    /// scheduled query as its own entity. A schedule is a property of a saved
    /// query instead, so this now points at that saved query rather than at a
    /// separate row. Populated whenever a run is schedule-triggered — the
    /// cron poller or an on-demand `run_saved_query` call — and `None` for
    /// ordinary interactive runs.
    pub scheduled_query_id: Option<uuid::Uuid>,

    pub sql_text: String,

    pub statement_type: Option<String>,

    pub status: String,

    pub trino_query_id: Option<String>,

    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QueryHistoryEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        sql_text: impl Into<String>,
        status: impl Into<String>,
        user_id: uuid::Uuid,
    ) -> Self {
        Self {
            analysis_time_ms: None,
            bytes_scanned: None,
            cpu_time_ms: None,
            created_at,
            data_dock_id,
            error_message: None,
            executed_as_service_account_id: None,
            execution_time_ms: None,
            id,
            organization_id,
            output_bytes: None,
            output_rows: None,
            peak_memory_bytes: None,
            physical_input_bytes: None,
            physical_input_rows: None,
            planning_time_ms: None,
            queued_time_ms: None,
            result_data: None,
            rows_returned: None,
            saved_query_id: None,
            scheduled_query_id: None,
            sql_text: sql_text.into(),
            statement_type: None,
            status: status.into(),
            trino_query_id: None,
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QueryHistoryEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("analysis_time_ms")?;
        let field_1 = fields.optional("bytes_scanned")?;
        let field_2 = fields.optional("cpu_time_ms")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.required("data_dock_id")?;
        let field_5 = fields.optional("error_message")?;
        let field_6 = fields.optional("executed_as_service_account_id")?;
        let field_7 = fields.optional("execution_time_ms")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.required("organization_id")?;
        let field_10 = fields.optional("output_bytes")?;
        let field_11 = fields.optional("output_rows")?;
        let field_12 = fields.optional("peak_memory_bytes")?;
        let field_13 = fields.optional("physical_input_bytes")?;
        let field_14 = fields.optional("physical_input_rows")?;
        let field_15 = fields.optional("planning_time_ms")?;
        let field_16 = fields.optional("queued_time_ms")?;
        let field_17 = fields.optional("result_data")?;
        let field_18 = fields.optional("rows_returned")?;
        let field_19 = fields.optional("saved_query_id")?;
        let field_20 = fields.optional("scheduled_query_id")?;
        let field_21 = fields.required("sql_text")?;
        let field_22 = fields.optional("statement_type")?;
        let field_23 = fields.required("status")?;
        let field_24 = fields.optional("trino_query_id")?;
        let field_25 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            analysis_time_ms: field_0,
            bytes_scanned: field_1,
            cpu_time_ms: field_2,
            created_at: field_3,
            data_dock_id: field_4,
            error_message: field_5,
            executed_as_service_account_id: field_6,
            execution_time_ms: field_7,
            id: field_8,
            organization_id: field_9,
            output_bytes: field_10,
            output_rows: field_11,
            peak_memory_bytes: field_12,
            physical_input_bytes: field_13,
            physical_input_rows: field_14,
            planning_time_ms: field_15,
            queued_time_ms: field_16,
            result_data: field_17,
            rows_returned: field_18,
            saved_query_id: field_19,
            scheduled_query_id: field_20,
            sql_text: field_21,
            statement_type: field_22,
            status: field_23,
            trino_query_id: field_24,
            user_id: field_25,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QueryHistoryEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "analysis_time_ms", &self.analysis_time_ms)?;
        crate::models::codec::put_some(out, "bytes_scanned", &self.bytes_scanned)?;
        crate::models::codec::put_some(out, "cpu_time_ms", &self.cpu_time_ms)?;
        out.put("created_at", &self.created_at)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "error_message", &self.error_message)?;
        crate::models::codec::put_some(
            out,
            "executed_as_service_account_id",
            &self.executed_as_service_account_id,
        )?;
        crate::models::codec::put_some(out, "execution_time_ms", &self.execution_time_ms)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "output_bytes", &self.output_bytes)?;
        crate::models::codec::put_some(out, "output_rows", &self.output_rows)?;
        crate::models::codec::put_some(out, "peak_memory_bytes", &self.peak_memory_bytes)?;
        crate::models::codec::put_some(out, "physical_input_bytes", &self.physical_input_bytes)?;
        crate::models::codec::put_some(out, "physical_input_rows", &self.physical_input_rows)?;
        crate::models::codec::put_some(out, "planning_time_ms", &self.planning_time_ms)?;
        crate::models::codec::put_some(out, "queued_time_ms", &self.queued_time_ms)?;
        crate::models::codec::put_some(out, "result_data", &self.result_data)?;
        crate::models::codec::put_some(out, "rows_returned", &self.rows_returned)?;
        crate::models::codec::put_some(out, "saved_query_id", &self.saved_query_id)?;
        crate::models::codec::put_some(out, "scheduled_query_id", &self.scheduled_query_id)?;
        out.put("sql_text", &self.sql_text)?;
        crate::models::codec::put_some(out, "statement_type", &self.statement_type)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "trino_query_id", &self.trino_query_id)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QueryHistoryEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QueryHistoryEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
