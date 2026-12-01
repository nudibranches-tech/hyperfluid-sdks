// this file is @generated
use super::code_command_kind::CodeCommandKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSlashCommand {
    pub description: Option<String>,

    pub kind: CodeCommandKind,

    pub name: String,

    /// Where opencode found it: `command`, `mcp` or `skill`.
    pub source: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSlashCommand {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: impl Into<CodeCommandKind>,
        name: impl Into<String>,
        source: impl Into<String>,
    ) -> Self {
        Self {
            description: None,
            kind: kind.into(),
            name: name.into(),
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSlashCommand {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("description")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            kind: field_1,
            name: field_2,
            source: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSlashCommand {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSlashCommand {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSlashCommand {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
