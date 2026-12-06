// this file is @generated

/// Permissions added to a custom role (ADR-0077 cycle 2, D-C2-15). Additions
/// only: a role is live, so the keys reach every holder at the moment of apply.
#[derive(Clone, Debug, PartialEq)]
pub struct RoleChangeRequest {
    /// Catalog keys to add, 1 to 50, each once.
    pub add_permission_keys: Vec<String>,

    pub role_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RoleChangeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(add_permission_keys: Vec<String>, role_id: uuid::Uuid) -> Self {
        Self {
            add_permission_keys,
            role_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RoleChangeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("add_permission_keys")?;
        let field_1 = fields.required("role_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            add_permission_keys: field_0,
            role_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RoleChangeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("add_permission_keys", &self.add_permission_keys)?;
        out.put("role_id", &self.role_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RoleChangeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RoleChangeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
