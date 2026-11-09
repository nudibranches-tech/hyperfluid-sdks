// this file is @generated
use super::message_author_kind::MessageAuthorKind;

/// One message in a thread.
///
/// There is no `internal_note` field, and that is deliberate: the tenant read
/// filters internal notes out in SQL, so a flag here could only ever be
/// `false` — and publishing it would invite a future caller to trust it
/// instead of the query.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SupportTicketMessageResponse {
    pub author_display: String,

    pub author_kind: MessageAuthorKind,

    pub body_markdown: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    pub ticket_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SupportTicketMessageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        author_display: impl Into<String>,
        author_kind: impl Into<MessageAuthorKind>,
        body_markdown: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        ticket_id: uuid::Uuid,
    ) -> Self {
        Self {
            author_display: author_display.into(),
            author_kind: author_kind.into(),
            body_markdown: body_markdown.into(),
            created_at,
            id,
            ticket_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SupportTicketMessageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("author_display")?;
        let field_1 = fields.required("author_kind")?;
        let field_2 = fields.required("body_markdown")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("ticket_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            author_display: field_0,
            author_kind: field_1,
            body_markdown: field_2,
            created_at: field_3,
            id: field_4,
            ticket_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SupportTicketMessageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("author_display", &self.author_display)?;
        out.put("author_kind", &self.author_kind)?;
        out.put("body_markdown", &self.body_markdown)?;
        out.put("created_at", &self.created_at)?;
        out.put("id", &self.id)?;
        out.put("ticket_id", &self.ticket_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SupportTicketMessageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SupportTicketMessageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
