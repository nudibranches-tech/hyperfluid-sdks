// this file is @generated
use super::{harbor_ref::HarborRef, service_link_port::ServiceLinkPort, service_ref::ServiceRef};

/// A service link as surfaced to the console UI. Built directly from the CRD —
/// there is no database row (links are pure custom resources).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceLinkResponse {
    pub consumer: ServiceRef,

    pub harbor: HarborRef,

    /// The CRD object name (also the link's identifier within a harbor).
    pub name: String,

    /// The `(port, protocol)` pairs the operator opened for this link; empty
    /// until it has reconciled.
    pub ports: Vec<ServiceLinkPort>,

    /// Aggregate readiness from the CRD status conditions.
    pub ready: bool,

    pub target: ServiceRef,

    /// The virtual machine ports the link was created to open, by name. Set on
    /// the create response only: the list and the environment map are served
    /// from the read model, which projects the resolved `ports` below and not
    /// the request.
    pub target_port_names: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceLinkResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        consumer: ServiceRef,
        harbor: HarborRef,
        name: impl Into<String>,
        ports: Vec<ServiceLinkPort>,
        ready: bool,
        target: ServiceRef,
        target_port_names: Vec<String>,
    ) -> Self {
        Self {
            consumer,
            harbor,
            name: name.into(),
            ports,
            ready,
            target,
            target_port_names,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceLinkResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("consumer")?;
        let field_1 = fields.required("harbor")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("ports")?;
        let field_4 = fields.required("ready")?;
        let field_5 = fields.required("target")?;
        let field_6 = fields.required("target_port_names")?;
        let rest = fields.rest()?;
        Ok(Self {
            consumer: field_0,
            harbor: field_1,
            name: field_2,
            ports: field_3,
            ready: field_4,
            target: field_5,
            target_port_names: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceLinkResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("consumer", &self.consumer)?;
        out.put("harbor", &self.harbor)?;
        out.put("name", &self.name)?;
        out.put("ports", &self.ports)?;
        out.put("ready", &self.ready)?;
        out.put("target", &self.target)?;
        out.put("target_port_names", &self.target_port_names)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceLinkResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceLinkResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
