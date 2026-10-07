// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HfKeyValueCacheResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub credentials_secret_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub harbor_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub host: Option<String>,

    pub id: uuid::Uuid,

    pub image: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub maxmemory: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub maxmemory_policy: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub port: Option<i32>,

    pub slug: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfKeyValueCacheResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        image: impl Into<String>,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            credentials_secret_name: None,
            description: None,
            harbor_id,
            host: None,
            id,
            image: image.into(),
            maxmemory: None,
            maxmemory_policy: None,
            message: None,
            name: name.into(),
            organization_id,
            phase: None,
            port: None,
            slug: slug.into(),
            tags,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
