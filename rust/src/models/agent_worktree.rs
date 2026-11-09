// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AgentWorktree {
    pub branch: String,

    pub is_main: bool,

    pub path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AgentWorktree {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(branch: impl Into<String>, is_main: bool, path: impl Into<String>) -> Self {
        Self {
            branch: branch.into(),
            is_main,
            path: path.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AgentWorktree {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branch")?;
        let field_1 = fields.required("is_main")?;
        let field_2 = fields.required("path")?;
        let rest = fields.rest()?;
        Ok(Self {
            branch: field_0,
            is_main: field_1,
            path: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AgentWorktree {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branch", &self.branch)?;
        out.put("is_main", &self.is_main)?;
        out.put("path", &self.path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AgentWorktree {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AgentWorktree {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
