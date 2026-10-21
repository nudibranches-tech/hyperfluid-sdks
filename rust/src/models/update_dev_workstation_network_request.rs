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

    /// Sets `allowlists`.
    #[must_use]
    pub fn allowlists(mut self, allowlists: impl Into<Vec<String>>) -> Self {
        self.allowlists = Some(Some(allowlists.into()));
        self
    }

    /// Sends `allowlists` as `null`, clearing it.
    #[must_use]
    pub fn clear_allowlists(mut self) -> Self {
        self.allowlists = Some(None);
        self
    }

    /// Sets `egress_profile`.
    #[must_use]
    pub fn egress_profile(mut self, egress_profile: impl Into<String>) -> Self {
        self.egress_profile = Some(Some(egress_profile.into()));
        self
    }

    /// Sends `egress_profile` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress_profile(mut self) -> Self {
        self.egress_profile = Some(None);
        self
    }

    /// Sets `extra_fqdns`.
    #[must_use]
    pub fn extra_fqdns(mut self, extra_fqdns: impl Into<Vec<String>>) -> Self {
        self.extra_fqdns = Some(Some(extra_fqdns.into()));
        self
    }

    /// Sends `extra_fqdns` as `null`, clearing it.
    #[must_use]
    pub fn clear_extra_fqdns(mut self) -> Self {
        self.extra_fqdns = Some(None);
        self
    }

    /// Sets `llm_providers`.
    #[must_use]
    pub fn llm_providers(mut self, llm_providers: impl Into<Vec<String>>) -> Self {
        self.llm_providers = Some(Some(llm_providers.into()));
        self
    }

    /// Sends `llm_providers` as `null`, clearing it.
    #[must_use]
    pub fn clear_llm_providers(mut self) -> Self {
        self.llm_providers = Some(None);
        self
    }
}
