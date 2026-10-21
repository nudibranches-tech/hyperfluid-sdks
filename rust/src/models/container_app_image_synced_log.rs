// this file is @generated
use serde::{Deserialize, Serialize};

/// Audit payload for an image a Git source rolled out. Written by the console
/// when it resolves the change, so the actor is the platform (`oauth_id` nil);
/// the person behind it is the commit author, as the provider reports it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppImageSyncedLog {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commit_author: Option<String>,

    pub container_app_id: uuid::Uuid,

    /// Branch, or the tag the pattern selected.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub git_ref: Option<String>,

    pub image: String,

    /// Image reference that ran before, `None` for the first sync.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub previous_image: Option<String>,

    /// `<provider>:<repository>`.
    pub repository: String,

    /// `<harbor_slug>/<app_slug>`, named `resource_id` so the audit-log API's
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    pub revision: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppImageSyncedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        container_app_id: uuid::Uuid,
        image: impl Into<String>,
        repository: impl Into<String>,
        resource_id: impl Into<String>,
        revision: impl Into<String>,
    ) -> Self {
        Self {
            commit_author: None,
            container_app_id,
            git_ref: None,
            image: image.into(),
            previous_image: None,
            repository: repository.into(),
            resource_id: resource_id.into(),
            revision: revision.into(),
            extra: serde_json::Map::new(),
        }
    }
}
