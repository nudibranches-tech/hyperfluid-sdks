// this file is @generated
use super::{app_protocol::AppProtocol, port_protocol::PortProtocol};

/// One port the container listens on.
#[derive(Clone, Debug, PartialEq)]
pub struct ContainerAppPortInput {
    pub app_protocol: Option<Option<AppProtocol>>,

    /// Port the container listens on.
    pub container_port: i32,

    /// Name of the port, unique within the app, e.g. `http` or `metrics`.
    /// DNS-1123 label, at most 15 characters (a Kubernetes `ServicePort.name`).
    pub name: String,

    /// Marks the port that public routes and the default health probe target.
    /// Optional when the app declares a single port with an `app_protocol`.
    pub primary: Option<bool>,

    pub protocol: Option<PortProtocol>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppPortInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(container_port: i32, name: impl Into<String>) -> Self {
        Self {
            app_protocol: None,
            container_port,
            name: name.into(),
            primary: None,
            protocol: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `app_protocol`.
    #[must_use]
    pub fn app_protocol(mut self, app_protocol: impl Into<AppProtocol>) -> Self {
        self.app_protocol = Some(Some(app_protocol.into()));
        self
    }

    /// Sends `app_protocol` as `null`, clearing it.
    #[must_use]
    pub fn clear_app_protocol(mut self) -> Self {
        self.app_protocol = Some(None);
        self
    }

    /// Sets `primary`.
    #[must_use]
    pub fn primary(mut self, primary: impl Into<bool>) -> Self {
        self.primary = Some(primary.into());
        self
    }

    /// Sets `protocol`.
    #[must_use]
    pub fn protocol(mut self, protocol: impl Into<PortProtocol>) -> Self {
        self.protocol = Some(protocol.into());
        self
    }
}

impl crate::models::codec::Decode for ContainerAppPortInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("app_protocol")?;
        let field_1 = fields.required("container_port")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.optional("primary")?;
        let field_4 = fields.optional("protocol")?;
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

impl crate::models::codec::Encode for ContainerAppPortInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "app_protocol", &self.app_protocol)?;
        out.put("container_port", &self.container_port)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "primary", &self.primary)?;
        crate::models::codec::put_some(out, "protocol", &self.protocol)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppPortInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppPortInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
