// this file is @generated
use super::{sftp_access::SftpAccess, sftp_key_view::SftpKeyView};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpAccountView {
    pub access: SftpAccess,

    /// Absent: no source restriction. An empty list: no source is allowed.
    pub allowed_source_cidrs: Option<Vec<String>>,

    pub authorized_keys: Vec<SftpKeyView>,

    /// The bucket's name in the environment (its `HFBucket` name).
    pub bucket: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    /// The SSH login name.
    pub login: String,

    /// Empty, or `/`-terminated: the directory the login lands in.
    pub prefix: String,

    /// The console-managed service account that holds the account's grants.
    pub service_account_id: uuid::Uuid,

    /// The account has a source restriction that the SFTP front of its bucket's
    /// storage zone cannot check (client address `untrusted`, or not published
    /// yet): every login of the account is refused until the site's datapath
    /// preserves the client address. The restriction is kept as set, never
    /// stripped, since dropping it would widen access.
    pub source_restriction_unenforceable: bool,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpAccountView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access: impl Into<SftpAccess>,
        authorized_keys: Vec<SftpKeyView>,
        bucket: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        login: impl Into<String>,
        prefix: impl Into<String>,
        service_account_id: uuid::Uuid,
        source_restriction_unenforceable: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            access: access.into(),
            allowed_source_cidrs: None,
            authorized_keys,
            bucket: bucket.into(),
            created_at,
            harbor_id,
            id,
            login: login.into(),
            prefix: prefix.into(),
            service_account_id,
            source_restriction_unenforceable,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpAccountView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access")?;
        let field_1 = fields.optional("allowed_source_cidrs")?;
        let field_2 = fields.required("authorized_keys")?;
        let field_3 = fields.required("bucket")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("login")?;
        let field_8 = fields.required("prefix")?;
        let field_9 = fields.required("service_account_id")?;
        let field_10 = fields.required("source_restriction_unenforceable")?;
        let field_11 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            allowed_source_cidrs: field_1,
            authorized_keys: field_2,
            bucket: field_3,
            created_at: field_4,
            harbor_id: field_5,
            id: field_6,
            login: field_7,
            prefix: field_8,
            service_account_id: field_9,
            source_restriction_unenforceable: field_10,
            updated_at: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpAccountView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access", &self.access)?;
        crate::models::codec::put_some(out, "allowed_source_cidrs", &self.allowed_source_cidrs)?;
        out.put("authorized_keys", &self.authorized_keys)?;
        out.put("bucket", &self.bucket)?;
        out.put("created_at", &self.created_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("login", &self.login)?;
        out.put("prefix", &self.prefix)?;
        out.put("service_account_id", &self.service_account_id)?;
        out.put(
            "source_restriction_unenforceable",
            &self.source_restriction_unenforceable,
        )?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpAccountView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpAccountView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
