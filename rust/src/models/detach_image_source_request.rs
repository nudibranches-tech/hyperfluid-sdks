// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct DetachImageSourceRequest {
    /// `sha256:` digest of the image, pulled in preference to the tag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_digest: Option<String>,

    /// Organization OCI registry secret to pull `image_repository` with.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_pull_secret: Option<String>,

    /// Image to run instead of the one the source last resolved, sent with
    /// `image_tag` and/or `image_digest`. Required when the source has not
    /// resolved an image yet.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_repository: Option<String>,

    /// Tag of `image_repository`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_tag: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DetachImageSourceRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            image_digest: None,
            image_pull_secret: None,
            image_repository: None,
            image_tag: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `image_digest`.
    #[must_use]
    pub fn image_digest(mut self, image_digest: impl Into<String>) -> Self {
        self.image_digest = Some(image_digest.into());
        self
    }

    /// Sets `image_pull_secret`.
    #[must_use]
    pub fn image_pull_secret(mut self, image_pull_secret: impl Into<String>) -> Self {
        self.image_pull_secret = Some(image_pull_secret.into());
        self
    }

    /// Sets `image_repository`.
    #[must_use]
    pub fn image_repository(mut self, image_repository: impl Into<String>) -> Self {
        self.image_repository = Some(image_repository.into());
        self
    }

    /// Sets `image_tag`.
    #[must_use]
    pub fn image_tag(mut self, image_tag: impl Into<String>) -> Self {
        self.image_tag = Some(image_tag.into());
        self
    }
}
