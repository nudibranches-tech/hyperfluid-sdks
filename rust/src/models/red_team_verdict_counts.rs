// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamVerdictCounts {
    pub confirmed: i32,

    pub needs_validation: i32,

    pub rejected: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamVerdictCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(confirmed: i32, needs_validation: i32, rejected: i32) -> Self {
        Self {
            confirmed,
            needs_validation,
            rejected,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamVerdictCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("confirmed")?;
        let field_1 = fields.required("needs_validation")?;
        let field_2 = fields.required("rejected")?;
        let rest = fields.rest()?;
        Ok(Self {
            confirmed: field_0,
            needs_validation: field_1,
            rejected: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamVerdictCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("confirmed", &self.confirmed)?;
        out.put("needs_validation", &self.needs_validation)?;
        out.put("rejected", &self.rejected)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamVerdictCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamVerdictCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
