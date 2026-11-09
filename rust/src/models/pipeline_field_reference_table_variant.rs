// this file is @generated

/// One Iceberg table, in the data container its catalog belongs to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelineFieldReferenceTableVariant {
    pub data_container_id: uuid::Uuid,

    pub kind: String,

    pub schema: String,

    pub table: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineFieldReferenceTableVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_container_id: uuid::Uuid,
        schema: impl Into<String>,
        table: impl Into<String>,
    ) -> Self {
        Self {
            data_container_id,
            kind: "table".into(),
            schema: schema.into(),
            table: table.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelineFieldReferenceTableVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_container_id")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("schema")?;
        let field_3 = fields.required("table")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_container_id: field_0,
            kind: field_1,
            schema: field_2,
            table: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineFieldReferenceTableVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_container_id", &self.data_container_id)?;
        out.put("kind", &self.kind)?;
        out.put("schema", &self.schema)?;
        out.put("table", &self.table)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineFieldReferenceTableVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineFieldReferenceTableVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
