// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct Purpose {
    pub text: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Purpose {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            text: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Purpose {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            text: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Purpose {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Purpose {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Purpose {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
