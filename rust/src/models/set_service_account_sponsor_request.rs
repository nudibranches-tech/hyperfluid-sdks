// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct SetServiceAccountSponsorRequest {
    /// `users.id` of the new sponsor.
    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetServiceAccountSponsorRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(user_id: uuid::Uuid) -> Self {
        Self {
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetServiceAccountSponsorRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            user_id: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetServiceAccountSponsorRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetServiceAccountSponsorRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetServiceAccountSponsorRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
