// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`YggdrasilBuilds::retrieve_log`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilBuildsRetrieveLogOptions {
    /// The first line (from 1); 1 by default.
    pub from: Option<i32>,
    /// The last line; 999 lines after `from` by default, never more than 4999 after it.
    pub to: Option<i32>,
}

impl YggdrasilBuildsRetrieveLogOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            from: None,
            to: None,
        }
    }

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<i32>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `from` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_from(mut self, from: Option<i32>) -> Self {
        self.from = from;
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<i32>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `to` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_to(mut self, to: Option<i32>) -> Self {
        self.to = to;
        self
    }
}

/// Query and header parameters of [`YggdrasilBuilds::retrieve_render`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilBuildsRetrieveRenderOptions {
    /// The render's DOM hash: a new capture of the same Build is a new URL, so each is cached for
    /// good. Not read.
    pub v: Option<String>,
}

impl YggdrasilBuildsRetrieveRenderOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { v: None }
    }

    /// Sets the `v` query parameter.
    #[must_use]
    pub fn v(mut self, v: impl Into<String>) -> Self {
        self.v = Some(v.into());
        self
    }

    /// Sets the `v` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_v(mut self, v: Option<String>) -> Self {
        self.v = v;
        self
    }
}

/// The yggdrasil builds API, from
/// [`Yggdrasil::builds`](crate::api::Yggdrasil::builds).
#[derive(Clone)]
pub struct YggdrasilBuilds {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilBuilds {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilBuilds")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilBuilds {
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

    /// A Build: its status, images and tests, each test bound to the Spec items its name proves (read
    /// through the Spec at the built commit), those items' text, and the size of its kept log.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        build_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::BuildDetail> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("build_id", build_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// "Capture again": renders the image a Build built, building nothing.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/capture`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn capture(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        build_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CaptureSummary> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/capture")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("build_id", build_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Lines of a Build's log as the console keeps it (the image job's output, then the tests'), so
    /// the log reads in the console.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/log`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_log(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        build_id: uuid::Uuid,
        options: impl Into<Option<YggdrasilBuildsRetrieveLogOptions>>,
    ) -> crate::api::Call<crate::models::BuildLogView> {
        let YggdrasilBuildsRetrieveLogOptions { from, to } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/log")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("build_id", build_id, "simple", false)
            .with_optional_query_param("from", from)
            .with_optional_query_param("to", to)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as text.
    /// A render is never generated on read, and a Build's renders never change, so the answer is
    /// cached for good (the Design tab adds `?v=<dom hash>`).
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/renders/{screen}/{state}/{file}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_render(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        build_id: uuid::Uuid,
        screen: &str,
        state: &str,
        file: &str,
        options: impl Into<Option<YggdrasilBuildsRetrieveRenderOptions>>,
    ) -> crate::api::Call<crate::api::BinaryResponse> {
        let YggdrasilBuildsRetrieveRenderOptions { v } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/renders/{screen}/{state}/{file}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("build_id", build_id, "simple", false)
            .with_path_param("screen", screen)
            .with_path_param("state", state)
            .with_path_param("file", file)
            .with_optional_query_param("v", v)
            .with_options(&self.options)
        .binary(&self.cfg)
    }
}
