// this file is @generated
use super::faker_table_field_options::FakerTableFieldOptions;

#[derive(Clone, Debug, PartialEq)]
pub struct FakerTableFields {
    pub field_type: String,

    pub generator: Option<String>,

    pub name: String,

    pub options: Option<FakerTableFieldOptions>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerTableFields {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(field_type: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            field_type: field_type.into(),
            generator: None,
            name: name.into(),
            options: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `generator`.
    #[must_use]
    pub fn generator(mut self, generator: impl Into<String>) -> Self {
        self.generator = Some(generator.into());
        self
    }

    /// Sets `options`.
    #[must_use]
    pub fn options(mut self, options: impl Into<FakerTableFieldOptions>) -> Self {
        self.options = Some(options.into());
        self
    }
}

impl crate::models::codec::Decode for FakerTableFields {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("field_type")?;
        let field_1 = fields.optional("generator")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.optional("options")?;
        let rest = fields.rest()?;
        Ok(Self {
            field_type: field_0,
            generator: field_1,
            name: field_2,
            options: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FakerTableFields {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("field_type", &self.field_type)?;
        crate::models::codec::put_some(out, "generator", &self.generator)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "options", &self.options)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FakerTableFields {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FakerTableFields {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
