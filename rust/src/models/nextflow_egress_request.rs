// this file is @generated
use serde::{Deserialize, Serialize};

/// Egress an environment's head and tasks are granted **on top of** the fixed
/// platform baseline (DNS, the API server, the object store, the platform
/// pipeline-source list). The baseline is not editable and never appears here.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct NextflowEgressRequest {
    /// Names of the harbor's egress allow-lists to attach.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub allowlists: Option<Vec<String>>,

    /// Public FQDNs the head and tasks may reach on 443 (`example.com`,
    /// `*.example.org`). No IP literals, no bare wildcards.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fqdns: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowEgressRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowlists: None,
            fqdns: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowlists`.
    #[must_use]
    pub fn allowlists(mut self, allowlists: impl Into<Vec<String>>) -> Self {
        self.allowlists = Some(allowlists.into());
        self
    }

    /// Sets `fqdns`.
    #[must_use]
    pub fn fqdns(mut self, fqdns: impl Into<Vec<String>>) -> Self {
        self.fqdns = Some(fqdns.into());
        self
    }
}
