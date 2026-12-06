// this file is @generated
use super::{masked_count::MaskedCount, tool_error_code::ToolErrorCode};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationEventStepFinishedVariant {
    pub error_code: Option<ToolErrorCode>,

    pub kind: String,

    pub masked: MaskedCount,

    pub ok: bool,

    pub step: i32,

    /// Written by the tool, for example `1,284 matches on 4 of 6 pods`.
    pub summary: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationEventStepFinishedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(masked: MaskedCount, ok: bool, step: i32, summary: impl Into<String>) -> Self {
        Self {
            error_code: None,
            kind: "step_finished".into(),
            masked,
            ok,
            step,
            summary: summary.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationEventStepFinishedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("error_code")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("masked")?;
        let field_3 = fields.required("ok")?;
        let field_4 = fields.required("step")?;
        let field_5 = fields.required("summary")?;
        let rest = fields.rest()?;
        Ok(Self {
            error_code: field_0,
            kind: field_1,
            masked: field_2,
            ok: field_3,
            step: field_4,
            summary: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationEventStepFinishedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "error_code", &self.error_code)?;
        out.put("kind", &self.kind)?;
        out.put("masked", &self.masked)?;
        out.put("ok", &self.ok)?;
        out.put("step", &self.step)?;
        out.put("summary", &self.summary)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationEventStepFinishedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationEventStepFinishedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
