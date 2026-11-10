// this file is @generated
use super::iceberg_health_scan::IcebergHealthScan;

/// The catalog at a glance.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergHealthSummary {
    pub delete_files_total: i64,

    pub last_scan: Option<IcebergHealthScan>,

    pub newest_measured_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Oldest measurement in the set: how far behind the whole picture is.
    pub oldest_measured_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Data files compaction could plausibly remove, summed over tables that
    /// need it.
    pub reclaimable_files: i64,

    /// Small data files across the catalog — the raw size of the compaction
    /// backlog.
    pub small_files_total: i64,

    pub tables_critical: i64,

    pub tables_healthy: i64,

    pub tables_measured: i64,

    /// Tables that need attention and that the maintenance schedule does not
    /// cover — work the nightly run will never do, however green it looks.
    pub tables_needing_attention_out_of_scope: i64,

    pub tables_unknown: i64,

    pub tables_warning: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergHealthSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        delete_files_total: i64,
        reclaimable_files: i64,
        small_files_total: i64,
        tables_critical: i64,
        tables_healthy: i64,
        tables_measured: i64,
        tables_needing_attention_out_of_scope: i64,
        tables_unknown: i64,
        tables_warning: i64,
    ) -> Self {
        Self {
            delete_files_total,
            last_scan: None,
            newest_measured_at: None,
            oldest_measured_at: None,
            reclaimable_files,
            small_files_total,
            tables_critical,
            tables_healthy,
            tables_measured,
            tables_needing_attention_out_of_scope,
            tables_unknown,
            tables_warning,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergHealthSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("delete_files_total")?;
        let field_1 = fields.optional("last_scan")?;
        let field_2 = fields.optional("newest_measured_at")?;
        let field_3 = fields.optional("oldest_measured_at")?;
        let field_4 = fields.required("reclaimable_files")?;
        let field_5 = fields.required("small_files_total")?;
        let field_6 = fields.required("tables_critical")?;
        let field_7 = fields.required("tables_healthy")?;
        let field_8 = fields.required("tables_measured")?;
        let field_9 = fields.required("tables_needing_attention_out_of_scope")?;
        let field_10 = fields.required("tables_unknown")?;
        let field_11 = fields.required("tables_warning")?;
        let rest = fields.rest()?;
        Ok(Self {
            delete_files_total: field_0,
            last_scan: field_1,
            newest_measured_at: field_2,
            oldest_measured_at: field_3,
            reclaimable_files: field_4,
            small_files_total: field_5,
            tables_critical: field_6,
            tables_healthy: field_7,
            tables_measured: field_8,
            tables_needing_attention_out_of_scope: field_9,
            tables_unknown: field_10,
            tables_warning: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergHealthSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("delete_files_total", &self.delete_files_total)?;
        crate::models::codec::put_some(out, "last_scan", &self.last_scan)?;
        crate::models::codec::put_some(out, "newest_measured_at", &self.newest_measured_at)?;
        crate::models::codec::put_some(out, "oldest_measured_at", &self.oldest_measured_at)?;
        out.put("reclaimable_files", &self.reclaimable_files)?;
        out.put("small_files_total", &self.small_files_total)?;
        out.put("tables_critical", &self.tables_critical)?;
        out.put("tables_healthy", &self.tables_healthy)?;
        out.put("tables_measured", &self.tables_measured)?;
        out.put(
            "tables_needing_attention_out_of_scope",
            &self.tables_needing_attention_out_of_scope,
        )?;
        out.put("tables_unknown", &self.tables_unknown)?;
        out.put("tables_warning", &self.tables_warning)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergHealthSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergHealthSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
