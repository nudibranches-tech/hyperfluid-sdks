// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergOptimizeRun {
    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// Wall-clock duration measured by the runner.
    pub duration_ms: Option<i64>,

    /// Errors the runner reported. Always `null` in the history list; read the
    /// run itself (`GET …/optimize/runs/{run_id}`) for it.
    pub error_details: Option<serde_json::Value>,

    /// Set when the terminal status did not come from the runner itself (today:
    /// the stuck-run reaper).
    pub finished_reason: Option<String>,

    pub id: uuid::Uuid,

    pub job_name: Option<String>,

    /// Raw log lines the runner reported, newest last. The pod's full output
    /// lives in the log store and is read through the run's `/logs` route;
    /// this is the summary the runner chose to persist. Always `null` in the
    /// history list; read the run itself for it.
    pub log_output: Option<String>,

    /// Run-level outcome totals — see [`OptimizeRunMetrics`].
    pub metrics: Option<serde_json::Value>,

    pub namespace: Option<String>,

    pub optimize_config_id: uuid::Uuid,

    /// Pod that executed the run, as it reported itself. Scopes the log query;
    /// `None` means the run never got far enough to register.
    pub pod_name: Option<String>,

    pub started_at: chrono::DateTime<chrono::Utc>,

    pub status: String,

    /// Per-table results — see [`OptimizeTableResult`]. Always `null` in the
    /// history list; read the run itself for it.
    pub table_results: Option<serde_json::Value>,

    pub tables_failed: Option<i32>,

    pub tables_processed: Option<i32>,

    pub tables_succeeded: Option<i32>,

    /// `scheduled` or `manual`.
    pub trigger_source: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergOptimizeRun {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        optimize_config_id: uuid::Uuid,
        started_at: chrono::DateTime<chrono::Utc>,
        status: impl Into<String>,
        trigger_source: impl Into<String>,
    ) -> Self {
        Self {
            completed_at: None,
            created_at,
            duration_ms: None,
            error_details: None,
            finished_reason: None,
            id,
            job_name: None,
            log_output: None,
            metrics: None,
            namespace: None,
            optimize_config_id,
            pod_name: None,
            started_at,
            status: status.into(),
            table_results: None,
            tables_failed: None,
            tables_processed: None,
            tables_succeeded: None,
            trigger_source: trigger_source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergOptimizeRun {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("completed_at")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("duration_ms")?;
        let field_3 = fields.optional("error_details")?;
        let field_4 = fields.optional("finished_reason")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.optional("job_name")?;
        let field_7 = fields.optional("log_output")?;
        let field_8 = fields.optional("metrics")?;
        let field_9 = fields.optional("namespace")?;
        let field_10 = fields.required("optimize_config_id")?;
        let field_11 = fields.optional("pod_name")?;
        let field_12 = fields.required("started_at")?;
        let field_13 = fields.required("status")?;
        let field_14 = fields.optional("table_results")?;
        let field_15 = fields.optional("tables_failed")?;
        let field_16 = fields.optional("tables_processed")?;
        let field_17 = fields.optional("tables_succeeded")?;
        let field_18 = fields.required("trigger_source")?;
        let rest = fields.rest()?;
        Ok(Self {
            completed_at: field_0,
            created_at: field_1,
            duration_ms: field_2,
            error_details: field_3,
            finished_reason: field_4,
            id: field_5,
            job_name: field_6,
            log_output: field_7,
            metrics: field_8,
            namespace: field_9,
            optimize_config_id: field_10,
            pod_name: field_11,
            started_at: field_12,
            status: field_13,
            table_results: field_14,
            tables_failed: field_15,
            tables_processed: field_16,
            tables_succeeded: field_17,
            trigger_source: field_18,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergOptimizeRun {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "completed_at", &self.completed_at)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "error_details", &self.error_details)?;
        crate::models::codec::put_some(out, "finished_reason", &self.finished_reason)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "job_name", &self.job_name)?;
        crate::models::codec::put_some(out, "log_output", &self.log_output)?;
        crate::models::codec::put_some(out, "metrics", &self.metrics)?;
        crate::models::codec::put_some(out, "namespace", &self.namespace)?;
        out.put("optimize_config_id", &self.optimize_config_id)?;
        crate::models::codec::put_some(out, "pod_name", &self.pod_name)?;
        out.put("started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "table_results", &self.table_results)?;
        crate::models::codec::put_some(out, "tables_failed", &self.tables_failed)?;
        crate::models::codec::put_some(out, "tables_processed", &self.tables_processed)?;
        crate::models::codec::put_some(out, "tables_succeeded", &self.tables_succeeded)?;
        out.put("trigger_source", &self.trigger_source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergOptimizeRun {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergOptimizeRun {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
