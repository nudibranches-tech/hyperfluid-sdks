// this file is @generated
use super::compute_dock_partition_status::ComputeDockPartitionStatus;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ComputeDockResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub enabled: bool,

    pub engine: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub partitions: Option<Vec<ComputeDockPartitionStatus>>,

    pub phase: Option<String>,

    pub rest_endpoint: Option<String>,

    pub slug: String,

    pub ssh_endpoint: Option<String>,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ComputeDockResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        engine: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            description: None,
            enabled,
            engine: engine.into(),
            harbor_id,
            id,
            name: name.into(),
            organization_id,
            partitions: None,
            phase: None,
            rest_endpoint: None,
            slug: slug.into(),
            ssh_endpoint: None,
            tags,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ComputeDockResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("enabled")?;
        let field_3 = fields.required("engine")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("organization_id")?;
        let field_8 = fields.optional("partitions")?;
        let field_9 = fields.optional("phase")?;
        let field_10 = fields.optional("rest_endpoint")?;
        let field_11 = fields.required("slug")?;
        let field_12 = fields.optional("ssh_endpoint")?;
        let field_13 = fields.required("tags")?;
        let field_14 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            description: field_1,
            enabled: field_2,
            engine: field_3,
            harbor_id: field_4,
            id: field_5,
            name: field_6,
            organization_id: field_7,
            partitions: field_8,
            phase: field_9,
            rest_endpoint: field_10,
            slug: field_11,
            ssh_endpoint: field_12,
            tags: field_13,
            updated_at: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ComputeDockResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("enabled", &self.enabled)?;
        out.put("engine", &self.engine)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "partitions", &self.partitions)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "rest_endpoint", &self.rest_endpoint)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "ssh_endpoint", &self.ssh_endpoint)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ComputeDockResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ComputeDockResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
