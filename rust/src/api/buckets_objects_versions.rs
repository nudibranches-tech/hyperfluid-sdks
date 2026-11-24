// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`BucketsObjectsVersions::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct BucketsObjectsVersionsListOptions {
    /// The `prefix` query parameter.
    pub prefix: Option<String>,
    /// The `delimiter` query parameter.
    pub delimiter: Option<String>,
    /// The `key_marker` query parameter.
    pub key_marker: Option<String>,
    /// The `version_id_marker` query parameter.
    pub version_id_marker: Option<String>,
}

impl BucketsObjectsVersionsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            prefix: None,
            delimiter: None,
            key_marker: None,
            version_id_marker: None,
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

    /// Sets the `key_marker` query parameter.
    #[must_use]
    pub fn key_marker(mut self, key_marker: impl Into<String>) -> Self {
        self.key_marker = Some(key_marker.into());
        self
    }

    /// Sets the `key_marker` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_key_marker(mut self, key_marker: Option<String>) -> Self {
        self.key_marker = key_marker;
        self
    }

    /// Sets the `version_id_marker` query parameter.
    #[must_use]
    pub fn version_id_marker(mut self, version_id_marker: impl Into<String>) -> Self {
        self.version_id_marker = Some(version_id_marker.into());
        self
    }

    /// Sets the `version_id_marker` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_version_id_marker(mut self, version_id_marker: Option<String>) -> Self {
        self.version_id_marker = version_id_marker;
        self
    }
}

/// Query and header parameters of [`BucketsObjectsVersions::delete`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsObjectsVersionsDeleteOptions {
    /// The `key` query parameter.
    pub key: String,
    /// The `version_id` query parameter.
    pub version_id: String,
}

impl BucketsObjectsVersionsDeleteOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(key: impl Into<String>, version_id: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            version_id: version_id.into(),
        }
    }
}

/// Query and header parameters of [`BucketsObjectsVersions::restore`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct BucketsObjectsVersionsRestoreOptions {
    /// The `key` query parameter.
    pub key: String,
    /// The `version_id` query parameter.
    pub version_id: String,
}

impl BucketsObjectsVersionsRestoreOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(key: impl Into<String>, version_id: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            version_id: version_id.into(),
        }
    }
}

/// The buckets objects versions API, from
/// [`BucketsObjects::versions`](crate::api::BucketsObjects::versions).
#[derive(Clone)]
pub struct BucketsObjectsVersions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for BucketsObjectsVersions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("BucketsObjectsVersions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl BucketsObjectsVersions {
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

    /// `GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn list(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: impl Into<Option<BucketsObjectsVersionsListOptions>>,
    ) -> crate::api::Call<crate::models::BucketObjectVersionListing> {
        let BucketsObjectsVersionsListOptions {
            prefix,
            delimiter,
            key_marker,
            version_id_marker,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_optional_query_param("prefix", prefix)
        .with_optional_query_param("delimiter", delimiter)
        .with_optional_query_param("key_marker", key_marker)
        .with_optional_query_param("version_id_marker", version_id_marker)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Deletes one version for good, or removes a delete marker (which makes the
    /// version under it current again). Nothing brings a deleted version back.
    ///
    /// `DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: BucketsObjectsVersionsDeleteOptions,
    ) -> crate::api::Call<()> {
        let BucketsObjectsVersionsDeleteOptions { key, version_id } = options;

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("key", &key)
        .with_query_param("version_id", &version_id)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Makes an old version the current one again by copying it onto its key: the
    /// history keeps every version, the restored one included. Objects over 5 GiB
    /// cannot be restored this way (the single-request copy limit).
    ///
    /// `POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions/restore`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn restore(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        options: BucketsObjectsVersionsRestoreOptions,
    ) -> crate::api::Call<()> {
        let BucketsObjectsVersionsRestoreOptions { key, version_id } = options;

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions/restore",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_query_param("key", &key)
        .with_query_param("version_id", &version_id)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
