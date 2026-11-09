// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CloneIcebergTableRequestBody {
    pub source_schema_name: String,

    pub source_table_name: String,

    pub target_schema_name: String,

    pub target_table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CloneIcebergTableRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        source_schema_name: impl Into<String>,
        source_table_name: impl Into<String>,
        target_schema_name: impl Into<String>,
        target_table_name: impl Into<String>,
    ) -> Self {
        Self {
            source_schema_name: source_schema_name.into(),
            source_table_name: source_table_name.into(),
            target_schema_name: target_schema_name.into(),
            target_table_name: target_table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CloneIcebergTableRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("source_schema_name")?;
        let field_1 = fields.required("source_table_name")?;
        let field_2 = fields.required("target_schema_name")?;
        let field_3 = fields.required("target_table_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            source_schema_name: field_0,
            source_table_name: field_1,
            target_schema_name: field_2,
            target_table_name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CloneIcebergTableRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("source_schema_name", &self.source_schema_name)?;
        out.put("source_table_name", &self.source_table_name)?;
        out.put("target_schema_name", &self.target_schema_name)?;
        out.put("target_table_name", &self.target_table_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CloneIcebergTableRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CloneIcebergTableRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
