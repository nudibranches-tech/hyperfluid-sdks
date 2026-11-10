// this file is @generated
use super::resource_overview_response::ResourceOverviewResponse;

/// Per-service resource overview for an organization's home page.
///
/// One indexed `COUNT(*)` (plus the distinct harbor slugs) per service in a
/// single query, plus a K8s list for model servings (no DB table), so the home
/// page loads its deployed-services grid in one request. Each card links into a
/// harbor that actually holds the resource (see [`ResourceOverviewResponse`]).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrganizationOverviewResponse {
    pub ai_agents: ResourceOverviewResponse,

    pub app_instances: ResourceOverviewResponse,

    pub catalogs: ResourceOverviewResponse,

    pub container_apps: ResourceOverviewResponse,

    pub dashboards: ResourceOverviewResponse,

    pub databases: ResourceOverviewResponse,

    pub dev_workstations: ResourceOverviewResponse,

    pub key_value_caches: ResourceOverviewResponse,

    pub message_queues: ResourceOverviewResponse,

    pub model_servings: ResourceOverviewResponse,

    pub nextflow: ResourceOverviewResponse,

    pub pipelines: ResourceOverviewResponse,

    pub rabbitmqs: ResourceOverviewResponse,

    pub registry_projects: ResourceOverviewResponse,

    pub sql_clusters: ResourceOverviewResponse,

    /// Properties this version of the SDK does not know, sent back as received.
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
        dashboards: ResourceOverviewResponse,
        databases: ResourceOverviewResponse,
        dev_workstations: ResourceOverviewResponse,
        key_value_caches: ResourceOverviewResponse,
        message_queues: ResourceOverviewResponse,
        model_servings: ResourceOverviewResponse,
        nextflow: ResourceOverviewResponse,
        pipelines: ResourceOverviewResponse,
        rabbitmqs: ResourceOverviewResponse,
        registry_projects: ResourceOverviewResponse,
        sql_clusters: ResourceOverviewResponse,
    ) -> Self {
        Self {
            ai_agents,
            app_instances,
            catalogs,
            container_apps,
            dashboards,
            databases,
            dev_workstations,
            key_value_caches,
            message_queues,
            model_servings,
            nextflow,
            pipelines,
            rabbitmqs,
            registry_projects,
            sql_clusters,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrganizationOverviewResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ai_agents")?;
        let field_1 = fields.required("app_instances")?;
        let field_2 = fields.required("catalogs")?;
        let field_3 = fields.required("container_apps")?;
        let field_4 = fields.required("dashboards")?;
        let field_5 = fields.required("databases")?;
        let field_6 = fields.required("dev_workstations")?;
        let field_7 = fields.required("key_value_caches")?;
        let field_8 = fields.required("message_queues")?;
        let field_9 = fields.required("model_servings")?;
        let field_10 = fields.required("nextflow")?;
        let field_11 = fields.required("pipelines")?;
        let field_12 = fields.required("rabbitmqs")?;
        let field_13 = fields.required("registry_projects")?;
        let field_14 = fields.required("sql_clusters")?;
        let rest = fields.rest()?;
        Ok(Self {
            ai_agents: field_0,
            app_instances: field_1,
            catalogs: field_2,
            container_apps: field_3,
            dashboards: field_4,
            databases: field_5,
            dev_workstations: field_6,
            key_value_caches: field_7,
            message_queues: field_8,
            model_servings: field_9,
            nextflow: field_10,
            pipelines: field_11,
            rabbitmqs: field_12,
            registry_projects: field_13,
            sql_clusters: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationOverviewResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ai_agents", &self.ai_agents)?;
        out.put("app_instances", &self.app_instances)?;
        out.put("catalogs", &self.catalogs)?;
        out.put("container_apps", &self.container_apps)?;
        out.put("dashboards", &self.dashboards)?;
        out.put("databases", &self.databases)?;
        out.put("dev_workstations", &self.dev_workstations)?;
        out.put("key_value_caches", &self.key_value_caches)?;
        out.put("message_queues", &self.message_queues)?;
        out.put("model_servings", &self.model_servings)?;
        out.put("nextflow", &self.nextflow)?;
        out.put("pipelines", &self.pipelines)?;
        out.put("rabbitmqs", &self.rabbitmqs)?;
        out.put("registry_projects", &self.registry_projects)?;
        out.put("sql_clusters", &self.sql_clusters)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationOverviewResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationOverviewResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
