// this file is @generated
use serde::{Deserialize, Serialize};

/// One line of the statement.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreditLedgerLine {
    /// Who authorised it. `None` for machine-written spend lines, which are
    /// attributed by principal instead.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub actor: Option<String>,

    pub amount_micro_credits: i64,

    pub balance_after_micro_credits: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub completion_tokens: Option<i64>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    pub kind: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub model_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub note: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub principal_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub principal_type: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub prompt_tokens: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditLedgerLine {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        amount_micro_credits: i64,
        balance_after_micro_credits: i64,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kind: impl Into<String>,
    ) -> Self {
        Self {
            actor: None,
            amount_micro_credits,
            balance_after_micro_credits,
            completion_tokens: None,
            created_at,
            id,
            kind: kind.into(),
            model_id: None,
            note: None,
            principal_id: None,
            principal_type: None,
            prompt_tokens: None,
            extra: serde_json::Map::new(),
        }
    }
}
