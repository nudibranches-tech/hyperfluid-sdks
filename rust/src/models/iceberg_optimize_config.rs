// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergOptimizeConfig {
    pub analyze_statistics_enabled: bool,

    pub compact_files_enabled: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub compact_files_size_threshold: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_container_id: uuid::Uuid,

    /// Glob patterns excluded after `include_patterns` has been applied.
    pub exclude_patterns: Vec<String>,

    pub expire_snapshots_enabled: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub expire_snapshots_retention: Option<String>,

    pub id: uuid::Uuid,

    /// Glob patterns matched against `schema.table`. Empty means every table.
    pub include_patterns: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_run_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_run_status: Option<String>,

    /// Wall-clock budget for a run. `None` means unbounded, which is also what
    /// every pre-existing config has.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_duration_minutes: Option<i32>,

    /// How many tables the runner may optimize concurrently.
    pub max_parallel_tables: i32,

    pub remove_orphan_files_enabled: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub remove_orphan_files_retention: Option<String>,

    pub schedule: String,

    /// Skip a table whose current snapshot is the one a previous run already
    /// left it optimized at.
    pub skip_unchanged: bool,

    pub suspend: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables_optimized: Option<i32>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
            remove_orphan_files_retention: None,
            schedule: schedule.into(),
            skip_unchanged,
            suspend,
            tables_optimized: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
