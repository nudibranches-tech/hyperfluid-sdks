// this file is @generated
use serde::{Deserialize, Serialize};

/// A pre-baked agent the user can pick from the dropdown. The catalog is the
/// built-in defaults below MERGED with any `Agent` custom resources an org has
/// applied; the frontend renders one option per entry and keys the workspace
/// layout off `layout`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CatalogItem {
    pub default_system_prompt: String,

    pub description: String,

    pub id: String,

    /// Workspace layout the console renders for this agent's sessions:
    /// `code` | `cve` | `redteam` | `review` | `test`. Unknown values fall
    /// back to the conversational `code` layout on the frontend.
    pub layout: String,

    pub name: String,

    /// Optional one-click scan prompt the dashboard layouts send. `None` for
    /// the built-ins (they use their own baked-in prompt).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scan_prompt: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        default_system_prompt: impl Into<String>,
        description: impl Into<String>,
        id: impl Into<String>,
        layout: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            default_system_prompt: default_system_prompt.into(),
            description: description.into(),
            id: id.into(),
            layout: layout.into(),
            name: name.into(),
            scan_prompt: None,
            extra: serde_json::Map::new(),
        }
    }
}
