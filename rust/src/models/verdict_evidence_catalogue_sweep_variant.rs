// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VerdictEvidenceCatalogueSweepVariant {
    /// Mean distinct tables per ten-minute window over the previous seven
    /// days (0 when the account has no history).
    pub baseline: f64,

    /// Distinct tables touched inside the window.
    pub distinct_tables: i32,

    pub rule: String,

    /// `max(sweep_floor, ceil(sweep_factor × baseline))`.
    pub threshold: i32,

    pub window_end: chrono::DateTime<chrono::Utc>,

    pub window_start: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VerdictEvidenceCatalogueSweepVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        baseline: f64,
        distinct_tables: i32,
        threshold: i32,
        window_end: chrono::DateTime<chrono::Utc>,
        window_start: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            baseline,
            distinct_tables,
            rule: "catalogue_sweep".into(),
            threshold,
            window_end,
            window_start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VerdictEvidenceCatalogueSweepVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("baseline")?;
        let field_1 = fields.required("distinct_tables")?;
        let field_2 = fields.required("rule")?;
        let field_3 = fields.required("threshold")?;
        let field_4 = fields.required("window_end")?;
        let field_5 = fields.required("window_start")?;
        let rest = fields.rest()?;
        Ok(Self {
            baseline: field_0,
            distinct_tables: field_1,
            rule: field_2,
            threshold: field_3,
            window_end: field_4,
            window_start: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VerdictEvidenceCatalogueSweepVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("baseline", &self.baseline)?;
        out.put("distinct_tables", &self.distinct_tables)?;
        out.put("rule", &self.rule)?;
        out.put("threshold", &self.threshold)?;
        out.put("window_end", &self.window_end)?;
        out.put("window_start", &self.window_start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VerdictEvidenceCatalogueSweepVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VerdictEvidenceCatalogueSweepVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
