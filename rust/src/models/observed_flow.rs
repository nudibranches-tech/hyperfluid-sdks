// this file is @generated
use serde::{Deserialize, Serialize};

use super::{flow_direction::FlowDirection, flow_verdict::FlowVerdict};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ObservedFlow {
    pub count: i64,

    /// `true` when this flow matches a `ServiceLink` pair or is intra-
    /// namespace traffic — i.e. it was expected, not just observed.
    pub declared: bool,

    pub direction: FlowDirection,

    pub peer_namespace: String,

    pub peer_workload: String,

    pub verdict: FlowVerdict,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObservedFlow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        count: i64,
        declared: bool,
        direction: FlowDirection,
        peer_namespace: impl Into<String>,
        peer_workload: impl Into<String>,
        verdict: FlowVerdict,
    ) -> Self {
        Self {
            count,
            declared,
            direction,
            peer_namespace: peer_namespace.into(),
            peer_workload: peer_workload.into(),
            verdict,
            extra: serde_json::Map::new(),
        }
    }
}
