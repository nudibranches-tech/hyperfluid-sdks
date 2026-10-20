// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct IssueS3KeyRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub label: Option<String>,

    /// Without this a re-issue returns the same credential: a derived key is a
    /// pure function of `(ring, tenant, subject, epoch)`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotate: Option<bool>,

    pub service_account_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub zone_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssueS3KeyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(service_account_id: uuid::Uuid) -> Self {
        Self {
            label: None,
            rotate: None,
            service_account_id,
            zone_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `label`.
    #[must_use]
    pub fn label(mut self, label: impl Into<String>) -> Self {
        self.label = Some(label.into());
        self
    }

    /// Sets `rotate`.
    #[must_use]
    pub fn rotate(mut self, rotate: impl Into<bool>) -> Self {
        self.rotate = Some(rotate.into());
        self
    }

    /// Sets `zone_id`.
    #[must_use]
    pub fn zone_id(mut self, zone_id: impl Into<String>) -> Self {
        self.zone_id = Some(zone_id.into());
        self
    }
}
