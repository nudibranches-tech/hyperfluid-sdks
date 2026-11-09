// this file is @generated
use super::resource_spec::ResourceSpec;

/// Resource requests and limits for the container.
///
/// `limits.cpu` is intentionally omitted from most defaults: an unset CPU limit
/// avoids CPU throttling (the kernel CFS scheduler throttles containers that
/// hit their quota even when the node has spare capacity). Set it only when you
/// need hard isolation guarantees.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ResourceRequirementsSpec {
    pub limits: Option<ResourceSpec>,

    pub requests: Option<ResourceSpec>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceRequirementsSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limits: None,
            requests: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `limits`.
    #[must_use]
    pub fn limits(mut self, limits: impl Into<ResourceSpec>) -> Self {
        self.limits = Some(limits.into());
        self
    }

    /// Sets `requests`.
    #[must_use]
    pub fn requests(mut self, requests: impl Into<ResourceSpec>) -> Self {
        self.requests = Some(requests.into());
        self
    }
}

impl crate::models::codec::Decode for ResourceRequirementsSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("limits")?;
        let field_1 = fields.optional("requests")?;
        let rest = fields.rest()?;
        Ok(Self {
            limits: field_0,
            requests: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceRequirementsSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "limits", &self.limits)?;
        crate::models::codec::put_some(out, "requests", &self.requests)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceRequirementsSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceRequirementsSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
