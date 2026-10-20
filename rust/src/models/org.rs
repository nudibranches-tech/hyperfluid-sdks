// this file is @generated
use serde::{Deserialize, Serialize};

/// An organization is a collection of [Users](super::user::User) and [DataDocks](super::datadock::DataDock)
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct Org {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// External HTTPS S3 endpoint for this org's shared object storage — s0's
    /// own external endpoint (`https://<slug>.s3-gateway.<domain>`), set by
    /// the operator's OrgStorage reconciler once it is published. `None`
    /// until provisioned. Never RGW's (ADR-0048 Amendment 1 / decommission
    /// PR 7, decision 7, 2026-09-30: RGW has no external endpoint at all any
    /// more).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub external_s3_endpoint: Option<String>,

    pub id: uuid::Uuid,

    /// Per-organization logs retention, in days (ADR-0020). A query-time
    /// visibility clamp: the console never surfaces logs older than this to the
    /// org's members. `None` = no org-specific clamp (the org sees the full
    /// global window). When set, the valid range is `1..=30` (the global
    /// vlsingle disk retention, which stays global regardless of this setting).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub logs_retention_days: Option<i32>,

    pub name: String,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Org {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        name: impl Into<String>,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            external_s3_endpoint: None,
            id,
            logs_retention_days: None,
            name: name.into(),
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}
