// this file is @generated
use super::{
    invitation_delivery::InvitationDelivery, invitation_email_status::InvitationEmailStatus,
    invitation_kind::InvitationKind,
};

/// An invitation row as returned to API callers.
///
/// The token itself is deliberately absent: only its SHA-256 hash is persisted
/// (`token_hash`), and the raw token only ever leaves the console once, by
/// email or in the response that generated a link. This keeps the
/// org-viewer-gated list endpoint from ever exposing a usable token.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrganizationInvitation {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub delivery: Option<InvitationDelivery>,

    pub email: String,

    /// Why the latest attempt failed, set only when `email_status` is `failed`.
    pub email_error: Option<String>,

    /// When the invitation e-mail was last attempted, `None` before any attempt.
    pub email_last_attempt_at: Option<chrono::DateTime<chrono::Utc>>,

    pub email_status: InvitationEmailStatus,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    /// `None` for invitations sent by the platform cockpit, whose admins are
    /// not console users.
    pub invited_by: Option<uuid::Uuid>,

    pub kind: Option<InvitationKind>,

    /// When a shareable link was last generated for this invitation.
    pub link_generated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Who last generated a shareable link: the console user's email, or the
    /// platform label for owner invitations (the admin is logged by the cockpit).
    pub link_generated_by: Option<String>,

    pub organization_id: uuid::Uuid,

    pub responded_at: Option<chrono::DateTime<chrono::Utc>>,

    pub role_id: Option<uuid::Uuid>,

    pub status: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationInvitation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        email: impl Into<String>,
        email_status: impl Into<InvitationEmailStatus>,
        expires_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        status: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            delivery: None,
            email: email.into(),
            email_error: None,
            email_last_attempt_at: None,
            email_status: email_status.into(),
            expires_at,
            id,
            invited_by: None,
            kind: None,
            link_generated_at: None,
            link_generated_by: None,
            organization_id,
            responded_at: None,
            role_id: None,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrganizationInvitation {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("delivery")?;
        let field_2 = fields.required("email")?;
        let field_3 = fields.optional("email_error")?;
        let field_4 = fields.optional("email_last_attempt_at")?;
        let field_5 = fields.required("email_status")?;
        let field_6 = fields.required("expires_at")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.optional("invited_by")?;
        let field_9 = fields.optional("kind")?;
        let field_10 = fields.optional("link_generated_at")?;
        let field_11 = fields.optional("link_generated_by")?;
        let field_12 = fields.required("organization_id")?;
        let field_13 = fields.optional("responded_at")?;
        let field_14 = fields.optional("role_id")?;
        let field_15 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            delivery: field_1,
            email: field_2,
            email_error: field_3,
            email_last_attempt_at: field_4,
            email_status: field_5,
            expires_at: field_6,
            id: field_7,
            invited_by: field_8,
            kind: field_9,
            link_generated_at: field_10,
            link_generated_by: field_11,
            organization_id: field_12,
            responded_at: field_13,
            role_id: field_14,
            status: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationInvitation {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "delivery", &self.delivery)?;
        out.put("email", &self.email)?;
        crate::models::codec::put_some(out, "email_error", &self.email_error)?;
        crate::models::codec::put_some(out, "email_last_attempt_at", &self.email_last_attempt_at)?;
        out.put("email_status", &self.email_status)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "invited_by", &self.invited_by)?;
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::put_some(out, "link_generated_at", &self.link_generated_at)?;
        crate::models::codec::put_some(out, "link_generated_by", &self.link_generated_by)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "responded_at", &self.responded_at)?;
        crate::models::codec::put_some(out, "role_id", &self.role_id)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationInvitation {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationInvitation {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
