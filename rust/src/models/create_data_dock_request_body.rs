// this file is @generated
use serde::{Deserialize, Serialize};

use super::data_dock_kind_request::DataDockKindRequest;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateDataDockRequestBody {
    pub connection_kind: DataDockKindRequest,

    pub harbor_id: uuid::Uuid,

    pub name: String,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDataDockRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connection_kind: DataDockKindRequest,
        harbor_id: uuid::Uuid,
        name: impl Into<String>,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            connection_kind,
            harbor_id,
            name: name.into(),
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}
