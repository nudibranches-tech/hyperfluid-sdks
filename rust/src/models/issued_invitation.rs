// this file is @generated
use super::invitation_delivery::InvitationDelivery;

/// A freshly minted invitation. `invite_url` is set only for `link` delivery:
/// it carries the raw token and is returned this once, never stored or listed.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IssuedInvitation {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub delivery: Option<InvitationDelivery>,

    pub email: String,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    /// `None` for owner-bootstrap invitations sent by the platform cockpit,
    /// whose admins are not console users.
    pub invited_by: Option<uuid::Uuid>,

    /// When a shareable link was last generated for this invitation.
    pub link_generated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Who last generated a shareable link: the console user's email, or the
    /// platform label for owner invitations (the admin is logged by the cockpit).
    pub link_generated_by: Option<String>,

    pub organization_id: uuid::Uuid,

    pub responded_at: Option<chrono::DateTime<chrono::Utc>>,

    pub role_id: Option<uuid::Uuid>,

    pub status: String,

    pub invite_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssuedInvitation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        email: impl Into<String>,
        expires_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        status: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            delivery: None,
            email: email.into(),
            expires_at,
            id,
            invited_by: None,
            link_generated_at: None,
            link_generated_by: None,
            organization_id,
            responded_at: None,
            role_id: None,
            status: status.into(),
            invite_url: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IssuedInvitation {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("delivery")?;
        let field_2 = fields.required("email")?;
        let field_3 = fields.required("expires_at")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.optional("invited_by")?;
        let field_6 = fields.optional("link_generated_at")?;
        let field_7 = fields.optional("link_generated_by")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.optional("responded_at")?;
        let field_10 = fields.optional("role_id")?;
        let field_11 = fields.required("status")?;
        let field_12 = fields.optional("invite_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            delivery: field_1,
            email: field_2,
            expires_at: field_3,
            id: field_4,
            invited_by: field_5,
            link_generated_at: field_6,
            link_generated_by: field_7,
            organization_id: field_8,
            responded_at: field_9,
            role_id: field_10,
            status: field_11,
            invite_url: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IssuedInvitation {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "delivery", &self.delivery)?;
        out.put("email", &self.email)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "invited_by", &self.invited_by)?;
        crate::models::codec::put_some(out, "link_generated_at", &self.link_generated_at)?;
        crate::models::codec::put_some(out, "link_generated_by", &self.link_generated_by)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "responded_at", &self.responded_at)?;
        crate::models::codec::put_some(out, "role_id", &self.role_id)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "invite_url", &self.invite_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IssuedInvitation {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IssuedInvitation {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
