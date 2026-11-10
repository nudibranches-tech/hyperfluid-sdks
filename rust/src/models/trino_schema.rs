// this file is @generated
use super::hf_table::HfTable;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TrinoSchema {
    pub schema_name: String,

    pub tables: Vec<HfTable>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoSchema {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(schema_name: impl Into<String>, tables: Vec<HfTable>) -> Self {
        Self {
            schema_name: schema_name.into(),
            tables,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TrinoSchema {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("schema_name")?;
        let field_1 = fields.required("tables")?;
        let rest = fields.rest()?;
        Ok(Self {
            schema_name: field_0,
            tables: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrinoSchema {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("schema_name", &self.schema_name)?;
        out.put("tables", &self.tables)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrinoSchema {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrinoSchema {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
