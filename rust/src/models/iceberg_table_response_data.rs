// this file is @generated
use super::{crd_status_snapshot::CrdStatusSnapshot, resource_source::ResourceSource};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergTableResponseData {
    /// Metadata annotations copied from the CRD when `source = Crd`. The UI
    /// surfaces well-known keys (e.g. `hyperfluid.nudibranches.tech/source`,
    /// `hyperfluid.nudibranches.tech/pipeline`) as coloured badges.
    pub annotations: std::collections::HashMap<String, String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    pub data_container_id: uuid::Uuid,

    pub ddl_statement: String,

    pub id: uuid::Uuid,

    pub medallion_tier: String,

    pub schema_id: uuid::Uuid,

    pub schema_name: String,

    pub source: ResourceSource,

    pub status: Option<CrdStatusSnapshot>,

    pub table_name: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergTableResponseData {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        annotations: std::collections::HashMap<String, String>,
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        data_container_id: uuid::Uuid,
        ddl_statement: impl Into<String>,
        id: uuid::Uuid,
        medallion_tier: impl Into<String>,
        schema_id: uuid::Uuid,
        schema_name: impl Into<String>,
        source: impl Into<ResourceSource>,
        table_name: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            annotations,
            created_at,
            creator_id,
            data_container_id,
            ddl_statement: ddl_statement.into(),
            id,
            medallion_tier: medallion_tier.into(),
            schema_id,
            schema_name: schema_name.into(),
            source: source.into(),
            status: None,
            table_name: table_name.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergTableResponseData {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("annotations")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("creator_id")?;
        let field_3 = fields.required("data_container_id")?;
        let field_4 = fields.required("ddl_statement")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("medallion_tier")?;
        let field_7 = fields.required("schema_id")?;
        let field_8 = fields.required("schema_name")?;
        let field_9 = fields.required("source")?;
        let field_10 = fields.optional("status")?;
        let field_11 = fields.required("table_name")?;
        let field_12 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            annotations: field_0,
            created_at: field_1,
            creator_id: field_2,
            data_container_id: field_3,
            ddl_statement: field_4,
            id: field_5,
            medallion_tier: field_6,
            schema_id: field_7,
            schema_name: field_8,
            source: field_9,
            status: field_10,
            table_name: field_11,
            updated_at: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergTableResponseData {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("annotations", &self.annotations)?;
        out.put("created_at", &self.created_at)?;
        out.put("creator_id", &self.creator_id)?;
        out.put("data_container_id", &self.data_container_id)?;
        out.put("ddl_statement", &self.ddl_statement)?;
        out.put("id", &self.id)?;
        out.put("medallion_tier", &self.medallion_tier)?;
        out.put("schema_id", &self.schema_id)?;
        out.put("schema_name", &self.schema_name)?;
        out.put("source", &self.source)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        out.put("table_name", &self.table_name)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergTableResponseData {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergTableResponseData {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
