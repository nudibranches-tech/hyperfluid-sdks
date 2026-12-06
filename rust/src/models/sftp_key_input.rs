// this file is @generated

/// Unknown fields are refused: a misspelt field must not be dropped silently.
#[derive(Clone, Debug, PartialEq)]
pub struct SftpKeyInput {
    /// Shown in the list; the key's own comment when absent.
    pub label: Option<Option<String>>,

    /// One OpenSSH public key line, `ssh-ed25519` or `ecdsa-sha2-nistp256`.
    pub public_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpKeyInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(public_key: impl Into<String>) -> Self {
        Self {
            label: None,
            public_key: public_key.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `label`.
    #[must_use]
    pub fn label(mut self, label: impl Into<String>) -> Self {
        self.label = Some(Some(label.into()));
        self
    }

    /// Sends `label` as `null`, clearing it.
    #[must_use]
    pub fn clear_label(mut self) -> Self {
        self.label = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SftpKeyInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("label")?;
        let field_1 = fields.required("public_key")?;
        let rest = fields.rest()?;
        Ok(Self {
            label: field_0,
            public_key: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpKeyInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "label", &self.label)?;
        out.put("public_key", &self.public_key)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpKeyInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpKeyInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
