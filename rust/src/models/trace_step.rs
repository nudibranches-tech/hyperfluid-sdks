// this file is @generated
use super::trace_kind::TraceKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TraceStep {
    pub description: String,

    pub file: String,

    pub kind: TraceKind,

    pub line: i64,

    pub scope: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TraceStep {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        file: impl Into<String>,
        kind: impl Into<TraceKind>,
        line: i64,
        scope: impl Into<String>,
    ) -> Self {
        Self {
            description: description.into(),
            file: file.into(),
            kind: kind.into(),
            line,
            scope: scope.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TraceStep {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("file")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("line")?;
        let field_4 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            file: field_1,
            kind: field_2,
            line: field_3,
            scope: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TraceStep {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("file", &self.file)?;
        out.put("kind", &self.kind)?;
        out.put("line", &self.line)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TraceStep {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TraceStep {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
