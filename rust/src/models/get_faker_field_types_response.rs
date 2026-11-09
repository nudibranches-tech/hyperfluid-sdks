// this file is @generated
use super::{faker_field_type::FakerFieldType, faker_table_template::FakerTableTemplate};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GetFakerFieldTypesResponse {
    pub data: Vec<FakerFieldType>,

    pub templates: Vec<FakerTableTemplate>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GetFakerFieldTypesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<FakerFieldType>, templates: Vec<FakerTableTemplate>) -> Self {
        Self {
            data,
            templates,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GetFakerFieldTypesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("templates")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            templates: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GetFakerFieldTypesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("templates", &self.templates)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GetFakerFieldTypesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GetFakerFieldTypesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
