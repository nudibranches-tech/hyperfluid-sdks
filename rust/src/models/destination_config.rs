// this file is @generated

/// Configuration for a FileRouter destination
/// Allows routing to different Data Docks with specific prefixes
#[derive(Clone, Debug, PartialEq)]
pub struct DestinationConfig {
    /// UUID of the bucket Data Container within the destination data dock
    pub bucket_id: uuid::Uuid,

    /// UUID of the destination Data Dock (S3)
    pub data_dock_id: uuid::Uuid,

    /// Prefix path within the destination bucket (e.g., "invoices/processed/")
    pub prefix: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DestinationConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_id: uuid::Uuid, data_dock_id: uuid::Uuid, prefix: impl Into<String>) -> Self {
        Self {
            bucket_id,
            data_dock_id,
            prefix: prefix.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DestinationConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_id")?;
        let field_1 = fields.required("data_dock_id")?;
        let field_2 = fields.required("prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_id: field_0,
            data_dock_id: field_1,
            prefix: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DestinationConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_id", &self.bucket_id)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("prefix", &self.prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DestinationConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DestinationConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
