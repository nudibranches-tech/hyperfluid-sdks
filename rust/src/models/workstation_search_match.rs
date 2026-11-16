// this file is @generated

/// One line that matched.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationSearchMatch {
    /// 1-based BYTE offset of the first match in the line (git's `--column`);
    /// the client converts it for display.
    pub column: i32,

    /// 1-based line number.
    pub line: i32,

    /// Repo-relative path of the file.
    pub path: String,

    /// The line, cut to 300 characters, without its line break.
    pub preview: String,

    /// The line was longer than the preview.
    pub preview_truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationSearchMatch {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        column: i32,
        line: i32,
        path: impl Into<String>,
        preview: impl Into<String>,
        preview_truncated: bool,
    ) -> Self {
        Self {
            column,
            line,
            path: path.into(),
            preview: preview.into(),
            preview_truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationSearchMatch {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("column")?;
        let field_1 = fields.required("line")?;
        let field_2 = fields.required("path")?;
        let field_3 = fields.required("preview")?;
        let field_4 = fields.required("preview_truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            column: field_0,
            line: field_1,
            path: field_2,
            preview: field_3,
            preview_truncated: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationSearchMatch {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("column", &self.column)?;
        out.put("line", &self.line)?;
        out.put("path", &self.path)?;
        out.put("preview", &self.preview)?;
        out.put("preview_truncated", &self.preview_truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationSearchMatch {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationSearchMatch {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
