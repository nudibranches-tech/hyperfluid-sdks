// this file is @generated
use super::invitation_delivery::InvitationDelivery;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateInvitationRequest {
    pub delivery: Option<InvitationDelivery>,

    pub email: String,

    pub role_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateInvitationRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(email: impl Into<String>) -> Self {
        Self {
            delivery: None,
            email: email.into(),
            role_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `delivery`.
    #[must_use]
    pub fn delivery(mut self, delivery: impl Into<InvitationDelivery>) -> Self {
        self.delivery = Some(delivery.into());
        self
    }

    /// Sets `role_id`.
    #[must_use]
    pub fn role_id(mut self, role_id: impl Into<uuid::Uuid>) -> Self {
        self.role_id = Some(Some(role_id.into()));
        self
    }

    /// Sends `role_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_role_id(mut self) -> Self {
        self.role_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateInvitationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("delivery")?;
        let field_1 = fields.required("email")?;
        let field_2 = fields.nullable("role_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            delivery: field_0,
            email: field_1,
            role_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateInvitationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "delivery", &self.delivery)?;
        out.put("email", &self.email)?;
        crate::models::codec::put_some(out, "role_id", &self.role_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateInvitationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateInvitationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
