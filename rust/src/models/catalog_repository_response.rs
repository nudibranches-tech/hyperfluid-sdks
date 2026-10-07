// this file is @generated
use serde::{Deserialize, Serialize};

/// One catalog repository entry, already filtered to a project the caller can
/// pull from.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CatalogRepositoryResponse {
    /// The `<harbor-slug>` segment (the harbor this repo lives under).
    pub harbor: String,

    /// The `<image>` segment (the repo name within the project).
    pub image: String,

    /// The `<project-name>` segment (the logical project this repo lives under).
    pub project: String,

    /// Full repository path `<harbor-slug>/<project-name>/<image>` (the org is
    /// in the registry Host, not the path — ADR-0014 §Scoping amendment).
    pub repository: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogRepositoryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor: impl Into<String>,
        image: impl Into<String>,
        project: impl Into<String>,
        repository: impl Into<String>,
    ) -> Self {
        Self {
            harbor: harbor.into(),
            image: image.into(),
            project: project.into(),
            repository: repository.into(),
            extra: serde_json::Map::new(),
        }
    }
}
