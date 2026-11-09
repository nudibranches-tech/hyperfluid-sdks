// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct DiscardRequest {
    /// Repo-relative path to revert (`git checkout -- <path>`).
    pub path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DiscardRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(path: impl Into<String>) -> Self {
        Self {
            path: path.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DiscardRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("path")?;
        let rest = fields.rest()?;
        Ok(Self {
            path: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DiscardRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("path", &self.path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DiscardRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DiscardRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
