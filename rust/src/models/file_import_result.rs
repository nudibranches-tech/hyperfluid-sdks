// this file is @generated
use super::{import_file_format::ImportFileFormat, imported_column::ImportedColumn};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FileImportResult {
    /// `true` if the rows were appended to a table that already existed.
    pub appended: bool,

    pub columns: Vec<ImportedColumn>,

    pub format: ImportFileFormat,

    pub rows_imported: i64,

    /// `catalog.schema` the table lives in.
    pub schema_full_name: String,

    /// The sheet imported, for a workbook.
    pub sheet: Option<String>,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileImportResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        appended: bool,
        columns: Vec<ImportedColumn>,
        format: impl Into<ImportFileFormat>,
        rows_imported: i64,
        schema_full_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            appended,
            columns,
            format: format.into(),
            rows_imported,
            schema_full_name: schema_full_name.into(),
            sheet: None,
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FileImportResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("appended")?;
        let field_1 = fields.required("columns")?;
        let field_2 = fields.required("format")?;
        let field_3 = fields.required("rows_imported")?;
        let field_4 = fields.required("schema_full_name")?;
        let field_5 = fields.optional("sheet")?;
        let field_6 = fields.required("table_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            appended: field_0,
            columns: field_1,
            format: field_2,
            rows_imported: field_3,
            schema_full_name: field_4,
            sheet: field_5,
            table_name: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileImportResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("appended", &self.appended)?;
        out.put("columns", &self.columns)?;
        out.put("format", &self.format)?;
        out.put("rows_imported", &self.rows_imported)?;
        out.put("schema_full_name", &self.schema_full_name)?;
        crate::models::codec::put_some(out, "sheet", &self.sheet)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileImportResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileImportResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
