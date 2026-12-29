// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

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

    /// The s3 keys API, with the options of this one.
    #[must_use]
    pub fn s3_keys(&self) -> super::S3LongLivedKeysS3Keys {
        super::S3LongLivedKeysS3Keys::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// Issue a long-lived S3 key confined to one or more buckets (optionally to
    /// prefixes under each) and a chosen set of data-plane verbs shared across all
    /// of them.
    ///
    /// A dedicated service account is created with exactly the requested grants, and the key
    /// is issued for it. The account belongs to the organization: revoke the key, or delete
    /// the account, to end the access.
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
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(issue_scoped_s3_key_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
