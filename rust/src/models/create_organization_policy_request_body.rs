// this file is @generated
use serde::{Deserialize, Serialize};

use super::condition::Condition;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateOrganizationPolicyRequestBody {
    /// Action pattern the guardrail governs: exact (`secret:read`) or `<type>:*`
    /// wildcard (`secret:*`). The resource family is derived from its prefix.
    pub action: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Conditions that must ALL hold for access; otherwise the guardrail denies.
    /// Keys include the principal's `role`, RLS attributes, and request context.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub requirements: Option<Vec<Condition>>,

    /// Resource id pattern within the family: exact, ancestor folder, or a
    /// `*`-suffixed wildcard (e.g. `prod/asia/*`).
    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateOrganizationPolicyRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: impl Into<String>, resource_id: impl Into<String>) -> Self {
        Self {
            action: action.into(),
            description: None,
            requirements: None,
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `requirements`.
    #[must_use]
    pub fn requirements(mut self, requirements: impl Into<Vec<Condition>>) -> Self {
        self.requirements = Some(requirements.into());
        self
    }
}
