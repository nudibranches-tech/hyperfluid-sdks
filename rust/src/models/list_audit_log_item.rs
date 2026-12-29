// this file is @generated
use super::{
    audit_actor::AuditActor, audit_actor_kind::AuditActorKind, audit_log_event::AuditLogEvent,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListAuditLogItem {
    pub actor_kind: AuditActorKind,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub event: AuditLogEvent,

    pub id: uuid::Uuid,

    pub oauth_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub original_timestamp: chrono::DateTime<chrono::Utc>,

    /// Set only when `actor_kind` is `platform`: the client id of the platform component.
    pub platform_client_id: Option<String>,

    /// Set only when `actor_kind` is `service_account`.
    pub service_account_id: Option<uuid::Uuid>,

    pub service_account_name: Option<String>,

    pub user: Option<AuditActor>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListAuditLogItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_kind: impl Into<AuditActorKind>,
        created_at: chrono::DateTime<chrono::Utc>,
        event: impl Into<AuditLogEvent>,
        id: uuid::Uuid,
        oauth_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        original_timestamp: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            actor_kind: actor_kind.into(),
            created_at,
            event: event.into(),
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

impl crate::models::codec::Decode for ListAuditLogItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor_kind")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("event")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("oauth_id")?;
        let field_5 = fields.required("organization_id")?;
        let field_6 = fields.required("original_timestamp")?;
        let field_7 = fields.optional("platform_client_id")?;
        let field_8 = fields.optional("service_account_id")?;
        let field_9 = fields.optional("service_account_name")?;
        let field_10 = fields.optional("user")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor_kind: field_0,
            created_at: field_1,
            event: field_2,
            id: field_3,
            oauth_id: field_4,
            organization_id: field_5,
            original_timestamp: field_6,
            platform_client_id: field_7,
            service_account_id: field_8,
            service_account_name: field_9,
            user: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListAuditLogItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor_kind", &self.actor_kind)?;
        out.put("created_at", &self.created_at)?;
        out.put("event", &self.event)?;
        out.put("id", &self.id)?;
        out.put("oauth_id", &self.oauth_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("original_timestamp", &self.original_timestamp)?;
        crate::models::codec::put_some(out, "platform_client_id", &self.platform_client_id)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        crate::models::codec::put_some(out, "service_account_name", &self.service_account_name)?;
        crate::models::codec::put_some(out, "user", &self.user)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListAuditLogItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListAuditLogItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
