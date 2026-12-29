// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`EgressReviews::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct EgressReviewsListOptions {
    /// Default `proposed`.
    pub status: Option<ReviewStatusFilterDto>,
}

impl EgressReviewsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { status: None }
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<ReviewStatusFilterDto>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `status` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_status(mut self, status: Option<ReviewStatusFilterDto>) -> Self {
        self.status = status;
        self
    }
}

/// The egress reviews API, from
/// [`Egress::reviews`](crate::api::Egress::reviews).
#[derive(Clone)]
pub struct EgressReviews {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for EgressReviews {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("EgressReviews")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl EgressReviews {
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

    /// The items of the organization's environments in a review state
    /// (`proposed` by default: waiting for the organization's reviewers).
    ///
    /// `GET /api/v1/organizations/{organization_id}/egress/reviews`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<EgressReviewsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::EgressReviewItemDto>> {
        let EgressReviewsListOptions { status } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/egress/reviews",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("status", status)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Accept an item the platform offers: an entry is appended to the
    /// organization's list (the item's rule, or with `as_reference` the
    /// platform rule that covers it), and the decision recorded.
    ///
    /// `POST /api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/accept`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn accept(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        list_name: &str,
        item_key: &str,
        accept_egress_item_request: crate::models::AcceptEgressItemRequest,
    ) -> crate::api::Call<crate::models::EgressItemDto> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/accept")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("list_name", list_name)
            .with_path_param("item_key", item_key)
            .with_body_param(accept_egress_item_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Escalate an item the platform does not offer to the cockpit.
    ///
    /// `POST /api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/escalate`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn escalate(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        list_name: &str,
        item_key: &str,
        escalate_egress_item_request: crate::models::EscalateEgressItemRequest,
    ) -> crate::api::Call<crate::models::EgressItemDto> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/escalate")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("list_name", list_name)
            .with_path_param("item_key", item_key)
            .with_body_param(escalate_egress_item_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Refuse an item, with a comment the list's managers read.
    ///
    /// `POST /api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/refuse`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn refuse(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        list_name: &str,
        item_key: &str,
        refuse_egress_item_request: crate::models::RefuseEgressItemRequest,
    ) -> crate::api::Call<crate::models::EgressItemDto> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/refuse")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("list_name", list_name)
            .with_path_param("item_key", item_key)
            .with_body_param(refuse_egress_item_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
