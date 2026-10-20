// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`S3Sessions::create`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct S3SessionsCreateOptions {
    /// The `zone_id` query parameter.
    pub zone_id: Option<String>,
}

impl S3SessionsCreateOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { zone_id: None }
    }

    /// Sets the `zone_id` query parameter.
    #[must_use]
    pub fn zone_id(mut self, zone_id: impl Into<String>) -> Self {
        self.zone_id = Some(zone_id.into());
        self
    }

    /// Sets the `zone_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_zone_id(mut self, zone_id: Option<String>) -> Self {
        self.zone_id = zone_id;
        self
    }
}

/// The s3 sessions API, from the client's
/// [`s3_sessions`](crate::api::Hyperfluid::s3_sessions).
#[derive(Clone)]
pub struct S3Sessions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for S3Sessions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("S3Sessions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl S3Sessions {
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

    /// `POST /api/v1/harbors/{harbor_id}/s3-sessions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn create(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<S3SessionsCreateOptions>>,
    ) -> crate::api::Call<crate::models::S3SessionCredentials> {
        let S3SessionsCreateOptions { zone_id } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/s3-sessions",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_optional_query_param("zone_id", zone_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
