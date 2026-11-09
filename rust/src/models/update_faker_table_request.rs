// this file is @generated
use super::faker_table_fields::FakerTableFields;

#[derive(Clone, Debug, PartialEq)]
pub struct UpdateFakerTableRequest {
    pub fields: Vec<FakerTableFields>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateFakerTableRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fields: Vec<FakerTableFields>) -> Self {
        Self {
            fields,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpdateFakerTableRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("fields")?;
        let rest = fields.rest()?;
        Ok(Self {
            fields: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateFakerTableRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("fields", &self.fields)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateFakerTableRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateFakerTableRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
