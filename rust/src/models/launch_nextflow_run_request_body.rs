// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct LaunchNextflowRunRequestBody {
    /// Delete intermediate work files when the run succeeds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cleanup: Option<bool>,

    /// The run's name (also the `NextflowRun` CR name). When omitted, one is
    /// generated from the pipeline's repository slug plus a short random
    /// suffix.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    /// Pipeline parameters as a JSON object, passed with `-params-file`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub params: Option<String>,

    /// A hosted-project shorthand (`nf-core/rnaseq`) or an `https://`
    /// repository URL.
    pub pipeline: String,

    /// Config profiles (`-profile`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub profiles: Option<Vec<String>>,

    /// A finished run of the same environment to resume (`-resume`). Must
    /// name a run in a terminal phase with a session id.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resume_from: Option<String>,

    /// Branch, tag or commit (`-r`). Omitted runs the default branch.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub revision: Option<String>,

    /// Wall-clock ceiling of the head, in minutes. Omitted resolves to the
    /// platform default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub timeout_minutes: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LaunchNextflowRunRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pipeline: impl Into<String>) -> Self {
        Self {
            cleanup: None,
            name: None,
            params: None,
            pipeline: pipeline.into(),
            profiles: None,
            resume_from: None,
            revision: None,
            timeout_minutes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cleanup`.
    #[must_use]
    pub fn cleanup(mut self, cleanup: impl Into<bool>) -> Self {
        self.cleanup = Some(cleanup.into());
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }

    /// Sets `params`.
    #[must_use]
    pub fn params(mut self, params: impl Into<String>) -> Self {
        self.params = Some(params.into());
        self
    }

    /// Sets `profiles`.
    #[must_use]
    pub fn profiles(mut self, profiles: impl Into<Vec<String>>) -> Self {
        self.profiles = Some(profiles.into());
        self
    }

    /// Sets `resume_from`.
    #[must_use]
    pub fn resume_from(mut self, resume_from: impl Into<String>) -> Self {
        self.resume_from = Some(resume_from.into());
        self
    }

    /// Sets `revision`.
    #[must_use]
    pub fn revision(mut self, revision: impl Into<String>) -> Self {
        self.revision = Some(revision.into());
        self
    }

    /// Sets `timeout_minutes`.
    #[must_use]
    pub fn timeout_minutes(mut self, timeout_minutes: impl Into<i32>) -> Self {
        self.timeout_minutes = Some(timeout_minutes.into());
        self
    }
}
