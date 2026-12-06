// this file is @generated

/// A person as the register records them.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegisterPerson {
    /// The account no longer exists: `display` and `email` are the record.
    pub account_deleted: bool,

    /// The name, as snapshotted when they acted if the account is gone.
    pub display: String,

    /// The address, as snapshotted. Only `request:audit` holders reach the
    /// register, so it is always shown here.
    pub email: String,

    /// `None` once the account was deleted.
    pub user_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegisterPerson {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        account_deleted: bool,
        display: impl Into<String>,
        email: impl Into<String>,
    ) -> Self {
        Self {
            account_deleted,
            display: display.into(),
            email: email.into(),
            user_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegisterPerson {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("account_deleted")?;
        let field_1 = fields.required("display")?;
        let field_2 = fields.required("email")?;
        let field_3 = fields.optional("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            account_deleted: field_0,
            display: field_1,
            email: field_2,
            user_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegisterPerson {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("account_deleted", &self.account_deleted)?;
        out.put("display", &self.display)?;
        out.put("email", &self.email)?;
        crate::models::codec::put_some(out, "user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegisterPerson {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegisterPerson {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
