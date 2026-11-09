// this file is @generated
use super::ai_classification_result_response::AiClassificationResultResponse;

/// Response for AI classification operation.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiClassifyResponseBody {
    pub classified_count: i64,

    pub failed_count: i64,

    pub results: Vec<AiClassificationResultResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiClassifyResponseBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        classified_count: i64,
        failed_count: i64,
        results: Vec<AiClassificationResultResponse>,
    ) -> Self {
        Self {
            classified_count,
            failed_count,
            results,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiClassifyResponseBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("classified_count")?;
        let field_1 = fields.required("failed_count")?;
        let field_2 = fields.required("results")?;
        let rest = fields.rest()?;
        Ok(Self {
            classified_count: field_0,
            failed_count: field_1,
            results: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiClassifyResponseBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("classified_count", &self.classified_count)?;
        out.put("failed_count", &self.failed_count)?;
        out.put("results", &self.results)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiClassifyResponseBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiClassifyResponseBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
