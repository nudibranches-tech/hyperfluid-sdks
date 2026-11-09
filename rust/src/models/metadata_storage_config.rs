// this file is @generated

/// Metadata storage configuration (Trino/Iceberg for document metadata)
#[derive(Clone, Debug, PartialEq)]
pub struct MetadataStorageConfig {
    /// Data Container ID for the Iceberg catalog (DataDock is resolved automatically)
    pub data_container_id: uuid::Uuid,

    /// Trino schema name
    pub schema_name: String,

    /// Trino table name
    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MetadataStorageConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_container_id: uuid::Uuid,
        schema_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            data_container_id,
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MetadataStorageConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_container_id")?;
        let field_1 = fields.required("schema_name")?;
        let field_2 = fields.required("table_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_container_id: field_0,
            schema_name: field_1,
            table_name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MetadataStorageConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_container_id", &self.data_container_id)?;
        out.put("schema_name", &self.schema_name)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MetadataStorageConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MetadataStorageConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
