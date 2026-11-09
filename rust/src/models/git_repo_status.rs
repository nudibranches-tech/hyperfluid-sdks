// this file is @generated

/// A workstation repository with the live state of its clone. This is what the
/// Source Control panel's repo switcher renders: one entry per repo, each with
/// enough state to show a badge without a round-trip per repo.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GitRepoStatus {
    /// Current branch. Empty when not cloned.
    pub branch: String,

    /// False when the directory is not (yet) a git clone in the pod: the
    /// workstation was just created, the clone failed, or the repo was added
    /// while the pod was down.
    pub cloned: bool,

    /// Clone directory under `/workspace` — the value to pass back as `repo`.
    pub dir: String,

    /// Whether the working tree has uncommitted changes.
    pub dirty: bool,

    /// `null` for the primary repository, which cannot be removed.
    pub id: Option<uuid::Uuid>,

    pub is_primary: bool,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GitRepoStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branch: impl Into<String>,
        cloned: bool,
        dir: impl Into<String>,
        dirty: bool,
        is_primary: bool,
        url: impl Into<String>,
    ) -> Self {
        Self {
            branch: branch.into(),
            cloned,
            dir: dir.into(),
            dirty,
            id: None,
            is_primary,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GitRepoStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branch")?;
        let field_1 = fields.required("cloned")?;
        let field_2 = fields.required("dir")?;
        let field_3 = fields.required("dirty")?;
        let field_4 = fields.optional("id")?;
        let field_5 = fields.required("is_primary")?;
        let field_6 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            branch: field_0,
            cloned: field_1,
            dir: field_2,
            dirty: field_3,
            id: field_4,
            is_primary: field_5,
            url: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GitRepoStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branch", &self.branch)?;
        out.put("cloned", &self.cloned)?;
        out.put("dir", &self.dir)?;
        out.put("dirty", &self.dirty)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("is_primary", &self.is_primary)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GitRepoStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GitRepoStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
