// this file is @generated
use super::{code_commit::CodeCommit, code_file_change::CodeFileChange};

/// What `head` brings over `base` in a product's directory: its commits and the files they change.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeCompare {
    /// Commits of `head` that `base` lacks.
    pub ahead: i32,

    /// The commit compared from; `None` for a repository's first commit, which has no parent.
    pub base: Option<String>,

    /// Commits of `base` that `head` lacks.
    pub behind: i32,

    /// The newest first.
    pub commits: Vec<CodeCommit>,

    /// The files under the product's directory, in path order.
    pub files: Vec<CodeFileChange>,

    pub head: String,

    /// The product's directory in the repository; empty at its root.
    pub root: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeCompare {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ahead: i32,
        behind: i32,
        commits: Vec<CodeCommit>,
        files: Vec<CodeFileChange>,
        head: impl Into<String>,
        root: impl Into<String>,
    ) -> Self {
        Self {
            ahead,
            base: None,
            behind,
            commits,
            files,
            head: head.into(),
            root: root.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeCompare {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ahead")?;
        let field_1 = fields.optional("base")?;
        let field_2 = fields.required("behind")?;
        let field_3 = fields.required("commits")?;
        let field_4 = fields.required("files")?;
        let field_5 = fields.required("head")?;
        let field_6 = fields.required("root")?;
        let rest = fields.rest()?;
        Ok(Self {
            ahead: field_0,
            base: field_1,
            behind: field_2,
            commits: field_3,
            files: field_4,
            head: field_5,
            root: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeCompare {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ahead", &self.ahead)?;
        crate::models::codec::put_some(out, "base", &self.base)?;
        out.put("behind", &self.behind)?;
        out.put("commits", &self.commits)?;
        out.put("files", &self.files)?;
        out.put("head", &self.head)?;
        out.put("root", &self.root)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeCompare {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeCompare {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
