// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateIcebergDataContainerRequestBody {
    pub data_dock_id: uuid::Uuid,

    /// Becomes the `metadata.name` of the `TrinoCatalog` CR and the Trino
    /// catalog name: lowercase letters, digits and `-`, starting and ending
    /// with a letter or digit (e.g. `open-data-catalog`).
    pub name: String,

    pub s3_bucket: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateIcebergDataContainerRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        name: impl Into<String>,
        s3_bucket: impl Into<String>,
    ) -> Self {
        Self {
            data_dock_id,
            name: name.into(),
            s3_bucket: s3_bucket.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateIcebergDataContainerRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_dock_id")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("s3_bucket")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_dock_id: field_0,
            name: field_1,
            s3_bucket: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateIcebergDataContainerRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("name", &self.name)?;
        out.put("s3_bucket", &self.s3_bucket)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateIcebergDataContainerRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateIcebergDataContainerRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
