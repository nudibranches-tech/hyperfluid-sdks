// this file is @generated
use serde::{Deserialize, Serialize};

use super::service_link_kind::ServiceLinkKind;

/// One service node in the environment map — a linkable resource of a known
/// kind.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct EnvironmentMapNode {
    /// Whether the service has an internet-facing endpoint (public ingress /
    /// external endpoint), so the map can flag it.
    pub exposed: bool,

    /// The resource's console id, so the UI can deep-link to its detail page.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<uuid::Uuid>,

    pub kind: ServiceLinkKind,

    /// The resource's slug (matches the operator's pod selector).
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnvironmentMapNode {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(exposed: bool, kind: ServiceLinkKind, name: impl Into<String>) -> Self {
        Self {
            exposed,
            id: None,
            kind,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
