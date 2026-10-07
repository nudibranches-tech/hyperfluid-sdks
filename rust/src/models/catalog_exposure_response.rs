// this file is @generated
use serde::{Deserialize, Serialize};

use super::{catalog_exposure_table_entry::CatalogExposureTableEntry, exposure_mode::ExposureMode};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CatalogExposureResponse {
    pub exposed_tables: i32,

    pub exposure_mode: ExposureMode,

    /// Tables known from the last Trino introspection (unfiltered).
    pub tables: Vec<CatalogExposureTableEntry>,

    pub total_tables: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogExposureResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        exposed_tables: i32,
        exposure_mode: ExposureMode,
        tables: Vec<CatalogExposureTableEntry>,
        total_tables: i32,
    ) -> Self {
        Self {
            exposed_tables,
            exposure_mode,
            tables,
            total_tables,
            extra: serde_json::Map::new(),
        }
    }
}
