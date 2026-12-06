// this file is @generated
use super::{next_action::NextAction, ruled_out::RuledOut};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationResultInconclusiveVariant {
    pub next: Vec<NextAction>,

    /// 0 to 4 entries, at most 160 characters each.
    pub not_covered: Vec<String>,

    pub outcome: String,

    /// 0 to 8 entries.
    pub ruled_out: Vec<RuledOut>,

    /// At most 600 characters.
    pub summary: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationResultInconclusiveVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        next: Vec<NextAction>,
        not_covered: Vec<String>,
        ruled_out: Vec<RuledOut>,
        summary: impl Into<String>,
    ) -> Self {
        Self {
            next,
            not_covered,
            outcome: "inconclusive".into(),
            ruled_out,
            summary: summary.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationResultInconclusiveVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("next")?;
        let field_1 = fields.required("not_covered")?;
        let field_2 = fields.required("outcome")?;
        let field_3 = fields.required("ruled_out")?;
        let field_4 = fields.required("summary")?;
        let rest = fields.rest()?;
        Ok(Self {
            next: field_0,
            not_covered: field_1,
            outcome: field_2,
            ruled_out: field_3,
            summary: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationResultInconclusiveVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("next", &self.next)?;
        out.put("not_covered", &self.not_covered)?;
        out.put("outcome", &self.outcome)?;
        out.put("ruled_out", &self.ruled_out)?;
        out.put("summary", &self.summary)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationResultInconclusiveVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationResultInconclusiveVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
