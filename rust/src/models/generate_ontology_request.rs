// this file is @generated
use serde::{Deserialize, Serialize};

/// Body for `POST /ontology/generate` — points the copilot at a Data Dock
/// (and optionally narrows the grounding to one catalog/schema/table set).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GenerateOntologyRequest {
    /// Narrow grounding to one catalog (defaults to every catalog visible
    /// through the dock).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub catalog: Option<String>,

    /// Data Dock whose schema grounds the generation (fetched with the
    /// caller's own JWT — same trust boundary as the dashboard copilot and
    /// the SQL editor).
    pub data_dock_id: uuid::Uuid,

    /// Free-form extra guidance appended to the system prompt ("skip the
    /// audit_* tables", "prefer plural display names in French"...).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub instructions: Option<String>,

    /// Model override; defaults to the platform's generation model.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    /// Narrow grounding to one schema within `catalog`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub schema: Option<String>,

    /// Narrow grounding to specific tables (by name, any schema/catalog
    /// matched above). Empty means "every table in scope".
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GenerateOntologyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid) -> Self {
        Self {
            catalog: None,
            data_dock_id,
            instructions: None,
            model: None,
            schema: None,
            tables: None,
            extra: serde_json::Map::new(),
        }
    }
}
