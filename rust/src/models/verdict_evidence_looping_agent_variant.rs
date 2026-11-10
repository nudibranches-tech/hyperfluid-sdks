// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VerdictEvidenceLoopingAgentVariant {
    /// How many times it ran inside the window.
    pub count: i32,

    /// `sql_fingerprint_hash` of the repeated query.
    pub fingerprint: String,

    pub rule: String,

    /// The `loop_per_minute` threshold in force.
    pub threshold: i32,

    pub window_end: chrono::DateTime<chrono::Utc>,

    pub window_start: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VerdictEvidenceLoopingAgentVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        count: i32,
        fingerprint: impl Into<String>,
        threshold: i32,
        window_end: chrono::DateTime<chrono::Utc>,
        window_start: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            count,
            fingerprint: fingerprint.into(),
            rule: "looping_agent".into(),
            threshold,
            window_end,
            window_start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VerdictEvidenceLoopingAgentVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("fingerprint")?;
        let field_2 = fields.required("rule")?;
        let field_3 = fields.required("threshold")?;
        let field_4 = fields.required("window_end")?;
        let field_5 = fields.required("window_start")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            fingerprint: field_1,
            rule: field_2,
            threshold: field_3,
            window_end: field_4,
            window_start: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VerdictEvidenceLoopingAgentVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("fingerprint", &self.fingerprint)?;
        out.put("rule", &self.rule)?;
        out.put("threshold", &self.threshold)?;
        out.put("window_end", &self.window_end)?;
        out.put("window_start", &self.window_start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VerdictEvidenceLoopingAgentVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VerdictEvidenceLoopingAgentVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
