// this file is @generated

/// "Delete previous versions", optionally keeping the newest ones.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct NoncurrentVersionExpirationInput {
    pub newer_noncurrent_versions: Option<i32>,

    pub noncurrent_days: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NoncurrentVersionExpirationInput {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            newer_noncurrent_versions: None,
            noncurrent_days: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `newer_noncurrent_versions`.
    #[must_use]
    pub fn newer_noncurrent_versions(mut self, newer_noncurrent_versions: impl Into<i32>) -> Self {
        self.newer_noncurrent_versions = Some(newer_noncurrent_versions.into());
        self
    }

    /// Sets `noncurrent_days`.
    #[must_use]
    pub fn noncurrent_days(mut self, noncurrent_days: impl Into<i32>) -> Self {
        self.noncurrent_days = Some(noncurrent_days.into());
        self
    }
}

impl crate::models::codec::Decode for NoncurrentVersionExpirationInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("newer_noncurrent_versions")?;
        let field_1 = fields.optional("noncurrent_days")?;
        let rest = fields.rest()?;
        Ok(Self {
            newer_noncurrent_versions: field_0,
            noncurrent_days: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NoncurrentVersionExpirationInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "newer_noncurrent_versions",
            &self.newer_noncurrent_versions,
        )?;
        crate::models::codec::put_some(out, "noncurrent_days", &self.noncurrent_days)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NoncurrentVersionExpirationInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NoncurrentVersionExpirationInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
