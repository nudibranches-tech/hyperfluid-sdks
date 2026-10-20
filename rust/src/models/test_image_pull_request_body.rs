// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct TestImagePullRequestBody {
    /// Optional secret-manager entry name with OCI credentials. Omit for public images.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_pull_secret: Option<String>,

    /// Image repository, e.g. `ghcr.io/my-org/my-app`.
    pub image_repository: String,

    /// Image tag, e.g. `1.2.3` or `latest`.
    pub image_tag: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestImagePullRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(image_repository: impl Into<String>, image_tag: impl Into<String>) -> Self {
        Self {
            image_pull_secret: None,
            image_repository: image_repository.into(),
            image_tag: image_tag.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `image_pull_secret`.
    #[must_use]
    pub fn image_pull_secret(mut self, image_pull_secret: impl Into<String>) -> Self {
        self.image_pull_secret = Some(image_pull_secret.into());
        self
    }
}
