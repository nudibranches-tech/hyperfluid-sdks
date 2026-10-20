// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The terraform registry API, from the client's
/// [`terraform_registry`](crate::api::Hyperfluid::terraform_registry).
#[derive(Clone)]
pub struct TerraformRegistry {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for TerraformRegistry {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("TerraformRegistry")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl TerraformRegistry {
    pub(super) fn new(cfg: std::sync::Arc<Configuration>) -> Self {
        Self {
            cfg,
            options: crate::api::RequestOptions::default(),
        }
    }

    /// Applies `options` (headers, timeout, retries, idempotency key) to the calls made
    /// through the returned value.
    #[must_use]
    pub fn with_options(mut self, options: crate::api::RequestOptions) -> Self {
        self.options = options;
        self
    }

    /// `GET /v1/providers/{namespace}/{provider_type}/versions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_provider_versions(
        &self,
        namespace: &str,
        provider_type: &str,
    ) -> crate::api::Call<crate::models::VersionsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/v1/providers/{namespace}/{provider_type}/versions",
        )
        .with_path_param("namespace", namespace)
        .with_path_param("provider_type", provider_type)
        .with_security(&[])
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
