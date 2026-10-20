// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateAppInstanceCrdRequestBody {
    /// Concrete parameter values. Keys must match `AppTemplate.spec.parameters[*].name`.
    /// Validation against the declared parameter schema happens in the operator.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameters: Option<serde_json::Value>,

    /// DNS-1123 slug — also the CRD object name in the org namespace, and the
    /// initial display name (override later via `PATCH .../app-instances/{slug}`).
    pub slug: String,

    /// Name of the `AppTemplate` to instantiate.
    pub template_name: String,

    /// Semver version declared in `AppTemplate.spec.metadata.version`.
    pub template_version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateAppInstanceCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        slug: impl Into<String>,
        template_name: impl Into<String>,
        template_version: impl Into<String>,
    ) -> Self {
        Self {
            parameters: None,
            slug: slug.into(),
            template_name: template_name.into(),
            template_version: template_version.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `parameters`.
    #[must_use]
    pub fn parameters(mut self, parameters: impl Into<serde_json::Value>) -> Self {
        self.parameters = Some(parameters.into());
        self
    }
}
