// this file is @generated
use super::pipeline_run::PipelineRun;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListRunsResponse {
    pub runs: Vec<PipelineRun>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListRunsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(runs: Vec<PipelineRun>) -> Self {
        Self {
            runs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListRunsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("runs")?;
        let rest = fields.rest()?;
        Ok(Self {
            runs: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListRunsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("runs", &self.runs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListRunsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListRunsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
