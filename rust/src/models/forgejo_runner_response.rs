// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    forgejo_runner_status_response::ForgejoRunnerStatusResponse,
    runner_flavor_dto::RunnerFlavorDto, runner_resources_dto::RunnerResourcesDto,
};

/// Response DTO for a `ForgejoRunner` CR, including live status fields for
/// polling in the UI.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub generation: Option<i64>,

    /// Owning harbor UUID (from `spec.harbor_id`).
    pub harbor_id: uuid::Uuid,

    /// Runner registration labels (from `spec.labels`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub labels: Option<Vec<String>>,

    /// CR `metadata.name`.
    pub name: String,

    /// Owning organization UUID (from `spec.organization_id`).
    pub organization_id: uuid::Uuid,

    /// Platform OCI registry host CI jobs push to (from `spec.registry_host`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub registry_host: Option<String>,

    /// Configured replica count (from `spec.replicas`).
    pub replicas: i32,

    pub resources: RunnerResourcesDto,

    /// Runner container image (from `spec.runner_image`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub runner_image: Option<String>,

    pub status: ForgejoRunnerStatusResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForgejoRunnerResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allowlists: Vec<String>,
        extra_egress_fqdns: Vec<String>,
        flavor: RunnerFlavorDto,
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
            flavor,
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
