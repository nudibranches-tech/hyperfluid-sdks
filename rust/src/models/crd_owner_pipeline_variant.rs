// this file is @generated
use serde::{Deserialize, Serialize};

/// Stamped with `source=pipeline`. Deleting is legit (one-shot
/// imports, cleanup after a bad run) but should be explicit —
/// `name` carries whichever pipeline identifier the operator wrote.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CrdOwnerPipelineVariant {
    pub kind: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrdOwnerPipelineVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "pipeline".into(),
            name: None,
            extra: serde_json::Map::new(),
        }
    }
}

/// Sets `kind` to `pipeline`.
impl Default for CrdOwnerPipelineVariant {
    fn default() -> Self {
        Self {
            kind: "pipeline".into(),
            name: Default::default(),
            extra: serde_json::Map::new(),
        }
    }
}
