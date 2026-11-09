// this file is @generated

/// One table of the catalog as seen by the curation page: present in the
/// introspected Trino metadata, flagged with its current Bifrost visibility.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CatalogExposureTableEntry {
    pub column_count: i32,

    pub exposed: bool,

    pub schema_name: String,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogExposureTableEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        column_count: i32,
        exposed: bool,
        schema_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            column_count,
            exposed,
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CatalogExposureTableEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("column_count")?;
        let field_1 = fields.required("exposed")?;
        let field_2 = fields.required("schema_name")?;
        let field_3 = fields.required("table_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            column_count: field_0,
            exposed: field_1,
            schema_name: field_2,
            table_name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CatalogExposureTableEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("column_count", &self.column_count)?;
        out.put("exposed", &self.exposed)?;
        out.put("schema_name", &self.schema_name)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CatalogExposureTableEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CatalogExposureTableEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
