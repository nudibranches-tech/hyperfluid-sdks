// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FileContent {
    /// UTF-8 content. Empty for binary, too-large, missing, or non-regular files.
    pub content: String,

    /// True when the file may be edited in-browser (regular + UTF-8 + within the
    /// editable size cap).
    pub editable: bool,

    /// sha256 of the on-disk bytes — the autosave precondition token. Empty when
    /// the file does not exist.
    pub hash: String,

    pub path: String,

    /// Why the file is view-only / unavailable when `editable` is false:
    /// `missing` | `directory` | `binary` | `too_large` | `outside_repository`
    /// (the path resolves outside the clone through a symlink). `None` when
    /// editable.
    pub reason: Option<String>,

    /// File size in bytes (0 when missing).
    pub size: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileContent {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        content: impl Into<String>,
        editable: bool,
        hash: impl Into<String>,
        path: impl Into<String>,
        size: i64,
    ) -> Self {
        Self {
            content: content.into(),
            editable,
            hash: hash.into(),
            path: path.into(),
            reason: None,
            size,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FileContent {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.required("editable")?;
        let field_2 = fields.required("hash")?;
        let field_3 = fields.required("path")?;
        let field_4 = fields.optional("reason")?;
        let field_5 = fields.required("size")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            editable: field_1,
            hash: field_2,
            path: field_3,
            reason: field_4,
            size: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileContent {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        out.put("editable", &self.editable)?;
        out.put("hash", &self.hash)?;
        out.put("path", &self.path)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("size", &self.size)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileContent {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileContent {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
