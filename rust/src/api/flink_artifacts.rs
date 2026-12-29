// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`FlinkArtifacts::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct FlinkArtifactsListOptions {
    /// The `page` query parameter.
    pub page: Option<i64>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `search` query parameter.
    pub search: Option<String>,
}

impl FlinkArtifactsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            search: None,
        }
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_page(mut self, page: Option<i64>) -> Self {
        self.page = page;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `search` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_search(mut self, search: Option<String>) -> Self {
        self.search = search;
        self
    }
}

/// Multipart form fields of [`FlinkArtifacts::upload`]. File readers are
/// streamed and are not retried.
#[derive(Debug)]
pub struct FlinkArtifactsUploadBody {
    /// The jar: at most 256 MiB, a zip with `META-INF/MANIFEST.MF`.
    pub file: crate::api::Upload,
    /// Lowercase letters, digits, `.`, `_` and `-`.
    pub name: String,
    /// The `version` field.
    pub version: String,
}

/// The flink artifacts API, from the client's
/// [`flink_artifacts`](crate::api::Hyperfluid::flink_artifacts).
#[derive(Clone)]
pub struct FlinkArtifacts {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for FlinkArtifacts {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("FlinkArtifacts")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl FlinkArtifacts {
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

    /// `DELETE /api/v1/flink-artifacts/{artifact_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn delete(&self, artifact_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/flink-artifacts/{artifact_id}",
        )
        .with_styled_path_param("artifact_id", artifact_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    fn list_request(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<FlinkArtifactsListOptions>>,
    ) -> crate::api::Call<crate::models::FlinkArtifactsPage> {
        let FlinkArtifactsListOptions {
            page,
            limit,
            search,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`FlinkArtifactResponse`](crate::models::FlinkArtifactResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<FlinkArtifactsListOptions>>,
    ) -> crate::api::PageCall<crate::models::FlinkArtifactsPage, crate::models::FlinkArtifactResponse>
    {
        static WALK: crate::api::pagination::Walk<FlinkArtifactsListOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: FlinkArtifactsListOptions| {
            this.list_request(org_id.clone(), harbor_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::FLINK_ARTIFACTS_LIST,
            call,
        )
    }

    /// `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 413, 422, 502).
    pub fn upload(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        body: FlinkArtifactsUploadBody,
    ) -> crate::api::Call<crate::models::FlinkArtifactResponse> {
        let make_form = |body: FlinkArtifactsUploadBody| -> Result<crate::api::upload::Multipart> {
            let mut form = crate::api::upload::Multipart::new();
            form = form.file("file", body.file)?;
            form = form.field("name", body.name)?;
            form = form.field("version", body.version)?;
            Ok(form)
        };
        let form = make_form(body).map(Some);

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_multipart_body(form)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
