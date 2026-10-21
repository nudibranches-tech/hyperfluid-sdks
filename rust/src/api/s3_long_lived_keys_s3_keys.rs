// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`S3LongLivedKeysS3Keys::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct S3LongLivedKeysS3KeysListOptions {
    /// The `zone_id` query parameter.
    pub zone_id: Option<String>,
}

impl S3LongLivedKeysS3KeysListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { zone_id: None }
    }

    /// Sets the `zone_id` query parameter.
    #[must_use]
    pub fn zone_id(mut self, zone_id: impl Into<String>) -> Self {
        self.zone_id = Some(zone_id.into());
        self
    }

    /// Sets the `zone_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_zone_id(mut self, zone_id: Option<String>) -> Self {
        self.zone_id = zone_id;
        self
    }
}

/// Query and header parameters of [`S3LongLivedKeysS3Keys::revoke`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct S3LongLivedKeysS3KeysRevokeOptions {
    /// The `zone_id` query parameter.
    pub zone_id: Option<String>,
}

impl S3LongLivedKeysS3KeysRevokeOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { zone_id: None }
    }

    /// Sets the `zone_id` query parameter.
    #[must_use]
    pub fn zone_id(mut self, zone_id: impl Into<String>) -> Self {
        self.zone_id = Some(zone_id.into());
        self
    }

    /// Sets the `zone_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_zone_id(mut self, zone_id: Option<String>) -> Self {
        self.zone_id = zone_id;
        self
    }
}

/// The s3 long lived keys s3 keys API, from
/// [`S3LongLivedKeys::s3_keys`](crate::api::S3LongLivedKeys::s3_keys).
#[derive(Clone)]
pub struct S3LongLivedKeysS3Keys {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for S3LongLivedKeysS3Keys {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("S3LongLivedKeysS3Keys")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl S3LongLivedKeysS3Keys {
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

    /// `GET /api/v1/harbors/{harbor_id}/s3-keys`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<S3LongLivedKeysS3KeysListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::S3KeyListEntry>> {
        let S3LongLivedKeysS3KeysListOptions { zone_id } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/harbors/{harbor_id}/s3-keys")
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_optional_query_param("zone_id", zone_id)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/s3-keys`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create(
        &self,
        harbor_id: uuid::Uuid,
        issue_s3_key_request: crate::models::IssueS3KeyRequest,
    ) -> crate::api::Call<crate::models::IssuedS3Key> {
        crate::request::Request::new(http::Method::POST, "/api/v1/harbors/{harbor_id}/s3-keys")
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_body_param(issue_s3_key_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn revoke(
        &self,
        harbor_id: uuid::Uuid,
        key_id: uuid::Uuid,
        options: impl Into<Option<S3LongLivedKeysS3KeysRevokeOptions>>,
    ) -> crate::api::Call<crate::models::RevokedS3Key> {
        let S3LongLivedKeysS3KeysRevokeOptions { zone_id } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/s3-keys/{key_id}",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_styled_path_param("key_id", &key_id, "simple", false)
        .with_optional_query_param("zone_id", zone_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
