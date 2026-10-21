// this file is @generated
use serde::{Deserialize, Serialize};

/// GitHub App installation — org scope needs only
/// `Self-hosted runners: read & write` + `Metadata: read`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GithubConnectionCredentialDtoGithubAppVariant {
    /// App id (or client id) as shown on the App's settings page.
    pub app_id: String,

    /// **Optional.** The installation this connection is pinned to.
    ///
    /// Left out, Hyperfluid asks GitHub (`GET /app/installations`, signed
    /// with the key below) and fills it in — which is the whole point: the
    /// installation id is otherwise a number the user has to dig out of
    /// the tail of a `…/settings/installations/<id>` URL. It is only
    /// required when the App is installed on more than one account, and
    /// the 400 in that case names every candidate with its id.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub installation_id: Option<String>,

    pub kind: String,

    /// PEM-encoded App private key.
    pub private_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubConnectionCredentialDtoGithubAppVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(app_id: impl Into<String>, private_key: impl Into<String>) -> Self {
        Self {
            app_id: app_id.into(),
            installation_id: None,
            kind: "github_app".into(),
            private_key: private_key.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `installation_id`.
    #[must_use]
    pub fn installation_id(mut self, installation_id: impl Into<String>) -> Self {
        self.installation_id = Some(installation_id.into());
        self
    }
}
