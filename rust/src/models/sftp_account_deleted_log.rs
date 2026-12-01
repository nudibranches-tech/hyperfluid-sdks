// this file is @generated

/// An SFTP account, its identity and its grants were deleted.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpAccountDeletedLog {
    pub account_id: uuid::Uuid,

    pub actor: uuid::Uuid,

    pub harbor_id: uuid::Uuid,

    pub login: String,

    pub organization_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpAccountDeletedLog {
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
            account_id,
            actor,
            harbor_id,
            login: login.into(),
            organization_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpAccountDeletedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("account_id")?;
        let field_1 = fields.required("actor")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("login")?;
        let field_4 = fields.required("organization_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            account_id: field_0,
            actor: field_1,
            harbor_id: field_2,
            login: field_3,
            organization_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpAccountDeletedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("account_id", &self.account_id)?;
        out.put("actor", &self.actor)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("login", &self.login)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpAccountDeletedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpAccountDeletedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
