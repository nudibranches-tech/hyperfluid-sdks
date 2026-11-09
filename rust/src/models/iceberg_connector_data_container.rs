// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergConnectorDataContainer {
    pub data_dock_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub s3_bucket: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergConnectorDataContainer {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        s3_bucket: impl Into<String>,
    ) -> Self {
        Self {
            data_dock_id,
            id,
            name: name.into(),
            s3_bucket: s3_bucket.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergConnectorDataContainer {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_dock_id")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("s3_bucket")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_dock_id: field_0,
            id: field_1,
            name: field_2,
            s3_bucket: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergConnectorDataContainer {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("s3_bucket", &self.s3_bucket)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergConnectorDataContainer {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergConnectorDataContainer {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
