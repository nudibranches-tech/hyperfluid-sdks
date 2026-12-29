// this file is @generated
use super::{
    ticket_category::TicketCategory, ticket_priority::TicketPriority, ticket_status::TicketStatus,
};

/// One ticket as the tenant sees it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SupportTicketResponse {
    pub category: TicketCategory,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by_display: String,

    pub created_by_user_id: Option<uuid::Uuid>,

    pub harbor_id: Option<uuid::Uuid>,

    pub hyperfluid_version: Option<String>,

    pub id: uuid::Uuid,

    pub last_activity_at: chrono::DateTime<chrono::Utc>,

    pub locale: Option<String>,

    pub organization_id: uuid::Uuid,

    pub priority: TicketPriority,

    /// Human-readable handle, `HF-<n>` — what to quote on a call.
    pub reference: String,

    pub resource_id: Option<String>,

    pub resource_kind: Option<String>,

    pub route: Option<String>,

    pub status: TicketStatus,

    pub subject: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SupportTicketResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        category: impl Into<TicketCategory>,
        created_at: chrono::DateTime<chrono::Utc>,
        created_by_display: impl Into<String>,
        id: uuid::Uuid,
        last_activity_at: chrono::DateTime<chrono::Utc>,
        organization_id: uuid::Uuid,
        priority: impl Into<TicketPriority>,
        reference: impl Into<String>,
        status: impl Into<TicketStatus>,
        subject: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            category: category.into(),
            created_at,
            created_by_display: created_by_display.into(),
            created_by_user_id: None,
            harbor_id: None,
            hyperfluid_version: None,
            id,
            last_activity_at,
            locale: None,
            organization_id,
            priority: priority.into(),
            reference: reference.into(),
            resource_id: None,
            resource_kind: None,
            route: None,
            status: status.into(),
            subject: subject.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SupportTicketResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("category")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("created_by_display")?;
        let field_3 = fields.optional("created_by_user_id")?;
        let field_4 = fields.optional("harbor_id")?;
        let field_5 = fields.optional("hyperfluid_version")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("last_activity_at")?;
        let field_8 = fields.optional("locale")?;
        let field_9 = fields.required("organization_id")?;
        let field_10 = fields.required("priority")?;
        let field_11 = fields.required("reference")?;
        let field_12 = fields.optional("resource_id")?;
        let field_13 = fields.optional("resource_kind")?;
        let field_14 = fields.optional("route")?;
        let field_15 = fields.required("status")?;
        let field_16 = fields.required("subject")?;
        let field_17 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            category: field_0,
            created_at: field_1,
            created_by_display: field_2,
            created_by_user_id: field_3,
            harbor_id: field_4,
            hyperfluid_version: field_5,
            id: field_6,
            last_activity_at: field_7,
            locale: field_8,
            organization_id: field_9,
            priority: field_10,
            reference: field_11,
            resource_id: field_12,
            resource_kind: field_13,
            route: field_14,
            status: field_15,
            subject: field_16,
            updated_at: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SupportTicketResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("category", &self.category)?;
        out.put("created_at", &self.created_at)?;
        out.put("created_by_display", &self.created_by_display)?;
        crate::models::codec::put_some(out, "created_by_user_id", &self.created_by_user_id)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "hyperfluid_version", &self.hyperfluid_version)?;
        out.put("id", &self.id)?;
        out.put("last_activity_at", &self.last_activity_at)?;
        crate::models::codec::put_some(out, "locale", &self.locale)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("priority", &self.priority)?;
        out.put("reference", &self.reference)?;
        crate::models::codec::put_some(out, "resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "resource_kind", &self.resource_kind)?;
        crate::models::codec::put_some(out, "route", &self.route)?;
        out.put("status", &self.status)?;
        out.put("subject", &self.subject)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SupportTicketResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SupportTicketResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
