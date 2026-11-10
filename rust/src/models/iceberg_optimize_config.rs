// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergOptimizeConfig {
    pub analyze_statistics_enabled: bool,

    pub compact_files_enabled: bool,

    pub compact_files_size_threshold: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_container_id: uuid::Uuid,

    /// Glob patterns excluded after `include_patterns` has been applied.
    pub exclude_patterns: Vec<String>,

    pub expire_snapshots_enabled: bool,

    pub expire_snapshots_retention: Option<String>,

    pub id: uuid::Uuid,

    /// Glob patterns matched against `schema.table`. Empty means every table.
    pub include_patterns: Vec<String>,

    pub last_run_at: Option<chrono::DateTime<chrono::Utc>>,

    pub last_run_status: Option<String>,

    /// Wall-clock budget for a run. `None` means unbounded, which is also what
    /// every pre-existing config has.
    pub max_duration_minutes: Option<i32>,

    /// How many tables the runner may optimize concurrently.
    pub max_parallel_tables: i32,

    pub remove_orphan_files_enabled: bool,

    pub schedule: String,

    /// Skip a table whose current snapshot is the one a previous run already
    /// left it optimized at.
    pub skip_unchanged: bool,

    pub suspend: bool,

    pub tables_optimized: Option<i32>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergOptimizeConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        analyze_statistics_enabled: bool,
        compact_files_enabled: bool,
        created_at: chrono::DateTime<chrono::Utc>,
        data_container_id: uuid::Uuid,
        exclude_patterns: Vec<String>,
        expire_snapshots_enabled: bool,
        id: uuid::Uuid,
        include_patterns: Vec<String>,
        max_parallel_tables: i32,
        remove_orphan_files_enabled: bool,
        schedule: impl Into<String>,
        skip_unchanged: bool,
        suspend: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            analyze_statistics_enabled,
            compact_files_enabled,
            compact_files_size_threshold: None,
            created_at,
            data_container_id,
            exclude_patterns,
            expire_snapshots_enabled,
            expire_snapshots_retention: None,
            id,
            include_patterns,
            last_run_at: None,
            last_run_status: None,
            max_duration_minutes: None,
            max_parallel_tables,
            remove_orphan_files_enabled,
            schedule: schedule.into(),
            skip_unchanged,
            suspend,
            tables_optimized: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergOptimizeConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("analyze_statistics_enabled")?;
        let field_1 = fields.required("compact_files_enabled")?;
        let field_2 = fields.optional("compact_files_size_threshold")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.required("data_container_id")?;
        let field_5 = fields.required("exclude_patterns")?;
        let field_6 = fields.required("expire_snapshots_enabled")?;
        let field_7 = fields.optional("expire_snapshots_retention")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.required("include_patterns")?;
        let field_10 = fields.optional("last_run_at")?;
        let field_11 = fields.optional("last_run_status")?;
        let field_12 = fields.optional("max_duration_minutes")?;
        let field_13 = fields.required("max_parallel_tables")?;
        let field_14 = fields.required("remove_orphan_files_enabled")?;
        let field_15 = fields.required("schedule")?;
        let field_16 = fields.required("skip_unchanged")?;
        let field_17 = fields.required("suspend")?;
        let field_18 = fields.optional("tables_optimized")?;
        let field_19 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            analyze_statistics_enabled: field_0,
            compact_files_enabled: field_1,
            compact_files_size_threshold: field_2,
            created_at: field_3,
            data_container_id: field_4,
            exclude_patterns: field_5,
            expire_snapshots_enabled: field_6,
            expire_snapshots_retention: field_7,
            id: field_8,
            include_patterns: field_9,
            last_run_at: field_10,
            last_run_status: field_11,
            max_duration_minutes: field_12,
            max_parallel_tables: field_13,
            remove_orphan_files_enabled: field_14,
            schedule: field_15,
            skip_unchanged: field_16,
            suspend: field_17,
            tables_optimized: field_18,
            updated_at: field_19,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergOptimizeConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put(
            "analyze_statistics_enabled",
            &self.analyze_statistics_enabled,
        )?;
        out.put("compact_files_enabled", &self.compact_files_enabled)?;
        crate::models::codec::put_some(
            out,
            "compact_files_size_threshold",
            &self.compact_files_size_threshold,
        )?;
        out.put("created_at", &self.created_at)?;
        out.put("data_container_id", &self.data_container_id)?;
        out.put("exclude_patterns", &self.exclude_patterns)?;
        out.put("expire_snapshots_enabled", &self.expire_snapshots_enabled)?;
        crate::models::codec::put_some(
            out,
            "expire_snapshots_retention",
            &self.expire_snapshots_retention,
        )?;
        out.put("id", &self.id)?;
        out.put("include_patterns", &self.include_patterns)?;
        crate::models::codec::put_some(out, "last_run_at", &self.last_run_at)?;
        crate::models::codec::put_some(out, "last_run_status", &self.last_run_status)?;
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        out.put("max_parallel_tables", &self.max_parallel_tables)?;
        out.put(
            "remove_orphan_files_enabled",
            &self.remove_orphan_files_enabled,
        )?;
        out.put("schedule", &self.schedule)?;
        out.put("skip_unchanged", &self.skip_unchanged)?;
        out.put("suspend", &self.suspend)?;
        crate::models::codec::put_some(out, "tables_optimized", &self.tables_optimized)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergOptimizeConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergOptimizeConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
