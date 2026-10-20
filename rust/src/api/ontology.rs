// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The ontology API, from the client's
/// [`ontology`](crate::api::Hyperfluid::ontology).
#[derive(Clone)]
pub struct Ontology {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Ontology {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Ontology")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Ontology {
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

    /// The action types API, with the options of this one.
    #[must_use]
    pub fn action_types(&self) -> super::OntologyActionTypes {
        super::OntologyActionTypes::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The link types API, with the options of this one.
    #[must_use]
    pub fn link_types(&self) -> super::OntologyLinkTypes {
        super::OntologyLinkTypes::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The object types API, with the options of this one.
    #[must_use]
    pub fn object_types(&self) -> super::OntologyObjectTypes {
        super::OntologyObjectTypes::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The properties API, with the options of this one.
    #[must_use]
    pub fn properties(&self) -> super::OntologyProperties {
        super::OntologyProperties::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// One-click persist of a reviewed (possibly user-edited) proposal. Not
    /// idempotent in the HTTP sense but idempotent-*ish* in effect: object types
    /// and link types that already exist (by `api_name`) are skipped rather than
    /// erroring, so re-submitting after editing only creates what's missing.
    ///
    /// `POST /api/v1/orgs/{organization_id}/ontology/apply`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn apply(
        &self,
        organization_id: uuid::Uuid,
        apply_ontology_proposal_request: crate::models::ApplyOntologyProposalRequest,
    ) -> crate::api::Call<crate::models::AppliedProposal> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/apply",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(apply_ontology_proposal_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Natural-language Q&A over the org's semantic model. Grounds the LLM on the
    /// ontology DEFINITIONS only (object types, properties, links, actions — pure
    /// console-DB metadata, no Trino), so it answers "how do X and Y relate?" /
    /// "what can I do to Z?" and returns validated `api_name` pointers the UI turns
    /// into one-click chips. Invented suggestions are dropped server-side.
    ///
    /// `POST /api/v1/orgs/{organization_id}/ontology/assistant`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500, 503).
    pub fn assistant(
        &self,
        organization_id: uuid::Uuid,
        assistant_request: crate::models::AssistantRequest,
    ) -> crate::api::Call<crate::models::AssistantAnswer> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/assistant",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(assistant_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Data Dock schema in, semantic-model proposal out. The schema is fetched
    /// through `tiny_query_service.get_schema` with the caller's own JWT —
    /// EXACTLY the grounding call `generate_dashboard_widgets` makes — so
    /// generation can never see more of the dock than the caller is themselves
    /// authorized to query.
    ///
    /// `POST /api/v1/orgs/{organization_id}/ontology/generate`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500, 503).
    pub fn generate(
        &self,
        organization_id: uuid::Uuid,
        generate_ontology_request: crate::models::GenerateOntologyRequest,
    ) -> crate::api::Call<crate::models::OntologyProposal> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/ontology/generate",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(generate_ontology_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
