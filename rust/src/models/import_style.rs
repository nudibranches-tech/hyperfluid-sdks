// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct ImportStyle {
    /// A DTCG document.
    pub document: serde_json::Value,

    pub revision: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImportStyle {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(document: serde_json::Value, revision: i32) -> Self {
        Self {
            document,
            revision,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImportStyle {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("document")?;
        let field_1 = fields.required("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            document: field_0,
            revision: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImportStyle {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("document", &self.document)?;
        out.put("revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImportStyle {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImportStyle {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
