// this file is @generated
use super::trino_schema::TrinoSchema;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TrinoCatalog {
    pub catalog_name: String,

    pub schemas: Vec<TrinoSchema>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoCatalog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalog_name: impl Into<String>, schemas: Vec<TrinoSchema>) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            schemas,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TrinoCatalog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog_name")?;
        let field_1 = fields.required("schemas")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_name: field_0,
            schemas: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrinoCatalog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog_name", &self.catalog_name)?;
        out.put("schemas", &self.schemas)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrinoCatalog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrinoCatalog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
