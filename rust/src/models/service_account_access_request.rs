// this file is @generated
use super::permission_request::PermissionRequest;

/// Temporary access for a service account (ADR-0077 cycle 2, B19), asked by
/// its sponsor. The access is the one a member would ask for, with a required
/// end; the grant lands on the account, never on the sponsor.
#[derive(Clone, Debug, PartialEq)]
pub struct ServiceAccountAccessRequest {
    pub access: PermissionRequest,

    pub service_account_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountAccessRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(access: PermissionRequest, service_account_id: uuid::Uuid) -> Self {
        Self {
            access,
            service_account_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceAccountAccessRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access")?;
        let field_1 = fields.required("service_account_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            service_account_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceAccountAccessRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access", &self.access)?;
        out.put("service_account_id", &self.service_account_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceAccountAccessRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceAccountAccessRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
