// this file is @generated
use serde::{Deserialize, Serialize};

/// Live resource usage for a workstation pod. Every field is independently
/// nullable: a `null` means "couldn't be measured right now" (metrics-server
/// unavailable, exec failed, no limit set), not zero.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DevWorkstationMetrics {
    /// Sum of container CPU limits, in millicores. `null` when no limit is set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_limit_millicores: Option<i64>,

    /// CPU currently used, in millicores. From the metrics API when available,
    /// otherwise sampled from the container cgroup. `null` only when both fail.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_millicores: Option<i64>,

    /// Total bytes of the `/workspace` volume. `null` when the `df` exec failed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub disk_total_bytes: Option<i64>,

    /// Bytes used on the `/workspace` volume. `null` when the `df` exec failed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub disk_used_bytes: Option<i64>,

    /// Memory currently used, in bytes. From the metrics API when available,
    /// otherwise read from the container cgroup. `null` only when both fail.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_bytes: Option<i64>,

    /// Sum of container memory limits, in bytes. `null` when no limit is set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_limit_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationMetrics {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cpu_limit_millicores: None,
            cpu_millicores: None,
            disk_total_bytes: None,
            disk_used_bytes: None,
            memory_bytes: None,
            memory_limit_bytes: None,
            extra: serde_json::Map::new(),
        }
    }
}
