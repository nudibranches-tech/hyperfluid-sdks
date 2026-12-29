// this file is @generated
use super::manifest_outcome::ManifestOutcome;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManifestResult {
    /// Why a document is refused: a lint rule (`HC001` to `HC011`), the code the resource's own
    /// create route answers, or an access refusal (`forbidden`, `feature_disabled`).
    pub code: Option<String>,

    /// The document's position among the non-empty documents, from 0.
    pub index: i64,

    /// The document's kind, when it is one of the five.
    pub kind: Option<String>,

    /// `metadata.name`, when it is a plain name.
    pub name: Option<String>,

    pub outcome: ManifestOutcome,

    /// Where in the document, as a JSON pointer.
    pub pointer: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManifestResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(index: i64, outcome: impl Into<ManifestOutcome>) -> Self {
        Self {
            code: None,
            index,
            kind: None,
            name: None,
            outcome: outcome.into(),
            pointer: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManifestResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("code")?;
        let field_1 = fields.required("index")?;
        let field_2 = fields.optional("kind")?;
        let field_3 = fields.optional("name")?;
        let field_4 = fields.required("outcome")?;
        let field_5 = fields.optional("pointer")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            index: field_1,
            kind: field_2,
            name: field_3,
            outcome: field_4,
            pointer: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManifestResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "code", &self.code)?;
        out.put("index", &self.index)?;
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "pointer", &self.pointer)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManifestResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManifestResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
