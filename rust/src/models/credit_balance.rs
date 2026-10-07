// this file is @generated
use serde::{Deserialize, Serialize};

/// What an organization holds right now.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreditBalance {
    /// May be negative: calls settle after admission, and a settlement refused
    /// for want of balance would be a debit we simply lost. The gateway refuses
    /// at zero; the ledger records what actually happened.
    pub balance_micro_credits: i64,

    pub lifetime_granted_micro_credits: i64,

    pub organization_id: uuid::Uuid,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditBalance {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        balance_micro_credits: i64,
        lifetime_granted_micro_credits: i64,
        organization_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            balance_micro_credits,
            lifetime_granted_micro_credits,
            organization_id,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
