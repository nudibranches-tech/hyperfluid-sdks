// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ContainerAppsGitSourceContainerAppsImageSource::list_syncs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions {
    /// Page size, 1 to 100 (default 10).
    pub limit: Option<i64>,
    /// `next_cursor` of the previous page.
    pub cursor: Option<String>,
}

impl ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            cursor: None,
        }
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

    /// Sets the `cursor` query parameter.
    #[must_use]
    pub fn cursor(mut self, cursor: impl Into<String>) -> Self {
        self.cursor = Some(cursor.into());
        self
    }

    /// Sets the `cursor` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_cursor(mut self, cursor: Option<String>) -> Self {
        self.cursor = cursor;
        self
    }
}

/// The container apps git source container apps image source API, from
/// [`ContainerAppsGitSourceContainerApps::image_source`](crate::api::ContainerAppsGitSourceContainerApps::image_source).
#[derive(Clone)]
pub struct ContainerAppsGitSourceContainerAppsImageSource {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ContainerAppsGitSourceContainerAppsImageSource {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ContainerAppsGitSourceContainerAppsImageSource")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ContainerAppsGitSourceContainerAppsImageSource {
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

    /// `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429).
    pub fn check(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CheckImageSourceResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("app_id", app_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422).
    pub fn detach(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        detach_image_source_request: impl Into<Option<crate::models::DetachImageSourceRequest>>,
    ) -> crate::api::Call<()> {
        let detach_image_source_request = detach_image_source_request.into();

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("app_id", app_id, "simple", false)
        .with_optional_body_param(detach_image_source_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429).
    pub fn sync(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        sync_image_source_request: crate::models::SyncImageSourceRequest,
    ) -> crate::api::Call<crate::models::SyncImageSourceResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("app_id", app_id, "simple", false)
        .with_body_param(sync_image_source_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_syncs_request(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        options: impl Into<Option<ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions>>,
    ) -> crate::api::Call<crate::models::ImageSourceSyncsPage> {
        let ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions { limit, cursor } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("app_id", app_id, "simple", false)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("cursor", cursor)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`SourceSyncEvent`](crate::models::SourceSyncEvent) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn list_syncs(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        options: impl Into<Option<ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions>>,
    ) -> crate::api::PageCall<crate::models::ImageSourceSyncsPage, crate::models::SourceSyncEvent>
    {
        static WALK: crate::api::pagination::Walk<
            ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions,
        > = crate::api::pagination::Walk::Cursor {
            get: |options| options.cursor.clone(),
            set: |options, cursor| options.cursor = Some(cursor),
            before: None,
        };
        let this = self.clone();
        let call =
            move |options: ContainerAppsGitSourceContainerAppsImageSourceListSyncsOptions| {
                this.list_syncs_request(organization_id.clone(), app_id.clone(), options)
            };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::CONTAINER_APPS_GIT_SOURCE_CONTAINER_APPS_IMAGE_SOURCE_LIST_SYNCS,
            call,
        )
    }
}
