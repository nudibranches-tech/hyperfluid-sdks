// this file is @generated
use serde::{Deserialize, Serialize};

use super::copilot_widget_proposal::CopilotWidgetProposal;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CopilotGenerateResponse {
    /// Model that produced the proposals.
    pub model: String,

    /// Copilot commentary shown in the chat (assumptions, caveats).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub notes: Option<String>,

    pub widgets: Vec<CopilotWidgetProposal>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotGenerateResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(model: impl Into<String>, widgets: Vec<CopilotWidgetProposal>) -> Self {
        Self {
            model: model.into(),
            notes: None,
            widgets,
            extra: serde_json::Map::new(),
        }
    }
}
