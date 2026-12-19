// this file is @generated
use super::invitation_access_summary::InvitationAccessSummary;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InvitationPreview {
    pub access_summary: Option<InvitationAccessSummary>,

    pub email: String,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub inviter_name: String,

    pub is_accepted: bool,

    pub is_declined: bool,

    pub is_expired: bool,

    pub organization_name: String,

    pub organization_slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationPreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        email: impl Into<String>,
        expires_at: chrono::DateTime<chrono::Utc>,
        inviter_name: impl Into<String>,
        is_accepted: bool,
        is_declined: bool,
        is_expired: bool,
        organization_name: impl Into<String>,
        organization_slug: impl Into<String>,
    ) -> Self {
        Self {
            access_summary: None,
            email: email.into(),
            expires_at,
            inviter_name: inviter_name.into(),
            is_accepted,
            is_declined,
            is_expired,
            organization_name: organization_name.into(),
            organization_slug: organization_slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvitationPreview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("access_summary")?;
        let field_1 = fields.required("email")?;
        let field_2 = fields.required("expires_at")?;
        let field_3 = fields.required("inviter_name")?;
        let field_4 = fields.required("is_accepted")?;
        let field_5 = fields.required("is_declined")?;
        let field_6 = fields.required("is_expired")?;
        let field_7 = fields.required("organization_name")?;
        let field_8 = fields.required("organization_slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_summary: field_0,
            email: field_1,
            expires_at: field_2,
            inviter_name: field_3,
            is_accepted: field_4,
            is_declined: field_5,
            is_expired: field_6,
            organization_name: field_7,
            organization_slug: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvitationPreview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access_summary", &self.access_summary)?;
        out.put("email", &self.email)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("inviter_name", &self.inviter_name)?;
        out.put("is_accepted", &self.is_accepted)?;
        out.put("is_declined", &self.is_declined)?;
        out.put("is_expired", &self.is_expired)?;
        out.put("organization_name", &self.organization_name)?;
        out.put("organization_slug", &self.organization_slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvitationPreview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvitationPreview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
