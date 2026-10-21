// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    image_source_error::ImageSourceError, resolved_image::ResolvedImage, tag_report::TagReport,
};

/// What the source would deploy now, or why it cannot.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PreviewImageSourceResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commit_author: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub commit_message: Option<String>,

    /// Container keys found in the file, for the "Container in file" picker.
    pub containers: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<ImageSourceError>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub image: Option<ResolvedImage>,

    pub ok: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolved_ref: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub revision: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<TagReport>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewImageSourceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(containers: Vec<String>, ok: bool) -> Self {
        Self {
            commit_author: None,
            commit_message: None,
            containers,
            error: None,
            image: None,
            ok,
            resolved_ref: None,
            revision: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }
}
