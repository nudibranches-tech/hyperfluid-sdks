// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    egress_destination_kind_dto::EgressDestinationKindDto, egress_verdict_dto::EgressVerdictDto,
};

/// One aggregated (destination, verdict, port) row.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct EgressFlowSummaryDto {
    pub count: i64,

    pub destination: String,

    pub kind: EgressDestinationKindDto,

    pub last_seen: chrono::DateTime<chrono::Utc>,

    /// Destination port shared by every flow counted in this row — the same
    /// host on two ports is two rows. `null` when the L4 protocol was neither
    /// TCP nor UDP.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub port: Option<i32>,

    pub verdict: EgressVerdictDto,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressFlowSummaryDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        count: i64,
        destination: impl Into<String>,
        kind: EgressDestinationKindDto,
        last_seen: chrono::DateTime<chrono::Utc>,
        verdict: EgressVerdictDto,
    ) -> Self {
        Self {
            count,
            destination: destination.into(),
            kind,
            last_seen,
            port: None,
            verdict,
            extra: serde_json::Map::new(),
        }
    }
}
