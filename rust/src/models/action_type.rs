// this file is @generated
use serde::{Deserialize, Serialize};

use super::action_parameter::ActionParameter;

/// A governed, parameterized write-back to an object type's backing Iceberg
/// table — the Kinetic layer's unit. Declares WHAT a write may do (target,
/// operation, parameter shape); executing it builds ONE constrained DML
/// statement run through the caller's JWT (Vauban/OPA + Trino authorize the
/// actual write, and it is recorded in query history). Never arbitrary DML.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ActionType {
    /// Stable machine name, unique per org. Immutable after creation (same
    /// rationale as [`ObjectType::api_name`]).
    pub api_name: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub display_name: String,

    pub id: uuid::Uuid,

    pub object_type_id: uuid::Uuid,

    /// One of [`ACTION_OPERATIONS`].
    pub operation: String,

    pub organization_id: uuid::Uuid,

    /// Decoded straight from the JSONB `parameters` column.
    pub parameters: Vec<ActionParameter>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ActionType {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        display_name: impl Into<String>,
        id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        operation: impl Into<String>,
        organization_id: uuid::Uuid,
        parameters: Vec<ActionParameter>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            created_at,
            creator_id,
            description: None,
            display_name: display_name.into(),
            id,
            object_type_id,
            operation: operation.into(),
            organization_id,
            parameters,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
