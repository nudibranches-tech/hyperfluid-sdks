// this file is @generated
use serde::{Deserialize, Serialize};

/// Static description of one opendata connector: slug, human title, a one-line
/// summary, catalog facets (category + region), and the JSON Schema of the
/// connector's params used to drive the dynamic UI form.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ConnectorDescriptorResponse {
    /// Broad subject area (snake_case), e.g. `health`, `finance`, `transport`.
    pub category: String,

    /// One-line, human description of what the source provides.
    pub description: String,

    /// JSON Schema object describing the connector's `params` shape.
    pub params_schema: std::collections::HashMap<String, serde_json::Value>,

    /// Geographic coverage (snake_case), e.g. `global`, `france`, `united_kingdom`.
    pub region: String,

    pub slug: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConnectorDescriptorResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        category: impl Into<String>,
        description: impl Into<String>,
        params_schema: std::collections::HashMap<String, serde_json::Value>,
        region: impl Into<String>,
        slug: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            category: category.into(),
            description: description.into(),
            params_schema,
            region: region.into(),
            slug: slug.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}
