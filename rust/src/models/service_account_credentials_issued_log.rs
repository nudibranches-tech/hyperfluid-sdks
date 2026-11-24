// this file is @generated
use super::service_account_credentials_action::ServiceAccountCredentialsAction;

/// Audit payload for a service account's credentials taken or renewed. The
/// enclosing request's `oauth_id` is the caller's Keycloak subject.
///
/// Never carries the secret: only who took which account's.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceAccountCredentialsIssuedLog {
    pub action: ServiceAccountCredentialsAction,

    /// The caller as `<kind>:<console id>` (`user:<uuid>`,
    /// `service_account:<uuid>`), the way a service link names its creator.
    pub actor: String,

    pub organization_id: uuid::Uuid,

    /// The service account whose credentials were taken or renewed.
    pub service_account_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountCredentialsIssuedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<ServiceAccountCredentialsAction>,
        actor: impl Into<String>,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
    ) -> Self {
        Self {
            action: action.into(),
            actor: actor.into(),
            organization_id,
            service_account_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceAccountCredentialsIssuedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("actor")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.required("service_account_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            actor: field_1,
            organization_id: field_2,
            service_account_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceAccountCredentialsIssuedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("actor", &self.actor)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("service_account_id", &self.service_account_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceAccountCredentialsIssuedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceAccountCredentialsIssuedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
