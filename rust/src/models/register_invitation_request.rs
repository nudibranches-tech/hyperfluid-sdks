// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct RegisterInvitationRequest {
    pub first_name: String,

    pub last_name: String,

    pub password: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegisterInvitationRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        first_name: impl Into<String>,
        last_name: impl Into<String>,
        password: impl Into<String>,
    ) -> Self {
        Self {
            first_name: first_name.into(),
            last_name: last_name.into(),
            password: password.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegisterInvitationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("first_name")?;
        let field_1 = fields.required("last_name")?;
        let field_2 = fields.required("password")?;
        let rest = fields.rest()?;
        Ok(Self {
            first_name: field_0,
            last_name: field_1,
            password: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegisterInvitationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("first_name", &self.first_name)?;
        out.put("last_name", &self.last_name)?;
        out.put("password", &self.password)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegisterInvitationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegisterInvitationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
