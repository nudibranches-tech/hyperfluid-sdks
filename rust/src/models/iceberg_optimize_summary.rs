// this file is @generated

/// Rolling outcome of a catalog's maintenance, over the summary window.
///
/// Everything here is derived from runs the console recorded, not from the
/// metrics store: the runner is a batch pod that is gone by the time anyone
/// looks, so its outcome numbers are reported to us and kept, rather than
/// scraped.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergOptimizeSummary {
    /// Median-free on purpose: the average is what a capacity conversation
    /// uses, and a single run's outlier is visible in the history right below.
    pub avg_duration_ms: Option<i64>,

    /// Storage the window's runs handed back, i.e. sum of `bytes_before -
    /// bytes_after` over runs where both were measured. Can be negative:
    /// compaction rewrites files and a run can legitimately end up larger.
    pub bytes_reclaimed: i64,

    /// Files merged away, same basis as `bytes_reclaimed`.
    pub files_removed: i64,

    pub last_run_at: Option<chrono::DateTime<chrono::Utc>>,

    pub last_run_status: Option<String>,

    pub last_success_at: Option<chrono::DateTime<chrono::Utc>>,

    pub runs_failed: i64,

    /// Runs still in flight (or never terminated) at read time.
    pub runs_running: i64,

    pub runs_succeeded: i64,

    pub runs_total: i64,

    pub snapshots_expired: i64,

    pub tables_last_run: Option<i32>,

    /// Length of the window these totals cover.
    pub window_days: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergOptimizeSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bytes_reclaimed: i64,
        files_removed: i64,
        runs_failed: i64,
        runs_running: i64,
        runs_succeeded: i64,
        runs_total: i64,
        snapshots_expired: i64,
        window_days: i32,
    ) -> Self {
        Self {
            avg_duration_ms: None,
            bytes_reclaimed,
            files_removed,
            last_run_at: None,
            last_run_status: None,
            last_success_at: None,
            runs_failed,
            runs_running,
            runs_succeeded,
            runs_total,
            snapshots_expired,
            tables_last_run: None,
            window_days,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergOptimizeSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("avg_duration_ms")?;
        let field_1 = fields.required("bytes_reclaimed")?;
        let field_2 = fields.required("files_removed")?;
        let field_3 = fields.optional("last_run_at")?;
        let field_4 = fields.optional("last_run_status")?;
        let field_5 = fields.optional("last_success_at")?;
        let field_6 = fields.required("runs_failed")?;
        let field_7 = fields.required("runs_running")?;
        let field_8 = fields.required("runs_succeeded")?;
        let field_9 = fields.required("runs_total")?;
        let field_10 = fields.required("snapshots_expired")?;
        let field_11 = fields.optional("tables_last_run")?;
        let field_12 = fields.required("window_days")?;
        let rest = fields.rest()?;
        Ok(Self {
            avg_duration_ms: field_0,
            bytes_reclaimed: field_1,
            files_removed: field_2,
            last_run_at: field_3,
            last_run_status: field_4,
            last_success_at: field_5,
            runs_failed: field_6,
            runs_running: field_7,
            runs_succeeded: field_8,
            runs_total: field_9,
            snapshots_expired: field_10,
            tables_last_run: field_11,
            window_days: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergOptimizeSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "avg_duration_ms", &self.avg_duration_ms)?;
        out.put("bytes_reclaimed", &self.bytes_reclaimed)?;
        out.put("files_removed", &self.files_removed)?;
        crate::models::codec::put_some(out, "last_run_at", &self.last_run_at)?;
        crate::models::codec::put_some(out, "last_run_status", &self.last_run_status)?;
        crate::models::codec::put_some(out, "last_success_at", &self.last_success_at)?;
        out.put("runs_failed", &self.runs_failed)?;
        out.put("runs_running", &self.runs_running)?;
        out.put("runs_succeeded", &self.runs_succeeded)?;
        out.put("runs_total", &self.runs_total)?;
        out.put("snapshots_expired", &self.snapshots_expired)?;
        crate::models::codec::put_some(out, "tables_last_run", &self.tables_last_run)?;
        out.put("window_days", &self.window_days)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergOptimizeSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergOptimizeSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
