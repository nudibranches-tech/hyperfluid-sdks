// this file is @generated
use serde::{Deserialize, Serialize};

use super::atlas_verification::AtlasVerification;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasArticle {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub aliases: Option<Vec<String>>,

    pub capability_ids: Vec<String>,

    pub id: String,

    pub kind: String,

    pub locale: String,

    pub path: String,

    pub personas: Vec<String>,

    pub reading_minutes: i32,

    pub related: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub route_refs: Option<Vec<String>>,

    pub services: Vec<String>,

    pub source_paths: Vec<String>,

    pub summary: String,

    pub title: String,

    pub verification: AtlasVerification,

    pub markdown: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasArticle {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability_ids: Vec<String>,
        id: impl Into<String>,
        kind: impl Into<String>,
        locale: impl Into<String>,
        path: impl Into<String>,
        personas: Vec<String>,
        reading_minutes: i32,
        related: Vec<String>,
        services: Vec<String>,
        source_paths: Vec<String>,
        summary: impl Into<String>,
        title: impl Into<String>,
        verification: AtlasVerification,
        markdown: impl Into<String>,
    ) -> Self {
        Self {
            aliases: None,
            capability_ids,
            id: id.into(),
            kind: kind.into(),
            locale: locale.into(),
            path: path.into(),
            personas,
            reading_minutes,
            related,
            route_refs: None,
            services,
            source_paths,
            summary: summary.into(),
            title: title.into(),
            verification,
            markdown: markdown.into(),
            extra: serde_json::Map::new(),
        }
    }
}
