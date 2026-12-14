// this file is @generated

/// The distinct tags of the rows a list can show, for its tag facet.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TagOptions {
    /// Sorted, each once.
    pub tags: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagOptions {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(tags: Vec<String>) -> Self {
        Self {
            tags,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TagOptions {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            tags: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TagOptions {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TagOptions {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TagOptions {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
