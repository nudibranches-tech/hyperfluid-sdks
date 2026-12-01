// this file is @generated

/// An SSH public key was authorized on an SFTP account.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpKeyAddedLog {
    pub account_id: uuid::Uuid,

    pub actor: uuid::Uuid,

    /// `SHA256:<base64>` fingerprint of the key. Never the key itself.
    pub fingerprint: String,

    pub harbor_id: uuid::Uuid,

    pub key_type: String,

    pub login: String,

    pub organization_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpKeyAddedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        account_id: uuid::Uuid,
        actor: uuid::Uuid,
        fingerprint: impl Into<String>,
        harbor_id: uuid::Uuid,
        key_type: impl Into<String>,
        login: impl Into<String>,
        organization_id: uuid::Uuid,
    ) -> Self {
        Self {
            account_id,
            actor,
            fingerprint: fingerprint.into(),
            harbor_id,
            key_type: key_type.into(),
            login: login.into(),
            organization_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpKeyAddedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("account_id")?;
        let field_1 = fields.required("actor")?;
        let field_2 = fields.required("fingerprint")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("key_type")?;
        let field_5 = fields.required("login")?;
        let field_6 = fields.required("organization_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            account_id: field_0,
            actor: field_1,
            fingerprint: field_2,
            harbor_id: field_3,
            key_type: field_4,
            login: field_5,
            organization_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpKeyAddedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("account_id", &self.account_id)?;
        out.put("actor", &self.actor)?;
        out.put("fingerprint", &self.fingerprint)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("key_type", &self.key_type)?;
        out.put("login", &self.login)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpKeyAddedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpKeyAddedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
