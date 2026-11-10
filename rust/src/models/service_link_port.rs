// this file is @generated

/// A `(port, protocol)` pair a link opens on its target. `protocol` is the L4
/// protocol spelled as Kubernetes does — `TCP`, `UDP`, or `SCTP`.
#[derive(Clone, Debug, PartialEq)]
pub struct ServiceLinkPort {
    pub port: i32,

    pub protocol: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceLinkPort {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(port: i32, protocol: impl Into<String>) -> Self {
        Self {
            port,
            protocol: protocol.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceLinkPort {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("port")?;
        let field_1 = fields.required("protocol")?;
        let rest = fields.rest()?;
        Ok(Self {
            port: field_0,
            protocol: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceLinkPort {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("port", &self.port)?;
        out.put("protocol", &self.protocol)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceLinkPort {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceLinkPort {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
