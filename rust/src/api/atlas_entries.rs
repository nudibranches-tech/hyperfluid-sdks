// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`AtlasEntries::delete`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct AtlasEntriesDeleteOptions {
    /// The `revision` query parameter.
    pub revision: i64,
}

impl AtlasEntriesDeleteOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(revision: impl Into<i64>) -> Self {
        Self {
            revision: revision.into(),
        }
    }
}

/// Query and header parameters of [`AtlasEntries::list_history`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AtlasEntriesListHistoryOptions {
    /// The `before` query parameter.
    pub before: Option<i64>,
}

impl AtlasEntriesListHistoryOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { before: None }
    }

    /// Sets the `before` query parameter.
    #[must_use]
    pub fn before(mut self, before: impl Into<i64>) -> Self {
        self.before = Some(before.into());
        self
    }

    /// Sets the `before` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_before(mut self, before: Option<i64>) -> Self {
        self.before = before;
        self
    }
}

/// The atlas entries API, from
/// [`Atlas::entries`](crate::api::Atlas::entries).
#[derive(Clone)]
pub struct AtlasEntries {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AtlasEntries {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AtlasEntries")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AtlasEntries {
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

    /// `PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        entry_id: uuid::Uuid,
        atlas_save_entry: crate::models::AtlasSaveEntry,
    ) -> crate::api::Call<crate::models::AtlasEntry> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/docs/entries/{entry_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("entry_id", &entry_id, "simple", false)
        .with_body_param(atlas_save_entry)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        entry_id: uuid::Uuid,
        options: AtlasEntriesDeleteOptions,
    ) -> crate::api::Call<()> {
        let AtlasEntriesDeleteOptions { revision } = options;

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/docs/entries/{entry_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("entry_id", &entry_id, "simple", false)
        .with_query_param("revision", &revision)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_history(
        &self,
        organization_id: uuid::Uuid,
        entry_id: uuid::Uuid,
        options: impl Into<Option<AtlasEntriesListHistoryOptions>>,
    ) -> crate::api::Call<Vec<crate::models::AtlasProcedureRevision>> {
        let AtlasEntriesListHistoryOptions { before } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("entry_id", &entry_id, "simple", false)
        .with_optional_query_param("before", before)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
