// this file is @generated
use super::{data_verb::DataVerb, refusal_reason::RefusalReason};

/// Whether the caller may exercise one verb on a table, and why not.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataVerbDecision {
    pub allowed: bool,

    pub reasons: Vec<RefusalReason>,

    pub verb: DataVerb,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataVerbDecision {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(allowed: bool, reasons: Vec<RefusalReason>, verb: impl Into<DataVerb>) -> Self {
        Self {
            allowed,
            reasons,
            verb: verb.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataVerbDecision {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allowed")?;
        let field_1 = fields.required("reasons")?;
        let field_2 = fields.required("verb")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed: field_0,
            reasons: field_1,
            verb: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataVerbDecision {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allowed", &self.allowed)?;
        out.put("reasons", &self.reasons)?;
        out.put("verb", &self.verb)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataVerbDecision {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataVerbDecision {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
