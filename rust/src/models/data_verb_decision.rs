// this file is @generated
use serde::{Deserialize, Serialize};

use super::{data_verb::DataVerb, refusal_reason::RefusalReason};

/// Whether the caller may exercise one verb on a table, and why not.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataVerbDecision {
    pub allowed: bool,

    pub reasons: Vec<RefusalReason>,

    pub verb: DataVerb,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataVerbDecision {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(allowed: bool, reasons: Vec<RefusalReason>, verb: DataVerb) -> Self {
        Self {
            allowed,
            reasons,
            verb,
            extra: serde_json::Map::new(),
        }
    }
}
