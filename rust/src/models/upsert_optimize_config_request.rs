// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpsertOptimizeConfigRequest {
    /// Collect table statistics with `ANALYZE` on every run. Off by default.
    pub analyze_statistics_enabled: Option<bool>,

    pub compact_files_enabled: Option<bool>,

    pub compact_files_size_threshold: Option<Option<String>>,

    pub exclude_patterns: Option<Vec<String>>,

    pub expire_snapshots_enabled: Option<bool>,

    pub expire_snapshots_retention: Option<Option<String>>,

    pub include_patterns: Option<Vec<String>>,

    pub max_duration_minutes: Option<Option<i32>>,

    pub max_parallel_tables: Option<i32>,

    pub remove_orphan_files_enabled: Option<bool>,

    pub schedule: Option<String>,

    pub skip_unchanged: Option<bool>,

    pub suspend: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpsertOptimizeConfigRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            analyze_statistics_enabled: None,
            compact_files_enabled: None,
            compact_files_size_threshold: None,
            exclude_patterns: None,
            expire_snapshots_enabled: None,
            expire_snapshots_retention: None,
            include_patterns: None,
            max_duration_minutes: None,
            max_parallel_tables: None,
            remove_orphan_files_enabled: None,
            schedule: None,
            skip_unchanged: None,
            suspend: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `analyze_statistics_enabled`.
    #[must_use]
    pub fn analyze_statistics_enabled(
        mut self,
        analyze_statistics_enabled: impl Into<bool>,
    ) -> Self {
        self.analyze_statistics_enabled = Some(analyze_statistics_enabled.into());
        self
    }

    /// Sets `compact_files_enabled`.
    #[must_use]
    pub fn compact_files_enabled(mut self, compact_files_enabled: impl Into<bool>) -> Self {
        self.compact_files_enabled = Some(compact_files_enabled.into());
        self
    }

    /// Sets `compact_files_size_threshold`.
    #[must_use]
    pub fn compact_files_size_threshold(
        mut self,
        compact_files_size_threshold: impl Into<String>,
    ) -> Self {
        self.compact_files_size_threshold = Some(Some(compact_files_size_threshold.into()));
        self
    }

    /// Sends `compact_files_size_threshold` as `null`, clearing it.
    #[must_use]
    pub fn clear_compact_files_size_threshold(mut self) -> Self {
        self.compact_files_size_threshold = Some(None);
        self
    }

    /// Sets `exclude_patterns`.
    #[must_use]
    pub fn exclude_patterns(mut self, exclude_patterns: impl Into<Vec<String>>) -> Self {
        self.exclude_patterns = Some(exclude_patterns.into());
        self
    }

    /// Sets `expire_snapshots_enabled`.
    #[must_use]
    pub fn expire_snapshots_enabled(mut self, expire_snapshots_enabled: impl Into<bool>) -> Self {
        self.expire_snapshots_enabled = Some(expire_snapshots_enabled.into());
        self
    }

    /// Sets `expire_snapshots_retention`.
    #[must_use]
    pub fn expire_snapshots_retention(
        mut self,
        expire_snapshots_retention: impl Into<String>,
    ) -> Self {
        self.expire_snapshots_retention = Some(Some(expire_snapshots_retention.into()));
        self
    }

    /// Sends `expire_snapshots_retention` as `null`, clearing it.
    #[must_use]
    pub fn clear_expire_snapshots_retention(mut self) -> Self {
        self.expire_snapshots_retention = Some(None);
        self
    }

    /// Sets `include_patterns`.
    #[must_use]
    pub fn include_patterns(mut self, include_patterns: impl Into<Vec<String>>) -> Self {
        self.include_patterns = Some(include_patterns.into());
        self
    }

    /// Sets `max_duration_minutes`.
    #[must_use]
    pub fn max_duration_minutes(mut self, max_duration_minutes: impl Into<i32>) -> Self {
        self.max_duration_minutes = Some(Some(max_duration_minutes.into()));
        self
    }

    /// Sends `max_duration_minutes` as `null`, clearing it.
    #[must_use]
    pub fn clear_max_duration_minutes(mut self) -> Self {
        self.max_duration_minutes = Some(None);
        self
    }

    /// Sets `max_parallel_tables`.
    #[must_use]
    pub fn max_parallel_tables(mut self, max_parallel_tables: impl Into<i32>) -> Self {
        self.max_parallel_tables = Some(max_parallel_tables.into());
        self
    }

    /// Sets `remove_orphan_files_enabled`.
    #[must_use]
    pub fn remove_orphan_files_enabled(
        mut self,
        remove_orphan_files_enabled: impl Into<bool>,
    ) -> Self {
        self.remove_orphan_files_enabled = Some(remove_orphan_files_enabled.into());
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }

    /// Sets `skip_unchanged`.
    #[must_use]
    pub fn skip_unchanged(mut self, skip_unchanged: impl Into<bool>) -> Self {
        self.skip_unchanged = Some(skip_unchanged.into());
        self
    }

    /// Sets `suspend`.
    #[must_use]
    pub fn suspend(mut self, suspend: impl Into<bool>) -> Self {
        self.suspend = Some(suspend.into());
        self
    }
}

impl crate::models::codec::Decode for UpsertOptimizeConfigRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("analyze_statistics_enabled")?;
        let field_1 = fields.optional("compact_files_enabled")?;
        let field_2 = fields.nullable("compact_files_size_threshold")?;
        let field_3 = fields.optional("exclude_patterns")?;
        let field_4 = fields.optional("expire_snapshots_enabled")?;
        let field_5 = fields.nullable("expire_snapshots_retention")?;
        let field_6 = fields.optional("include_patterns")?;
        let field_7 = fields.nullable("max_duration_minutes")?;
        let field_8 = fields.optional("max_parallel_tables")?;
        let field_9 = fields.optional("remove_orphan_files_enabled")?;
        let field_10 = fields.optional("schedule")?;
        let field_11 = fields.optional("skip_unchanged")?;
        let field_12 = fields.optional("suspend")?;
        let rest = fields.rest()?;
        Ok(Self {
            analyze_statistics_enabled: field_0,
            compact_files_enabled: field_1,
            compact_files_size_threshold: field_2,
            exclude_patterns: field_3,
            expire_snapshots_enabled: field_4,
            expire_snapshots_retention: field_5,
            include_patterns: field_6,
            max_duration_minutes: field_7,
            max_parallel_tables: field_8,
            remove_orphan_files_enabled: field_9,
            schedule: field_10,
            skip_unchanged: field_11,
            suspend: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpsertOptimizeConfigRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "analyze_statistics_enabled",
            &self.analyze_statistics_enabled,
        )?;
        crate::models::codec::put_some(out, "compact_files_enabled", &self.compact_files_enabled)?;
        crate::models::codec::put_some(
            out,
            "compact_files_size_threshold",
            &self.compact_files_size_threshold,
        )?;
        crate::models::codec::put_some(out, "exclude_patterns", &self.exclude_patterns)?;
        crate::models::codec::put_some(
            out,
            "expire_snapshots_enabled",
            &self.expire_snapshots_enabled,
        )?;
        crate::models::codec::put_some(
            out,
            "expire_snapshots_retention",
            &self.expire_snapshots_retention,
        )?;
        crate::models::codec::put_some(out, "include_patterns", &self.include_patterns)?;
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        crate::models::codec::put_some(out, "max_parallel_tables", &self.max_parallel_tables)?;
        crate::models::codec::put_some(
            out,
            "remove_orphan_files_enabled",
            &self.remove_orphan_files_enabled,
        )?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::put_some(out, "skip_unchanged", &self.skip_unchanged)?;
        crate::models::codec::put_some(out, "suspend", &self.suspend)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpsertOptimizeConfigRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpsertOptimizeConfigRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
