// this file is @generated
use serde::{Deserialize, Serialize};

/// A class of business entity (Customer, Invoice, Flight...), optionally
/// grounded to one Iceberg table (`backing_*`, all nullable — a type can be
/// authored as a pure concept first).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ObjectType {
    /// Stable machine name, unique per org — the identity consumers/SDKs bind
    /// to. Immutable after creation (mirrors why `Label.key`/`value` are
    /// mutable but an Object Type's `api_name` is not: renaming it would
    /// break every Link Type and external SDK reference to it).
    pub api_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backing_catalog: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backing_schema: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backing_table: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_dock_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub display_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub icon: Option<String>,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub plural_display_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub primary_key_column: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectType {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        display_name: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            backing_catalog: None,
            backing_schema: None,
            backing_table: None,
            color: None,
            created_at,
            creator_id,
            data_dock_id: None,
            description: None,
            display_name: display_name.into(),
            icon: None,
            id,
            organization_id,
            plural_display_name: None,
            primary_key_column: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
