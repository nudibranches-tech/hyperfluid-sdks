// this file is @generated

/// An Iceberg catalog of a data dock of the same harbor.
#[derive(Clone, Debug, PartialEq)]
pub struct FlinkIcebergCatalogDto {
    pub catalog_name: String,

    pub data_dock_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkIcebergCatalogDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalog_name: impl Into<String>, data_dock_id: uuid::Uuid) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            data_dock_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkIcebergCatalogDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog_name")?;
        let field_1 = fields.required("data_dock_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_name: field_0,
            data_dock_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkIcebergCatalogDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog_name", &self.catalog_name)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkIcebergCatalogDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkIcebergCatalogDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
