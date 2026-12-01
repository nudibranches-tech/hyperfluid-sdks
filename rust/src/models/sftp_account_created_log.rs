// this file is @generated
use super::sftp_access_setting::SftpAccessSetting;

/// An SFTP account was created, with its first keys.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpAccountCreatedLog {
    pub access: SftpAccessSetting,

    pub account_id: uuid::Uuid,

    /// The caller's validated Keycloak subject, the same value as the entry's
    /// `oauth_id`.
    pub actor: uuid::Uuid,

    /// `null`: no source restriction; `[]`: no source allowed.
    pub allowed_source_cidrs: Option<Vec<String>>,

    pub bucket: String,

    pub harbor_id: uuid::Uuid,

    /// Fingerprints of the keys the account is created with.
    pub key_fingerprints: Vec<String>,

    pub login: String,

    pub organization_id: uuid::Uuid,

    pub prefix: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpAccountCreatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access: impl Into<SftpAccessSetting>,
        account_id: uuid::Uuid,
        actor: uuid::Uuid,
        bucket: impl Into<String>,
        harbor_id: uuid::Uuid,
        key_fingerprints: Vec<String>,
        login: impl Into<String>,
        organization_id: uuid::Uuid,
        prefix: impl Into<String>,
    ) -> Self {
        Self {
            access: access.into(),
            account_id,
            actor,
            allowed_source_cidrs: None,
            bucket: bucket.into(),
            harbor_id,
            key_fingerprints,
            login: login.into(),
            organization_id,
            prefix: prefix.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpAccountCreatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access")?;
        let field_1 = fields.required("account_id")?;
        let field_2 = fields.required("actor")?;
        let field_3 = fields.optional("allowed_source_cidrs")?;
        let field_4 = fields.required("bucket")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("key_fingerprints")?;
        let field_7 = fields.required("login")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.required("prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            account_id: field_1,
            actor: field_2,
            allowed_source_cidrs: field_3,
            bucket: field_4,
            harbor_id: field_5,
            key_fingerprints: field_6,
            login: field_7,
            organization_id: field_8,
            prefix: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpAccountCreatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access", &self.access)?;
        out.put("account_id", &self.account_id)?;
        out.put("actor", &self.actor)?;
        crate::models::codec::put_some(out, "allowed_source_cidrs", &self.allowed_source_cidrs)?;
        out.put("bucket", &self.bucket)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("key_fingerprints", &self.key_fingerprints)?;
        out.put("login", &self.login)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("prefix", &self.prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpAccountCreatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpAccountCreatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
