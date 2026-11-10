// this file is @generated

/// FileSorter destination configuration (S3 bucket for sorted files)
#[derive(Clone, Debug, Default, PartialEq)]
pub struct FileSorterDestinationConfig {
    /// Base prefix for sorted files
    pub base_prefix: Option<String>,

    /// Data Container ID for the destination bucket (null = use source bucket)
    pub data_container_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileSorterDestinationConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            base_prefix: None,
            data_container_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_prefix`.
    #[must_use]
    pub fn base_prefix(mut self, base_prefix: impl Into<String>) -> Self {
        self.base_prefix = Some(base_prefix.into());
        self
    }

    /// Sets `data_container_id`.
    #[must_use]
    pub fn data_container_id(mut self, data_container_id: impl Into<uuid::Uuid>) -> Self {
        self.data_container_id = Some(data_container_id.into());
        self
    }
}

impl crate::models::codec::Decode for FileSorterDestinationConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("base_prefix")?;
        let field_1 = fields.optional("data_container_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_prefix: field_0,
            data_container_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileSorterDestinationConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "base_prefix", &self.base_prefix)?;
        crate::models::codec::put_some(out, "data_container_id", &self.data_container_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileSorterDestinationConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileSorterDestinationConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
