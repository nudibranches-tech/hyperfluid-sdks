// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct IssueTemporaryPasswordRequest {
    /// A random name the client gives this password, no secret: it tells it from
    /// another one of the same member, and gives up that one alone.
    pub password_id: uuid::Uuid,

    /// What PostgreSQL stores for the password, never the password:
    /// `SCRAM-SHA-256$<iterations>:<salt>$<StoredKey>:<ServerKey>`, with a salt
    /// of 16 bytes and 4096 to 100000 iterations.
    pub scram_verifier: String,

    /// How long it lasts. An hour when absent, or the organization's maximum
    /// when that is less.
    pub ttl_seconds: Option<Option<i64>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssueTemporaryPasswordRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(password_id: uuid::Uuid, scram_verifier: impl Into<String>) -> Self {
        Self {
            password_id,
            scram_verifier: scram_verifier.into(),
            ttl_seconds: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `ttl_seconds`.
    #[must_use]
    pub fn ttl_seconds(mut self, ttl_seconds: impl Into<i64>) -> Self {
        self.ttl_seconds = Some(Some(ttl_seconds.into()));
        self
    }

    /// Sends `ttl_seconds` as `null`, clearing it.
    #[must_use]
    pub fn clear_ttl_seconds(mut self) -> Self {
        self.ttl_seconds = Some(None);
        self
    }
}

impl crate::models::codec::Decode for IssueTemporaryPasswordRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("password_id")?;
        let field_1 = fields.required("scram_verifier")?;
        let field_2 = fields.nullable("ttl_seconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            password_id: field_0,
            scram_verifier: field_1,
            ttl_seconds: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IssueTemporaryPasswordRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("password_id", &self.password_id)?;
        out.put("scram_verifier", &self.scram_verifier)?;
        crate::models::codec::put_some(out, "ttl_seconds", &self.ttl_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IssueTemporaryPasswordRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IssueTemporaryPasswordRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
