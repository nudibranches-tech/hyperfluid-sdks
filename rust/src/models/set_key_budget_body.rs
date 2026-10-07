// this file is @generated
use serde::{Deserialize, Serialize};

use super::spend_window::SpendWindow;

/// Set one ceiling on one API key.
///
/// Organization-wide ceilings are deliberately NOT settable here: they bound
/// the platform's exposure and are the cockpit's to set. An org admin
/// allocates inside what was sold.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SetKeyBudgetBody {
    pub api_key_id: uuid::Uuid,

    /// Whole credits, as a human types them.
    pub credits: i64,

    pub window: SpendWindow,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetKeyBudgetBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(api_key_id: uuid::Uuid, credits: i64, window: SpendWindow) -> Self {
        Self {
            api_key_id,
            credits,
            window,
            extra: serde_json::Map::new(),
        }
    }
}
