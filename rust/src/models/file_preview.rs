// this file is @generated
use super::{import_file_format::ImportFileFormat, sheet_preview::SheetPreview};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FilePreview {
    pub format: ImportFileFormat,

    /// CSV only: the delimiter used — the one sent, or the one guessed.
    pub separator: Option<String>,

    /// One entry per worksheet, in workbook order; a single entry, with no
    /// name, for a CSV.
    pub sheets: Vec<SheetPreview>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FilePreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(format: impl Into<ImportFileFormat>, sheets: Vec<SheetPreview>) -> Self {
        Self {
            format: format.into(),
            separator: None,
            sheets,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FilePreview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("format")?;
        let field_1 = fields.optional("separator")?;
        let field_2 = fields.required("sheets")?;
        let rest = fields.rest()?;
        Ok(Self {
            format: field_0,
            separator: field_1,
            sheets: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FilePreview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("format", &self.format)?;
        crate::models::codec::put_some(out, "separator", &self.separator)?;
        out.put("sheets", &self.sheets)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FilePreview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FilePreview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
