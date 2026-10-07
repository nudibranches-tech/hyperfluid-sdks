// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The cli API, from the client's
/// [`cli`](crate::api::Hyperfluid::cli).
#[derive(Clone)]
pub struct Cli {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Cli {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Cli")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Cli {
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

    /// `GET /api/v1/cli/version`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_version(&self) -> crate::api::Call<crate::models::CliVersionResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/cli/version")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /downloads/hfctl-darwin-aarch64`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_darwin_aarch64(&self) -> crate::api::Call<bytes::Bytes> {
        crate::request::Request::new(http::Method::GET, "/downloads/hfctl-darwin-aarch64")
            .with_options(&self.options)
            .binary(&self.cfg)
    }

    /// `GET /downloads/hfctl-darwin-aarch64.sha256`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_darwin_aarch64_sha256(&self) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::GET, "/downloads/hfctl-darwin-aarch64.sha256")
            .with_options(&self.options)
            .text(&self.cfg)
    }

    /// `GET /downloads/hfctl-darwin-x86_64`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_darwin_x86(&self) -> crate::api::Call<bytes::Bytes> {
        crate::request::Request::new(http::Method::GET, "/downloads/hfctl-darwin-x86_64")
            .with_options(&self.options)
            .binary(&self.cfg)
    }

    /// `GET /downloads/hfctl-darwin-x86_64.sha256`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_darwin_x86_sha256(&self) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::GET, "/downloads/hfctl-darwin-x86_64.sha256")
            .with_options(&self.options)
            .text(&self.cfg)
    }

    /// `GET /downloads/hfctl-linux-aarch64`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_aarch64(&self) -> crate::api::Call<bytes::Bytes> {
        crate::request::Request::new(http::Method::GET, "/downloads/hfctl-linux-aarch64")
            .with_options(&self.options)
            .binary(&self.cfg)
    }

    /// `GET /downloads/hfctl-linux-aarch64.sha256`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_aarch64_sha256(&self) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::GET, "/downloads/hfctl-linux-aarch64.sha256")
            .with_options(&self.options)
            .text(&self.cfg)
    }

    /// `GET /downloads/hfctl-linux-x86_64`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_x86(&self) -> crate::api::Call<bytes::Bytes> {
        crate::request::Request::new(http::Method::GET, "/downloads/hfctl-linux-x86_64")
            .with_options(&self.options)
            .binary(&self.cfg)
    }

    /// `GET /downloads/hfctl-linux-x86_64.sha256`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_x86_sha256(&self) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::GET, "/downloads/hfctl-linux-x86_64.sha256")
            .with_options(&self.options)
            .text(&self.cfg)
    }

    /// `GET /downloads/hfctl-windows-x86_64.exe`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_windows_x86(&self) -> crate::api::Call<bytes::Bytes> {
        crate::request::Request::new(http::Method::GET, "/downloads/hfctl-windows-x86_64.exe")
            .with_options(&self.options)
            .binary(&self.cfg)
    }

    /// `GET /downloads/hfctl-windows-x86_64.exe.sha256`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn download_windows_x86_sha256(&self) -> crate::api::Call<String> {
        crate::request::Request::new(
            http::Method::GET,
            "/downloads/hfctl-windows-x86_64.exe.sha256",
        )
        .with_options(&self.options)
        .text(&self.cfg)
    }

    /// `GET /downloads/install.ps1`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn download_install_ps1(&self) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::GET, "/downloads/install.ps1")
            .with_options(&self.options)
            .text(&self.cfg)
    }

    /// `GET /downloads/install.sh`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn download_install_sh(&self) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::GET, "/downloads/install.sh")
            .with_options(&self.options)
            .text(&self.cfg)
    }
}
