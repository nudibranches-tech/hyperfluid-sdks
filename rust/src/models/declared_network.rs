// this file is @generated
use serde::{Deserialize, Serialize};

use super::declared_link::DeclaredLink;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DeclaredNetwork {
    pub egress_policy: bool,

    pub exposed: bool,

    pub exposure_hosts: Vec<String>,

    pub ingress_policy: bool,

    pub links_in: Vec<DeclaredLink>,

    pub links_out: Vec<DeclaredLink>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub network_isolation: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeclaredNetwork {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        egress_policy: bool,
        exposed: bool,
        exposure_hosts: Vec<String>,
        ingress_policy: bool,
        links_in: Vec<DeclaredLink>,
        links_out: Vec<DeclaredLink>,
    ) -> Self {
        Self {
            egress_policy,
            exposed,
            exposure_hosts,
            ingress_policy,
            links_in,
            links_out,
            network_isolation: None,
            extra: serde_json::Map::new(),
        }
    }
}
