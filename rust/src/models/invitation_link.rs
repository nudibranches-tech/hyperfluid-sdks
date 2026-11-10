// this file is @generated

/// A shareable link minted for an existing invitation. Generating it replaces
/// the invitation's token, so any link sent or copied earlier stops working.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InvitationLink {
    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub invite_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationLink {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(expires_at: chrono::DateTime<chrono::Utc>, invite_url: impl Into<String>) -> Self {
        Self {
            expires_at,
            invite_url: invite_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvitationLink {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("expires_at")?;
        let field_1 = fields.required("invite_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            expires_at: field_0,
            invite_url: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvitationLink {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("expires_at", &self.expires_at)?;
        out.put("invite_url", &self.invite_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvitationLink {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvitationLink {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
