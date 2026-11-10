// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OpenDataColumnResponse {
    pub description: String,

    pub name: String,

    pub trino_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenDataColumnResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        name: impl Into<String>,
        trino_type: impl Into<String>,
    ) -> Self {
        Self {
            description: description.into(),
            name: name.into(),
            trino_type: trino_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OpenDataColumnResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("trino_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            name: field_1,
            trino_type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OpenDataColumnResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("name", &self.name)?;
        out.put("trino_type", &self.trino_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OpenDataColumnResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OpenDataColumnResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
