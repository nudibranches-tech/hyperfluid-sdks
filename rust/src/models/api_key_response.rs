// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ApiKeyResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// What the gateway enforces: the tighter of the two above, per axis.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub effective_max_llm_rpm: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub effective_max_llm_tpm: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    pub key_prefix: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_used_at: Option<chrono::DateTime<chrono::Utc>>,

    /// This organization's own ceilings for this key (ADR-0040), editable here.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_llm_rpm: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_llm_tpm: Option<i64>,

    pub name: String,

    /// The platform admin's cap on this key. Read-only for the tenant, and
    /// shown rather than hidden: a key silently capped below what its owner
    /// set would produce refusals nobody in the org could explain.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub platform_max_llm_rpm: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub platform_max_llm_tpm: Option<i64>,

    pub scopes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApiKeyResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        key_prefix: impl Into<String>,
        name: impl Into<String>,
        scopes: Vec<String>,
    ) -> Self {
        Self {
            created_at,
            effective_max_llm_rpm: None,
            effective_max_llm_tpm: None,
            expires_at: None,
            id,
            key_prefix: key_prefix.into(),
            last_used_at: None,
            max_llm_rpm: None,
            max_llm_tpm: None,
            name: name.into(),
            platform_max_llm_rpm: None,
            platform_max_llm_tpm: None,
            scopes,
            extra: serde_json::Map::new(),
        }
    }
}
