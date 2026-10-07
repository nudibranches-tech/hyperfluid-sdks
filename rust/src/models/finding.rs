// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct Finding {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fixed_version: Option<String>,

    pub id: String,

    pub installed_version: String,

    pub pkg_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub primary_url: Option<String>,

    pub severity: String,

    pub target: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub title: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Finding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        installed_version: impl Into<String>,
        pkg_name: impl Into<String>,
        severity: impl Into<String>,
        target: impl Into<String>,
    ) -> Self {
        Self {
            fixed_version: None,
            id: id.into(),
            installed_version: installed_version.into(),
            pkg_name: pkg_name.into(),
            primary_url: None,
            severity: severity.into(),
            target: target.into(),
            title: None,
            extra: serde_json::Map::new(),
        }
    }
}
