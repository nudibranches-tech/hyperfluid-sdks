// this file is @generated
use super::field_kind::FieldKind;

/// A column of the file: its header as written, the id a field would take, and the kind of value
/// it holds.
#[derive(Clone, Debug, PartialEq)]
pub struct FileColumn {
    /// snake_case, unique in the file: what a field of the app would be named.
    pub id: String,

    pub kind: FieldKind,

    /// The header as it reads in the file.
    pub label: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileColumn {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        kind: impl Into<FieldKind>,
        label: impl Into<String>,
    ) -> Self {
        Self {
            id: id.into(),
            kind: kind.into(),
            label: label.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FileColumn {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("label")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            kind: field_1,
            label: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileColumn {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("label", &self.label)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileColumn {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileColumn {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
