// this file is @generated
use serde::{Deserialize, Serialize};

use super::{ticket_category::TicketCategory, ticket_priority::TicketPriority};

/// Opening a ticket. No `status` and no assignee by construction — both are
/// decided by the conversation and by the platform team, never by the form.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateSupportTicketRequest {
    pub body_markdown: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub category: Option<TicketCategory>,

    /// Context carried from the page the reporter was on. Everything here is
    /// shown to them on the form before the ticket is sent — the console
    /// collects nothing the customer has not seen.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub hyperfluid_version: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub priority: Option<TicketPriority>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_kind: Option<String>,

    pub subject: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSupportTicketRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(body_markdown: impl Into<String>, subject: impl Into<String>) -> Self {
        Self {
            body_markdown: body_markdown.into(),
            category: None,
            harbor_id: None,
            hyperfluid_version: None,
            priority: None,
            resource_id: None,
            resource_kind: None,
            subject: subject.into(),
            extra: serde_json::Map::new(),
        }
    }
}
