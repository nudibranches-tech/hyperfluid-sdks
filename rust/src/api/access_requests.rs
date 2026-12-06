// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The access requests API, from the client's
/// [`access_requests`](crate::api::Hyperfluid::access_requests).
#[derive(Clone)]
pub struct AccessRequests {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AccessRequests {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AccessRequests")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AccessRequests {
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

    /// The access API, with the options of this one.
    #[must_use]
    pub fn access(&self) -> super::AccessRequestsAccess {
        super::AccessRequestsAccess::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The approval rules API, with the options of this one.
    #[must_use]
    pub fn approval_rules(&self) -> super::AccessRequestsApprovalRules {
        super::AccessRequestsApprovalRules::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The requests API, with the options of this one.
    #[must_use]
    pub fn requests(&self) -> super::AccessRequestsRequests {
        super::AccessRequestsRequests::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The access of a service account and who can act as it.
    ///
    /// For a holder of `grant:read`: every line, and the members who hold
    /// `service_account:manage_credentials` or `service_account:update` on the
    /// account. An account of another organization answers 404.
    ///
    /// `GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/access`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_organization_service_account_access(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ServiceAccountAccess> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/access",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("service_account_id", service_account_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
