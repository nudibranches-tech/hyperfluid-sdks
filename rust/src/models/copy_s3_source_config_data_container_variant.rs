// this file is @generated

/// Legacy path: resolve via DataContainerBucket UUID.
#[derive(Clone, Debug, PartialEq)]
pub struct CopyS3SourceConfigDataContainerVariant {
    /// Data Container ID for the source S3 bucket (DataDock is resolved automatically)
    pub data_container_id: uuid::Uuid,

    /// Optional prefix to filter source files (stripped during copy)
    pub source_prefix: Option<String>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopyS3SourceConfigDataContainerVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_container_id: uuid::Uuid) -> Self {
        Self {
            data_container_id,
            source_prefix: None,
            r#type: "data_container".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `source_prefix`.
    #[must_use]
    pub fn source_prefix(mut self, source_prefix: impl Into<String>) -> Self {
        self.source_prefix = Some(source_prefix.into());
        self
    }
}

impl crate::models::codec::Decode for CopyS3SourceConfigDataContainerVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_container_id")?;
        let field_1 = fields.optional("source_prefix")?;
        let field_2 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_container_id: field_0,
            source_prefix: field_1,
            r#type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CopyS3SourceConfigDataContainerVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_container_id", &self.data_container_id)?;
        crate::models::codec::put_some(out, "source_prefix", &self.source_prefix)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CopyS3SourceConfigDataContainerVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CopyS3SourceConfigDataContainerVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
