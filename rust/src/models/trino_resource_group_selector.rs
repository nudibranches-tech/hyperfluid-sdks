// this file is @generated
use serde::{Deserialize, Serialize};

/// One selector, matching a query against a group.
///
/// Every criterion is optional and they combine with AND. A selector with no
/// criterion at all matches everything, which is what makes the catch-all
/// work — and why a user-authored one would swallow every selector after it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct TrinoResourceGroupSelector {
    /// Tags the query must carry, all of them.
    #[serde(rename = "clientTags", skip_serializing_if = "Option::is_none")]
    pub client_tags: Option<Vec<String>>,

    /// Dotted path of the group queries matching this selector are assigned to.
    pub group: String,

    /// `SELECT`, `INSERT`, `DELETE`, `DESCRIBE`, `EXPLAIN`, `DATA_DEFINITION`.
    #[serde(rename = "queryType", skip_serializing_if = "Option::is_none")]
    pub query_type: Option<String>,

    /// Java regex over the client-declared source string.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub source: Option<String>,

    /// Java regex over the submitting principal. The only *authenticated*
    /// criterion here, and therefore the only one that is a fact rather than a
    /// claim: `source` and `client_tags` are set by the caller.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub user: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoResourceGroupSelector {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(group: impl Into<String>) -> Self {
        Self {
            client_tags: None,
            group: group.into(),
            query_type: None,
            source: None,
            user: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `client_tags`.
    #[must_use]
    pub fn client_tags(mut self, client_tags: impl Into<Vec<String>>) -> Self {
        self.client_tags = Some(client_tags.into());
        self
    }

    /// Sets `query_type`.
    #[must_use]
    pub fn query_type(mut self, query_type: impl Into<String>) -> Self {
        self.query_type = Some(query_type.into());
        self
    }

    /// Sets `source`.
    #[must_use]
    pub fn source(mut self, source: impl Into<String>) -> Self {
        self.source = Some(source.into());
        self
    }

    /// Sets `user`.
    #[must_use]
    pub fn user(mut self, user: impl Into<String>) -> Self {
        self.user = Some(user.into());
        self
    }
}
