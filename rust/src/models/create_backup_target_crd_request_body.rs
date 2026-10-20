// this file is @generated
use serde::{Deserialize, Serialize};

use super::backup_target_source_request::BackupTargetSourceRequest;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateBackupTargetCrdRequestBody {
    /// Optional description (DB-only, not stored in CRD)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Skip TLS certificate verification when probing the S3 endpoint.
    /// Intended for development (self-signed certs). Defaults to false.
    /// Ignored for `internal` source, which is reached through the bucket's
    /// own in-cluster storage gateway.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub insecure: Option<bool>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    pub name: String,

    /// Days of backups and WAL archives to keep before expiring them, 1..=35.
    /// Omitted means the platform default (7 days).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub retention_days: Option<i32>,

    pub source: BackupTargetSourceRequest,

    /// User-defined tags (DB-only, not stored in CRD)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateBackupTargetCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, source: BackupTargetSourceRequest) -> Self {
        Self {
            description: None,
            insecure: None,
            name: name.into(),
            retention_days: None,
            source,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `insecure`.
    #[must_use]
    pub fn insecure(mut self, insecure: impl Into<bool>) -> Self {
        self.insecure = Some(insecure.into());
        self
    }

    /// Sets `retention_days`.
    #[must_use]
    pub fn retention_days(mut self, retention_days: impl Into<i32>) -> Self {
        self.retention_days = Some(retention_days.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}
