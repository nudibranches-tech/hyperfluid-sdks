// this file is @generated
use serde::{Deserialize, Serialize};

use super::ontology_proposal::OntologyProposal;

/// Body for `POST /ontology/apply` — the reviewed proposal plus the
/// grounding (data dock/catalog/schema) every object type it creates is
/// stamped with.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ApplyOntologyProposalRequest {
    pub catalog: String,

    pub data_dock_id: uuid::Uuid,

    pub proposal: OntologyProposal,

    pub schema: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApplyOntologyProposalRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog: impl Into<String>,
        data_dock_id: uuid::Uuid,
        proposal: OntologyProposal,
        schema: impl Into<String>,
    ) -> Self {
        Self {
            catalog: catalog.into(),
            data_dock_id,
            proposal,
            schema: schema.into(),
            extra: serde_json::Map::new(),
        }
    }
}
