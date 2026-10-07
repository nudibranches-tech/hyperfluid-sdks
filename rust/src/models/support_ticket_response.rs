// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    ticket_category::TicketCategory, ticket_priority::TicketPriority, ticket_status::TicketStatus,
};

/// One ticket as the tenant sees it.
///
/// Carries no `assigned_admin_sub`: which member of the platform team owns a
/// ticket is internal routing, and a customer learning the team's structure
/// from a ticket payload is a detail nobody asked to publish. The display name
/// on a reply is all the attribution the thread needs.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SupportTicketResponse {
    pub category: TicketCategory,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by_display: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub created_by_user_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub hyperfluid_version: Option<String>,

    pub id: uuid::Uuid,

    pub last_activity_at: chrono::DateTime<chrono::Utc>,

    pub organization_id: uuid::Uuid,

    pub priority: TicketPriority,

    /// Human-readable handle, `HF-<n>` — what to quote on a call.
    pub reference: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_kind: Option<String>,

    pub status: TicketStatus,

    pub subject: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SupportTicketResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        category: TicketCategory,
        created_at: chrono::DateTime<chrono::Utc>,
        created_by_display: impl Into<String>,
        id: uuid::Uuid,
        last_activity_at: chrono::DateTime<chrono::Utc>,
        organization_id: uuid::Uuid,
        priority: TicketPriority,
        reference: impl Into<String>,
        status: TicketStatus,
        subject: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            category,
            created_at,
            created_by_display: created_by_display.into(),
            created_by_user_id: None,
            harbor_id: None,
            hyperfluid_version: None,
            id,
            last_activity_at,
            organization_id,
            priority,
            reference: reference.into(),
            resource_id: None,
            resource_kind: None,
            status,
            subject: subject.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
