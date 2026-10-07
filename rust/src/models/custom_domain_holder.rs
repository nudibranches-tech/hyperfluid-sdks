// this file is @generated
use serde::{Deserialize, Serialize};

/// Who holds an FQDN. Identity is filled in only for holders in the caller's own org.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CustomDomainHolder {
    /// Slug of the holding app. `None` for holders in another organization.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub app_slug: Option<String>,

    /// Console id of the holding app. `None` for holders in another organization.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container_app_id: Option<uuid::Uuid>,

    /// Harbor the holding app lives in, needed to link to it. `None` for holders in
    /// another organization.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_slug: Option<String>,

    /// True when the holding app belongs to the caller's organization.
    pub same_organization: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomDomainHolder {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(same_organization: bool) -> Self {
        Self {
            app_slug: None,
            container_app_id: None,
            harbor_slug: None,
            same_organization,
            extra: serde_json::Map::new(),
        }
    }
}
