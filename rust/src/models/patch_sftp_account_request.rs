// this file is @generated
use super::sftp_access::SftpAccess;

/// Unknown fields are refused, the immutable `login` included: a change the
/// account cannot take is never answered 200 as if it had been made.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchSftpAccountRequest {
    pub access: Option<Option<SftpAccess>>,

    /// Absent leaves the restriction alone; `null` lifts it; `[]` allows no
    /// source.
    pub allowed_source_cidrs: Option<Option<Vec<String>>>,

    pub bucket: Option<Option<String>>,

    pub prefix: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchSftpAccountRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            access: None,
            allowed_source_cidrs: None,
            bucket: None,
            prefix: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `access`.
    #[must_use]
    pub fn access(mut self, access: impl Into<SftpAccess>) -> Self {
        self.access = Some(Some(access.into()));
        self
    }

    /// Sends `access` as `null`, clearing it.
    #[must_use]
    pub fn clear_access(mut self) -> Self {
        self.access = Some(None);
        self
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

    /// Sets `bucket`.
    #[must_use]
    pub fn bucket(mut self, bucket: impl Into<String>) -> Self {
        self.bucket = Some(Some(bucket.into()));
        self
    }

    /// Sends `bucket` as `null`, clearing it.
    #[must_use]
    pub fn clear_bucket(mut self) -> Self {
        self.bucket = Some(None);
        self
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(Some(prefix.into()));
        self
    }

    /// Sends `prefix` as `null`, clearing it.
    #[must_use]
    pub fn clear_prefix(mut self) -> Self {
        self.prefix = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchSftpAccountRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("access")?;
        let field_1 = fields.nullable("allowed_source_cidrs")?;
        let field_2 = fields.nullable("bucket")?;
        let field_3 = fields.nullable("prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            allowed_source_cidrs: field_1,
            bucket: field_2,
            prefix: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchSftpAccountRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access", &self.access)?;
        crate::models::codec::put_some(out, "allowed_source_cidrs", &self.allowed_source_cidrs)?;
        crate::models::codec::put_some(out, "bucket", &self.bucket)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchSftpAccountRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchSftpAccountRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
