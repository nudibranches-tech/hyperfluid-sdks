// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The sftp API, from the client's
/// [`sftp`](crate::api::Hyperfluid::sftp).
#[derive(Clone)]
pub struct Sftp {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Sftp {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Sftp")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Sftp {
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

    /// `GET /api/v1/harbors/{harbor_id}/sftp-accounts`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_harbor_sftp_accounts(
        &self,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::SftpAccountView>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/sftp-accounts",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/sftp-accounts`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422).
    pub fn create_harbor_sftp_account(
        &self,
        harbor_id: uuid::Uuid,
        create_sftp_account_request: crate::models::CreateSftpAccountRequest,
    ) -> crate::api::Call<crate::models::SftpAccountView> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/sftp-accounts",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_sftp_account_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_harbor_sftp_account(
        &self,
        harbor_id: uuid::Uuid,
        account_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::SftpAccountView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("account_id", account_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete_harbor_sftp_account(
        &self,
        harbor_id: uuid::Uuid,
        account_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("account_id", account_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422).
    pub fn update_harbor_sftp_account(
        &self,
        harbor_id: uuid::Uuid,
        account_id: uuid::Uuid,
        patch_sftp_account_request: crate::models::PatchSftpAccountRequest,
    ) -> crate::api::Call<crate::models::SftpAccountView> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("account_id", account_id, "simple", false)
        .with_body_param(patch_sftp_account_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create_harbor_sftp_account_key(
        &self,
        harbor_id: uuid::Uuid,
        account_id: uuid::Uuid,
        sftp_key_input: crate::models::SftpKeyInput,
    ) -> crate::api::Call<crate::models::SftpKeyView> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("account_id", account_id, "simple", false)
        .with_body_param(sftp_key_input)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete_harbor_sftp_account_key(
        &self,
        harbor_id: uuid::Uuid,
        account_id: uuid::Uuid,
        key_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("account_id", account_id, "simple", false)
        .with_styled_path_param("key_id", key_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/harbors/{harbor_id}/sftp-buckets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_harbor_sftp_buckets(
        &self,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::SftpBucketView>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/harbors/{harbor_id}/sftp-buckets",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/storage/sftp`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::SftpSettingsView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/storage/sftp",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/storage/sftp`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        patch_sftp_settings_request: crate::models::PatchSftpSettingsRequest,
    ) -> crate::api::Call<crate::models::SftpSettingsView> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/storage/sftp",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(patch_sftp_settings_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
