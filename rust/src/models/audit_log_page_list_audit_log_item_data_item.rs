// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    audit_actor::AuditActor, audit_actor_kind::AuditActorKind, audit_log_event::AuditLogEvent,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogPageListAuditLogItemDataItem {
    pub actor_kind: AuditActorKind,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub event: AuditLogEvent,

    pub id: uuid::Uuid,

    pub oauth_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub original_timestamp: chrono::DateTime<chrono::Utc>,

    /// Set only when `actor_kind` is `platform` — see `AuditEntry::platform_client_id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub platform_client_id: Option<String>,

    /// Set only when `actor_kind` is `service_account`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub user: Option<AuditActor>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogPageListAuditLogItemDataItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_kind: AuditActorKind,
        created_at: chrono::DateTime<chrono::Utc>,
        event: AuditLogEvent,
        id: uuid::Uuid,
        oauth_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        original_timestamp: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            actor_kind,
            created_at,
            event,
            id,
            oauth_id,
            organization_id,
            original_timestamp,
            platform_client_id: None,
            service_account_id: None,
            service_account_name: None,
            user: None,
            extra: serde_json::Map::new(),
        }
    }
}
