// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CommitResponse {
    pub sha: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CommitResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(sha: impl Into<String>) -> Self {
        Self {
            sha: sha.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CommitResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("sha")?;
        let rest = fields.rest()?;
        Ok(Self {
            sha: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CommitResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("sha", &self.sha)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CommitResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CommitResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
