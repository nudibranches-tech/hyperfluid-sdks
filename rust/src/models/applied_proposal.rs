// this file is @generated
use serde::{Deserialize, Serialize};

/// Result of persisting an [`OntologyProposal`] — counts only, not the
/// created rows themselves (the caller re-lists if it needs them). An
/// existing `api_name` (object type or link type) is skipped rather than
/// failing the whole batch, so re-applying a proposal after editing it is
/// safe.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AppliedProposal {
    pub link_types_created: i64,

    pub link_types_skipped: i64,

    pub object_types_created: i64,

    pub object_types_skipped: i64,

    pub properties_created: i64,

    /// Properties dropped by the apply-side sanitation (invalid `api_name`,
    /// or belonging to a dropped object type).
    pub properties_skipped: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppliedProposal {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        link_types_created: i64,
        link_types_skipped: i64,
        object_types_created: i64,
        object_types_skipped: i64,
        properties_created: i64,
        properties_skipped: i64,
    ) -> Self {
        Self {
            link_types_created,
            link_types_skipped,
            object_types_created,
            object_types_skipped,
            properties_created,
            properties_skipped,
            extra: serde_json::Map::new(),
        }
    }
}
