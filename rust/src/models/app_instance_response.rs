// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AppInstanceResponse {
    pub components: serde_json::Value,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub parameters: serde_json::Value,

    pub phase: String,

    pub slug: String,

    pub tags: Vec<String>,

    pub template_name: String,

    pub template_version: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppInstanceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        components: serde_json::Value,
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        parameters: serde_json::Value,
        phase: impl Into<String>,
        slug: impl Into<String>,
        tags: Vec<String>,
        template_name: impl Into<String>,
        template_version: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            components,
            created_at,
            description: None,
            harbor_id,
            id,
            name: name.into(),
            organization_id,
            parameters,
            phase: phase.into(),
            slug: slug.into(),
            tags,
            template_name: template_name.into(),
            template_version: template_version.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
