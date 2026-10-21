// this file is @generated
use serde::{Deserialize, Serialize};

use super::airflow_in_cluster_link_request::AirflowInClusterLinkRequest;

/// Egress an environment's task pods are granted **on top of** the fixed
/// platform baseline (Execution API, object store, Bifrost, DNS). The baseline
/// is not editable and never appears here.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct AirflowEgressRequest {
    /// Names of the harbor's egress allow-lists to attach — the same named
    /// lists dev workstations and CI runners attach, managed on the harbor's
    /// allow-lists screen. At most `MAX_ALLOWLISTS_PER_WORKLOAD`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub allowlists: Option<Vec<String>>,

    /// Public FQDNs task pods may reach on 443 (`example.com`,
    /// `*.example.org`). No IP literals, no bare wildcards; at most
    /// `MAX_ALLOWLIST_FQDNS` entries.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fqdns: Option<Vec<String>>,

    /// Same-Harbor services task pods may reach (by kind + name).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub in_cluster: Option<Vec<AirflowInClusterLinkRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowEgressRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowlists: None,
            fqdns: None,
            in_cluster: None,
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

    /// Sets `in_cluster`.
    #[must_use]
    pub fn in_cluster(mut self, in_cluster: impl Into<Vec<AirflowInClusterLinkRequest>>) -> Self {
        self.in_cluster = Some(in_cluster.into());
        self
    }
}
