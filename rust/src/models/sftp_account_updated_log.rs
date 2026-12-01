// this file is @generated
use super::{
    sftp_access_change::SftpAccessChange, sftp_source_cidrs_change::SftpSourceCidrsChange,
    sftp_text_change::SftpTextChange,
};

/// The access, bucket, prefix or source restriction of an SFTP account
/// changed. Only the fields the change touches are present, as
/// `{ previous, current }` pairs.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpAccountUpdatedLog {
    pub access: Option<SftpAccessChange>,

    pub account_id: uuid::Uuid,

    pub actor: uuid::Uuid,

    pub allowed_source_cidrs: Option<SftpSourceCidrsChange>,

    pub bucket: Option<SftpTextChange>,

    pub harbor_id: uuid::Uuid,

    pub login: String,

    pub organization_id: uuid::Uuid,

    pub prefix: Option<SftpTextChange>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpAccountUpdatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        account_id: uuid::Uuid,
        actor: uuid::Uuid,
        harbor_id: uuid::Uuid,
        login: impl Into<String>,
        organization_id: uuid::Uuid,
    ) -> Self {
        Self {
            access: None,
            account_id,
            actor,
            allowed_source_cidrs: None,
            bucket: None,
            harbor_id,
            login: login.into(),
            organization_id,
            prefix: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpAccountUpdatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("access")?;
        let field_1 = fields.required("account_id")?;
        let field_2 = fields.required("actor")?;
        let field_3 = fields.optional("allowed_source_cidrs")?;
        let field_4 = fields.optional("bucket")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("login")?;
        let field_7 = fields.required("organization_id")?;
        let field_8 = fields.optional("prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            account_id: field_1,
            actor: field_2,
            allowed_source_cidrs: field_3,
            bucket: field_4,
            harbor_id: field_5,
            login: field_6,
            organization_id: field_7,
            prefix: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpAccountUpdatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access", &self.access)?;
        out.put("account_id", &self.account_id)?;
        out.put("actor", &self.actor)?;
        crate::models::codec::put_some(out, "allowed_source_cidrs", &self.allowed_source_cidrs)?;
        crate::models::codec::put_some(out, "bucket", &self.bucket)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("login", &self.login)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpAccountUpdatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpAccountUpdatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
