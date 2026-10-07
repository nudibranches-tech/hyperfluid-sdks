// this file is @generated
use serde::{Deserialize, Serialize};

/// Where the platform serves an app of a given name in a given harbor.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppPlatformUrlResponse {
    /// The hostname under the platform apps base domain. `None` when the
    /// platform has not published its apps base domain to the console: the app
    /// still gets a platform route, but its name is only known once the
    /// operator reports it in `status.endpoint`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fqdn: Option<String>,

    /// The `spec.network.host` label the app would be created with.
    pub host: String,

    /// `https://<fqdn>` — the URL the app answers on with no custom domain.
    /// `None` iff `fqdn` is.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppPlatformUrlResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(host: impl Into<String>) -> Self {
        Self {
            fqdn: None,
            host: host.into(),
            url: None,
            extra: serde_json::Map::new(),
        }
    }
}
