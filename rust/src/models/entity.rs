// this file is @generated
use super::field::Field;

#[derive(Clone, Debug, PartialEq)]
pub struct Entity {
    pub fields: Vec<Field>,

    pub id: String,

    pub label: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Entity {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fields: Vec<Field>, id: impl Into<String>, label: impl Into<String>) -> Self {
        Self {
            fields,
            id: id.into(),
            label: label.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Entity {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("fields")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("label")?;
        let rest = fields.rest()?;
        Ok(Self {
            fields: field_0,
            id: field_1,
            label: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Entity {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("fields", &self.fields)?;
        out.put("id", &self.id)?;
        out.put("label", &self.label)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Entity {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Entity {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
