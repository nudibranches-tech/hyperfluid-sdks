// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The buckets tags API, from
/// [`Buckets::tags`](crate::api::Buckets::tags).
#[derive(Clone)]
pub struct BucketsTags {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for BucketsTags {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("BucketsTags")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl BucketsTags {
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

    /// Replaces the bucket's tag set. The answer comes once the storage backend
    /// holds it, so the returned view is the applied one.
    ///
    /// `PUT /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn update(
        &self,
        harbor_id: uuid::Uuid,
        bucket_name: &str,
        set_bucket_tags_request: crate::models::SetBucketTagsRequest,
    ) -> crate::api::Call<crate::models::BucketTagsView> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_body_param(set_bucket_tags_request)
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
    pub fn delete(&self, harbor_id: uuid::Uuid, bucket_name: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("bucket_name", bucket_name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
