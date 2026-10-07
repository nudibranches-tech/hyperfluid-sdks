// this file is @generated
use serde::{Deserialize, Serialize};

/// Reference to a ContainerApp that has a custom domain under this apex.
///
/// Populated by walking the org namespace's ContainerApps and matching FQDNs that
/// fall under the apex. Empty in list responses; populated on detail.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AppUsageRef {
    /// Console DB id of the ContainerApp. `None` before the operator's first reconcile.
    #[serde(rename = "containerAppId", skip_serializing_if = "Option::is_none")]
    pub container_app_id: Option<uuid::Uuid>,

    /// Specific FQDN under this apex declared on the ContainerApp's `customDomains`.
    pub fqdn: String,

    /// Container app slug (also the CRD name in the org namespace).
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppUsageRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdn: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            container_app_id: None,
            fqdn: fqdn.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
