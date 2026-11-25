// this file is @generated
use super::network_node_kind::NetworkNodeKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NetworkNode {
    /// External peers: the IP, the CIDR Cilium matched it to, and the DNS name
    /// it was seen resolving to.
    pub address: Option<String>,

    /// A peer of another organization, or one the caller may not see, drawn
    /// without identity.
    pub anonymous: bool,

    pub cidr: Option<String>,

    pub fqdn: Option<String>,

    pub harbor_id: Option<uuid::Uuid>,

    /// Stable within the response; the `source` and `destination` of the edges.
    pub id: String,

    pub kind: NetworkNodeKind,

    /// What to draw: the resource's name, the address (or DNS name) of an
    /// external peer, the component's name.
    pub label: String,

    /// The console id of the resource, for its detail page. `None` for a kind
    /// the console has no detail page for.
    pub resource_id: Option<uuid::Uuid>,

    /// The resource's kind, as the service links name it (`ContainerApp`,
    /// `ManagedPostgreSQL`, `HfVirtualMachine`…).
    pub resource_kind: Option<String>,

    pub resource_name: Option<String>,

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
            fqdn: None,
            harbor_id: None,
            id: id.into(),
            kind: kind.into(),
            label: label.into(),
            resource_id: None,
            resource_kind: None,
            resource_name: None,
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
        let field_3 = fields.optional("fqdn")?;
        let field_4 = fields.optional("harbor_id")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("kind")?;
        let field_7 = fields.required("label")?;
        let field_8 = fields.optional("resource_id")?;
        let field_9 = fields.optional("resource_kind")?;
        let field_10 = fields.optional("resource_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            address: field_0,
            anonymous: field_1,
            cidr: field_2,
            fqdn: field_3,
            harbor_id: field_4,
            id: field_5,
            kind: field_6,
            label: field_7,
            resource_id: field_8,
            resource_kind: field_9,
            resource_name: field_10,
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
        crate::models::codec::put_some(out, "fqdn", &self.fqdn)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("label", &self.label)?;
        crate::models::codec::put_some(out, "resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "resource_kind", &self.resource_kind)?;
        crate::models::codec::put_some(out, "resource_name", &self.resource_name)?;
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
