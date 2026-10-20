// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpsertOptimizeConfigRequest {
    /// Collect table statistics with `ANALYZE` on every run. Off by default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub analyze_statistics_enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub compact_files_enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub compact_files_size_threshold: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub exclude_patterns: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub expire_snapshots_enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub expire_snapshots_retention: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub include_patterns: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_duration_minutes: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_parallel_tables: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub remove_orphan_files_enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub remove_orphan_files_retention: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub schedule: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub skip_unchanged: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub suspend: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
            remove_orphan_files_retention: None,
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
        self.compact_files_size_threshold = Some(compact_files_size_threshold.into());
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
        self.expire_snapshots_retention = Some(expire_snapshots_retention.into());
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
        self.max_duration_minutes = Some(max_duration_minutes.into());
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

    /// Sets `remove_orphan_files_retention`.
    #[must_use]
    pub fn remove_orphan_files_retention(
        mut self,
        remove_orphan_files_retention: impl Into<String>,
    ) -> Self {
        self.remove_orphan_files_retention = Some(remove_orphan_files_retention.into());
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
