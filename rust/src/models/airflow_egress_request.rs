// this file is @generated
use super::{
    airflow_egress_host_request::AirflowEgressHostRequest,
    airflow_in_cluster_link_request::AirflowInClusterLinkRequest,
};

/// Egress an environment's task pods are granted **on top of** the fixed
/// platform baseline (Execution API, object store, Bifrost, DNS). The baseline
/// is not editable and never appears here.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AirflowEgressRequest {
    /// Names of the harbor's egress allow-lists to attach — the same named
    /// lists dev workstations and CI runners attach, managed on the harbor's
    /// allow-lists screen. At most `MAX_ALLOWLISTS_PER_WORKLOAD`.
    pub allowlists: Option<Vec<String>>,

    /// Public FQDNs task pods may reach on 443 (`example.com`,
    /// `*.example.org`). No IP literals, no bare wildcards; at most
    /// `MAX_ALLOWLIST_FQDNS` entries.
    pub fqdns: Option<Vec<String>>,

    /// Public hosts task pods may reach on explicit TCP ports (1 to 5 per
    /// host, at most `MAX_EGRESS_HOSTS` hosts). Each entry is refused with
    /// `400 egress host refused: `` when its host is not public, names a
    /// cluster service or a wildcard-IP DNS service, or a port is one of the
    /// abuse ports 25, 23, 135-139, 445, 3389 (the message names the port and
    /// why).
    ///
    /// On a `PATCH`, **absent keeps** the environment's current entries (a
    /// client that predates the field never clears them) and `[]` clears them.
    /// On a create, absent means none.
    pub hosts: Option<Vec<AirflowEgressHostRequest>>,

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
            fqdns: None,
            hosts: None,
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

    /// Sets `fqdns`.
    #[must_use]
    pub fn fqdns(mut self, fqdns: impl Into<Vec<String>>) -> Self {
        self.fqdns = Some(fqdns.into());
        self
    }

    /// Sets `hosts`.
    #[must_use]
    pub fn hosts(mut self, hosts: impl Into<Vec<AirflowEgressHostRequest>>) -> Self {
        self.hosts = Some(hosts.into());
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
        let field_1 = fields.optional("fqdns")?;
        let field_2 = fields.optional("hosts")?;
        let field_3 = fields.optional("in_cluster")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowlists: field_0,
            fqdns: field_1,
            hosts: field_2,
            in_cluster: field_3,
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
        crate::models::codec::put_some(out, "fqdns", &self.fqdns)?;
        crate::models::codec::put_some(out, "hosts", &self.hosts)?;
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
