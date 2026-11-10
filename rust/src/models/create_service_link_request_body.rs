// this file is @generated
use super::{service_link_port::ServiceLinkPort, service_ref::ServiceRef};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateServiceLinkRequestBody {
    pub consumer: ServiceRef,

    pub target: ServiceRef,

    /// Specific target ports to open. Empty ⇒ the operator resolves the default
    /// (a ContainerApp's primary port, or a fixed-port kind's known port).
    pub target_ports: Option<Vec<ServiceLinkPort>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateServiceLinkRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(consumer: ServiceRef, target: ServiceRef) -> Self {
        Self {
            consumer,
            target,
            target_ports: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `target_ports`.
    #[must_use]
    pub fn target_ports(mut self, target_ports: impl Into<Vec<ServiceLinkPort>>) -> Self {
        self.target_ports = Some(target_ports.into());
        self
    }
}

impl crate::models::codec::Decode for CreateServiceLinkRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("consumer")?;
        let field_1 = fields.required("target")?;
        let field_2 = fields.optional("target_ports")?;
        let rest = fields.rest()?;
        Ok(Self {
            consumer: field_0,
            target: field_1,
            target_ports: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateServiceLinkRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("consumer", &self.consumer)?;
        out.put("target", &self.target)?;
        crate::models::codec::put_some(out, "target_ports", &self.target_ports)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateServiceLinkRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateServiceLinkRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
