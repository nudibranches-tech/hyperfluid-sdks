// this file is @generated
use super::hf_collumn::HfCollumn;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HfTable {
    pub catalog_name: String,

    pub columns: Vec<HfCollumn>,

    /// The relation is a view, not a base table.
    pub is_view: Option<bool>,

    pub schema_name: String,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfTable {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog_name: impl Into<String>,
        columns: Vec<HfCollumn>,
        schema_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            columns,
            is_view: None,
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HfTable {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog_name")?;
        let field_1 = fields.required("columns")?;
        let field_2 = fields.optional("is_view")?;
        let field_3 = fields.required("schema_name")?;
        let field_4 = fields.required("table_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_name: field_0,
            columns: field_1,
            is_view: field_2,
            schema_name: field_3,
            table_name: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HfTable {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog_name", &self.catalog_name)?;
        out.put("columns", &self.columns)?;
        crate::models::codec::put_some(out, "is_view", &self.is_view)?;
        out.put("schema_name", &self.schema_name)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HfTable {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HfTable {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
