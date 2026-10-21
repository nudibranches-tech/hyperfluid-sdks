// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateOrganizationRequestBody {
    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub quota_profile_slug: Option<String>,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateOrganizationRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, slug: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            quota_profile_slug: None,
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `quota_profile_slug`.
    #[must_use]
    pub fn quota_profile_slug(mut self, quota_profile_slug: impl Into<String>) -> Self {
        self.quota_profile_slug = Some(quota_profile_slug.into());
        self
    }
}
