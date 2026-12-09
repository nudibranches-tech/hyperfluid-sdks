// this file is @generated

/// A team of the organization: a member who did not write the version approves.
#[derive(Clone, Debug, PartialEq)]
pub struct ApproverGroupVariant {
    pub group_id: uuid::Uuid,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApproverGroupVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(group_id: uuid::Uuid) -> Self {
        Self {
            group_id,
            r#type: "group".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApproverGroupVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("group_id")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            group_id: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApproverGroupVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("group_id", &self.group_id)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApproverGroupVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApproverGroupVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
