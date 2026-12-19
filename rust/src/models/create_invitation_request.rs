// this file is @generated
use super::{
    invitation_access_request::InvitationAccessRequest, invitation_delivery::InvitationDelivery,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateInvitationRequest {
    pub access: Option<Option<InvitationAccessRequest>>,

    pub delivery: Option<InvitationDelivery>,

    pub email: String,

    /// Deprecated, sent only when `access` is absent: the one organization-wide role of the
    /// previous format, or the default role when empty. With `access` it is a 422.
    pub role_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateInvitationRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(email: impl Into<String>) -> Self {
        Self {
            access: None,
            delivery: None,
            email: email.into(),
            role_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `access`.
    #[must_use]
    pub fn access(mut self, access: impl Into<InvitationAccessRequest>) -> Self {
        self.access = Some(Some(access.into()));
        self
    }

    /// Sends `access` as `null`, clearing it.
    #[must_use]
    pub fn clear_access(mut self) -> Self {
        self.access = Some(None);
        self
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
        let field_0 = fields.nullable("access")?;
        let field_1 = fields.optional("delivery")?;
        let field_2 = fields.required("email")?;
        let field_3 = fields.nullable("role_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            delivery: field_1,
            email: field_2,
            role_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateInvitationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access", &self.access)?;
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
