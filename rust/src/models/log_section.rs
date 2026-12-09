// this file is @generated
use super::build_step::BuildStep;

/// Where a job's output sits in the Build's kept log.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogSection {
    /// The first line (from 1) of the section.
    pub line: i32,

    /// How many lines it holds.
    pub lines: i32,

    /// The Part whose tests the section holds, in a Build of several Parts.
    pub part: Option<String>,

    pub step: BuildStep,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogSection {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(line: i32, lines: i32, step: impl Into<BuildStep>) -> Self {
        Self {
            line,
            lines,
            part: None,
            step: step.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogSection {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("line")?;
        let field_1 = fields.required("lines")?;
        let field_2 = fields.optional("part")?;
        let field_3 = fields.required("step")?;
        let rest = fields.rest()?;
        Ok(Self {
            line: field_0,
            lines: field_1,
            part: field_2,
            step: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogSection {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("line", &self.line)?;
        out.put("lines", &self.lines)?;
        crate::models::codec::put_some(out, "part", &self.part)?;
        out.put("step", &self.step)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogSection {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogSection {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
