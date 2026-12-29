// this file is @generated
use super::egress_protocol_dto::EgressProtocolDto;

#[derive(Clone, Debug, PartialEq)]
pub struct EgressPortDto {
    pub end_port: Option<i32>,

    pub port: i32,

    pub protocol: EgressProtocolDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressPortDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(port: i32, protocol: impl Into<EgressProtocolDto>) -> Self {
        Self {
            end_port: None,
            port,
            protocol: protocol.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `end_port`.
    #[must_use]
    pub fn end_port(mut self, end_port: impl Into<i32>) -> Self {
        self.end_port = Some(end_port.into());
        self
    }
}

impl crate::models::codec::Decode for EgressPortDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("end_port")?;
        let field_1 = fields.required("port")?;
        let field_2 = fields.required("protocol")?;
        let rest = fields.rest()?;
        Ok(Self {
            end_port: field_0,
            port: field_1,
            protocol: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressPortDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "end_port", &self.end_port)?;
        out.put("port", &self.port)?;
        out.put("protocol", &self.protocol)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressPortDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressPortDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
