// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct ApplyManifestsRequest {
    /// Multi-document YAML, 1 MiB at most.
    pub documents: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApplyManifestsRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(documents: impl Into<String>) -> Self {
        Self {
            documents: documents.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApplyManifestsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("documents")?;
        let rest = fields.rest()?;
        Ok(Self {
            documents: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApplyManifestsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("documents", &self.documents)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApplyManifestsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApplyManifestsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
