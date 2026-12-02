// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ArgoCdConnection::update`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ArgoCdConnectionUpdateOptions {
    /// Close, as abandoned, the pauses and revision changes Hyperfluid holds on
    /// the Argo CD being left. Without it, they block the change.
    pub abandon_open_records: Option<bool>,
}

impl ArgoCdConnectionUpdateOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            abandon_open_records: None,
        }
    }

    /// Sets the `abandon_open_records` query parameter.
    #[must_use]
    pub fn abandon_open_records(mut self, abandon_open_records: impl Into<bool>) -> Self {
        self.abandon_open_records = Some(abandon_open_records.into());
        self
    }

    /// Sets the `abandon_open_records` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_abandon_open_records(mut self, abandon_open_records: Option<bool>) -> Self {
        self.abandon_open_records = abandon_open_records;
        self
    }
}

/// Query and header parameters of [`ArgoCdConnection::delete`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ArgoCdConnectionDeleteOptions {
    /// Close, as abandoned, the pauses and revision changes Hyperfluid holds on
    /// the Argo CD being left. Without it, they block the change.
    pub abandon_open_records: Option<bool>,
}

impl ArgoCdConnectionDeleteOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            abandon_open_records: None,
        }
    }

    /// Sets the `abandon_open_records` query parameter.
    #[must_use]
    pub fn abandon_open_records(mut self, abandon_open_records: impl Into<bool>) -> Self {
        self.abandon_open_records = Some(abandon_open_records.into());
        self
    }

    /// Sets the `abandon_open_records` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_abandon_open_records(mut self, abandon_open_records: Option<bool>) -> Self {
        self.abandon_open_records = abandon_open_records;
        self
    }
}

/// The argo cd connection API, from
/// [`ArgoCd::connection`](crate::api::ArgoCd::connection).
#[derive(Clone)]
pub struct ArgoCdConnection {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ArgoCdConnection {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ArgoCdConnection")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ArgoCdConnection {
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

    /// `GET /api/v1/organizations/{organization_id}/argocd/connection`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ArgocdConnectionResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/argocd/connection",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/argocd/connection`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 422, 502, 503).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        put_argocd_connection_request: crate::models::PutArgocdConnectionRequest,
        options: impl Into<Option<ArgoCdConnectionUpdateOptions>>,
    ) -> crate::api::Call<crate::models::ArgocdConnectionResponse> {
        let ArgoCdConnectionUpdateOptions {
            abandon_open_records,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/argocd/connection",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("abandon_open_records", abandon_open_records)
        .with_body_param(put_argocd_connection_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/argocd/connection`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<ArgoCdConnectionDeleteOptions>>,
    ) -> crate::api::Call<()> {
        let ArgoCdConnectionDeleteOptions {
            abandon_open_records,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/argocd/connection",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("abandon_open_records", abandon_open_records)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/argocd/connection/test`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 422).
    pub fn test(
        &self,
        organization_id: uuid::Uuid,
        test_argocd_connection_request: crate::models::TestArgocdConnectionRequest,
    ) -> crate::api::Call<crate::models::ArgocdConnectionTestResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/argocd/connection/test",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(test_argocd_connection_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
