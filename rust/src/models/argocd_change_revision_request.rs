// this file is @generated

/// Points an application at another branch, tag or version.
#[derive(Clone, Debug, PartialEq)]
pub struct ArgocdChangeRevisionRequest {
    /// A plain name: at most 255 of `A-Za-z0-9._/+@-`, no `..`, `refs/` only
    /// as `refs/heads/` or `refs/tags/`.
    pub revision: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdChangeRevisionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(revision: impl Into<String>) -> Self {
        Self {
            revision: revision.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdChangeRevisionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            revision: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdChangeRevisionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdChangeRevisionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdChangeRevisionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
