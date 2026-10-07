// this file is @generated
//! The generated tests: every call gets a canned response from a mock middleware.
#![allow(deprecated)]
mod accept_invitation;
mod ai_agents;
mod airflow_connections;
mod airflows;
mod alert_rules;
mod alerting_settings;
mod api_keys;
mod app_instances;
mod app_templates;
mod atlas;
mod audit_logs;
mod authorization;
mod backup_targets;
mod bifrost;
mod buckets;
mod changelogs;
mod check_name_availability;
mod ci_runners;
mod cli;
mod compute_docks;
mod console_config;
mod container_apps;
mod crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table;
mod crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers;
mod create_invitation;
mod create_signup_request;
mod dagsters;
mod dashboards;
mod data_docks;
mod decline_invitation;
mod dev_workstations;
mod dev_workstations_agent_chat;
mod dev_workstations_ai;
mod dev_workstations_audit;
mod dev_workstations_egress_allowlists;
mod dev_workstations_egress_flows;
mod dev_workstations_files;
mod dev_workstations_forgejo;
mod dev_workstations_git_ops;
mod dev_workstations_metrics;
mod dev_workstations_preview_ports;
mod dev_workstations_preview_proxy;
mod dev_workstations_repositories;
mod dev_workstations_scm;
mod dev_workstations_skill_registries;
mod domain_verifications;
mod faker_create_schema;
mod faker_create_table;
mod faker_create_table_structured;
mod faker_delete_schema;
mod faker_delete_schema_preview;
mod faker_delete_table;
mod faker_delete_table_preview;
mod faker_get_field_types;
mod faker_get_schemas;
mod faker_get_table;
mod faker_get_tables;
mod faker_update_table;
mod forgejo_runners;
mod get_data_container;
mod get_invitation_preview;
mod get_signup_page_copy;
mod git_hub_runners;
mod handlers;
mod harbors;
mod hf_key_value_caches;
mod iceberg_create_iceberg_data_container;
mod iceberg_create_schema;
mod iceberg_create_table;
mod iceberg_delete_schema;
mod iceberg_delete_table;
mod iceberg_get_iceberg_data_container;
mod iceberg_get_schemas;
mod iceberg_get_table_columns;
mod iceberg_get_tables;
mod iceberg_health;
mod iceberg_optimize;
mod identity_providers;
mod kafka_services;
mod kafka_topics;
mod list_identity_providers;
mod list_invitations;
mod llm_credits;
mod managed_postgre_sq_ls;
mod managed_postgre_sql_users;
mod managed_postgresql_backups;
mod managed_postgresql_imports;
mod model_catalog;
mod model_serving;
mod monitoring;
mod newsletter;
mod nextflow;
mod ontology;
mod open_data;
mod org_storage;
mod organization_features;
mod organizations;
mod orgs;
mod petite_requete;
mod pipelines;
mod postgresql_create_postgresql_data_container;
mod postgresql_get_postgresql_data_container;
mod quotas;
mod redeem_invitation;
mod register_invitation;
mod registries;
mod registry;
mod registry_projects;
mod registry_views;
mod resend_invitation;
mod revoke_invitation;
mod s3_long_lived_keys;
mod s3_sessions;
mod sapience_resources;
mod secrets;
mod security_api;
mod service_accounts;
mod service_links;
mod shared_models;
mod super_catalog_exposure_handlers;
mod super_catalog_handlers;
mod super_internet_exposure_handlers;
mod super_organizations_list_users;
mod super_resource_groups_handlers;
mod super_search_handlers;
mod support;
mod table_classifications;
mod terraform_registry;
mod token_usage;
mod trino_connectors;
mod unified_catalog;
mod user_attributes;
mod verify_signup_request;
mod workload_security;
mod workstation_templates;

use std::sync::{Arc, Mutex};

use hyperfluid::api::{
    http::{header::CONTENT_TYPE, HeaderMap, HeaderValue, StatusCode},
    middleware::{BoxError, BoxFuture, Middleware, Next, Request, Response},
    Bytes, Hyperfluid,
};

/// Answers every request with the same response, recording the method and path of each.
struct Mock {
    status: u16,
    content_type: Option<&'static str>,
    body: &'static str,
    requests: Arc<Mutex<Vec<String>>>,
}

impl Middleware for Mock {
    fn handle<'a>(
        &'a self,
        request: Request,
        _next: Next<'a>,
    ) -> BoxFuture<'a, Result<Response, BoxError>> {
        let call = format!("{} {}", request.method(), request.uri().path());
        self.requests.lock().unwrap().push(call);
        let mut headers = HeaderMap::new();
        if let Some(content_type) = self.content_type {
            headers.insert(CONTENT_TYPE, HeaderValue::from_static(content_type));
        }
        let status = StatusCode::from_u16(self.status).unwrap();
        let response =
            Response::buffered(status, headers, Bytes::from_static(self.body.as_bytes()));
        Box::pin(async move { Ok(response) })
    }
}

/// A client answering every request with this response, and the method and path of each request.
fn mock(
    status: u16,
    content_type: Option<&'static str>,
    body: &'static str,
) -> (Hyperfluid, Arc<Mutex<Vec<String>>>) {
    let requests = Arc::new(Mutex::new(Vec::new()));
    let client = Hyperfluid::builder()
        .base_url("http://localhost")
        .max_retries(0)
        .middleware(Mock {
            status,
            content_type,
            body,
            requests: requests.clone(),
        })
        .build()
        .unwrap();
    (client, requests)
}

/// The `T` that JSON `text` holds.
#[allow(dead_code)]
fn decode<T: serde::de::DeserializeOwned>(text: &str) -> T {
    serde_json::from_str(text).unwrap()
}
