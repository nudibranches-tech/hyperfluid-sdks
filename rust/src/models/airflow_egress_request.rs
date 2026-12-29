// this file is @generated
use super::airflow_in_cluster_link_request::AirflowInClusterLinkRequest;

/// Egress an environment's task pods are granted **on top of** the fixed
/// platform baseline (Execution API, object store, Bifrost, DNS). The baseline
/// is not editable and never appears here. No host is named: what task pods
/// reach outside the cluster is the items of the attached egress lists.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AirflowEgressRequest {
    /// Names of the environment's egress lists to attach — the same lists
    /// every other workload of the environment attaches.
    pub allowlists: Option<Vec<String>>,

    /// Same-Harbor services task pods may reach (by kind + name).
    pub in_cluster: Option<Vec<AirflowInClusterLinkRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowEgressRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowlists: None,
            in_cluster: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowlists`.
    #[must_use]
    pub fn allowlists(mut self, allowlists: impl Into<Vec<String>>) -> Self {
        self.allowlists = Some(allowlists.into());
        self
    }

    /// Sets `in_cluster`.
    #[must_use]
    pub fn in_cluster(mut self, in_cluster: impl Into<Vec<AirflowInClusterLinkRequest>>) -> Self {
        self.in_cluster = Some(in_cluster.into());
        self
    }
}

impl crate::models::codec::Decode for AirflowEgressRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allowlists")?;
        let field_1 = fields.optional("in_cluster")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowlists: field_0,
            in_cluster: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowEgressRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowlists", &self.allowlists)?;
        crate::models::codec::put_some(out, "in_cluster", &self.in_cluster)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowEgressRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowEgressRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
