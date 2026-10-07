// this file is @generated
use serde::{Deserialize, Serialize};

use super::{environment_map_node::EnvironmentMapNode, service_link_response::ServiceLinkResponse};

/// The whole environment map for a harbor: nodes (services) + edges (links),
/// built from a single SQL query.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct EnvironmentMapResponse {
    pub links: Vec<ServiceLinkResponse>,

    pub services: Vec<EnvironmentMapNode>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnvironmentMapResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(links: Vec<ServiceLinkResponse>, services: Vec<EnvironmentMapNode>) -> Self {
        Self {
            links,
            services,
            extra: serde_json::Map::new(),
        }
    }
}
