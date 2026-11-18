// this file is @generated
use super::part_status::PartStatus;

/// Which parts of a logs answer were computed (ADR-0064 §4.1). A part that is
/// `skipped`, `failed`, `timeout` or `busy` is empty on purpose: the status is
/// what tells "nothing matched" from "not answered".
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogsPartsDto {
    pub entries: PartStatus,

    pub histogram: PartStatus,

    pub sources: PartStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogsPartsDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        entries: impl Into<PartStatus>,
        histogram: impl Into<PartStatus>,
        sources: impl Into<PartStatus>,
    ) -> Self {
        Self {
            entries: entries.into(),
            histogram: histogram.into(),
            sources: sources.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogsPartsDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("entries")?;
        let field_1 = fields.required("histogram")?;
        let field_2 = fields.required("sources")?;
        let rest = fields.rest()?;
        Ok(Self {
            entries: field_0,
            histogram: field_1,
            sources: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogsPartsDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("entries", &self.entries)?;
        out.put("histogram", &self.histogram)?;
        out.put("sources", &self.sources)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogsPartsDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogsPartsDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
