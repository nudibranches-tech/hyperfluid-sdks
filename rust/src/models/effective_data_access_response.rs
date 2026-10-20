// this file is @generated
use serde::{Deserialize, Serialize};

use super::data_verb_decision::DataVerbDecision;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct EffectiveDataAccessResponse {
    pub catalog: String,

    pub data_dock_id: uuid::Uuid,

    pub schema: String,

    pub table: String,

    /// One decision per verb, in the order describe, select, insert, update,
    /// delete, annotate, alter, create, drop.
    pub verbs: Vec<DataVerbDecision>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EffectiveDataAccessResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog: impl Into<String>,
        data_dock_id: uuid::Uuid,
        schema: impl Into<String>,
        table: impl Into<String>,
        verbs: Vec<DataVerbDecision>,
    ) -> Self {
        Self {
            catalog: catalog.into(),
            data_dock_id,
            schema: schema.into(),
            table: table.into(),
            verbs,
            extra: serde_json::Map::new(),
        }
    }
}
