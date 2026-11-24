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
    pub fn delete(&self, harbor_id: uuid::Uuid, bucket_name: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(prepare_archive_import_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Returns a bucket-scoped s0 gateway key: a stable, platform-provisioned
    /// identity (`PlatformS3Consumer::BucketCredentialsReveal`) holding the full
    /// data-plane verb set on this ONE bucket, in place of the harbor-wide RGW
    /// tenant-owner key this replaced. Requires `bucket:credentials_read` (Owner
    /// tier) — deliberately stricter than `bucket:read`, which only gates
    /// metadata.
    ///
    /// Idempotent, like the static secret it replaces: the identity and its key
    /// are ensured, not recreated, so a repeat call returns the SAME credential
    /// until it is rotated or revoked.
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

    /// Removes the bucket's tags. With the zone's tagging available the tag set
    /// is emptied; with it unavailable (a create-time tag set the zone refused)
    /// the setting is removed altogether, so the bucket's other changes stop
    /// waiting on it.
    ///
    /// `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 503).
    pub fn delete_tags(&self, harbor_id: uuid::Uuid, bucket_name: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .empty(&self.cfg)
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
