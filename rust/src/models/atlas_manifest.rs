// this file is @generated
use serde::{Deserialize, Serialize};

use super::{atlas_article_summary::AtlasArticleSummary, atlas_persona::AtlasPersona};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasManifest {
    pub articles: Vec<AtlasArticleSummary>,

    pub personas: Vec<AtlasPersona>,

    pub schema_version: i32,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasManifest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        articles: Vec<AtlasArticleSummary>,
        personas: Vec<AtlasPersona>,
        schema_version: i32,
        version: impl Into<String>,
    ) -> Self {
        Self {
            articles,
            personas,
            schema_version,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}
