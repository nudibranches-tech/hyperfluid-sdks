// this file is @generated
use serde::{Deserialize, Serialize};

/// One pipeline type's share of the organization's pipelines, for the "types
/// in use" breakdown on the pipelines overview page.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineTypeCount {
    /// Pipelines of this type, in the organization.
    pub count: i64,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineTypeCount {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i64, r#type: impl Into<String>) -> Self {
        Self {
            count,
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
