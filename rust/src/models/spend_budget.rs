// this file is @generated
use serde::{Deserialize, Serialize};

use super::{budget_author::BudgetAuthor, spend_window::SpendWindow};

/// One ceiling.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SpendBudget {
    /// `None` for the organization-wide ceiling.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub api_key_id: Option<uuid::Uuid>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    pub limit_micro_credits: i64,

    pub organization_id: uuid::Uuid,

    pub set_by: BudgetAuthor,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub window: SpendWindow,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SpendBudget {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        limit_micro_credits: i64,
        organization_id: uuid::Uuid,
        set_by: BudgetAuthor,
        updated_at: chrono::DateTime<chrono::Utc>,
        window: SpendWindow,
    ) -> Self {
        Self {
            api_key_id: None,
            created_at,
            id,
            limit_micro_credits,
            organization_id,
            set_by,
            updated_at,
            window,
            extra: serde_json::Map::new(),
        }
    }
}
