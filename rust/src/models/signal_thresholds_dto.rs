// this file is @generated
use serde::{Deserialize, Serialize};

/// One signal's effective thresholds. `*_is_override` tells the UI whether it
/// is showing a platform default or the org's own value, so "reset to default"
/// can be offered only when it means something.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SignalThresholdsDto {
    pub critical_is_override: bool,

    pub critical_pct: i32,

    /// `pvc_disk` | `bucket_quota`. `cfs_throttling` never appears here — its
    /// threshold is fixed platform-wide (see `AlertSignal::is_overridable`).
    pub signal: String,

    pub warning_is_override: bool,

    pub warning_pct: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignalThresholdsDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        critical_is_override: bool,
        critical_pct: i32,
        signal: impl Into<String>,
        warning_is_override: bool,
        warning_pct: i32,
    ) -> Self {
        Self {
            critical_is_override,
            critical_pct,
            signal: signal.into(),
            warning_is_override,
            warning_pct,
            extra: serde_json::Map::new(),
        }
    }
}
