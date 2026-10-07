// this file is @generated
use serde::{Deserialize, Serialize};

use super::pipeline_detail_field::PipelineDetailField;

/// One section of a pipeline's configuration — its connections, or one step.
///
/// Grouped rather than flat because the flat form had to carry the structure in
/// every label ("Labelize · Api key"), repeating the step name down the panel
/// and leaving the reader to spot where one step ended and the next began.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineDetailGroup {
    /// What the step does, where the spec says so.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub fields: Vec<PipelineDetailField>,

    /// The executor step type this section describes, e.g.
    /// `hyperfluid.builtins.labelize`. Passed through rather than translated:
    /// naming and iconography for a step belong to the console, which owns the
    /// graph vocabulary the reader has just seen above. Absent for the
    /// connections section, and for a step whose spec omits its type.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step_type: Option<String>,

    /// The step's name, or the heading for the pipeline's connections.
    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
