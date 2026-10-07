// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    catalog_introspection_failure::CatalogIntrospectionFailure, trino_catalog::TrinoCatalog,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TrinoMetadata {
    pub catalogs: Vec<TrinoCatalog>,

    /// The catalogs that could not be introspected, and why.
    ///
    /// Introspection is one query per catalog and one catalog is one external
    /// system, so a single unreachable connector used to fail the entire call
    /// and leave the schema browser with nothing (#4331). Failures land here
    /// instead: every catalog that answered is still returned, and the ones
    /// that did not are *named* rather than silently absent — a catalog missing
    /// from `catalogs` with nothing in this list genuinely has no content.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub failed_catalogs: Option<Vec<CatalogIntrospectionFailure>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoMetadata {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalogs: Vec<TrinoCatalog>) -> Self {
        Self {
            catalogs,
            failed_catalogs: None,
            extra: serde_json::Map::new(),
        }
    }
}
