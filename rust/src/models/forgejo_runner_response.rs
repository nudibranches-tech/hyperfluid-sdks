// this file is @generated
use super::{
    forgejo_runner_status_response::ForgejoRunnerStatusResponse,
    runner_flavor_dto::RunnerFlavorDto, runner_resources_dto::RunnerResourcesDto,
    workload_egress::WorkloadEgress,
};

/// A Forgejo runner, with its live status.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ForgejoRunnerResponse {
    pub egress: Option<WorkloadEgress>,

    pub flavor: RunnerFlavorDto,

    /// Generation of the runner's spec; compare it with `status.egress.observedGeneration` to
    /// detect a pending network change.
    pub generation: Option<i64>,

    /// Owning harbor UUID (from `spec.harbor_id`).
    pub harbor_id: uuid::Uuid,

    /// Runner registration labels (from `spec.labels`).
    pub labels: Option<Vec<String>>,

    /// Name of the runner.
    pub name: String,

    /// Owning organization UUID (from `spec.organization_id`).
    pub organization_id: uuid::Uuid,

    /// Platform OCI registry host CI jobs push to (from `spec.registry_host`).
    pub registry_host: Option<String>,

    /// Configured replica count (from `spec.replicas`).
    pub replicas: i32,

    pub resources: RunnerResourcesDto,

    /// Runner container image (from `spec.runner_image`).
    pub runner_image: Option<String>,

    pub status: ForgejoRunnerStatusResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForgejoRunnerResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        flavor: impl Into<RunnerFlavorDto>,
        harbor_id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        replicas: i32,
        resources: RunnerResourcesDto,
        status: ForgejoRunnerStatusResponse,
    ) -> Self {
        Self {
            egress: None,
            flavor: flavor.into(),
            generation: None,
            harbor_id,
            labels: None,
            name: name.into(),
            organization_id,
            registry_host: None,
            replicas,
            resources,
            runner_image: None,
            status,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ForgejoRunnerResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("egress")?;
        let field_1 = fields.required("flavor")?;
        let field_2 = fields.optional("generation")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.optional("labels")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("organization_id")?;
        let field_7 = fields.optional("registry_host")?;
        let field_8 = fields.required("replicas")?;
        let field_9 = fields.required("resources")?;
        let field_10 = fields.optional("runner_image")?;
        let field_11 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            egress: field_0,
            flavor: field_1,
            generation: field_2,
            harbor_id: field_3,
            labels: field_4,
            name: field_5,
            organization_id: field_6,
            registry_host: field_7,
            replicas: field_8,
            resources: field_9,
            runner_image: field_10,
            status: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForgejoRunnerResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        out.put("flavor", &self.flavor)?;
        crate::models::codec::put_some(out, "generation", &self.generation)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "labels", &self.labels)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "registry_host", &self.registry_host)?;
        out.put("replicas", &self.replicas)?;
        out.put("resources", &self.resources)?;
        crate::models::codec::put_some(out, "runner_image", &self.runner_image)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ForgejoRunnerResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ForgejoRunnerResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
