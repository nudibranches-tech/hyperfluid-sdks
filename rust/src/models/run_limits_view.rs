// this file is @generated

/// The limits a working run is judged on, as they stand now (a catalog's settings, else the
/// platform's defaults).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunLimitsView {
    /// When the ceiling ends the run: its Builder stage began, plus the ceiling. Absent before the
    /// assistant writes code (a workstation still starting is judged on its own start time).
    pub ceiling_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The run fails at this age whatever it does.
    pub ceiling_minutes: i32,

    /// The run fails when nothing happens in its session tree for this long.
    pub idle_minutes: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunLimitsView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ceiling_minutes: i32, idle_minutes: i32) -> Self {
        Self {
            ceiling_at: None,
            ceiling_minutes,
            idle_minutes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunLimitsView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("ceiling_at")?;
        let field_1 = fields.required("ceiling_minutes")?;
        let field_2 = fields.required("idle_minutes")?;
        let rest = fields.rest()?;
        Ok(Self {
            ceiling_at: field_0,
            ceiling_minutes: field_1,
            idle_minutes: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunLimitsView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ceiling_at", &self.ceiling_at)?;
        out.put("ceiling_minutes", &self.ceiling_minutes)?;
        out.put("idle_minutes", &self.idle_minutes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunLimitsView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunLimitsView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
