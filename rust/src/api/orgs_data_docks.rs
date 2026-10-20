// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`OrgsDataDocks::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct OrgsDataDocksListOptions {
    /// Filter by exact data dock slug (slugs are unique within a harbor).
    pub slug: Option<String>,
}

impl OrgsDataDocksListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { slug: None }
    }

    /// Sets the `slug` query parameter.
    #[must_use]
    pub fn slug(mut self, slug: impl Into<String>) -> Self {
        self.slug = Some(slug.into());
        self
    }

    /// Sets the `slug` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_slug(mut self, slug: Option<String>) -> Self {
        self.slug = slug;
        self
    }
}

/// The orgs data docks API, from
/// [`Orgs::data_docks`](crate::api::Orgs::data_docks).
#[derive(Clone)]
pub struct OrgsDataDocks {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OrgsDataDocks {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OrgsDataDocks")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OrgsDataDocks {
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

    /// `GET /api/v1/orgs/{organization_id}/data-docks`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<OrgsDataDocksListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::DataDock>> {
        let OrgsDataDocksListOptions { slug } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/data-docks",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("slug", slug)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/orgs/{organization_id}/data-docks/refresh`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn refresh(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RefreshDataDocksResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/data-docks/refresh",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
