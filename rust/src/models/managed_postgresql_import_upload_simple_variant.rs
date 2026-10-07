// this file is @generated
use serde::{Deserialize, Serialize};

/// One `PUT` of the whole file to `upload_url`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportUploadSimpleVariant {
    pub upload_type: String,

    pub upload_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportUploadSimpleVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(upload_url: impl Into<String>) -> Self {
        Self {
            upload_type: "simple".into(),
            upload_url: upload_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
