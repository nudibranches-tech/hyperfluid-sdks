// this file is @generated
use serde::{Deserialize, Serialize};

use super::catalog_failure_kind::CatalogFailureKind;

/// One catalog that did not answer, and the reason it did not.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CatalogIntrospectionFailure {
    pub catalog_name: String,

    /// Operator-facing explanation. Already enriched by the time it leaves the
    /// console for the kinds that have an actionable remedy — see [`kind`].
    ///
    /// [`kind`]: CatalogIntrospectionFailure::kind
    pub error: String,

    pub kind: CatalogFailureKind,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogIntrospectionFailure {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog_name: impl Into<String>,
        error: impl Into<String>,
        kind: CatalogFailureKind,
    ) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            error: error.into(),
            kind,
            extra: serde_json::Map::new(),
        }
    }
}
