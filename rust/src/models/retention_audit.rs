// this file is @generated

/// A default retention as the audit records it: `GOVERNANCE` or
/// `COMPLIANCE`, and its period.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RetentionAudit {
    pub days: Option<i32>,

    pub mode: String,

    pub years: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RetentionAudit {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mode: impl Into<String>) -> Self {
        Self {
            days: None,
            mode: mode.into(),
            years: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RetentionAudit {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("days")?;
        let field_1 = fields.required("mode")?;
        let field_2 = fields.optional("years")?;
        let rest = fields.rest()?;
        Ok(Self {
            days: field_0,
            mode: field_1,
            years: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RetentionAudit {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "days", &self.days)?;
        out.put("mode", &self.mode)?;
        crate::models::codec::put_some(out, "years", &self.years)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RetentionAudit {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RetentionAudit {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
