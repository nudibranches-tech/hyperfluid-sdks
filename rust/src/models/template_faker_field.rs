// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TemplateFakerField {
    pub field_type: String,

    pub generator: Option<String>,

    pub name: String,

    pub type_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TemplateFakerField {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        field_type: impl Into<String>,
        name: impl Into<String>,
        type_name: impl Into<String>,
    ) -> Self {
        Self {
            field_type: field_type.into(),
            generator: None,
            name: name.into(),
            type_name: type_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TemplateFakerField {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("field_type")?;
        let field_1 = fields.optional("generator")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("type_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            field_type: field_0,
            generator: field_1,
            name: field_2,
            type_name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TemplateFakerField {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("field_type", &self.field_type)?;
        crate::models::codec::put_some(out, "generator", &self.generator)?;
        out.put("name", &self.name)?;
        out.put("type_name", &self.type_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TemplateFakerField {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TemplateFakerField {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
