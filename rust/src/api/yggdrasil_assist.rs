// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Multipart form fields of [`YggdrasilAssist::create_file`]. File readers are
/// streamed and are not retried.
#[derive(Debug)]
pub struct YggdrasilAssistCreateFileBody {
    /// A CSV file or an `.xlsx` workbook, at most 5 MiB.
    pub file: crate::api::Upload,
}

/// The yggdrasil assist API, from
/// [`Yggdrasil::assist`](crate::api::Yggdrasil::assist).
#[derive(Clone)]
pub struct YggdrasilAssist {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilAssist {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilAssist")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilAssist {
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

    /// The Builder answers a question asked while a person talks their need through, before any product
    /// exists: from the need and the draft so far, in a few plain sentences. Nothing is drafted or kept.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/answers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 422, 429).
    pub fn create_answer(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        draft_question_request: crate::models::DraftQuestionRequest,
    ) -> crate::api::Call<crate::models::DraftReply> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/answers",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(draft_question_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The Assistant drafts a Spec as it writes it: `capability` and `item` events, then `done` with
    /// the assembled draft, or `error`. The stream may be dropped by the browser at any time.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/drafts`, as an event stream of [`DraftEvent`](crate::models::DraftEvent).
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 422, 429).
    pub fn create_draft(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        draft_request: crate::models::DraftRequest,
    ) -> crate::api::Call<crate::api::EventStream<crate::models::DraftEvent>> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/drafts",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(draft_request)
        .with_options(&self.options)
        .typed_events(&self.cfg, false)
    }

    /// Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told about
    /// it: its columns with the kind of value each holds, its row count and its first rows. The file
    /// is not kept; send the summary back as the `file` of a draft request.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/files`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 413, 422, 429).
    pub fn create_file(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        body: YggdrasilAssistCreateFileBody,
    ) -> crate::api::Call<crate::models::FileSummary> {
        let make_form =
            |body: YggdrasilAssistCreateFileBody| -> Result<crate::api::upload::Multipart> {
                let mut form = crate::api::upload::Multipart::new();
                form = form.file("file", body.file)?;
                Ok(form)
            };
        let form = make_form(body).map(Some);

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/files",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_multipart_body(form)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
