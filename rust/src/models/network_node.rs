// this file is @generated
use super::{network_node_kind::NetworkNodeKind, platform_role::PlatformRole};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NetworkNode {
    /// External peers: the IP, the CIDR the network policy matched it to, and the DNS name it was
    /// seen resolving to.
    pub address: Option<String>,

    /// A peer of another organization, or one the caller may not see, drawn
    /// without identity.
    pub anonymous: bool,

    pub cidr: Option<String>,

    /// Platform nodes only: a stable key of the component (`metrics_scraper`,
    /// `kubelet`…), for translation. Unknown values are possible in later
    /// releases: fall back to `display_name`.
    pub component: Option<String>,

    /// Platform nodes only: an English human name ("Metrics scraper"), for
    /// clients without i18n.
    pub display_name: Option<String>,

    /// Resource nodes only: the resource has an internet-facing endpoint.
    pub exposed: Option<bool>,

    pub fqdn: Option<String>,

    pub harbor_id: Option<uuid::Uuid>,

    /// Stable within the response; the `source` and `destination` of the edges.
    pub id: String,

    /// Platform nodes only: the raw identity as the lens subtitle shows it:
    /// `reserved:host`, `<namespace>/<workload>`, `<namespace>/<Kind>/<name>`.
    pub identity: Option<String>,

    pub kind: NetworkNodeKind,

    /// What to draw: the resource's name, the address (or DNS name) of an
    /// external peer, the component's name.
    pub label: String,

    /// Platform nodes only: the distinct raw pod identities folded into this
    /// node; absent when there is one. Counts pods seen in the window, not live
    /// replicas, and only rows stored under a pod name (before the write-time
    /// normalisation): a row stored under its workload counts no pod.
    pub replicas: Option<i32>,

    /// The console id of the resource, for its detail page. Absent for a kind
    /// the console has no detail page for.
    pub resource_id: Option<uuid::Uuid>,

    /// The resource's kind, as the service links name it (`ContainerApp`,
    /// `ManagedPostgreSQL`, `HfVirtualMachine`…).
    pub resource_kind: Option<String>,

    pub resource_name: Option<String>,

    pub role: Option<PlatformRole>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NetworkNode {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        anonymous: bool,
        id: impl Into<String>,
        kind: impl Into<NetworkNodeKind>,
        label: impl Into<String>,
    ) -> Self {
        Self {
            address: None,
            anonymous,
            cidr: None,
            component: None,
            display_name: None,
            exposed: None,
            fqdn: None,
            harbor_id: None,
            id: id.into(),
            identity: None,
            kind: kind.into(),
            label: label.into(),
            replicas: None,
            resource_id: None,
            resource_kind: None,
            resource_name: None,
            role: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NetworkNode {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("address")?;
        let field_1 = fields.required("anonymous")?;
        let field_2 = fields.optional("cidr")?;
        let field_3 = fields.optional("component")?;
        let field_4 = fields.optional("display_name")?;
        let field_5 = fields.optional("exposed")?;
        let field_6 = fields.optional("fqdn")?;
        let field_7 = fields.optional("harbor_id")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.optional("identity")?;
        let field_10 = fields.required("kind")?;
        let field_11 = fields.required("label")?;
        let field_12 = fields.optional("replicas")?;
        let field_13 = fields.optional("resource_id")?;
        let field_14 = fields.optional("resource_kind")?;
        let field_15 = fields.optional("resource_name")?;
        let field_16 = fields.optional("role")?;
        let rest = fields.rest()?;
        Ok(Self {
            address: field_0,
            anonymous: field_1,
            cidr: field_2,
            component: field_3,
            display_name: field_4,
            exposed: field_5,
            fqdn: field_6,
            harbor_id: field_7,
            id: field_8,
            identity: field_9,
            kind: field_10,
            label: field_11,
            replicas: field_12,
            resource_id: field_13,
            resource_kind: field_14,
            resource_name: field_15,
            role: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NetworkNode {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "address", &self.address)?;
        out.put("anonymous", &self.anonymous)?;
        crate::models::codec::put_some(out, "cidr", &self.cidr)?;
        crate::models::codec::put_some(out, "component", &self.component)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "exposed", &self.exposed)?;
        crate::models::codec::put_some(out, "fqdn", &self.fqdn)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "identity", &self.identity)?;
        out.put("kind", &self.kind)?;
        out.put("label", &self.label)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::put_some(out, "resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "resource_kind", &self.resource_kind)?;
        crate::models::codec::put_some(out, "resource_name", &self.resource_name)?;
        crate::models::codec::put_some(out, "role", &self.role)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NetworkNode {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NetworkNode {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
