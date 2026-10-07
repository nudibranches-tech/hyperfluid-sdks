// this file is @generated
use serde::{Deserialize, Serialize};

/// One line of the org overview: the total across the organization plus the
/// slugs of the harbors that hold at least one. `harbors` is empty and
/// `is_org_wide` is `true` for resources that are not harbor-scoped (pipelines,
/// dashboards, model servings) — their list pages are org-wide, so the home
/// card links into the currently selected harbor.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResourceOverviewResponse {
    /// Total across the organization.
    pub count: i64,

    /// Distinct slugs of the harbors holding at least one (empty when org-wide).
    pub harbors: Vec<String>,

    /// `true` for org-wide resources with no harbor association.
    pub is_org_wide: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceOverviewResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i64, harbors: Vec<String>, is_org_wide: bool) -> Self {
        Self {
            count,
            harbors,
            is_org_wide,
            extra: serde_json::Map::new(),
        }
    }
}
