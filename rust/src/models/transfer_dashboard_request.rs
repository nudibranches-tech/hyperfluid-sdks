// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct TransferDashboardRequest {
    /// OIDC user id of the new owner.
    pub new_owner_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TransferDashboardRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(new_owner_id: uuid::Uuid) -> Self {
        Self {
            new_owner_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TransferDashboardRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("new_owner_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            new_owner_id: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TransferDashboardRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("new_owner_id", &self.new_owner_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TransferDashboardRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TransferDashboardRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
