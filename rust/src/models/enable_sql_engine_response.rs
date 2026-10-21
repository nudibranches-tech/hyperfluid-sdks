// this file is @generated
use serde::{Deserialize, Serialize};

/// Response for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.
///
/// Returned immediately after the CRDs are applied; the operator reconciles
/// asynchronously. `catalog_name` is `null` when `seed_demo_catalog` was
/// `false`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct EnableSqlEngineResponse {
    /// Name of the Iceberg catalog CRD that was created, or `null` when
    /// `seed_demo_catalog` was `false`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub catalog_name: Option<String>,

    /// Slug of the DataDock CRD that was created.
    pub data_dock_slug: String,

    /// ADR-0048 D6/P10: set when the demo bucket name is already taken by a
    /// DIFFERENT (harbor, zone) — the slug of the harbor that actually owns
    /// it. The demo catalog is skipped (no catalog, best-effort), but the
    /// `/enable` call itself still succeeds. `null` on a clean create, or on
    /// an idempotent re-run of this harbor's own `default`-zone demo bucket.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub demo_bucket_conflict: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnableSqlEngineResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_slug: impl Into<String>) -> Self {
        Self {
            catalog_name: None,
            data_dock_slug: data_dock_slug.into(),
            demo_bucket_conflict: None,
            extra: serde_json::Map::new(),
        }
    }
}
