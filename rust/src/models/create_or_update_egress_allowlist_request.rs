// this file is @generated
use serde::{Deserialize, Serialize};

/// Request body to create or fully replace an `EgressAllowlist`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateOrUpdateEgressAllowlistRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,

    /// FQDNs a referencing workstation may reach. `1..=MAX_ALLOWLIST_FQDNS`
    /// entries, each validated by `egress_rules::validate_fqdn`.
    pub fqdns: Vec<String>,

    /// Desired CRD name (must be a DNS-1123 label). When absent on create, the
    /// server derives a slug from `display_name`. Ignored on update — the path
    /// `{name}` is authoritative.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateOrUpdateEgressAllowlistRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdns: Vec<String>) -> Self {
        Self {
            description: None,
            display_name: None,
            fqdns,
            name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(display_name.into());
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }
}
