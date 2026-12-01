// this file is @generated
use super::{resource_origin::ResourceOrigin, workload_placement_view::WorkloadPlacementView};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppResponse {
    pub available_replicas: i32,

    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub desired_replicas: i32,

    pub endpoint: Option<String>,

    /// Every public URL this app answers on: the platform endpoint when it is still
    /// advertised, plus each custom domain that is serving. Empty when the app has no
    /// public route. Populated on list/get; the `From` impl leaves it empty because the
    /// DB row alone does not know about custom domains.
    pub endpoints: Option<Vec<String>>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    /// The image reference the app runs, from its CRD: `spec.image`, or the
    /// image its Git source resolved. Populated on list only. Absent when the
    /// CRD could not be read, when a Git source has resolved nothing yet, and
    /// for a freshly created app until the operator has written its console id
    /// back to the CRD status (that id is what the CRD is matched on).
    pub image: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub phase: Option<String>,

    pub placement: Option<WorkloadPlacementView>,

    pub ram_mib: i32,

    pub replicas: i32,

    pub slug: String,

    pub source: Option<ResourceOrigin>,

    pub storage_gib: i32,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub updated_ready_replicas: i32,

    pub updated_replicas: i32,

    pub vcpu_millis: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available_replicas: i32,
        created_at: chrono::DateTime<chrono::Utc>,
        desired_replicas: i32,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        ram_mib: i32,
        replicas: i32,
        slug: impl Into<String>,
        storage_gib: i32,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        updated_ready_replicas: i32,
        updated_replicas: i32,
        vcpu_millis: i32,
    ) -> Self {
        Self {
            available_replicas,
            conditions: None,
            created_at,
            description: None,
            desired_replicas,
            endpoint: None,
            endpoints: None,
            harbor_id,
            id,
            image: None,
            name: name.into(),
            organization_id,
            phase: None,
            placement: None,
            ram_mib,
            replicas,
            slug: slug.into(),
            source: None,
            storage_gib,
            tags,
            updated_at,
            updated_ready_replicas,
            updated_replicas,
            vcpu_millis,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available_replicas")?;
        let field_1 = fields.optional("conditions")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.required("desired_replicas")?;
        let field_5 = fields.optional("endpoint")?;
        let field_6 = fields.optional("endpoints")?;
        let field_7 = fields.required("harbor_id")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.optional("image")?;
        let field_10 = fields.required("name")?;
        let field_11 = fields.required("organization_id")?;
        let field_12 = fields.optional("phase")?;
        let field_13 = fields.optional("placement")?;
        let field_14 = fields.required("ram_mib")?;
        let field_15 = fields.required("replicas")?;
        let field_16 = fields.required("slug")?;
        let field_17 = fields.optional("source")?;
        let field_18 = fields.required("storage_gib")?;
        let field_19 = fields.required("tags")?;
        let field_20 = fields.required("updated_at")?;
        let field_21 = fields.required("updated_ready_replicas")?;
        let field_22 = fields.required("updated_replicas")?;
        let field_23 = fields.required("vcpu_millis")?;
        let rest = fields.rest()?;
        Ok(Self {
            available_replicas: field_0,
            conditions: field_1,
            created_at: field_2,
            description: field_3,
            desired_replicas: field_4,
            endpoint: field_5,
            endpoints: field_6,
            harbor_id: field_7,
            id: field_8,
            image: field_9,
            name: field_10,
            organization_id: field_11,
            phase: field_12,
            placement: field_13,
            ram_mib: field_14,
            replicas: field_15,
            slug: field_16,
            source: field_17,
            storage_gib: field_18,
            tags: field_19,
            updated_at: field_20,
            updated_ready_replicas: field_21,
            updated_replicas: field_22,
            vcpu_millis: field_23,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available_replicas", &self.available_replicas)?;
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("desired_replicas", &self.desired_replicas)?;
        crate::models::codec::put_some(out, "endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "endpoints", &self.endpoints)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "placement", &self.placement)?;
        out.put("ram_mib", &self.ram_mib)?;
        out.put("replicas", &self.replicas)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "source", &self.source)?;
        out.put("storage_gib", &self.storage_gib)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("updated_ready_replicas", &self.updated_ready_replicas)?;
        out.put("updated_replicas", &self.updated_replicas)?;
        out.put("vcpu_millis", &self.vcpu_millis)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
