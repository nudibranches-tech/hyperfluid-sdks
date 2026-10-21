// this file is @generated
use serde::{Deserialize, Serialize};

use super::{comparator::Comparator, resource_kind::ResourceKind};

/// Write payload; maps 1:1 to [`AlertRuleInput`].
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AlertRuleBody {
    pub comparator: Comparator,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub critical_value: Option<f64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    /// Mirrors the column's own default: vmalert-style rules are usually left
    /// at five minutes unless a customer has a reason to tighten or loosen it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub for_seconds: Option<i32>,

    /// `PanelSpec::id` from the catalog, e.g. `trino_queued_queries` — see
    /// `GET /alertable-panels`.
    pub panel_id: String,

    pub resource_kind: ResourceKind,

    pub resource_name: String,

    /// The console-side identity of the watched resource — the same value the
    /// Monitoring page resolves to a `MonitoringTarget` for this kind.
    pub resource_ref: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub warning_value: Option<f64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertRuleBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        comparator: Comparator,
        panel_id: impl Into<String>,
        resource_kind: ResourceKind,
        resource_name: impl Into<String>,
        resource_ref: impl Into<String>,
    ) -> Self {
        Self {
            comparator,
            critical_value: None,
            enabled: None,
            for_seconds: None,
            panel_id: panel_id.into(),
            resource_kind,
            resource_name: resource_name.into(),
            resource_ref: resource_ref.into(),
            warning_value: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `critical_value`.
    #[must_use]
    pub fn critical_value(mut self, critical_value: impl Into<f64>) -> Self {
        self.critical_value = Some(critical_value.into());
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `for_seconds`.
    #[must_use]
    pub fn for_seconds(mut self, for_seconds: impl Into<i32>) -> Self {
        self.for_seconds = Some(for_seconds.into());
        self
    }

    /// Sets `warning_value`.
    #[must_use]
    pub fn warning_value(mut self, warning_value: impl Into<f64>) -> Self {
        self.warning_value = Some(warning_value.into());
        self
    }
}
