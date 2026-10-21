// this file is @generated
use serde::{Deserialize, Serialize};

use super::{exposed_table_ref::ExposedTableRef, exposure_mode::ExposureMode};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateCatalogExposureRequestBody {
    pub exposure_mode: ExposureMode,

    /// Allowlist applied when `exposure_mode` is `selected`; ignored (and
    /// cleared) when `all`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables: Option<Vec<ExposedTableRef>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateCatalogExposureRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(exposure_mode: ExposureMode) -> Self {
        Self {
            exposure_mode,
            tables: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `tables`.
    #[must_use]
    pub fn tables(mut self, tables: impl Into<Vec<ExposedTableRef>>) -> Self {
        self.tables = Some(tables.into());
        self
    }
}
