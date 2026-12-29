// this file is @generated
use super::{environment_map_node::EnvironmentMapNode, service_link_response::ServiceLinkResponse};

/// The whole environment map for a harbor: nodes (services) + edges (links),
/// built from a single SQL query. Only the services the caller may read are
/// listed, and only the links with an end among them.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EnvironmentMapResponse {
    pub links: Vec<ServiceLinkResponse>,

    pub services: Vec<EnvironmentMapNode>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for EnvironmentMapResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("links")?;
        let field_1 = fields.required("services")?;
        let rest = fields.rest()?;
        Ok(Self {
            links: field_0,
            services: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnvironmentMapResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("links", &self.links)?;
        out.put("services", &self.services)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnvironmentMapResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnvironmentMapResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
