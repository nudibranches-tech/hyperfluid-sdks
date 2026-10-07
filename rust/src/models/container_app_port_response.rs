// this file is @generated
use serde::{Deserialize, Serialize};

use super::{app_protocol::AppProtocol, port_protocol::PortProtocol};

/// One port the container listens on, as returned to the UI.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppPortResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub app_protocol: Option<AppProtocol>,

    pub container_port: i32,

    /// `null` for an app still on the deprecated single-`port` form, which
    /// carries no name to report.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    /// Whether public routes and the default health probe target this port.
    pub primary: bool,

    pub protocol: PortProtocol,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppPortResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(container_port: i32, primary: bool, protocol: PortProtocol) -> Self {
        Self {
            app_protocol: None,
            container_port,
            name: None,
            primary,
            protocol,
            extra: serde_json::Map::new(),
        }
    }
}
