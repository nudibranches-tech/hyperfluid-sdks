// this file is @generated
use super::manifest_result::ManifestResult;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApplyManifestsResponse {
    pub results: Vec<ManifestResult>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApplyManifestsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(results: Vec<ManifestResult>) -> Self {
        Self {
            results,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApplyManifestsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("results")?;
        let rest = fields.rest()?;
        Ok(Self {
            results: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApplyManifestsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("results", &self.results)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApplyManifestsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApplyManifestsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
