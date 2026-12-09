// this file is @generated
use super::code_tree_file::CodeTreeFile;

/// The files of a product's directory at a commit.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeTree {
    /// In path order.
    pub files: Vec<CodeTreeFile>,

    /// What was asked: a branch or a commit.
    pub rev: String,

    pub root: String,

    /// The commit it named.
    pub sha: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeTree {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        files: Vec<CodeTreeFile>,
        rev: impl Into<String>,
        root: impl Into<String>,
        sha: impl Into<String>,
    ) -> Self {
        Self {
            files,
            rev: rev.into(),
            root: root.into(),
            sha: sha.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeTree {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("files")?;
        let field_1 = fields.required("rev")?;
        let field_2 = fields.required("root")?;
        let field_3 = fields.required("sha")?;
        let rest = fields.rest()?;
        Ok(Self {
            files: field_0,
            rev: field_1,
            root: field_2,
            sha: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeTree {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("files", &self.files)?;
        out.put("rev", &self.rev)?;
        out.put("root", &self.root)?;
        out.put("sha", &self.sha)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeTree {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeTree {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
