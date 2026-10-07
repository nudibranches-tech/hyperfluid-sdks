// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Buckets::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct BucketsListOptions {
    /// Filter by exact bucket name (unique within a harbor).
    pub name: Option<String>,
}

impl BucketsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { name: None }
    }

    /// Sets the `name` query parameter.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }
}

/// Query and header parameters of [`Buckets::archive_operations`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct BucketsArchiveOperationsOptions {
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
}

impl BucketsArchiveOperationsOptions {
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

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }
}

/// Query and header parameters of [`Buckets::download_archive_operation`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct BucketsDownloadArchiveOperationOptions {
    /// URL expiration in seconds (default 3600, max 86400).
    pub expires_in: Option<i64>,
}

impl BucketsDownloadArchiveOperationOptions {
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
}

/// Query and header parameters of [`Buckets::list_objects`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct BucketsListObjectsOptions {
    /// The `prefix` query parameter.
    pub prefix: Option<String>,
    /// The `delimiter` query parameter.
    pub delimiter: Option<String>,
    /// The `continuation_token` query parameter.
    pub continuation_token: Option<String>,
}

impl BucketsListObjectsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            prefix: None,
            delimiter: None,
            continuation_token: None,
        }
    }

    /// Sets the `prefix` query parameter.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }

    /// Sets the `delimiter` query parameter.
    #[must_use]
    pub fn delimiter(mut self, delimiter: impl Into<String>) -> Self {
        self.delimiter = Some(delimiter.into());
        self
    }

    /// Sets the `continuation_token` query parameter.
    #[must_use]
    pub fn continuation_token(mut self, continuation_token: impl Into<String>) -> Self {
        self.continuation_token = Some(continuation_token.into());
        self
    }
}

/// Query and header parameters of [`Buckets::delete_objects`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsDeleteObjectsOptions {
    /// The `key` query parameter.
    pub key: String,
}

impl BucketsDeleteObjectsOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self { key: key.into() }
    }
}

/// Query and header parameters of [`Buckets::download_object`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsDownloadObjectOptions {
    /// The `key` query parameter.
    pub key: String,
}

impl BucketsDownloadObjectOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self { key: key.into() }
    }
}

/// Query and header parameters of [`Buckets::upload_object`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsUploadObjectOptions {
    /// The `key` query parameter.
    pub key: String,
}

impl BucketsUploadObjectOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self { key: key.into() }
    }
}

/// The buckets API, from the client's
/// [`buckets`](crate::api::Hyperfluid::buckets).
#[derive(Clone)]
pub struct Buckets {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Buckets {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Buckets")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Buckets {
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

    /// `GET /api/v1/harbors/{harbor_id}/buckets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<BucketsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::HfBucketView>> {
        let BucketsListOptions { name } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/harbors/{harbor_id}/buckets")
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_optional_query_param("name", name)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create(
        &self,
        harbor_id: uuid::Uuid,
        create_hf_bucket_request: crate::models::CreateHfBucketRequest,
    ) -> crate::api::Call<crate::models::HfBucketView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/harbors/{harbor_id}/buckets")
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_body_param(create_hf_bucket_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
    ) -> crate::api::Call<crate::models::HfBucketDetail> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(&self, harbor_id: uuid::Uuid, bucket_name: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        patch_hf_bucket_request: crate::models::PatchHfBucketRequest,
    ) -> crate::api::Call<crate::models::HfBucketView> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(patch_hf_bucket_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn archive_export(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        archive_export_request: crate::models::ArchiveExportRequest,
    ) -> crate::api::Call<crate::models::BucketArchiveOperation> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(archive_export_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn archive_import(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        archive_import_request: crate::models::ArchiveImportRequest,
    ) -> crate::api::Call<crate::models::BucketArchiveOperation> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(archive_import_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn archive_import_abort_multipart(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        abort_multipart_upload_request: crate::models::AbortMultipartUploadRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(abort_multipart_upload_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn archive_import_complete_multipart(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        complete_multipart_upload_request: crate::models::CompleteMultipartUploadRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(complete_multipart_upload_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn archive_import_prepare(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        prepare_archive_import_request: crate::models::PrepareArchiveImportRequest,
    ) -> crate::api::Call<crate::models::PrepareArchiveImportResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(prepare_archive_import_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn archive_operations(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: impl Into<Option<BucketsArchiveOperationsOptions>>,
    ) -> crate::api::Call<Vec<crate::models::BucketArchiveOperation>> {
        let BucketsArchiveOperationsOptions { limit, offset } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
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
    pub fn retrieve_archive_operation(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        operation_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::BucketArchiveOperation> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_styled_path_param("operation_id", &operation_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn download_archive_operation(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        operation_id: uuid::Uuid,
        options: impl Into<Option<BucketsDownloadArchiveOperationOptions>>,
    ) -> crate::api::Call<crate::models::ArchiveDownloadResponse> {
        let BucketsDownloadArchiveOperationOptions { expires_in } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download")

        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_path_param("bucket_name", bucket_name)
            .with_styled_path_param("operation_id", &operation_id, "simple", false)
            .with_optional_query_param("expires_in", expires_in)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Returns the harbor RGW **tenant-owner** access/secret key
    /// (`s3:*` on every bucket in the tenant, not just this one). Requires
    /// `bucket:credentials_read` (Owner tier) — deliberately stricter than
    /// `bucket:read`, which only gates metadata.
    ///
    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/credentials`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_credentials(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
    ) -> crate::api::Call<crate::models::BucketCredentials> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/credentials",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_objects(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: impl Into<Option<BucketsListObjectsOptions>>,
    ) -> crate::api::Call<crate::models::BucketObjectListing> {
        let BucketsListObjectsOptions {
            prefix,
            delimiter,
            continuation_token,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_optional_query_param("prefix", prefix)
        .with_optional_query_param("delimiter", delimiter)
        .with_optional_query_param("continuation_token", continuation_token)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_objects(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: BucketsDeleteObjectsOptions,
    ) -> crate::api::Call<()> {
        let BucketsDeleteObjectsOptions { key } = options;

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("key", &key)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_object(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: BucketsDownloadObjectOptions,
    ) -> crate::api::Call<bytes::Bytes> {
        let BucketsDownloadObjectOptions { key } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("key", &key)
        .with_options(&self.options)
        .binary(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 413).
    pub fn upload_object(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: BucketsUploadObjectOptions,
    ) -> crate::api::Call<()> {
        let BucketsUploadObjectOptions { key } = options;

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("key", &key)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
