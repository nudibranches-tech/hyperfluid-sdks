// this file is @generated
use super::{
    rabbit_mq_plugin::RabbitMqPlugin, resource_requirements_spec::ResourceRequirementsSpec,
    workload_egress::WorkloadEgress, workload_egress_status::WorkloadEgressStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HfRabbitMqCrdSpecResponse {
    pub egress: Option<WorkloadEgress>,

    pub egress_status: Option<WorkloadEgressStatus>,

    /// The image the broker runs: the platform's image, or the pinned `spec.image` until the broker
    /// has started. Absent before that when no image is pinned.
    pub image: Option<String>,

    pub plugins: Vec<RabbitMqPlugin>,

    /// Nodes that are ready.
    pub ready_replicas: Option<i32>,

    /// Pinned node count; absent when the broker tracks the platform default.
    pub replicas: Option<i32>,

    pub resources: Option<ResourceRequirementsSpec>,

    /// Pinned volume size; absent when the broker tracks the platform default.
    pub storage: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfRabbitMqCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(plugins: Vec<RabbitMqPlugin>) -> Self {
        Self {
            egress: None,
            egress_status: None,
            image: None,
            plugins,
            ready_replicas: None,
            replicas: None,
            resources: None,
            storage: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HfRabbitMqCrdSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("egress")?;
        let field_1 = fields.optional("egress_status")?;
        let field_2 = fields.optional("image")?;
        let field_3 = fields.required("plugins")?;
        let field_4 = fields.optional("ready_replicas")?;
        let field_5 = fields.optional("replicas")?;
        let field_6 = fields.optional("resources")?;
        let field_7 = fields.optional("storage")?;
        let rest = fields.rest()?;
        Ok(Self {
            egress: field_0,
            egress_status: field_1,
            image: field_2,
            plugins: field_3,
            ready_replicas: field_4,
            replicas: field_5,
            resources: field_6,
            storage: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HfRabbitMqCrdSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "egress_status", &self.egress_status)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        out.put("plugins", &self.plugins)?;
        crate::models::codec::put_some(out, "ready_replicas", &self.ready_replicas)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::put_some(out, "resources", &self.resources)?;
        crate::models::codec::put_some(out, "storage", &self.storage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HfRabbitMqCrdSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HfRabbitMqCrdSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
