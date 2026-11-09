// this file is @generated
use super::permission_key::PermissionKey;

/// The verdict for one checked pair (echoed back so the client can map results).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessCheckResult {
    pub action: PermissionKey,

    pub allowed: bool,

    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessCheckResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<PermissionKey>,
        allowed: bool,
        resource_id: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            allowed,
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessCheckResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("allowed")?;
        let field_2 = fields.required("resource_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            allowed: field_1,
            resource_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessCheckResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("allowed", &self.allowed)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessCheckResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessCheckResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
