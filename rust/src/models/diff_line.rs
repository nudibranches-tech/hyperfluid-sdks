// this file is @generated
use super::diff_line_kind::DiffLineKind;

/// One line of a diff, with its number on each side it is on.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DiffLine {
    pub kind: DiffLineKind,

    pub new_line: Option<i32>,

    pub old_line: Option<i32>,

    /// Without its line ending.
    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DiffLine {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<DiffLineKind>, text: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            new_line: None,
            old_line: None,
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DiffLine {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.optional("new_line")?;
        let field_2 = fields.optional("old_line")?;
        let field_3 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            new_line: field_1,
            old_line: field_2,
            text: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DiffLine {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "new_line", &self.new_line)?;
        crate::models::codec::put_some(out, "old_line", &self.old_line)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DiffLine {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DiffLine {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
