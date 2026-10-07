// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DagsterResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub code_location_image: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub compute_log_bucket: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_request: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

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

    pub slug: String,

    pub status: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub webserver_replicas: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub webserver_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DagsterResponse {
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
        updated_at: chrono::DateTime<chrono::Utc>,
        webserver_replicas: i32,
    ) -> Self {
        Self {
            code_location_image: None,
            compute_log_bucket: None,
            cpu_limit: None,
            cpu_request: None,
            created_at,
            description: description.into(),
            harbor_id,
            id,
            managed_postgresql_name: None,
            memory_limit: None,
            memory_request: None,
            name: name.into(),
            organization_id,
            slug: slug.into(),
            status: status.into(),
            tags,
            updated_at,
            webserver_replicas,
            webserver_url: None,
            extra: serde_json::Map::new(),
        }
    }
}
