// this file is @generated
use serde::{Deserialize, Serialize};

/// Response for `POST /api/v1/data-docks/{data_dock_id}/catalogs`.
///
/// Returned immediately after the `TrinoCatalog` CRD is applied.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateDataDockCatalogResponse {
    /// Name of the `TrinoCatalog` CR that was created.
    pub catalog_name: String,

    /// Slug of the DataDock that owns the catalog.
    pub data_dock_slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDataDockCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalog_name: impl Into<String>, data_dock_slug: impl Into<String>) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            data_dock_slug: data_dock_slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}
