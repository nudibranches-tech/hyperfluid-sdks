// this file is @generated

/// Live progress, read from the CR's status while the run is active.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamRunProgressResponse {
    pub agents_spent: i32,

    /// 0 to 6, informational.
    pub skill_phase: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamRunProgressResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(agents_spent: i32, skill_phase: i32) -> Self {
        Self {
            agents_spent,
            skill_phase,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamRunProgressResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("agents_spent")?;
        let field_1 = fields.required("skill_phase")?;
        let rest = fields.rest()?;
        Ok(Self {
            agents_spent: field_0,
            skill_phase: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamRunProgressResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("agents_spent", &self.agents_spent)?;
        out.put("skill_phase", &self.skill_phase)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamRunProgressResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamRunProgressResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
