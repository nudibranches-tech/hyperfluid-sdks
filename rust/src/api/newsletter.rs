// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The newsletter API, from the client's
/// [`newsletter`](crate::api::Hyperfluid::newsletter).
#[derive(Clone)]
pub struct Newsletter {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Newsletter {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Newsletter")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Newsletter {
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

    /// Render the confirmation page.
    ///
    /// Deliberately does **not** opt anyone out. Corporate mail scanners, link
    /// checkers and chat link-preview bots follow every URL in a message before a
    /// human sees it; acting on the GET would unsubscribe people who never clicked.
    /// The page's button issues the POST below.
    ///
    /// Answers 200 for an unknown token too. Telling a caller whether a token
    /// exists turns this route into an oracle for guessing them, and there is
    /// nothing a real recipient can do with the distinction anyway.
    ///
    /// `GET /api/v1/newsletter/unsubscribe/{token}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_unsubscribe(&self, token: &str) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::GET, "/api/v1/newsletter/unsubscribe/{token}")
            .with_path_param("token", token)
            .with_options(&self.options)
            .text(&self.cfg)
    }

    /// Record the opt-out.
    ///
    /// Serves two callers with one handler: the confirmation form above, and the
    /// mail provider's RFC 8058 one-click POST (body `List-Unsubscribe=One-Click`,
    /// which needs no parsing — the URL identifies the person, and there is only
    /// one thing to do).
    ///
    /// Idempotent, and 200 whether or not the token matched: a recipient who
    /// clicks twice, or whose provider POSTs after they already used the link, has
    /// done nothing wrong and should see the same confirmation.
    ///
    /// `POST /api/v1/newsletter/unsubscribe/{token}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn update_unsubscribe(&self, token: &str) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::POST, "/api/v1/newsletter/unsubscribe/{token}")
            .with_path_param("token", token)
            .with_options(&self.options)
            .text(&self.cfg)
    }
}
