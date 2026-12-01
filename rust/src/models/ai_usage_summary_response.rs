// this file is @generated
use super::{ai_usage_totals::AiUsageTotals, usage_source::UsageSource};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiUsageSummaryResponse {
    pub current: AiUsageTotals,

    pub from: chrono::DateTime<chrono::Utc>,

    pub previous: Option<AiUsageTotals>,

    pub source: UsageSource,

    pub to: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiUsageSummaryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current: AiUsageTotals,
        from: chrono::DateTime<chrono::Utc>,
        source: impl Into<UsageSource>,
        to: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            current,
            from,
            previous: None,
            source: source.into(),
            to,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiUsageSummaryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("current")?;
        let field_1 = fields.required("from")?;
        let field_2 = fields.optional("previous")?;
        let field_3 = fields.required("source")?;
        let field_4 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            current: field_0,
            from: field_1,
            previous: field_2,
            source: field_3,
            to: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiUsageSummaryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("current", &self.current)?;
        out.put("from", &self.from)?;
        crate::models::codec::put_some(out, "previous", &self.previous)?;
        out.put("source", &self.source)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiUsageSummaryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiUsageSummaryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
