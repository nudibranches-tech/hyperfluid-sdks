// this file is @generated

/// One member of a [`Group`]: a polymorphic principal (a user or a service
/// account), keyed the same way `grants` keys a principal. Carries the
/// principal's human-readable name so the management UI can list members without
/// an N+1 lookup.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GroupMember {
    pub principal_id: uuid::Uuid,

    /// A user's email or a service account's name (falls back to the id).
    pub principal_name: String,

    /// `"user"` | `"service_account"`.
    pub principal_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GroupMember {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        principal_id: uuid::Uuid,
        principal_name: impl Into<String>,
        principal_type: impl Into<String>,
    ) -> Self {
        Self {
            principal_id,
            principal_name: principal_name.into(),
            principal_type: principal_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GroupMember {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("principal_id")?;
        let field_1 = fields.required("principal_name")?;
        let field_2 = fields.required("principal_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            principal_id: field_0,
            principal_name: field_1,
            principal_type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GroupMember {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("principal_id", &self.principal_id)?;
        out.put("principal_name", &self.principal_name)?;
        out.put("principal_type", &self.principal_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GroupMember {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GroupMember {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
