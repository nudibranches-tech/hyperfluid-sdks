// this file is @generated
use serde::{Deserialize, Serialize};

use super::{app_protocol::AppProtocol, port_protocol::PortProtocol};

/// One port the container listens on.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ContainerAppPortInput {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub app_protocol: Option<AppProtocol>,

    /// Port the container listens on.
    pub container_port: i32,

    /// Name of the port, unique within the app, e.g. `http` or `metrics`.
    /// DNS-1123 label, at most 15 characters (a Kubernetes `ServicePort.name`).
    pub name: String,

    /// Marks the port that public routes and the default health probe target.
    /// Optional when the app declares a single port with an `app_protocol`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub primary: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub protocol: Option<PortProtocol>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
        self.app_protocol = Some(app_protocol.into());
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
