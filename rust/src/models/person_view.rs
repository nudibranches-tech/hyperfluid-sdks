// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PersonView {
    pub display: String,

    pub email: String,

    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PersonView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(display: impl Into<String>, email: impl Into<String>, user_id: uuid::Uuid) -> Self {
        Self {
            display: display.into(),
            email: email.into(),
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PersonView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("display")?;
        let field_1 = fields.required("email")?;
        let field_2 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            display: field_0,
            email: field_1,
            user_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PersonView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("display", &self.display)?;
        out.put("email", &self.email)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PersonView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PersonView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
