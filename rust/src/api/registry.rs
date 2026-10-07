// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Registry::retrieve_token`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct RegistryRetrieveTokenOptions {
    /// The registry's advertised service name (echoed into the JWT `aud`).
    pub service: Option<String>,
    /// Requested scope. Docker repeats `scope` once per requested repository;
    /// the handler collects **all** occurrences (this doc shows one).
    pub scope: Option<String>,
    /// Docker requests a refreshable token. v1 mints short-lived tokens only.
    pub offline_token: Option<bool>,
}

impl RegistryRetrieveTokenOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            service: None,
            scope: None,
            offline_token: None,
        }
    }

    /// Sets the `service` query parameter.
    #[must_use]
    pub fn service(mut self, service: impl Into<String>) -> Self {
        self.service = Some(service.into());
        self
    }

    /// Sets the `scope` query parameter.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<String>) -> Self {
        self.scope = Some(scope.into());
        self
    }

    /// Sets the `offline_token` query parameter.
    #[must_use]
    pub fn offline_token(mut self, offline_token: impl Into<bool>) -> Self {
        self.offline_token = Some(offline_token.into());
        self
    }
}

/// The registry API, from the client's
/// [`registry`](crate::api::Hyperfluid::registry).
#[derive(Clone)]
pub struct Registry {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Registry {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Registry")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Registry {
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

    /// `GET /registry/token`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 503).
    pub fn retrieve_token(
        &self,
        options: impl Into<Option<RegistryRetrieveTokenOptions>>,
    ) -> crate::api::Call<crate::models::RegistryTokenResponse> {
        let RegistryRetrieveTokenOptions {
            service,
            scope,
            offline_token,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/registry/token")
            .with_optional_query_param("service", service)
            .with_optional_query_param("scope", scope)
            .with_optional_query_param("offline_token", offline_token)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
