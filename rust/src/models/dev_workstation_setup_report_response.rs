// this file is @generated
use super::setup_outcome::SetupOutcome;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DevWorkstationSetupReportResponse {
    /// Exit code parsed from the failure marker, when the run failed.
    pub exit_code: Option<i32>,

    /// RFC3339 timestamp of the run's completion/failure marker.
    pub finished_at: Option<String>,

    /// The raw marker line the verdict was derived from.
    pub message: Option<String>,

    pub outcome: SetupOutcome,

    pub output_truncated: bool,

    /// The script's own output for the reported run, oldest first, with the
    /// log prefix stripped. Capped; `output_truncated` says whether lines were
    /// dropped.
    pub script_output: Vec<String>,

    /// RFC3339 timestamp of the run's start marker.
    pub started_at: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationSetupReportResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        outcome: impl Into<SetupOutcome>,
        output_truncated: bool,
        script_output: Vec<String>,
    ) -> Self {
        Self {
            exit_code: None,
            finished_at: None,
            message: None,
            outcome: outcome.into(),
            output_truncated,
            script_output,
            started_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DevWorkstationSetupReportResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("exit_code")?;
        let field_1 = fields.optional("finished_at")?;
        let field_2 = fields.optional("message")?;
        let field_3 = fields.required("outcome")?;
        let field_4 = fields.required("output_truncated")?;
        let field_5 = fields.required("script_output")?;
        let field_6 = fields.optional("started_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            exit_code: field_0,
            finished_at: field_1,
            message: field_2,
            outcome: field_3,
            output_truncated: field_4,
            script_output: field_5,
            started_at: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DevWorkstationSetupReportResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "exit_code", &self.exit_code)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("outcome", &self.outcome)?;
        out.put("output_truncated", &self.output_truncated)?;
        out.put("script_output", &self.script_output)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DevWorkstationSetupReportResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DevWorkstationSetupReportResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
