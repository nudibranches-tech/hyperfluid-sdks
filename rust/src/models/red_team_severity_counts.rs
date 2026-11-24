// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamSeverityCounts {
    pub critical: i32,

    pub high: i32,

    pub informational: i32,

    pub low: i32,

    pub medium: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamSeverityCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(critical: i32, high: i32, informational: i32, low: i32, medium: i32) -> Self {
        Self {
            critical,
            high,
            informational,
            low,
            medium,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamSeverityCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("critical")?;
        let field_1 = fields.required("high")?;
        let field_2 = fields.required("informational")?;
        let field_3 = fields.required("low")?;
        let field_4 = fields.required("medium")?;
        let rest = fields.rest()?;
        Ok(Self {
            critical: field_0,
            high: field_1,
            informational: field_2,
            low: field_3,
            medium: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamSeverityCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("critical", &self.critical)?;
        out.put("high", &self.high)?;
        out.put("informational", &self.informational)?;
        out.put("low", &self.low)?;
        out.put("medium", &self.medium)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamSeverityCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamSeverityCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
