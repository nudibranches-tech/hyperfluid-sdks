// this file is @generated
use serde::{Deserialize, Serialize};

/// One entry of a transcript. The event is the typed payload, so the console
/// renders an agent request and a terminal command differently without the
/// server flattening them into strings first.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DevWorkstationTranscriptEntry {
    /// Keycloak subject of the person who did this.
    pub actor: uuid::Uuid,

    pub event: std::collections::HashMap<String, serde_json::Value>,

    pub id: uuid::Uuid,

    pub recorded_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationTranscriptEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: uuid::Uuid,
        event: std::collections::HashMap<String, serde_json::Value>,
        id: uuid::Uuid,
        recorded_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            actor,
            event,
            id,
            recorded_at,
            extra: serde_json::Map::new(),
        }
    }
}
