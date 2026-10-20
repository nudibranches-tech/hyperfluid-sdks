// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchBackupTargetCrdRequestBody {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub access_key_secret_name: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub destination_path: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub endpoint_url: Option<Option<String>>,

    /// Days of backups and WAL archives to keep before expiring them, 1..=35.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub retention_days: Option<Option<i32>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub secret_access_key_secret_name: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tags: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchBackupTargetCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            access_key_secret_name: None,
            description: None,
            destination_path: None,
            endpoint_url: None,
            retention_days: None,
            secret_access_key_secret_name: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `access_key_secret_name`.
    #[must_use]
    pub fn access_key_secret_name(mut self, access_key_secret_name: impl Into<String>) -> Self {
        self.access_key_secret_name = Some(Some(access_key_secret_name.into()));
        self
    }

    /// Sends `access_key_secret_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_access_key_secret_name(mut self) -> Self {
        self.access_key_secret_name = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `destination_path`.
    #[must_use]
    pub fn destination_path(mut self, destination_path: impl Into<String>) -> Self {
        self.destination_path = Some(Some(destination_path.into()));
        self
    }

    /// Sends `destination_path` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_path(mut self) -> Self {
        self.destination_path = Some(None);
        self
    }

    /// Sets `endpoint_url`.
    #[must_use]
    pub fn endpoint_url(mut self, endpoint_url: impl Into<String>) -> Self {
        self.endpoint_url = Some(Some(endpoint_url.into()));
        self
    }

    /// Sends `endpoint_url` as `null`, clearing it.
    #[must_use]
    pub fn clear_endpoint_url(mut self) -> Self {
        self.endpoint_url = Some(None);
        self
    }

    /// Sets `retention_days`.
    #[must_use]
    pub fn retention_days(mut self, retention_days: impl Into<i32>) -> Self {
        self.retention_days = Some(Some(retention_days.into()));
        self
    }

    /// Sends `retention_days` as `null`, clearing it.
    #[must_use]
    pub fn clear_retention_days(mut self) -> Self {
        self.retention_days = Some(None);
        self
    }

    /// Sets `secret_access_key_secret_name`.
    #[must_use]
    pub fn secret_access_key_secret_name(
        mut self,
        secret_access_key_secret_name: impl Into<String>,
    ) -> Self {
        self.secret_access_key_secret_name = Some(Some(secret_access_key_secret_name.into()));
        self
    }

    /// Sends `secret_access_key_secret_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_secret_access_key_secret_name(mut self) -> Self {
        self.secret_access_key_secret_name = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }
}
