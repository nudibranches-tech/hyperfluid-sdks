// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AppTemplateResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub icon: Option<String>,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub license: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub maintainer: Option<String>,

    pub name: String,

    /// Run-once: at most one instance of this template may exist per environment.
    pub singleton: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_url: Option<String>,

    pub spec: serde_json::Value,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppTemplateResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        name: impl Into<String>,
        singleton: bool,
        spec: serde_json::Value,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            description: None,
            display_name: None,
            icon: None,
            id,
            license: None,
            maintainer: None,
            name: name.into(),
            singleton,
            source_url: None,
            spec,
            tags,
            updated_at,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}
