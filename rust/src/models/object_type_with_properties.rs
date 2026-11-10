// this file is @generated
use super::{object_type::ObjectType, property_definition::PropertyDefinition};

/// [`ObjectType`] plus its [`PropertyDefinition`]s — what `get_object_type`
/// returns, so a single call gets the whole shape of the type.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ObjectTypeWithProperties {
    pub object_type: ObjectType,

    pub properties: Vec<PropertyDefinition>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectTypeWithProperties {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(object_type: ObjectType, properties: Vec<PropertyDefinition>) -> Self {
        Self {
            object_type,
            properties,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ObjectTypeWithProperties {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("object_type")?;
        let field_1 = fields.required("properties")?;
        let rest = fields.rest()?;
        Ok(Self {
            object_type: field_0,
            properties: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObjectTypeWithProperties {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("object_type", &self.object_type)?;
        out.put("properties", &self.properties)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObjectTypeWithProperties {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObjectTypeWithProperties {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
