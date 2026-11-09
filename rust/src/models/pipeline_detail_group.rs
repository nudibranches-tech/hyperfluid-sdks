// this file is @generated
use super::pipeline_detail_field::PipelineDetailField;

/// One section of a pipeline's configuration — its connections, or one step.
///
/// Grouped rather than flat because the flat form had to carry the structure in
/// every label ("Labelize · Api key"), repeating the step name down the panel
/// and leaving the reader to spot where one step ended and the next began.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelineDetailGroup {
    /// What the step does, where the spec says so.
    pub description: Option<String>,

    pub fields: Vec<PipelineDetailField>,

    /// The executor step type this section describes, e.g.
    /// `hyperfluid.builtins.labelize`. Passed through rather than translated:
    /// naming and iconography for a step belong to the console, which owns the
    /// graph vocabulary the reader has just seen above. Absent for the
    /// connections section, and for a step whose spec omits its type.
    pub step_type: Option<String>,

    /// The step's name, or the heading for the pipeline's connections.
    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineDetailGroup {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fields: Vec<PipelineDetailField>, title: impl Into<String>) -> Self {
        Self {
            description: None,
            fields,
            step_type: None,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelineDetailGroup {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("description")?;
        let field_1 = fields.required("fields")?;
        let field_2 = fields.optional("step_type")?;
        let field_3 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            fields: field_1,
            step_type: field_2,
            title: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineDetailGroup {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("fields", &self.fields)?;
        crate::models::codec::put_some(out, "step_type", &self.step_type)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineDetailGroup {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineDetailGroup {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
