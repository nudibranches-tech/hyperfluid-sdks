// this file is @generated
use super::{file_column::FileColumn, intake_format::IntakeFormat};

/// What the Assistant is told about a file: never the file itself.
#[derive(Clone, Debug, PartialEq)]
pub struct FileSummary {
    pub columns: Vec<FileColumn>,

    pub file_name: String,

    pub format: IntakeFormat,

    /// Columns left out of `columns` (a sheet wider than [`COLUMNS_MAX`]).
    pub more_columns: Option<i32>,

    /// Data rows, header excluded.
    pub row_count: i64,

    /// The first rows, one value per column of `columns` (`null` for an empty cell).
    pub samples: Vec<Vec<Option<String>>>,

    /// The worksheet read, for a workbook (its first one).
    pub sheet: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns: Vec<FileColumn>,
        file_name: impl Into<String>,
        format: impl Into<IntakeFormat>,
        row_count: i64,
        samples: Vec<Vec<Option<String>>>,
    ) -> Self {
        Self {
            columns,
            file_name: file_name.into(),
            format: format.into(),
            more_columns: None,
            row_count,
            samples,
            sheet: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `more_columns`.
    #[must_use]
    pub fn more_columns(mut self, more_columns: impl Into<i32>) -> Self {
        self.more_columns = Some(more_columns.into());
        self
    }

    /// Sets `sheet`.
    #[must_use]
    pub fn sheet(mut self, sheet: impl Into<String>) -> Self {
        self.sheet = Some(sheet.into());
        self
    }
}

impl crate::models::codec::Decode for FileSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("columns")?;
        let field_1 = fields.required("file_name")?;
        let field_2 = fields.required("format")?;
        let field_3 = fields.optional("more_columns")?;
        let field_4 = fields.required("row_count")?;
        let field_5 = fields.required("samples")?;
        let field_6 = fields.optional("sheet")?;
        let rest = fields.rest()?;
        Ok(Self {
            columns: field_0,
            file_name: field_1,
            format: field_2,
            more_columns: field_3,
            row_count: field_4,
            samples: field_5,
            sheet: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("columns", &self.columns)?;
        out.put("file_name", &self.file_name)?;
        out.put("format", &self.format)?;
        crate::models::codec::put_some(out, "more_columns", &self.more_columns)?;
        out.put("row_count", &self.row_count)?;
        out.put("samples", &self.samples)?;
        crate::models::codec::put_some(out, "sheet", &self.sheet)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
