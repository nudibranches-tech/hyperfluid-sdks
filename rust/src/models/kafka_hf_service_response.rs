// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct KafkaHfServiceResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bootstrap_servers: Option<String>,

    pub broker_replicas: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_request: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub external_bootstrap_servers: Option<String>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub internal_bootstrap_servers: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub keycloak_client_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_request: Option<String>,

    pub min_insync_replicas: i32,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub opa_uri: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub refreshed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub replication_factor: i32,

    pub schema_registry_enabled: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub schema_registry_url: Option<String>,

    pub slug: String,

    pub status: String,

    pub storage_size_gb: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub token_issuer_endpoint: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaHfServiceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        broker_replicas: i32,
        created_at: chrono::DateTime<chrono::Utc>,
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        min_insync_replicas: i32,
        name: impl Into<String>,
        replication_factor: i32,
        schema_registry_enabled: bool,
        slug: impl Into<String>,
        status: impl Into<String>,
        storage_size_gb: i32,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            bootstrap_servers: None,
            broker_replicas,
            cpu_limit: None,
            cpu_request: None,
            created_at,
            description: description.into(),
            external_bootstrap_servers: None,
            harbor_id,
            id,
            internal_bootstrap_servers: None,
            keycloak_client_id: None,
            memory_limit: None,
            memory_request: None,
            min_insync_replicas,
            name: name.into(),
            opa_uri: None,
            refreshed_at: None,
            replication_factor,
            schema_registry_enabled,
            schema_registry_url: None,
            slug: slug.into(),
            status: status.into(),
            storage_size_gb,
            token_issuer_endpoint: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
