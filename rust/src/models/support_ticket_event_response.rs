// this file is @generated
use super::message_author_kind::MessageAuthorKind;

/// One timeline entry.
///
/// On the tenant plane `actor_display` has already been redacted to a generic
/// label for a platform actor, and assignment rows are absent entirely — both
/// in SQL, by `list_events_for_tenant`. Which member of the platform team
/// acted is internal routing, exactly as it is on [`SupportTicketResponse`];
/// the timeline is the one surface where that could otherwise leak, because
/// `PlatformAdminIdentity::actor()` is an email address.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SupportTicketEventResponse {
    pub actor_display: String,

    pub actor_kind: MessageAuthorKind,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub from_value: Option<String>,

    pub id: uuid::Uuid,

    pub kind: String,

    pub to_value: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SupportTicketEventResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_display: impl Into<String>,
        actor_kind: impl Into<MessageAuthorKind>,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kind: impl Into<String>,
    ) -> Self {
        Self {
            actor_display: actor_display.into(),
            actor_kind: actor_kind.into(),
            created_at,
            from_value: None,
            id,
            kind: kind.into(),
            to_value: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SupportTicketEventResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor_display")?;
        let field_1 = fields.required("actor_kind")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.optional("from_value")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("kind")?;
        let field_6 = fields.optional("to_value")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor_display: field_0,
            actor_kind: field_1,
            created_at: field_2,
            from_value: field_3,
            id: field_4,
            kind: field_5,
            to_value: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SupportTicketEventResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor_display", &self.actor_display)?;
        out.put("actor_kind", &self.actor_kind)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "from_value", &self.from_value)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "to_value", &self.to_value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SupportTicketEventResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SupportTicketEventResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
