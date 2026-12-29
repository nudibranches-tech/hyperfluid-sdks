// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The kafka clients secret API, from
/// [`KafkaClients::secret`](crate::api::KafkaClients::secret).
#[derive(Clone)]
pub struct KafkaClientsSecret {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaClientsSecret {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaClientsSecret")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaClientsSecret {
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

    /// `POST /api/v1/kafka-clients/{client_id}/secret/reveal`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 410).
    pub fn reveal(
        &self,
        client_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaHfClientSecretResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-clients/{client_id}/secret/reveal",
        )
        .with_styled_path_param("client_id", client_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/kafka-clients/{client_id}/secret/rotate`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn rotate(&self, client_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-clients/{client_id}/secret/rotate",
        )
        .with_styled_path_param("client_id", client_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
