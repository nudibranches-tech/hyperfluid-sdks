// this file is @generated
use super::fact_source::FactSource;

/// Where a fact comes from: a file and its line, a release, the template, the platform.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FactOrigin {
    /// The template's name, or the release's number.
    pub detail: Option<String>,

    /// 1-based.
    pub line: Option<i32>,

    /// From the repository root.
    pub path: Option<String>,

    pub source: FactSource,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FactOrigin {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(source: impl Into<FactSource>) -> Self {
        Self {
            detail: None,
            line: None,
            path: None,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FactOrigin {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("detail")?;
        let field_1 = fields.optional("line")?;
        let field_2 = fields.optional("path")?;
        let field_3 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            detail: field_0,
            line: field_1,
            path: field_2,
            source: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FactOrigin {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        crate::models::codec::put_some(out, "line", &self.line)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FactOrigin {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FactOrigin {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
