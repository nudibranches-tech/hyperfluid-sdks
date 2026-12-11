// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct MemberAdd {
    pub roles: Option<Vec<String>>,

    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MemberAdd {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(user_id: impl Into<String>) -> Self {
        Self {
            roles: None,
            user_id: user_id.into(),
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

impl crate::models::codec::Decode for MemberAdd {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("roles")?;
        let field_1 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            roles: field_0,
            user_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MemberAdd {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "roles", &self.roles)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MemberAdd {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MemberAdd {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
