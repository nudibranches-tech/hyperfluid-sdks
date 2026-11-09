// this file is @generated
use super::context_provider_response::ContextProviderResponse;

/// Response for list of context providers.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListContextProvidersResponse {
    pub providers: Vec<ContextProviderResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListContextProvidersResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(providers: Vec<ContextProviderResponse>) -> Self {
        Self {
            providers,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListContextProvidersResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("providers")?;
        let rest = fields.rest()?;
        Ok(Self {
            providers: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListContextProvidersResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("providers", &self.providers)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListContextProvidersResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListContextProvidersResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
