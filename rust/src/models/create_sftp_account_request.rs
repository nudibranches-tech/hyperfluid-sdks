// this file is @generated
use super::{sftp_access::SftpAccess, sftp_key_input::SftpKeyInput};

/// Unknown fields are refused: a misspelt `allowed_source_cidrs` would
/// otherwise create an unrestricted account.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateSftpAccountRequest {
    pub access: SftpAccess,

    /// Absent: no restriction. `[]`: no source allowed.
    pub allowed_source_cidrs: Option<Option<Vec<String>>>,

    /// At least one.
    pub authorized_keys: Vec<SftpKeyInput>,

    /// An existing bucket of this environment.
    pub bucket: String,

    /// `^[a-z0-9][a-z0-9._-]{0,63}$`, unique in the organization, immutable.
    pub login: String,

    /// Empty (the whole bucket), or canonical and `/`-terminated.
    pub prefix: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSftpAccountRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access: impl Into<SftpAccess>,
        authorized_keys: Vec<SftpKeyInput>,
        bucket: impl Into<String>,
        login: impl Into<String>,
    ) -> Self {
        Self {
            access: access.into(),
            allowed_source_cidrs: None,
            authorized_keys,
            bucket: bucket.into(),
            login: login.into(),
            prefix: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowed_source_cidrs`.
    #[must_use]
    pub fn allowed_source_cidrs(mut self, allowed_source_cidrs: impl Into<Vec<String>>) -> Self {
        self.allowed_source_cidrs = Some(Some(allowed_source_cidrs.into()));
        self
    }

    /// Sends `allowed_source_cidrs` as `null`, clearing it.
    #[must_use]
    pub fn clear_allowed_source_cidrs(mut self) -> Self {
        self.allowed_source_cidrs = Some(None);
        self
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }
}

impl crate::models::codec::Decode for CreateSftpAccountRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access")?;
        let field_1 = fields.nullable("allowed_source_cidrs")?;
        let field_2 = fields.required("authorized_keys")?;
        let field_3 = fields.required("bucket")?;
        let field_4 = fields.required("login")?;
        let field_5 = fields.optional("prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            allowed_source_cidrs: field_1,
            authorized_keys: field_2,
            bucket: field_3,
            login: field_4,
            prefix: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSftpAccountRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access", &self.access)?;
        crate::models::codec::put_some(out, "allowed_source_cidrs", &self.allowed_source_cidrs)?;
        out.put("authorized_keys", &self.authorized_keys)?;
        out.put("bucket", &self.bucket)?;
        out.put("login", &self.login)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSftpAccountRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSftpAccountRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
