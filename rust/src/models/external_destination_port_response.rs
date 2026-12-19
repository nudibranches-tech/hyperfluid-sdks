// this file is @generated

/// One port a destination is reachable on.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExternalDestinationPortResponse {
    pub port: i32,

    /// Always `TCP`.
    pub protocol: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExternalDestinationPortResponse {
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

impl crate::models::codec::Decode for ExternalDestinationPortResponse {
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

impl crate::models::codec::Encode for ExternalDestinationPortResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("port", &self.port)?;
        out.put("protocol", &self.protocol)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExternalDestinationPortResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExternalDestinationPortResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
