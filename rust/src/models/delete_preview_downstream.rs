// this file is @generated

/// A downstream resource that will be affected by the delete.
/// Currently scoped to child tables for a schema preview; the shape is
/// generic so we can add pipelines / queries later without breaking the
/// contract.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeletePreviewDownstream {
    /// Optional hint surfaced next to the name (e.g. owner of the child
    /// table, next run time for a pipeline).
    pub detail: Option<String>,

    /// `trino_table` / `pipeline` — a short tag the UI switches on.
    pub kind: String,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeletePreviewDownstream {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            detail: None,
            kind: kind.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeletePreviewDownstream {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("detail")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            detail: field_0,
            kind: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeletePreviewDownstream {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeletePreviewDownstream {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeletePreviewDownstream {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
