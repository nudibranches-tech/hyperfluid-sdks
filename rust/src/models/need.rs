// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct Need {
    pub id: String,

    /// The same need as a requirement: contains SHALL or MUST.
    pub shall: String,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Need {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, shall: impl Into<String>, text: impl Into<String>) -> Self {
        Self {
            id: id.into(),
            shall: shall.into(),
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Need {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("shall")?;
        let field_2 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            shall: field_1,
            text: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Need {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("shall", &self.shall)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Need {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Need {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
