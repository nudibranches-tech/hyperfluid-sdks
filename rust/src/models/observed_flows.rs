// this file is @generated
use serde::{Deserialize, Serialize};

use super::observed_flow::ObservedFlow;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ObservedFlows {
    /// `false` when Hubble metrics are absent (Cilium not installed, or the
    /// dev cluster's Hubble metrics aren't scraped) — the UI degrades to
    /// "not available" rather than showing an empty (and misleadingly
    /// reassuring) flow list.
    pub available: bool,

    pub flows: Vec<ObservedFlow>,

    pub window: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObservedFlows {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(available: bool, flows: Vec<ObservedFlow>, window: impl Into<String>) -> Self {
        Self {
            available,
            flows,
            window: window.into(),
            extra: serde_json::Map::new(),
        }
    }
}
