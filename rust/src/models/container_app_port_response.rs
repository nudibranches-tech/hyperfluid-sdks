// this file is @generated
use super::{app_protocol::AppProtocol, port_protocol::PortProtocol};

/// One port the container listens on, as returned to the UI.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppPortResponse {
    pub app_protocol: Option<AppProtocol>,

    pub container_port: i32,

    /// `null` for an app still on the deprecated single-`port` form, which
    /// carries no name to report.
    pub name: Option<String>,

    /// Whether public routes and the default health probe target this port.
    pub primary: bool,

    pub protocol: PortProtocol,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppPortResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(container_port: i32, primary: bool, protocol: impl Into<PortProtocol>) -> Self {
        Self {
            app_protocol: None,
            container_port,
            name: None,
            primary,
            protocol: protocol.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppPortResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("app_protocol")?;
        let field_1 = fields.required("container_port")?;
        let field_2 = fields.optional("name")?;
        let field_3 = fields.required("primary")?;
        let field_4 = fields.required("protocol")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_protocol: field_0,
            container_port: field_1,
            name: field_2,
            primary: field_3,
            protocol: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppPortResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "app_protocol", &self.app_protocol)?;
        out.put("container_port", &self.container_port)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("primary", &self.primary)?;
        out.put("protocol", &self.protocol)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppPortResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppPortResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
