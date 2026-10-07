// this file is @generated
use serde::{Deserialize, Serialize};

use super::{resource_tier::ResourceTier, rightsizing_direction::RightsizingDirection};

/// The CPU rightsizing suggestion for one app (#3635 measures it, #3636
/// surfaces it). `None` on `ContainerAppCrdSpecResponse` when this app has
/// never been measured, has fewer than 48h of history, or
/// `resource_mode != Advisory` — see [`classify_rightsizing`].
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RightsizingSuggestionResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub direction: Option<RightsizingDirection>,

    /// The entitlement this app sold at measurement time — what "sized at"
    /// in the over-sized banner refers to. Deliberately the snapshot the
    /// measurement was actually taken against, not the (possibly since
    /// changed) live `entitlement_cpu_millis` above.
    pub entitlement_cpu_millis_at_measurement: i32,

    /// When the #3635 job last measured this app.
    pub measured_at: chrono::DateTime<chrono::Utc>,

    /// p95 CPU usage over the trailing 7 days, millicores. `None` when the
    /// job ran but the query returned no series.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub p95_cpu_millis: Option<f64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub recommended_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The #3635 policy's last recommended `reserved_vcpu_millis`. `None`
    /// until 48h of history has cleared the guard for this app.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub recommended_reserved_cpu_millis: Option<i32>,

    /// The guaranteed reservation the measurement was classified against —
    /// `ResourceTier::cpu_request_millis` for the tier matching
    /// `entitlement_cpu_millis_at_measurement`, under this deployment's
    /// `CaasTierConfig`. What the under-sized banner's "guaranteed only …"
    /// figure is. `None` when `direction` is `None` (nothing was classified,
    /// so there is nothing this number would explain).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub reservation_cpu_millis_at_measurement: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub suggested_tier: Option<ResourceTier>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RightsizingSuggestionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        entitlement_cpu_millis_at_measurement: i32,
        measured_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            direction: None,
            entitlement_cpu_millis_at_measurement,
            measured_at,
            p95_cpu_millis: None,
            recommended_at: None,
            recommended_reserved_cpu_millis: None,
            reservation_cpu_millis_at_measurement: None,
            suggested_tier: None,
            extra: serde_json::Map::new(),
        }
    }
}
