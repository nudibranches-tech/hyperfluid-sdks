// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_overview_response::ResourceOverviewResponse;

/// Per-service resource overview for an organization's home page.
///
/// One indexed `COUNT(*)` (plus the distinct harbor slugs) per service in a
/// single query, plus a K8s list for model servings (no DB table), so the home
/// page loads its deployed-services grid in one request. Each card links into a
/// harbor that actually holds the resource (see [`ResourceOverviewResponse`]).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrganizationOverviewResponse {
    pub ai_agents: ResourceOverviewResponse,

    pub app_instances: ResourceOverviewResponse,

    pub catalogs: ResourceOverviewResponse,

    pub container_apps: ResourceOverviewResponse,

    pub dagster: ResourceOverviewResponse,

    pub dashboards: ResourceOverviewResponse,

    pub databases: ResourceOverviewResponse,

    pub dev_workstations: ResourceOverviewResponse,

    pub key_value_caches: ResourceOverviewResponse,

    pub message_queues: ResourceOverviewResponse,

    pub model_servings: ResourceOverviewResponse,

    pub nextflow: ResourceOverviewResponse,

    pub pipelines: ResourceOverviewResponse,

    pub registry_projects: ResourceOverviewResponse,

    pub sql_clusters: ResourceOverviewResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationOverviewResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ai_agents: ResourceOverviewResponse,
        app_instances: ResourceOverviewResponse,
        catalogs: ResourceOverviewResponse,
        container_apps: ResourceOverviewResponse,
        dagster: ResourceOverviewResponse,
        dashboards: ResourceOverviewResponse,
        databases: ResourceOverviewResponse,
        dev_workstations: ResourceOverviewResponse,
        key_value_caches: ResourceOverviewResponse,
        message_queues: ResourceOverviewResponse,
        model_servings: ResourceOverviewResponse,
        nextflow: ResourceOverviewResponse,
        pipelines: ResourceOverviewResponse,
        registry_projects: ResourceOverviewResponse,
        sql_clusters: ResourceOverviewResponse,
    ) -> Self {
        Self {
            ai_agents,
            app_instances,
            catalogs,
            container_apps,
            dagster,
            dashboards,
            databases,
            dev_workstations,
            key_value_caches,
            message_queues,
            model_servings,
            nextflow,
            pipelines,
            registry_projects,
            sql_clusters,
            extra: serde_json::Map::new(),
        }
    }
}
