// this file is @generated
use super::{crd_status_snapshot::CrdStatusSnapshot, resource_source::ResourceSource};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergSchemaMetadata {
    /// Annotations mirrored from the `TrinoSchema` CRD metadata when
    /// `source = Crd`. Empty otherwise.
    pub annotations: Option<std::collections::HashMap<String, String>>,

    pub cdc_enabled: bool,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    pub data_container_id: uuid::Uuid,

    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub location: String,

    pub medallion_tier: String,

    pub schema_name: String,

    pub source: Option<ResourceSource>,

    pub status: Option<CrdStatusSnapshot>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergSchemaMetadata {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cdc_enabled: bool,
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        data_container_id: uuid::Uuid,
        id: uuid::Uuid,
        location: impl Into<String>,
        medallion_tier: impl Into<String>,
        schema_name: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            annotations: None,
            cdc_enabled,
            created_at,
            creator_id,
            data_container_id,
            description: None,
            id,
            location: location.into(),
            medallion_tier: medallion_tier.into(),
            schema_name: schema_name.into(),
            source: None,
            status: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergSchemaMetadata {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("annotations")?;
        let field_1 = fields.required("cdc_enabled")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.required("creator_id")?;
        let field_4 = fields.required("data_container_id")?;
        let field_5 = fields.optional("description")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("location")?;
        let field_8 = fields.required("medallion_tier")?;
        let field_9 = fields.required("schema_name")?;
        let field_10 = fields.optional("source")?;
        let field_11 = fields.optional("status")?;
        let field_12 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            annotations: field_0,
            cdc_enabled: field_1,
            created_at: field_2,
            creator_id: field_3,
            data_container_id: field_4,
            description: field_5,
            id: field_6,
            location: field_7,
            medallion_tier: field_8,
            schema_name: field_9,
            source: field_10,
            status: field_11,
            updated_at: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergSchemaMetadata {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "annotations", &self.annotations)?;
        out.put("cdc_enabled", &self.cdc_enabled)?;
        out.put("created_at", &self.created_at)?;
        out.put("creator_id", &self.creator_id)?;
        out.put("data_container_id", &self.data_container_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("location", &self.location)?;
        out.put("medallion_tier", &self.medallion_tier)?;
        out.put("schema_name", &self.schema_name)?;
        crate::models::codec::put_some(out, "source", &self.source)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergSchemaMetadata {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergSchemaMetadata {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
