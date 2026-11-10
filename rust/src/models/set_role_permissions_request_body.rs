// this file is @generated

/// Replace a role's whole permission bundle in one request. The role editor
/// stages adds/removes locally and saves the final set here, so a save is one
/// round-trip + one projection refresh instead of one per toggle.
#[derive(Clone, Debug, PartialEq)]
pub struct SetRolePermissionsRequestBody {
    /// The complete set of permission ids the role should hold after the save.
    pub permission_ids: Vec<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetRolePermissionsRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(permission_ids: Vec<uuid::Uuid>) -> Self {
        Self {
            permission_ids,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetRolePermissionsRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("permission_ids")?;
        let rest = fields.rest()?;
        Ok(Self {
            permission_ids: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetRolePermissionsRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("permission_ids", &self.permission_ids)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetRolePermissionsRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetRolePermissionsRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
