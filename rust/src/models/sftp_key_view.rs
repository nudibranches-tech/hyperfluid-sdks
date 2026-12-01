// this file is @generated

/// One authorized public key.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpKeyView {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// `SHA256:…`, what `ssh-keygen -lf` prints and what s0 matches.
    pub fingerprint: String,

    pub id: uuid::Uuid,

    /// `ssh-ed25519` or `ecdsa-sha2-nistp256`.
    pub key_type: String,

    pub label: Option<String>,

    /// The OpenSSH public key text.
    pub public_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpKeyView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        fingerprint: impl Into<String>,
        id: uuid::Uuid,
        key_type: impl Into<String>,
        public_key: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            fingerprint: fingerprint.into(),
            id,
            key_type: key_type.into(),
            label: None,
            public_key: public_key.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpKeyView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("fingerprint")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("key_type")?;
        let field_4 = fields.optional("label")?;
        let field_5 = fields.required("public_key")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            fingerprint: field_1,
            id: field_2,
            key_type: field_3,
            label: field_4,
            public_key: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpKeyView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("fingerprint", &self.fingerprint)?;
        out.put("id", &self.id)?;
        out.put("key_type", &self.key_type)?;
        crate::models::codec::put_some(out, "label", &self.label)?;
        out.put("public_key", &self.public_key)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpKeyView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpKeyView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
