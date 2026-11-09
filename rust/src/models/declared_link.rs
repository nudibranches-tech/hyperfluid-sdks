// this file is @generated
use super::{service_link_port::ServiceLinkPort, workload_kind::WorkloadKind};

/// A ServiceLink edge, as surfaced on a workload's declared network view.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeclaredLink {
    pub name: String,

    pub peer_kind: WorkloadKind,

    pub peer_name: String,

    pub ports: Vec<ServiceLinkPort>,

    pub ready: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeclaredLink {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        peer_kind: impl Into<WorkloadKind>,
        peer_name: impl Into<String>,
        ports: Vec<ServiceLinkPort>,
        ready: bool,
    ) -> Self {
        Self {
            name: name.into(),
            peer_kind: peer_kind.into(),
            peer_name: peer_name.into(),
            ports,
            ready,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeclaredLink {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("peer_kind")?;
        let field_2 = fields.required("peer_name")?;
        let field_3 = fields.required("ports")?;
        let field_4 = fields.required("ready")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            peer_kind: field_1,
            peer_name: field_2,
            ports: field_3,
            ready: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeclaredLink {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("peer_kind", &self.peer_kind)?;
        out.put("peer_name", &self.peer_name)?;
        out.put("ports", &self.ports)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeclaredLink {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeclaredLink {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
