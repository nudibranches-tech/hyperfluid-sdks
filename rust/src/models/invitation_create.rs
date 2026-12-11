// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct InvitationCreate {
    pub email: String,

    pub roles: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationCreate {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(email: impl Into<String>) -> Self {
        Self {
            email: email.into(),
            roles: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `roles`.
    #[must_use]
    pub fn roles(mut self, roles: impl Into<Vec<String>>) -> Self {
        self.roles = Some(roles.into());
        self
    }
}

impl crate::models::codec::Decode for InvitationCreate {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("email")?;
        let field_1 = fields.optional("roles")?;
        let rest = fields.rest()?;
        Ok(Self {
            email: field_0,
            roles: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvitationCreate {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("email", &self.email)?;
        crate::models::codec::put_some(out, "roles", &self.roles)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvitationCreate {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvitationCreate {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
