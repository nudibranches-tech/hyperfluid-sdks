// this file is @generated

/// An identity provider offered on the invitation page, so the invitee can
/// sign in through it instead of setting a password. Only the fields the public
/// invite page needs — never any secret.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InvitationIdentityProvider {
    pub alias: String,

    pub display_name: String,

    /// The organization signs in only through this provider (a platform
    /// provider in exclusive mode): the invite page offers no password form.
    pub enforced: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationIdentityProvider {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(alias: impl Into<String>, display_name: impl Into<String>, enforced: bool) -> Self {
        Self {
            alias: alias.into(),
            display_name: display_name.into(),
            enforced,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvitationIdentityProvider {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("alias")?;
        let field_1 = fields.required("display_name")?;
        let field_2 = fields.required("enforced")?;
        let rest = fields.rest()?;
        Ok(Self {
            alias: field_0,
            display_name: field_1,
            enforced: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvitationIdentityProvider {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("alias", &self.alias)?;
        out.put("display_name", &self.display_name)?;
        out.put("enforced", &self.enforced)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvitationIdentityProvider {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvitationIdentityProvider {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
