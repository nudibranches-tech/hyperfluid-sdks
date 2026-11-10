// this file is @generated

/// One repo file surfaced by the read-only file finder. `path` is repo-relative
/// (the shape opencode's `/find/file` returns); `name` is the basename, derived
/// here so the frontend doesn't have to split paths.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationFile {
    /// True for an EMPTY folder. The tree infers every other folder from the
    /// file paths nested under it, so only a folder with nothing inside (just
    /// created from the tree, say) needs its own entry. Always false in search
    /// results.
    pub is_dir: Option<bool>,

    /// Basename, e.g. `main.rs`.
    pub name: String,

    /// Repo-relative path, e.g. `src/main.rs`.
    pub path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationFile {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, path: impl Into<String>) -> Self {
        Self {
            is_dir: None,
            name: name.into(),
            path: path.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationFile {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("is_dir")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("path")?;
        let rest = fields.rest()?;
        Ok(Self {
            is_dir: field_0,
            name: field_1,
            path: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationFile {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "is_dir", &self.is_dir)?;
        out.put("name", &self.name)?;
        out.put("path", &self.path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationFile {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationFile {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
