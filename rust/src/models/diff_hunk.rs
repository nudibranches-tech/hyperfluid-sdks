// this file is @generated
use super::diff_line::DiffLine;

/// A run of changed lines with their context.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DiffHunk {
    pub lines: Vec<DiffLine>,

    pub new_lines: i32,

    pub new_start: i32,

    pub old_lines: i32,

    /// The first line of the hunk on each side, from 1 (0 when that side is empty).
    pub old_start: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DiffHunk {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        lines: Vec<DiffLine>,
        new_lines: i32,
        new_start: i32,
        old_lines: i32,
        old_start: i32,
    ) -> Self {
        Self {
            lines,
            new_lines,
            new_start,
            old_lines,
            old_start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DiffHunk {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("lines")?;
        let field_1 = fields.required("new_lines")?;
        let field_2 = fields.required("new_start")?;
        let field_3 = fields.required("old_lines")?;
        let field_4 = fields.required("old_start")?;
        let rest = fields.rest()?;
        Ok(Self {
            lines: field_0,
            new_lines: field_1,
            new_start: field_2,
            old_lines: field_3,
            old_start: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DiffHunk {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("lines", &self.lines)?;
        out.put("new_lines", &self.new_lines)?;
        out.put("new_start", &self.new_start)?;
        out.put("old_lines", &self.old_lines)?;
        out.put("old_start", &self.old_start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DiffHunk {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DiffHunk {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
