// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`BucketsArchiveOperations::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct BucketsArchiveOperationsListOptions {
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
}

impl BucketsArchiveOperationsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            offset: None,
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

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }

    /// Sets the `offset` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_offset(mut self, offset: Option<i64>) -> Self {
        self.offset = offset;
        self
    }
}

/// Query and header parameters of [`BucketsArchiveOperations::download`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct BucketsArchiveOperationsDownloadOptions {
    /// URL expiration in seconds. An explicit staging bucket: default 3600,
    /// max 86400. Transit: default 300, max 3600 and never past the export's
    /// expiry.
    pub expires_in: Option<i64>,
}

impl BucketsArchiveOperationsDownloadOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { expires_in: None }
    }

    /// Sets the `expires_in` query parameter.
    #[must_use]
    pub fn expires_in(mut self, expires_in: impl Into<i64>) -> Self {
        self.expires_in = Some(expires_in.into());
        self
    }

    /// Sets the `expires_in` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_expires_in(mut self, expires_in: Option<i64>) -> Self {
        self.expires_in = expires_in;
        self
    }
}

/// The buckets archive operations API, from
/// [`Buckets::archive_operations`](crate::api::Buckets::archive_operations).
#[derive(Clone)]
pub struct BucketsArchiveOperations {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for BucketsArchiveOperations {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("BucketsArchiveOperations")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl BucketsArchiveOperations {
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

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: impl Into<Option<BucketsArchiveOperationsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::BucketArchiveOperation>> {
        let BucketsArchiveOperationsListOptions { limit, offset } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        operation_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::BucketArchiveOperation> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_styled_path_param("operation_id", operation_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn download(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        operation_id: uuid::Uuid,
        options: impl Into<Option<BucketsArchiveOperationsDownloadOptions>>,
    ) -> crate::api::Call<crate::models::ArchiveDownloadResponse> {
        let BucketsArchiveOperationsDownloadOptions { expires_in } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download")

        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("bucket_name", bucket_name)
            .with_styled_path_param("operation_id", operation_id, "simple", false)
            .with_optional_query_param("expires_in", expires_in)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
