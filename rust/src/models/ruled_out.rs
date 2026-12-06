// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RuledOut {
    /// At most 200 characters.
    pub statement: String,

    pub step: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuledOut {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(statement: impl Into<String>, step: i32) -> Self {
        Self {
            statement: statement.into(),
            step,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RuledOut {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("statement")?;
        let field_1 = fields.required("step")?;
        let rest = fields.rest()?;
        Ok(Self {
            statement: field_0,
            step: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuledOut {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("statement", &self.statement)?;
        out.put("step", &self.step)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuledOut {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuledOut {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
