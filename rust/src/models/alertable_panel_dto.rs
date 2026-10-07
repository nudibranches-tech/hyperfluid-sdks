// this file is @generated
use serde::{Deserialize, Serialize};

use super::{resource_kind::ResourceKind, unit::Unit};

/// One catalog panel offered as "alert on this panel" — everything the UI
/// needs without also shipping the PromQL template it renders from.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AlertablePanelDto {
    pub panel_id: String,

    pub resource_kind: ResourceKind,

    pub title: String,

    pub unit: Unit,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertablePanelDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        panel_id: impl Into<String>,
        resource_kind: ResourceKind,
        title: impl Into<String>,
        unit: Unit,
    ) -> Self {
        Self {
            panel_id: panel_id.into(),
            resource_kind,
            title: title.into(),
            unit,
            extra: serde_json::Map::new(),
        }
    }
}
