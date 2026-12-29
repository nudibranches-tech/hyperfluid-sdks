// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccountCredential {
    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Id of the credential, the argument of the `delete_credential` account action.
    pub id: String,

    pub label: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccountCredential {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>) -> Self {
        Self {
            created_at: None,
            id: id.into(),
            label: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccountCredential {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("created_at")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.optional("label")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            id: field_1,
            label: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccountCredential {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "label", &self.label)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccountCredential {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccountCredential {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
