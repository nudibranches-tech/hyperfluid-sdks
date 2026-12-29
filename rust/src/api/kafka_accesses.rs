// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`KafkaAccesses::list_kafka_service_accesses`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct KafkaAccessesListKafkaServiceAccessesOptions {
    /// Zero-based page (default 0).
    pub page: Option<i64>,
    /// Page size, 1 to 200 (default 50).
    pub limit: Option<i64>,
    /// Case-insensitive match on the access name.
    pub search: Option<String>,
    /// Only the accesses of this client.
    pub client_id: Option<uuid::Uuid>,
}

impl KafkaAccessesListKafkaServiceAccessesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            search: None,
            client_id: None,
        }
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_page(mut self, page: Option<i64>) -> Self {
        self.page = page;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `search` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_search(mut self, search: Option<String>) -> Self {
        self.search = search;
        self
    }

    /// Sets the `client_id` query parameter.
    #[must_use]
    pub fn client_id(mut self, client_id: impl Into<uuid::Uuid>) -> Self {
        self.client_id = Some(client_id.into());
        self
    }

    /// Sets the `client_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_client_id(mut self, client_id: Option<uuid::Uuid>) -> Self {
        self.client_id = client_id;
        self
    }
}

/// The kafka accesses API, from the client's
/// [`kafka_accesses`](crate::api::Hyperfluid::kafka_accesses).
#[derive(Clone)]
pub struct KafkaAccesses {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaAccesses {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaAccesses")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaAccesses {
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

    /// `GET /api/v1/kafka-accesses/{access_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        access_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaHfAccessResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/kafka-accesses/{access_id}")
            .with_styled_path_param("access_id", access_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `DELETE /api/v1/kafka-accesses/{access_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete(&self, access_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/kafka-accesses/{access_id}")
            .with_styled_path_param("access_id", access_id, "simple", false)
            .with_options(&self.options)
            .empty(&self.cfg)
    }

    /// `PATCH /api/v1/kafka-accesses/{access_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422).
    pub fn update(
        &self,
        access_id: uuid::Uuid,
        update_kafka_hf_access_request: crate::models::UpdateKafkaHfAccessRequest,
    ) -> crate::api::Call<crate::models::KafkaHfAccessResponse> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/kafka-accesses/{access_id}")
            .with_styled_path_param("access_id", access_id, "simple", false)
            .with_body_param(update_kafka_hf_access_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    fn list_kafka_service_accesses_request(
        &self,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<KafkaAccessesListKafkaServiceAccessesOptions>>,
    ) -> crate::api::Call<crate::models::KafkaHfAccessesPage> {
        let KafkaAccessesListKafkaServiceAccessesOptions {
            page,
            limit,
            search,
            client_id,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/accesses",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_optional_query_param("client_id", client_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}/accesses`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`KafkaHfAccessResponse`](crate::models::KafkaHfAccessResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_kafka_service_accesses(
        &self,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<KafkaAccessesListKafkaServiceAccessesOptions>>,
    ) -> crate::api::PageCall<
        crate::models::KafkaHfAccessesPage,
        crate::models::KafkaHfAccessResponse,
    > {
        static WALK: crate::api::pagination::Walk<KafkaAccessesListKafkaServiceAccessesOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: KafkaAccessesListKafkaServiceAccessesOptions| {
            this.list_kafka_service_accesses_request(kafka_service_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::KAFKA_ACCESSES_LIST_KAFKA_SERVICE_ACCESSES,
            call,
        )
    }

    /// `POST /api/v1/kafka-services/{kafka_service_id}/accesses`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 422).
    pub fn create_kafka_service_access(
        &self,
        kafka_service_id: uuid::Uuid,
        create_kafka_hf_access_request: crate::models::CreateKafkaHfAccessRequest,
    ) -> crate::api::Call<crate::models::KafkaHfAccessResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/accesses",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_body_param(create_kafka_hf_access_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
