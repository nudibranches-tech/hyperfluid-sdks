// this file is @generated
use super::{
    resource_requirements_spec::ResourceRequirementsSpec, workload_egress::WorkloadEgress,
    workload_egress_status::WorkloadEgressStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HfKeyValueCacheCrdSpecResponse {
    pub egress: Option<WorkloadEgress>,

    pub egress_status: Option<WorkloadEgressStatus>,

    pub image: String,

    pub maxmemory: Option<String>,

    pub maxmemory_policy: Option<String>,

    /// Whether port forwarding (`spec.portForward`) is on for this cache: principals holding
    /// `hf_key_value_cache:port_forward` on it can open a tunnel to its port. Tunnels open only
    /// while the platform's rules allow them too (`port_forward_allowed`). Absent reads as off.
    pub port_forward: Option<bool>,

    /// Whether the platform allows port forwarding for this cache's
    /// organization: the effective `key_value_caches_port_forward` security
    /// rule, which folds in the platform-wide `port_forward` rule and the
    /// availability. Off means a platform administrator must allow it before
    /// the owner's flag (`port_forward`) can take effect. Read-only, never
    /// accepted as input.
    pub port_forward_allowed: Option<bool>,

    pub resources: Option<ResourceRequirementsSpec>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfKeyValueCacheCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(image: impl Into<String>) -> Self {
        Self {
            egress: None,
            egress_status: None,
            image: image.into(),
            maxmemory: None,
            maxmemory_policy: None,
            port_forward: None,
            port_forward_allowed: None,
            resources: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HfKeyValueCacheCrdSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("egress")?;
        let field_1 = fields.optional("egress_status")?;
        let field_2 = fields.required("image")?;
        let field_3 = fields.optional("maxmemory")?;
        let field_4 = fields.optional("maxmemory_policy")?;
        let field_5 = fields.optional("port_forward")?;
        let field_6 = fields.optional("port_forward_allowed")?;
        let field_7 = fields.optional("resources")?;
        let rest = fields.rest()?;
        Ok(Self {
            egress: field_0,
            egress_status: field_1,
            image: field_2,
            maxmemory: field_3,
            maxmemory_policy: field_4,
            port_forward: field_5,
            port_forward_allowed: field_6,
            resources: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HfKeyValueCacheCrdSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "egress_status", &self.egress_status)?;
        out.put("image", &self.image)?;
        crate::models::codec::put_some(out, "maxmemory", &self.maxmemory)?;
        crate::models::codec::put_some(out, "maxmemory_policy", &self.maxmemory_policy)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "port_forward_allowed", &self.port_forward_allowed)?;
        crate::models::codec::put_some(out, "resources", &self.resources)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HfKeyValueCacheCrdSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HfKeyValueCacheCrdSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
