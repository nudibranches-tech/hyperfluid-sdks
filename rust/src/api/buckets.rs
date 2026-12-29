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

    /// Sets the `name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_name(mut self, name: Option<String>) -> Self {
        self.name = name;
        self
    }
}

/// Query and header parameters of [`Buckets::delete`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct BucketsDeleteOptions {
    /// Also delete everything the bucket holds: every object, previous
    /// version, delete marker and unfinished upload. Without it, the bucket is
    /// deleted only when it is empty. A bucket under Object Lock is never
    /// emptied, whatever this says.
    pub delete_contents: Option<bool>,
}

impl BucketsDeleteOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            delete_contents: None,
        }
    }

    /// Sets the `delete_contents` query parameter.
    #[must_use]
    pub fn delete_contents(mut self, delete_contents: impl Into<bool>) -> Self {
        self.delete_contents = Some(delete_contents.into());
        self
    }

    /// Sets the `delete_contents` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_delete_contents(mut self, delete_contents: Option<bool>) -> Self {
        self.delete_contents = delete_contents;
        self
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

    /// The archive operations API, with the options of this one.
    #[must_use]
    pub fn archive_operations(&self) -> super::BucketsArchiveOperations {
        super::BucketsArchiveOperations::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The objects API, with the options of this one.
    #[must_use]
    pub fn objects(&self) -> super::BucketsObjects {
        super::BucketsObjects::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The tags API, with the options of this one.
    #[must_use]
    pub fn tags(&self) -> super::BucketsTags {
        super::BucketsTags::new(self.cfg.clone()).with_options(self.options.clone())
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
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_optional_query_param("name", name)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn create(
        &self,
        harbor_id: uuid::Uuid,
        create_hf_bucket_request: crate::models::CreateHfBucketRequest,
    ) -> crate::api::Call<crate::models::HfBucketView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/harbors/{harbor_id}/buckets")
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500, 503).
    pub fn delete(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: impl Into<Option<BucketsDeleteOptions>>,
    ) -> crate::api::Call<()> {
        let BucketsDeleteOptions { delete_contents } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_optional_query_param("delete_contents", delete_contents)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(patch_hf_bucket_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 429).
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(archive_export_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 413, 429).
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(abort_multipart_upload_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 413).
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(complete_multipart_upload_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Sign parts of a transit upload again. A part URL lives 15
    /// minutes, so an upload that lasts longer asks for the next ones as it goes:
    /// the caller is authorized anew each time, on their own open reservation, and
    /// every URL still signs the length the size declared at prepare gives it.
    ///
    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/part-urls`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn archive_import_part_urls(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        sign_archive_part_urls_request: crate::models::SignArchivePartUrlsRequest,
    ) -> crate::api::Call<crate::models::ArchivePartUrls> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/part-urls",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(sign_archive_part_urls_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 413, 429).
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(prepare_archive_import_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Release a transit upload reservation whose upload or import failed, by the
    /// `upload_operation_id` prepare returned: the creator's slot is free at once
    /// rather than two hours later, and what was uploaded is removed.
    ///
    /// `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/uploads/{upload_operation_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_archive_import_upload(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        upload_operation_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/uploads/{upload_operation_id}")

        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("bucket_name", bucket_name)
            .with_styled_path_param("upload_operation_id", upload_operation_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn archive_transit(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
    ) -> crate::api::Call<crate::models::ArchiveTransitInfo> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Returns an S3 key that reads and writes this one bucket. Requires
    /// `bucket:credentials_read` (Owner tier), not only `bucket:read`.
    ///
    /// Idempotent: a repeat call returns the same credential until it is rotated or
    /// revoked.
    ///
    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/credentials`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn list_credentials(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
    ) -> crate::api::Call<crate::models::BucketCredentials> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/credentials",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_lifecycle(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
    ) -> crate::api::Call<crate::models::BucketLifecycleResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replaces the bucket's lifecycle rules. A rule that deletes previous
    /// versions, or expires anything on a locked bucket, also needs
    /// `bucket:protection_update`. The answer comes once the backend holds the
    /// rules.
    ///
    /// `PUT /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn update_lifecycle(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        set_bucket_lifecycle_request: crate::models::SetBucketLifecycleRequest,
    ) -> crate::api::Call<crate::models::BucketLifecycleResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(set_bucket_lifecycle_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Removes every lifecycle rule of the bucket. Allowed while the
    /// organization's storage is frozen: removing a rule only keeps data. With
    /// the zone's lifecycle unavailable or the rules refused, the setting is
    /// removed altogether, so the bucket's other changes stop waiting on it.
    ///
    /// `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn delete_lifecycle(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
    ) -> crate::api::Call<crate::models::BucketLifecycleResponse> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_object_lock(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
    ) -> crate::api::Call<crate::models::BucketObjectLockResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Sets or clears the default retention of a locked bucket. The lock itself
    /// cannot be removed: there is no DELETE.
    ///
    /// `PUT /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn update_object_lock(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        set_bucket_object_lock_request: crate::models::SetBucketObjectLockRequest,
    ) -> crate::api::Call<crate::models::BucketObjectLockResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(set_bucket_object_lock_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 429).
    pub fn create_object_transfer(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        transfer_objects_request: crate::models::TransferObjectsRequest,
    ) -> crate::api::Call<crate::models::BucketArchiveOperation> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(transfer_objects_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_versioning(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
    ) -> crate::api::Call<crate::models::BucketVersioningResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Enables or suspends versioning, or (`unset`) removes a versioning setting
    /// the backend never held. The answer comes once the storage backend holds
    /// the new state, so the returned status is the applied one.
    ///
    /// `PUT /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn update_versioning(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        set_bucket_versioning_request: crate::models::SetBucketVersioningRequest,
    ) -> crate::api::Call<crate::models::BucketVersioningResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(set_bucket_versioning_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
