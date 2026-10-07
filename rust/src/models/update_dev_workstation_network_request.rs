// this file is @generated
use serde::{Deserialize, Serialize};

/// Partial update of a workstation's egress network settings. Every field is
/// optional; only present fields are applied to the CR `spec.network`.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateDevWorkstationNetworkRequest {
    /// Replaces the workstation's referenced `EgressAllowlist` names when
    /// present. Each must exist in the workstation's harbor namespace.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub allowlists: Option<Option<Vec<String>>>,

    /// Egress allow-list profile: `default` | `restricted` | `extended`.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub egress_profile: Option<Option<String>>,

    /// Replaces the workstation's extra FQDNs when present.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub extra_fqdns: Option<Option<Vec<String>>>,

    /// Replaces the workstation's selected managed LLM providers when present.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub llm_providers: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDevWorkstationNetworkRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowlists: None,
            egress_profile: None,
            extra_fqdns: None,
            llm_providers: None,
            extra: serde_json::Map::new(),
        }
    }
}
