// this file is @generated

/// Asks Argo CD to compare the application with Git.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ArgocdRefreshRequest {
    /// Drop Argo CD's caches for the application first.
    pub hard: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdRefreshRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            hard: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `hard`.
    #[must_use]
    pub fn hard(mut self, hard: impl Into<bool>) -> Self {
        self.hard = Some(hard.into());
        self
    }
}

impl crate::models::codec::Decode for ArgocdRefreshRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("hard")?;
        let rest = fields.rest()?;
        Ok(Self {
            hard: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdRefreshRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "hard", &self.hard)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdRefreshRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdRefreshRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
