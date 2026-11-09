// this file is @generated
use super::{
    forgejo_runner_status_response::ForgejoRunnerStatusResponse,
    runner_flavor_dto::RunnerFlavorDto, runner_resources_dto::RunnerResourcesDto,
};

/// Response DTO for a `ForgejoRunner` CR, including live status fields for
/// polling in the UI.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ForgejoRunnerResponse {
    /// Names of the egress allow-lists attached to this runner.
    pub allowlists: Vec<String>,

    /// Extra egress FQDNs as stored on the CR, including the platform registry
    /// host the console injects at creation.
    pub extra_egress_fqdns: Vec<String>,

    pub flavor: RunnerFlavorDto,

    /// `metadata.generation` of the CR; compare with
    /// `status.egress_observed_generation` to detect a pending network change.
    pub generation: Option<i64>,

    /// Owning harbor UUID (from `spec.harbor_id`).
    pub harbor_id: uuid::Uuid,

    /// Runner registration labels (from `spec.labels`).
    pub labels: Option<Vec<String>>,

    /// CR `metadata.name`.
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
        allowlists: Vec<String>,
        extra_egress_fqdns: Vec<String>,
        flavor: impl Into<RunnerFlavorDto>,
        harbor_id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        replicas: i32,
        resources: RunnerResourcesDto,
        status: ForgejoRunnerStatusResponse,
    ) -> Self {
        Self {
            allowlists,
            extra_egress_fqdns,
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
        let field_0 = fields.required("allowlists")?;
        let field_1 = fields.required("extra_egress_fqdns")?;
        let field_2 = fields.required("flavor")?;
        let field_3 = fields.optional("generation")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.optional("labels")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("organization_id")?;
        let field_8 = fields.optional("registry_host")?;
        let field_9 = fields.required("replicas")?;
        let field_10 = fields.required("resources")?;
        let field_11 = fields.optional("runner_image")?;
        let field_12 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowlists: field_0,
            extra_egress_fqdns: field_1,
            flavor: field_2,
            generation: field_3,
            harbor_id: field_4,
            labels: field_5,
            name: field_6,
            organization_id: field_7,
            registry_host: field_8,
            replicas: field_9,
            resources: field_10,
            runner_image: field_11,
            status: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForgejoRunnerResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allowlists", &self.allowlists)?;
        out.put("extra_egress_fqdns", &self.extra_egress_fqdns)?;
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
