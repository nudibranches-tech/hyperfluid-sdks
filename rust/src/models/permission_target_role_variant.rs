// this file is @generated

/// A role of the organization: every permission of its bundle.
#[derive(Clone, Debug, PartialEq)]
pub struct PermissionTargetRoleVariant {
    pub role_id: uuid::Uuid,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PermissionTargetRoleVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(role_id: uuid::Uuid) -> Self {
        Self {
            role_id,
            r#type: "role".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PermissionTargetRoleVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("role_id")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            role_id: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PermissionTargetRoleVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("role_id", &self.role_id)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PermissionTargetRoleVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PermissionTargetRoleVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
