// this file is @generated
use super::tool_name::ToolName;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationEventStepStartedVariant {
    /// Rendered by the server from the typed arguments, for example
    /// `search_logs("timed out", 1h)`.
    pub call: String,

    pub kind: String,

    /// Model-written, at most 120 characters, plain text.
    pub purpose: String,

    pub step: i32,

    pub tool: ToolName,

    pub turn: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationEventStepStartedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        call: impl Into<String>,
        purpose: impl Into<String>,
        step: i32,
        tool: impl Into<ToolName>,
        turn: i32,
    ) -> Self {
        Self {
            call: call.into(),
            kind: "step_started".into(),
            purpose: purpose.into(),
            step,
            tool: tool.into(),
            turn,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationEventStepStartedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("call")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("purpose")?;
        let field_3 = fields.required("step")?;
        let field_4 = fields.required("tool")?;
        let field_5 = fields.required("turn")?;
        let rest = fields.rest()?;
        Ok(Self {
            call: field_0,
            kind: field_1,
            purpose: field_2,
            step: field_3,
            tool: field_4,
            turn: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationEventStepStartedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("call", &self.call)?;
        out.put("kind", &self.kind)?;
        out.put("purpose", &self.purpose)?;
        out.put("step", &self.step)?;
        out.put("tool", &self.tool)?;
        out.put("turn", &self.turn)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationEventStepStartedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationEventStepStartedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
