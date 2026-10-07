// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_tier::ResourceTier;

/// One row of the tier catalog: everything `ResourceTier::to_resource_requirements`
/// would put on a new container app's CRD spec, plus the derived bonus,
/// spelled out for direct display rather than requiring the frontend to
/// parse `"312m"`-style quantity strings.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResourceTierCatalogEntry {
    /// The free burst given away above the sold envelope
    /// (`cpu_limit_millis - entitlement_cpu_millis`).
    pub bonus_cpu_millis: i64,

    /// The burst ceiling: `CaasTierConfig::limit_ratio` of
    /// `entitlement_cpu_millis`, floored at `CaasTierConfig::limit_floor_millis`.
    pub cpu_limit_millis: i64,

    /// What the scheduler actually reserves: `CaasTierConfig::reserved_ratio`
    /// of `entitlement_cpu_millis`.
    pub cpu_request_millis: i64,

    /// What the customer buys and is billed for (ADR-0012 `× replicas`).
    pub entitlement_cpu_millis: i64,

    /// Memory request and limit (equal — RAM does not get a burst ceiling).
    pub memory: String,

    pub tier: ResourceTier,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceTierCatalogEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bonus_cpu_millis: i64,
        cpu_limit_millis: i64,
        cpu_request_millis: i64,
        entitlement_cpu_millis: i64,
        memory: impl Into<String>,
        tier: ResourceTier,
    ) -> Self {
        Self {
            bonus_cpu_millis,
            cpu_limit_millis,
            cpu_request_millis,
            entitlement_cpu_millis,
            memory: memory.into(),
            tier,
            extra: serde_json::Map::new(),
        }
    }
}
