// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct AddGroupMemberRequestBody {
    pub principal_id: uuid::Uuid,

    /// `user` | `service_account`.
    pub principal_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AddGroupMemberRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(principal_id: uuid::Uuid, principal_type: impl Into<String>) -> Self {
        Self {
            principal_id,
            principal_type: principal_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AddGroupMemberRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("principal_id")?;
        let field_1 = fields.required("principal_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            principal_id: field_0,
            principal_type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AddGroupMemberRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("principal_id", &self.principal_id)?;
        out.put("principal_type", &self.principal_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AddGroupMemberRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AddGroupMemberRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
