// this file is @generated
use serde::{Deserialize, Serialize};

use super::update_data_dock_request_kind::UpdateDataDockRequestKind;

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateDataDockRequest {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub kind: Option<Option<UpdateDataDockRequestKind>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub refresh_interval: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDataDockRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            kind: None,
            refresh_interval: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `kind`.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<UpdateDataDockRequestKind>) -> Self {
        self.kind = Some(Some(kind.into()));
        self
    }

    /// Sends `kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_kind(mut self) -> Self {
        self.kind = Some(None);
        self
    }

    /// Sets `refresh_interval`.
    #[must_use]
    pub fn refresh_interval(mut self, refresh_interval: impl Into<i32>) -> Self {
        self.refresh_interval = Some(Some(refresh_interval.into()));
        self
    }

    /// Sends `refresh_interval` as `null`, clearing it.
    #[must_use]
    pub fn clear_refresh_interval(mut self) -> Self {
        self.refresh_interval = Some(None);
        self
    }
}
