// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The handlers API, from the client's
/// [`handlers`](crate::api::Hyperfluid::handlers).
#[derive(Clone)]
pub struct Handlers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Handlers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Handlers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Handlers {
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

    /// `DELETE /api/v1/data-containers/{data_container_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_data_container(&self, data_container_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/data-containers/{data_container_id}",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/users`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn create_organization_user(
        &self,
        organization_id: uuid::Uuid,
        add_user: crate::models::AddUser,
    ) -> crate::api::Call<crate::models::User> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/users",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(add_user)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/users/{user_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_organization_user(
        &self,
        organization_id: uuid::Uuid,
        user_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/users/{user_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("user_id", &user_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/users`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn create_user(
        &self,
        create_user: crate::models::CreateUser,
    ) -> crate::api::Call<crate::models::User> {
        crate::request::Request::new(http::Method::POST, "/api/v1/users")
            .with_body_param(create_user)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
