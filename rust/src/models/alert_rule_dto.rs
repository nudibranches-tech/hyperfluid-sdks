// this file is @generated
use serde::{Deserialize, Serialize};

use super::{comparator::Comparator, resource_kind::ResourceKind};

/// A rule plus its live evaluation, so the UI never has to reconstruct
/// pending/firing from raw timestamps itself.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AlertRuleDto {
    pub comparator: Comparator,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub critical_value: Option<f64>,

    pub enabled: bool,

    pub for_seconds: i32,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_error: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_value: Option<f64>,

    pub organization_id: uuid::Uuid,

    pub panel_id: String,

    pub resource_kind: ResourceKind,

    pub resource_name: String,

    pub resource_ref: String,

    /// "firing" | "pending" | "ok" | "unknown", derived here so every caller
    /// (console UI, CLI) renders the same thing without duplicating the rule.
    pub state: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub warning_value: Option<f64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertRuleDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        comparator: Comparator,
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        for_seconds: i32,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        panel_id: impl Into<String>,
        resource_kind: ResourceKind,
        resource_name: impl Into<String>,
        resource_ref: impl Into<String>,
        state: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            comparator,
            created_at,
            critical_value: None,
            enabled,
            for_seconds,
            id,
            last_error: None,
            last_value: None,
            organization_id,
            panel_id: panel_id.into(),
            resource_kind,
            resource_name: resource_name.into(),
            resource_ref: resource_ref.into(),
            state: state.into(),
            updated_at,
            warning_value: None,
            extra: serde_json::Map::new(),
        }
    }
}
