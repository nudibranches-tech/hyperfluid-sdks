// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct ArgocdSyncRequest {
    /// Delete the resources Git no longer has.
    pub prune: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdSyncRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            prune: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `prune`.
    #[must_use]
    pub fn prune(mut self, prune: impl Into<bool>) -> Self {
        self.prune = Some(prune.into());
        self
    }
}

impl crate::models::codec::Decode for ArgocdSyncRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("prune")?;
        let rest = fields.rest()?;
        Ok(Self {
            prune: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdSyncRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "prune", &self.prune)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdSyncRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdSyncRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
