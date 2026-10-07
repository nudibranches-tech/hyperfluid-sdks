// this file is @generated
use serde::{Deserialize, Serialize};

/// Wire shape of `DevWorkstation.spec.network`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DevWorkstationNetworkResponse {
    pub allowlists: Vec<String>,

    pub egress_profile: String,

    pub extra_fqdns: Vec<String>,

    pub llm_providers: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationNetworkResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allowlists: Vec<String>,
        egress_profile: impl Into<String>,
        extra_fqdns: Vec<String>,
        llm_providers: Vec<String>,
    ) -> Self {
        Self {
            allowlists,
            egress_profile: egress_profile.into(),
            extra_fqdns,
            llm_providers,
            extra: serde_json::Map::new(),
        }
    }
}
