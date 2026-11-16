// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct RefreshWorkstationScmCredentialRequest {
    /// Mint a new Forgejo token instead of re-applying the stored one. Minted
    /// credentials only; the previous token stays valid (#3603).
    pub remint: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RefreshWorkstationScmCredentialRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            remint: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `remint`.
    #[must_use]
    pub fn remint(mut self, remint: impl Into<bool>) -> Self {
        self.remint = Some(remint.into());
        self
    }
}

impl crate::models::codec::Decode for RefreshWorkstationScmCredentialRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("remint")?;
        let rest = fields.rest()?;
        Ok(Self {
            remint: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RefreshWorkstationScmCredentialRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "remint", &self.remint)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RefreshWorkstationScmCredentialRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RefreshWorkstationScmCredentialRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
