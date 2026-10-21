// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The table classifications API, from the client's
/// [`table_classifications`](crate::api::Hyperfluid::table_classifications).
#[derive(Clone)]
pub struct TableClassifications {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for TableClassifications {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("TableClassifications")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl TableClassifications {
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

    /// List table classifications for an organization.
    ///
    /// `GET /api/v1/orgs/{organization_id}/table-classifications`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ListTableClassificationsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/table-classifications",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a new table classification.
    ///
    /// `POST /api/v1/orgs/{organization_id}/table-classifications`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_table_classification_body: crate::models::CreateTableClassificationBody,
    ) -> crate::api::Call<crate::models::TableClassificationResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/table-classifications",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_table_classification_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// AI-assisted classification of tables.
    ///
    /// `POST /api/v1/orgs/{organization_id}/table-classifications/ai-classify`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn ai_classify(
        &self,
        organization_id: uuid::Uuid,
        ai_classify_request_body: crate::models::AiClassifyRequestBody,
    ) -> crate::api::Call<crate::models::AiClassifyResponseBody> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/table-classifications/ai-classify",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(ai_classify_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get classification statistics for an organization.
    ///
    /// `GET /api/v1/orgs/{organization_id}/table-classifications/stats`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_stats(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ClassificationStatsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/table-classifications/stats",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a table classification.
    ///
    /// `DELETE /api/v1/orgs/{organization_id}/table-classifications/{classification_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        classification_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/orgs/{organization_id}/table-classifications/{classification_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("classification_id", &classification_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Update a table classification.
    ///
    /// `PATCH /api/v1/orgs/{organization_id}/table-classifications/{classification_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        classification_id: uuid::Uuid,
        update_table_classification_body: crate::models::UpdateTableClassificationBody,
    ) -> crate::api::Call<crate::models::TableClassificationResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/orgs/{organization_id}/table-classifications/{classification_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("classification_id", &classification_id, "simple", false)
        .with_body_param(update_table_classification_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
