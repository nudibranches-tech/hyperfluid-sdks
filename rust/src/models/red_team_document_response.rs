// this file is @generated
use super::document_kind::DocumentKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamDocumentResponse {
    /// The scrubbed document. Markdown for the rendered kinds, JSON text for
    /// the raw kinds; render as untrusted text.
    pub body: String,

    pub bytes: i32,

    pub kind: DocumentKind,

    pub run_id: uuid::Uuid,

    pub sha256: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamDocumentResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        body: impl Into<String>,
        bytes: i32,
        kind: impl Into<DocumentKind>,
        run_id: uuid::Uuid,
        sha256: impl Into<String>,
    ) -> Self {
        Self {
            body: body.into(),
            bytes,
            kind: kind.into(),
            run_id,
            sha256: sha256.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamDocumentResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("body")?;
        let field_1 = fields.required("bytes")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("run_id")?;
        let field_4 = fields.required("sha256")?;
        let rest = fields.rest()?;
        Ok(Self {
            body: field_0,
            bytes: field_1,
            kind: field_2,
            run_id: field_3,
            sha256: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamDocumentResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("body", &self.body)?;
        out.put("bytes", &self.bytes)?;
        out.put("kind", &self.kind)?;
        out.put("run_id", &self.run_id)?;
        out.put("sha256", &self.sha256)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamDocumentResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamDocumentResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
