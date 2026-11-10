// this file is @generated
use super::{table_health_finding::TableHealthFinding, table_health_severity::TableHealthSeverity};

/// One table, measured and graded.
///
/// The raw measurement travels with the verdict on purpose: a badge nobody can
/// check is a badge nobody believes, and the numbers are what make "compact
/// this" an argument rather than an instruction.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergTableHealth {
    /// Mean data file size — the number the compaction target is set against.
    pub avg_data_file_bytes: Option<i64>,

    /// Roughly how few data files compaction could leave behind. A floor, not
    /// a promise: Iceberg will not merge across partitions.
    pub compacted_file_estimate: Option<i64>,

    pub data_bytes: Option<i64>,

    pub data_file_count: Option<i64>,

    pub delete_bytes: Option<i64>,

    pub delete_file_count: Option<i64>,

    pub file_count: Option<i64>,

    pub findings: Vec<TableHealthFinding>,

    /// Whether the catalog's maintenance schedule would touch this table.
    ///
    /// A fragmented table its own schedule excludes is the finding nobody goes
    /// looking for: the maintenance page says everything succeeded, because
    /// everything it was allowed to touch did.
    pub in_maintenance_scope: bool,

    pub last_commit_at: Option<chrono::DateTime<chrono::Utc>>,

    pub max_data_file_bytes: Option<i64>,

    pub measured_at: chrono::DateTime<chrono::Utc>,

    /// `scan` (an on-demand sweep) or `run` (a maintenance run reporting the
    /// state it left the table in).
    pub measured_by: String,

    pub min_data_file_bytes: Option<i64>,

    pub oldest_snapshot_at: Option<chrono::DateTime<chrono::Utc>>,

    /// True when only the basic `$files` aggregate could be read, so
    /// file-content-dependent findings could not be evaluated at all. The
    /// severity then covers less than it appears to, and the UI says so.
    pub partial_measurement: bool,

    pub record_count: Option<i64>,

    pub schema_name: String,

    pub severity: TableHealthSeverity,

    /// Bare table name, split out so the UI does not have to parse the FQN.
    pub short_name: String,

    pub small_data_file_count: Option<i64>,

    /// Share of data files below the threshold, `0..1`.
    pub small_file_ratio: Option<f64>,

    /// The threshold this measurement's small-file count was taken against.
    /// Shown so a reader can tell a stale grading from a current one.
    pub small_file_threshold_bytes: Option<i64>,

    pub snapshot_count: Option<i64>,

    /// `catalog.schema.table` — the same string a maintenance run reports.
    pub table_name: String,

    pub total_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergTableHealth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        findings: Vec<TableHealthFinding>,
        in_maintenance_scope: bool,
        measured_at: chrono::DateTime<chrono::Utc>,
        measured_by: impl Into<String>,
        partial_measurement: bool,
        schema_name: impl Into<String>,
        severity: impl Into<TableHealthSeverity>,
        short_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            avg_data_file_bytes: None,
            compacted_file_estimate: None,
            data_bytes: None,
            data_file_count: None,
            delete_bytes: None,
            delete_file_count: None,
            file_count: None,
            findings,
            in_maintenance_scope,
            last_commit_at: None,
            max_data_file_bytes: None,
            measured_at,
            measured_by: measured_by.into(),
            min_data_file_bytes: None,
            oldest_snapshot_at: None,
            partial_measurement,
            record_count: None,
            schema_name: schema_name.into(),
            severity: severity.into(),
            short_name: short_name.into(),
            small_data_file_count: None,
            small_file_ratio: None,
            small_file_threshold_bytes: None,
            snapshot_count: None,
            table_name: table_name.into(),
            total_bytes: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergTableHealth {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("avg_data_file_bytes")?;
        let field_1 = fields.optional("compacted_file_estimate")?;
        let field_2 = fields.optional("data_bytes")?;
        let field_3 = fields.optional("data_file_count")?;
        let field_4 = fields.optional("delete_bytes")?;
        let field_5 = fields.optional("delete_file_count")?;
        let field_6 = fields.optional("file_count")?;
        let field_7 = fields.required("findings")?;
        let field_8 = fields.required("in_maintenance_scope")?;
        let field_9 = fields.optional("last_commit_at")?;
        let field_10 = fields.optional("max_data_file_bytes")?;
        let field_11 = fields.required("measured_at")?;
        let field_12 = fields.required("measured_by")?;
        let field_13 = fields.optional("min_data_file_bytes")?;
        let field_14 = fields.optional("oldest_snapshot_at")?;
        let field_15 = fields.required("partial_measurement")?;
        let field_16 = fields.optional("record_count")?;
        let field_17 = fields.required("schema_name")?;
        let field_18 = fields.required("severity")?;
        let field_19 = fields.required("short_name")?;
        let field_20 = fields.optional("small_data_file_count")?;
        let field_21 = fields.optional("small_file_ratio")?;
        let field_22 = fields.optional("small_file_threshold_bytes")?;
        let field_23 = fields.optional("snapshot_count")?;
        let field_24 = fields.required("table_name")?;
        let field_25 = fields.optional("total_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            avg_data_file_bytes: field_0,
            compacted_file_estimate: field_1,
            data_bytes: field_2,
            data_file_count: field_3,
            delete_bytes: field_4,
            delete_file_count: field_5,
            file_count: field_6,
            findings: field_7,
            in_maintenance_scope: field_8,
            last_commit_at: field_9,
            max_data_file_bytes: field_10,
            measured_at: field_11,
            measured_by: field_12,
            min_data_file_bytes: field_13,
            oldest_snapshot_at: field_14,
            partial_measurement: field_15,
            record_count: field_16,
            schema_name: field_17,
            severity: field_18,
            short_name: field_19,
            small_data_file_count: field_20,
            small_file_ratio: field_21,
            small_file_threshold_bytes: field_22,
            snapshot_count: field_23,
            table_name: field_24,
            total_bytes: field_25,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergTableHealth {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "avg_data_file_bytes", &self.avg_data_file_bytes)?;
        crate::models::codec::put_some(
            out,
            "compacted_file_estimate",
            &self.compacted_file_estimate,
        )?;
        crate::models::codec::put_some(out, "data_bytes", &self.data_bytes)?;
        crate::models::codec::put_some(out, "data_file_count", &self.data_file_count)?;
        crate::models::codec::put_some(out, "delete_bytes", &self.delete_bytes)?;
        crate::models::codec::put_some(out, "delete_file_count", &self.delete_file_count)?;
        crate::models::codec::put_some(out, "file_count", &self.file_count)?;
        out.put("findings", &self.findings)?;
        out.put("in_maintenance_scope", &self.in_maintenance_scope)?;
        crate::models::codec::put_some(out, "last_commit_at", &self.last_commit_at)?;
        crate::models::codec::put_some(out, "max_data_file_bytes", &self.max_data_file_bytes)?;
        out.put("measured_at", &self.measured_at)?;
        out.put("measured_by", &self.measured_by)?;
        crate::models::codec::put_some(out, "min_data_file_bytes", &self.min_data_file_bytes)?;
        crate::models::codec::put_some(out, "oldest_snapshot_at", &self.oldest_snapshot_at)?;
        out.put("partial_measurement", &self.partial_measurement)?;
        crate::models::codec::put_some(out, "record_count", &self.record_count)?;
        out.put("schema_name", &self.schema_name)?;
        out.put("severity", &self.severity)?;
        out.put("short_name", &self.short_name)?;
        crate::models::codec::put_some(out, "small_data_file_count", &self.small_data_file_count)?;
        crate::models::codec::put_some(out, "small_file_ratio", &self.small_file_ratio)?;
        crate::models::codec::put_some(
            out,
            "small_file_threshold_bytes",
            &self.small_file_threshold_bytes,
        )?;
        crate::models::codec::put_some(out, "snapshot_count", &self.snapshot_count)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::put_some(out, "total_bytes", &self.total_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergTableHealth {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergTableHealth {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
