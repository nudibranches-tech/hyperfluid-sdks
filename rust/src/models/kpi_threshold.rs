// this file is @generated

/// A colored KPI threshold (issue #2959): when the stat value crosses `at`,
/// render it in `color`.
#[derive(Clone, Debug, PartialEq)]
pub struct KpiThreshold {
    pub at: f64,

    /// "success" | "warning" | "danger".
    pub color: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KpiThreshold {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(at: f64, color: impl Into<String>) -> Self {
        Self {
            at,
            color: color.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KpiThreshold {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.required("color")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            color: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KpiThreshold {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        out.put("color", &self.color)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KpiThreshold {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KpiThreshold {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
