// this file is @generated
use super::imported_column::ImportedColumn;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SheetPreview {
    /// The columns the table would get.
    pub columns: Vec<ImportedColumn>,

    /// Why this sheet cannot be imported (empty, header row out of range…).
    /// The other fields are empty when set.
    pub error: Option<String>,

    /// 1-based rows spanned by the sheet: the valid values of `header_row`.
    pub first_row: Option<i32>,

    /// 1-based row number of the header, detected or as sent.
    pub header_row: Option<i32>,

    pub last_row: Option<i32>,

    /// The sheet name; `null` for a CSV.
    pub name: Option<String>,

    /// The first data rows, one value per column, as displayed text.
    pub rows: Vec<Vec<Option<String>>>,

    /// Data rows in total.
    pub total_rows: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SheetPreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns: Vec<ImportedColumn>,
        rows: Vec<Vec<Option<String>>>,
        total_rows: i64,
    ) -> Self {
        Self {
            columns,
            error: None,
            first_row: None,
            header_row: None,
            last_row: None,
            name: None,
            rows,
            total_rows,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SheetPreview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("columns")?;
        let field_1 = fields.optional("error")?;
        let field_2 = fields.optional("first_row")?;
        let field_3 = fields.optional("header_row")?;
        let field_4 = fields.optional("last_row")?;
        let field_5 = fields.optional("name")?;
        let field_6 = fields.required("rows")?;
        let field_7 = fields.required("total_rows")?;
        let rest = fields.rest()?;
        Ok(Self {
            columns: field_0,
            error: field_1,
            first_row: field_2,
            header_row: field_3,
            last_row: field_4,
            name: field_5,
            rows: field_6,
            total_rows: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SheetPreview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("columns", &self.columns)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "first_row", &self.first_row)?;
        crate::models::codec::put_some(out, "header_row", &self.header_row)?;
        crate::models::codec::put_some(out, "last_row", &self.last_row)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("rows", &self.rows)?;
        out.put("total_rows", &self.total_rows)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SheetPreview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SheetPreview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
