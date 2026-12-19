// this file is @generated

/// 1 to 500 environments of the organization.
#[derive(Clone, Debug, PartialEq)]
pub struct InvitationScopeEnvironmentsVariant {
    pub harbor_ids: Vec<uuid::Uuid>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationScopeEnvironmentsVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(harbor_ids: Vec<uuid::Uuid>) -> Self {
        Self {
            harbor_ids,
            r#type: "environments".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvitationScopeEnvironmentsVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbor_ids")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_ids: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvitationScopeEnvironmentsVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbor_ids", &self.harbor_ids)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvitationScopeEnvironmentsVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvitationScopeEnvironmentsVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
