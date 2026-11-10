// this file is @generated
use super::matched_finding::MatchedFinding;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RuleMatch {
    pub cvss_max: Option<f64>,

    pub match_count: i32,

    /// The most severe matched findings, highest CVSS first.
    pub sample: Vec<MatchedFinding>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuleMatch {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(match_count: i32, sample: Vec<MatchedFinding>) -> Self {
        Self {
            cvss_max: None,
            match_count,
            sample,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RuleMatch {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cvss_max")?;
        let field_1 = fields.required("match_count")?;
        let field_2 = fields.required("sample")?;
        let rest = fields.rest()?;
        Ok(Self {
            cvss_max: field_0,
            match_count: field_1,
            sample: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuleMatch {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cvss_max", &self.cvss_max)?;
        out.put("match_count", &self.match_count)?;
        out.put("sample", &self.sample)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuleMatch {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuleMatch {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
