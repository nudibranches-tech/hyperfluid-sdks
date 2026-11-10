// this file is @generated
use super::nextflow_run_counts_response::NextflowRunCountsResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NextflowResponse {
    /// Whether the environment may currently accept a new run: not in
    /// `Error` phase, and (when known - the CR is only read on the
    /// single-item paths, never per row on the list) not being deleted.
    pub accepts_runs: bool,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub resolved_runtime_image: Option<String>,

    pub run_counts: NextflowRunCountsResponse,

    pub runtime_image: Option<String>,

    pub slug: String,

    pub status: String,

    pub storage_size: Option<String>,

    pub tags: Vec<String>,

    pub task_namespace: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub work_volume_capacity: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        accepts_runs: bool,
        created_at: chrono::DateTime<chrono::Utc>,
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        run_counts: NextflowRunCountsResponse,
        slug: impl Into<String>,
        status: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            accepts_runs,
            created_at,
            description: description.into(),
            harbor_id,
            id,
            name: name.into(),
            organization_id,
            resolved_runtime_image: None,
            run_counts,
            runtime_image: None,
            slug: slug.into(),
            status: status.into(),
            storage_size: None,
            tags,
            task_namespace: None,
            updated_at,
            work_volume_capacity: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NextflowResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("accepts_runs")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("description")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("organization_id")?;
        let field_7 = fields.optional("resolved_runtime_image")?;
        let field_8 = fields.required("run_counts")?;
        let field_9 = fields.optional("runtime_image")?;
        let field_10 = fields.required("slug")?;
        let field_11 = fields.required("status")?;
        let field_12 = fields.optional("storage_size")?;
        let field_13 = fields.required("tags")?;
        let field_14 = fields.optional("task_namespace")?;
        let field_15 = fields.required("updated_at")?;
        let field_16 = fields.optional("work_volume_capacity")?;
        let rest = fields.rest()?;
        Ok(Self {
            accepts_runs: field_0,
            created_at: field_1,
            description: field_2,
            harbor_id: field_3,
            id: field_4,
            name: field_5,
            organization_id: field_6,
            resolved_runtime_image: field_7,
            run_counts: field_8,
            runtime_image: field_9,
            slug: field_10,
            status: field_11,
            storage_size: field_12,
            tags: field_13,
            task_namespace: field_14,
            updated_at: field_15,
            work_volume_capacity: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("accepts_runs", &self.accepts_runs)?;
        out.put("created_at", &self.created_at)?;
        out.put("description", &self.description)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(
            out,
            "resolved_runtime_image",
            &self.resolved_runtime_image,
        )?;
        out.put("run_counts", &self.run_counts)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        out.put("slug", &self.slug)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "storage_size", &self.storage_size)?;
        out.put("tags", &self.tags)?;
        crate::models::codec::put_some(out, "task_namespace", &self.task_namespace)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "work_volume_capacity", &self.work_volume_capacity)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
