// this file is @generated
use serde::{Deserialize, Serialize};

use super::{proposed_link_type::ProposedLinkType, proposed_object_type::ProposedObjectType};

/// The full AI-proposed semantic model, returned by `generate` and the
/// request body `apply` persists (after the user has reviewed/edited it).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct OntologyProposal {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub link_types: Option<Vec<ProposedLinkType>>,

    /// Copilot commentary (assumptions, caveats), shown to the reviewer.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub notes: Option<String>,

    pub object_types: Vec<ProposedObjectType>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OntologyProposal {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(object_types: Vec<ProposedObjectType>) -> Self {
        Self {
            link_types: None,
            notes: None,
            object_types,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `link_types`.
    #[must_use]
    pub fn link_types(mut self, link_types: impl Into<Vec<ProposedLinkType>>) -> Self {
        self.link_types = Some(link_types.into());
        self
    }

    /// Sets `notes`.
    #[must_use]
    pub fn notes(mut self, notes: impl Into<String>) -> Self {
        self.notes = Some(notes.into());
        self
    }
}
