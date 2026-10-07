// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpsertOptimizeConfigRequest {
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
}
