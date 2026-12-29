// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`BucketsObjects::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct BucketsObjectsListOptions {
    /// The `prefix` query parameter.
    pub prefix: Option<String>,
    /// The `delimiter` query parameter.
    pub delimiter: Option<String>,
    /// The `continuation_token` query parameter.
    pub continuation_token: Option<String>,
}

impl BucketsObjectsListOptions {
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

    /// Sets the `prefix` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_prefix(mut self, prefix: Option<String>) -> Self {
        self.prefix = prefix;
        self
    }

    /// Sets the `delimiter` query parameter.
    #[must_use]
    pub fn delimiter(mut self, delimiter: impl Into<String>) -> Self {
        self.delimiter = Some(delimiter.into());
        self
    }

    /// Sets the `delimiter` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_delimiter(mut self, delimiter: Option<String>) -> Self {
        self.delimiter = delimiter;
        self
    }

    /// Sets the `continuation_token` query parameter.
    #[must_use]
    pub fn continuation_token(mut self, continuation_token: impl Into<String>) -> Self {
        self.continuation_token = Some(continuation_token.into());
        self
    }

    /// Sets the `continuation_token` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_continuation_token(mut self, continuation_token: Option<String>) -> Self {
        self.continuation_token = continuation_token;
        self
    }
}

/// Query and header parameters of [`BucketsObjects::delete`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsObjectsDeleteOptions {
    /// The `key` query parameter.
    pub key: String,
}

impl BucketsObjectsDeleteOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self { key: key.into() }
    }
}

/// Query and header parameters of [`BucketsObjects::list_details`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsObjectsListDetailsOptions {
    /// The `key` query parameter.
    pub key: String,
}

impl BucketsObjectsListDetailsOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self { key: key.into() }
    }
}

/// Query and header parameters of [`BucketsObjects::download`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsObjectsDownloadOptions {
    /// The `key` query parameter.
    pub key: String,
    /// One version of the object rather than the current one.
    pub version_id: Option<String>,
}

impl BucketsObjectsDownloadOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            version_id: None,
        }
    }

    /// Sets the `version_id` query parameter.
    #[must_use]
    pub fn version_id(mut self, version_id: impl Into<String>) -> Self {
        self.version_id = Some(version_id.into());
        self
    }

    /// Sets the `version_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_version_id(mut self, version_id: Option<String>) -> Self {
        self.version_id = version_id;
        self
    }
}

/// Query and header parameters of [`BucketsObjects::delete_prefix`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsObjectsDeletePrefixOptions {
    /// The folder to empty: non-empty and ending with `/`.
    pub prefix: String,
}

impl BucketsObjectsDeletePrefixOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(prefix: impl Into<String>) -> Self {
        Self {
            prefix: prefix.into(),
        }
    }
}

/// Query and header parameters of [`BucketsObjects::upload`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsObjectsUploadOptions {
    /// The `key` query parameter.
    pub key: String,
}

impl BucketsObjectsUploadOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self { key: key.into() }
    }
}

/// The buckets objects API, from
/// [`Buckets::objects`](crate::api::Buckets::objects).
#[derive(Clone)]
pub struct BucketsObjects {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for BucketsObjects {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("BucketsObjects")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl BucketsObjects {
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

    /// The versions API, with the options of this one.
    #[must_use]
    pub fn versions(&self) -> super::BucketsObjectsVersions {
        super::BucketsObjectsVersions::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: impl Into<Option<BucketsObjectsListOptions>>,
    ) -> crate::api::Call<crate::models::BucketObjectListing> {
        let BucketsObjectsListOptions {
            prefix,
            delimiter,
            continuation_token,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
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
    pub fn delete(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: BucketsObjectsDeleteOptions,
    ) -> crate::api::Call<()> {
        let BucketsObjectsDeleteOptions { key } = options;

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("key", &key)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_details(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: BucketsObjectsListDetailsOptions,
    ) -> crate::api::Call<crate::models::BucketObjectDetails> {
        let BucketsObjectsListDetailsOptions { key } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("key", &key)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Streams an object. A `Range` header (`bytes=0-1023`) reads only these bytes.
    ///
    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 416).
    pub fn download(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: BucketsObjectsDownloadOptions,
    ) -> crate::api::Call<crate::api::BinaryResponse> {
        let BucketsObjectsDownloadOptions { key, version_id } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("key", &key)
        .with_optional_query_param("version_id", version_id)
        .with_options(&self.options)
        .binary(&self.cfg)
    }

    /// `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn delete_prefix(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: BucketsObjectsDeletePrefixOptions,
    ) -> crate::api::Call<crate::models::DeletePrefixResult> {
        let BucketsObjectsDeletePrefixOptions { prefix } = options;

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("prefix", &prefix)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 413).
    pub fn upload(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        body: crate::api::Upload,
        options: BucketsObjectsUploadOptions,
    ) -> crate::api::Call<()> {
        let BucketsObjectsUploadOptions { key } = options;

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("key", &key)
        .with_upload_body(Some(body), "application/octet-stream")
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
