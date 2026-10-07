// this file is @generated
use serde::{Deserialize, Serialize};

/// CRD status summary for a single `TrinoCatalog`, as returned by
/// `GET /api/v1/data-docks/{data_dock_id}/catalogs`.
///
/// Carries the connector `kind` and the current operator reconcile `phase`
/// that the Trino metadata endpoint (`/catalog`) does not expose, letting the
/// SQL Engine Catalogs UI show type + status badges.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataDockCatalogInfo {
    /// Connector kind as a lowercase string (e.g. `"iceberg"`, `"tpch"`).
    /// Derived from `spec.type` via [`TrinoCatalogType`]'s `Display` impl.
    pub kind: String,

    /// Human-readable operator message (`status.message`), or `null`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// Catalog name (`spec.name` on the `TrinoCatalog` CR).
    pub name: String,

    /// Current reconcile phase (`status.phase`), or `null` if the operator
    /// has not yet written a status (CR just applied, no reconcile yet).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockCatalogInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            message: None,
            name: name.into(),
            phase: None,
            extra: serde_json::Map::new(),
        }
    }
}
