// this file is @generated
use super::agent_worktree::AgentWorktree;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AgentWorkspaces {
    pub branches: Vec<String>,

    pub current_branch: String,

    pub worktrees: Vec<AgentWorktree>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AgentWorkspaces {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branches: Vec<String>,
        current_branch: impl Into<String>,
        worktrees: Vec<AgentWorktree>,
    ) -> Self {
        Self {
            branches,
            current_branch: current_branch.into(),
            worktrees,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AgentWorkspaces {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branches")?;
        let field_1 = fields.required("current_branch")?;
        let field_2 = fields.required("worktrees")?;
        let rest = fields.rest()?;
        Ok(Self {
            branches: field_0,
            current_branch: field_1,
            worktrees: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AgentWorkspaces {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branches", &self.branches)?;
        out.put("current_branch", &self.current_branch)?;
        out.put("worktrees", &self.worktrees)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AgentWorkspaces {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AgentWorkspaces {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
