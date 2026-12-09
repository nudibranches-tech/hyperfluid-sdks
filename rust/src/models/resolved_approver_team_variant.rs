// this file is @generated

/// Any member of the team but the version's writers (`excluded`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResolvedApproverTeamVariant {
    pub excluded: Vec<uuid::Uuid>,

    pub group_id: uuid::Uuid,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResolvedApproverTeamVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(excluded: Vec<uuid::Uuid>, group_id: uuid::Uuid) -> Self {
        Self {
            excluded,
            group_id,
            r#type: "team".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResolvedApproverTeamVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("excluded")?;
        let field_1 = fields.required("group_id")?;
        let field_2 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            excluded: field_0,
            group_id: field_1,
            r#type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResolvedApproverTeamVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("excluded", &self.excluded)?;
        out.put("group_id", &self.group_id)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResolvedApproverTeamVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResolvedApproverTeamVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
