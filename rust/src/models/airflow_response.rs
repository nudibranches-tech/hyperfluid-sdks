// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AirflowResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_request: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub dag_bucket: Option<String>,

    pub description: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub managed_postgresql_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_request: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub runtime_image: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account: Option<String>,

    pub slug: String,

    pub status: String,

    pub tags: Vec<String>,

    pub triggerer_enabled: bool,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub web_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
        status: impl Into<String>,
        tags: Vec<String>,
        triggerer_enabled: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            cpu_limit: None,
            cpu_request: None,
            created_at,
            dag_bucket: None,
            description: description.into(),
            harbor_id,
            id,
            managed_postgresql_name: None,
            memory_limit: None,
            memory_request: None,
            name: name.into(),
            organization_id,
            runtime_image: None,
            service_account: None,
            slug: slug.into(),
            status: status.into(),
            tags,
            triggerer_enabled,
            updated_at,
            web_url: None,
            extra: serde_json::Map::new(),
        }
    }
}
