// this file is @generated

/// The Change a Spec version came from, as an origin chip names it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChangeLine {
    pub id: uuid::Uuid,

    pub number: i32,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChangeLine {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: uuid::Uuid, number: i32, title: impl Into<String>) -> Self {
        Self {
            id,
            number,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChangeLine {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("number")?;
        let field_2 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            number: field_1,
            title: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChangeLine {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("number", &self.number)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChangeLine {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChangeLine {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
