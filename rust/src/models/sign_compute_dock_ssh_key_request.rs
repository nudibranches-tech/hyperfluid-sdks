// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct SignComputeDockSshKeyRequest {
    /// The caller's SSH **public** key in OpenSSH authorized-keys format
    /// (e.g. `ssh-ed25519 AAAA... user@host`). Never a private key.
    pub public_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignComputeDockSshKeyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(public_key: impl Into<String>) -> Self {
        Self {
            public_key: public_key.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SignComputeDockSshKeyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("public_key")?;
        let rest = fields.rest()?;
        Ok(Self {
            public_key: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignComputeDockSshKeyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("public_key", &self.public_key)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignComputeDockSshKeyRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignComputeDockSshKeyRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
