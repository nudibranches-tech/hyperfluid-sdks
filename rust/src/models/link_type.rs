// this file is @generated
use serde::{Deserialize, Serialize};

/// A typed, directed relationship between two Object Types — the analogue of
/// a JOIN between their backing tables. Relationships are modelled
/// explicitly, never inferred.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct LinkType {
    pub api_name: String,

    /// One of [`LINK_CARDINALITIES`].
    pub cardinality: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub display_name: String,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub source_object_type_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_property: Option<String>,

    pub target_object_type_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub target_property: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LinkType {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        cardinality: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        display_name: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        source_object_type_id: uuid::Uuid,
        target_object_type_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            cardinality: cardinality.into(),
            created_at,
            description: None,
            display_name: display_name.into(),
            id,
            organization_id,
            source_object_type_id,
            source_property: None,
            target_object_type_id,
            target_property: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
