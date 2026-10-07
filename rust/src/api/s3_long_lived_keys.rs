// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`S3LongLivedKeys::list_harbor_s3_keys`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct S3LongLivedKeysListHarborS3KeysOptions {
    /// The `zone_id` query parameter.
    pub zone_id: Option<String>,
}

impl S3LongLivedKeysListHarborS3KeysOptions {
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
}

/// Query and header parameters of [`S3LongLivedKeys::revoke_s3_key`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct S3LongLivedKeysRevokeS3KeyOptions {
    /// The `zone_id` query parameter.
    pub zone_id: Option<String>,
}

impl S3LongLivedKeysRevokeS3KeyOptions {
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
}

/// The s3 long lived keys API, from the client's
/// [`s3_long_lived_keys`](crate::api::Hyperfluid::s3_long_lived_keys).
#[derive(Clone)]
pub struct S3LongLivedKeys {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for S3LongLivedKeys {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("S3LongLivedKeys")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl S3LongLivedKeys {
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
    pub fn list_harbor_s3_keys(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<S3LongLivedKeysListHarborS3KeysOptions>>,
    ) -> crate::api::Call<Vec<crate::models::S3KeyListEntry>> {
        let S3LongLivedKeysListHarborS3KeysOptions { zone_id } = options.into().unwrap_or_default();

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
    pub fn create_harbor_s3_key(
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
    pub fn revoke_s3_key(
        &self,
        harbor_id: uuid::Uuid,
        key_id: uuid::Uuid,
        options: impl Into<Option<S3LongLivedKeysRevokeS3KeyOptions>>,
    ) -> crate::api::Call<crate::models::RevokedS3Key> {
        let S3LongLivedKeysRevokeS3KeyOptions { zone_id } = options.into().unwrap_or_default();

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

    /// Issue a long-lived S3 key confined to one or more buckets (optionally to
    /// prefixes under each) and a chosen set of data-plane verbs shared across all
    /// of them.
    ///
    /// This is the "generate a scoped key" flow: rather than the caller bringing a
    /// service account, the console creates a dedicated, customer-owned one carrying
    /// exactly the requested grants and mints the key for it. The account is a normal
    /// service account — visible in IAM, deletable by the customer — so revoking the
    /// key is either revoking it or deleting the account. The grants are unanchored
    /// (not platform-owned), so the customer keeps full control of them.
    ///
    /// The route resolves exactly ONE gateway target (one zone, hence one Ceph
    /// `target.tenant`) for the whole request, so every bucket in `scopes` is
    /// granted under that same tenant. This is correct only because all requested
    /// buckets belong to that one resolved zone — the frontend must only ever offer
    /// same-zone buckets in the picker. See [`scoped_bucket_paths`].
    ///
    /// If anything after the account is created fails, the account is torn down
    /// best-effort so a half-provisioned identity is not left behind.
    ///
    /// `POST /api/v1/harbors/{harbor_id}/scoped-s3-keys`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create_harbor_scoped_s3_key(
        &self,
        harbor_id: uuid::Uuid,
        issue_scoped_s3_key_request: crate::models::IssueScopedS3KeyRequest,
    ) -> crate::api::Call<crate::models::IssuedScopedS3Key> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/scoped-s3-keys",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(issue_scoped_s3_key_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
