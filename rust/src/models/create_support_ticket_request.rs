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

    /// Sets `category`.
    #[must_use]
    pub fn category(mut self, category: impl Into<TicketCategory>) -> Self {
        self.category = Some(category.into());
        self
    }

    /// Sets `harbor_id`.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.harbor_id = Some(harbor_id.into());
        self
    }

    /// Sets `hyperfluid_version`.
    #[must_use]
    pub fn hyperfluid_version(mut self, hyperfluid_version: impl Into<String>) -> Self {
        self.hyperfluid_version = Some(hyperfluid_version.into());
        self
    }

    /// Sets `priority`.
    #[must_use]
    pub fn priority(mut self, priority: impl Into<TicketPriority>) -> Self {
        self.priority = Some(priority.into());
        self
    }

    /// Sets `resource_id`.
    #[must_use]
    pub fn resource_id(mut self, resource_id: impl Into<String>) -> Self {
        self.resource_id = Some(resource_id.into());
        self
    }

    /// Sets `resource_kind`.
    #[must_use]
    pub fn resource_kind(mut self, resource_kind: impl Into<String>) -> Self {
        self.resource_kind = Some(resource_kind.into());
        self
    }
}
