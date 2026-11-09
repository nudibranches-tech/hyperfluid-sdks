// this file is @generated
use super::template_faker_field::TemplateFakerField;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FakerTableTemplate {
    pub fields: Vec<TemplateFakerField>,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerTableTemplate {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fields: Vec<TemplateFakerField>, name: impl Into<String>) -> Self {
        Self {
            fields,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FakerTableTemplate {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("fields")?;
        let field_1 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            fields: field_0,
            name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FakerTableTemplate {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("fields", &self.fields)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FakerTableTemplate {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FakerTableTemplate {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
