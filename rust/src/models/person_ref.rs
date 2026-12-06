// this file is @generated

/// A member as a requester may be told of them: a name, never an address.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PersonRef {
    pub display: String,

    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PersonRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(display: impl Into<String>, user_id: uuid::Uuid) -> Self {
        Self {
            display: display.into(),
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PersonRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("display")?;
        let field_1 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            display: field_0,
            user_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PersonRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("display", &self.display)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PersonRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PersonRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
