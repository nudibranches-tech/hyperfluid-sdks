// this file is @generated
use super::permission_key::PermissionKey;

/// One `(action, resource)` pair to test for the caller.
#[derive(Clone, Debug, PartialEq)]
pub struct AccessCheckItem {
    pub action: PermissionKey,

    /// Resource scope path / HRN id; empty for an org- or collection-level action.
    pub resource_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessCheckItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: impl Into<PermissionKey>) -> Self {
        Self {
            action: action.into(),
            resource_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `resource_id`.
    #[must_use]
    pub fn resource_id(mut self, resource_id: impl Into<String>) -> Self {
        self.resource_id = Some(resource_id.into());
        self
    }
}

impl crate::models::codec::Decode for AccessCheckItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("resource_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            resource_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessCheckItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "resource_id", &self.resource_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessCheckItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessCheckItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
