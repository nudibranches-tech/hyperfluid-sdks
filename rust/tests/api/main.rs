// this file is @generated
//! The generated tests: every call gets a canned response from a mock middleware.
#![allow(deprecated)]
mod accept_invitation;
mod access_requests;
mod access_requests_access;
mod access_requests_access_direct_changes;
mod access_requests_approval_rules;
mod access_requests_requests;
mod account;
mod agent_verdicts;
mod ai_agents;
mod ai_agents_channel_limits;
mod ai_agents_channels;
mod ai_agents_channels_matrix;
mod ai_agents_channels_slack;
mod ai_agents_sessions;
mod ai_agents_widget;
mod airflow_connections;
mod airflow_connections_connections;
mod airflows;
mod airflows_pods;
mod alert_rule_templates;
mod alert_rules;
mod alert_rules_rules;
mod alerting_matrix_bots;
mod alerting_settings;
mod alerting_settings_bindings;
mod alerting_settings_channels;
mod alerting_settings_thresholds;
mod api_keys;
mod app_instances;
mod app_templates;
mod argo_cd;
mod argo_cd_applications;
mod argo_cd_applications_revisions;
mod argo_cd_connection;
mod atlas;
mod atlas_entries;
mod audit_logs;
mod audit_logs_security_decisions;
mod authorization;
mod backup_targets;
mod bifrost;
mod buckets;
mod buckets_archive_operations;
mod buckets_objects;
mod buckets_objects_versions;
mod buckets_tags;
mod changelogs;
mod check_name_availability;
mod ci_runners;
mod cli;
mod code_profiles;
mod code_sessions;
mod code_sessions_access_asks;
mod code_sessions_background;
mod code_sessions_by_name;
mod code_sessions_files;
mod code_sessions_messages;
mod code_sessions_permissions;
mod code_sessions_questions;
mod code_sessions_queue;
mod code_sessions_subagents;
mod compute_docks;
mod console_config;
mod container_apps;
mod container_apps_crd;
mod container_apps_git_source_container_apps_image_source;
mod container_apps_git_source_harbors_container_apps;
mod container_apps_pods;
mod crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table;
mod crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers;
mod create_invitation;
mod create_invitation_link;
mod create_signup_request;
mod dashboards;
mod dashboards_versions;
mod data_docks;
mod data_docks_catalog;
mod decisions;
mod decline_invitation;
mod deferred_inference;
mod deferred_inference_async_files;
mod deferred_inference_async_jobs;
mod dev_workstations;
mod dev_workstations_agent_chat;
mod dev_workstations_agent_chat_files;
mod dev_workstations_agent_chat_permission_policy;
mod dev_workstations_agent_chat_questions;
mod dev_workstations_agent_chat_sessions;
mod dev_workstations_agent_chat_sessions_messages;
mod dev_workstations_agent_chat_workspaces;
mod dev_workstations_ai;
mod dev_workstations_audit;
mod dev_workstations_egress_flows;
mod dev_workstations_files;
mod dev_workstations_files_file;
mod dev_workstations_forgejo;
mod dev_workstations_git_ops;
mod dev_workstations_metrics;
mod dev_workstations_preview_ports;
mod dev_workstations_preview_proxy;
mod dev_workstations_repositories;
mod dev_workstations_scm;
mod dev_workstations_scm_credential;
mod dev_workstations_skill_registries;
mod dev_workstations_skill_registries_skills;
mod dev_workstations_terminals;
mod domain_verifications;
mod egress;
mod egress_lists;
mod egress_lists_items;
mod egress_reviews;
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
mod flink_artifacts;
mod flink_deployments;
mod flink_jobs;
mod flink_savepoints;
mod flink_sql;
mod flink_sql_sessions;
mod forgejo_runners;
mod get_data_container;
mod get_invitation_access;
mod get_invitation_preview;
mod get_signup_page_copy;
mod get_signup_page_settings;
mod git_hub_runners;
mod handlers;
mod harbors;
mod harbors_crd;
mod helm_conversion_repositories;
mod helm_conversion_runs;
mod helm_conversion_settings;
mod hf_key_value_caches;
mod hf_rabbit_mqs;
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
mod iceberg_health_scan_api;
mod iceberg_optimize;
mod iceberg_optimize_runs;
mod identity_providers;
mod image_trust;
mod inventory;
mod kafka_accesses;
mod kafka_clients;
mod kafka_clients_secret;
mod kafka_consumer_groups;
mod kafka_messages;
mod kafka_replication;
mod kafka_schemas;
mod kafka_schemas_schemas_subjects;
mod kafka_services;
mod kafka_services_rebalance;
mod kafka_topics;
mod kafka_topics_live_topics;
mod kafka_topics_topics;
mod list_identity_providers;
mod list_invitations;
mod llm_credits;
mod llm_credits_budgets;
mod llm_token_budgets_budgets;
mod llm_token_budgets_budgets_limits;
mod log_investigations;
mod managed_postgre_sq_ls_harbors_managed_postgresqls;
mod managed_postgre_sq_ls_managed_postgresqls;
mod managed_postgre_sq_ls_managed_postgresqls_crd;
mod managed_postgre_sq_ls_managed_postgresqls_extensions;
mod managed_postgre_sql_users;
mod managed_postgresql_backups;
mod managed_postgresql_identity_login;
mod managed_postgresql_imports;
mod manifests;
mod model_catalog;
mod model_serving;
mod monitoring;
mod monitoring_bifrost;
mod monitoring_compute_docks;
mod monitoring_container_apps;
mod monitoring_container_apps_custom_metrics;
mod monitoring_data_docks;
mod monitoring_dev_workstations;
mod monitoring_harbors;
mod monitoring_harbors_github_runners;
mod monitoring_hf_key_value_caches;
mod monitoring_hf_rabbitmqs;
mod monitoring_kafka_services;
mod monitoring_managed_postgresqls;
mod monitoring_model_servings;
mod network_map;
mod network_map_edges;
mod nextflow;
mod nextflow_runs;
mod nextflow_runs_tasks;
mod ontology;
mod ontology_action_types;
mod ontology_link_types;
mod ontology_object_types;
mod ontology_object_types_instances;
mod ontology_properties;
mod open_data;
mod org_storage;
mod org_storage_harbors;
mod org_storage_harbors_zones;
mod organization_features;
mod organizations;
mod orgs_data_docks;
mod petite_requete;
mod pipelines;
mod pipelines_runs;
mod pipelines_stats_api;
mod placement_groups;
mod placement_groups_defaults;
mod postgresql_create_postgresql_data_container;
mod postgresql_get_postgresql_data_container;
mod quotas;
mod red_team;
mod red_team_findings;
mod red_team_repositories;
mod red_team_runs;
mod red_team_runs_coverage;
mod red_team_runs_findings;
mod red_team_schedules;
mod red_team_settings;
mod redeem_invitation;
mod register_invitation;
mod registries;
mod registry_projects;
mod registry_views;
mod registry_views_projects_images;
mod registry_views_proxies;
mod resend_invitation;
mod revoke_invitation;
mod s3_long_lived_keys;
mod s3_long_lived_keys_s3_keys;
mod s3_sessions;
mod sapience_resources;
mod secrets;
mod security_api;
mod security_policies;
mod security_policies_inference_rules;
mod security_settings;
mod service_accounts;
mod service_accounts_attributes;
mod service_accounts_crd;
mod service_links;
mod sftp;
mod shared_models;
mod stream_connectors;
mod super_catalog_exposure_handlers;
mod super_catalog_handlers;
mod super_internet_exposure_handlers;
mod super_organizations_list_users;
mod super_resource_groups_handlers;
mod super_search_handlers;
mod support_tickets;
mod support_tickets_messages;
mod table_classifications;
mod tags;
mod terraform_registry;
mod token_usage;
mod token_usage_timeseries;
mod tool_servers;
mod tool_servers_servers;
mod trino_connectors;
mod unified_catalog;
mod update_invitation_access;
mod user_attributes;
mod user_pools;
mod user_pools_clients;
mod user_pools_organizations;
mod user_pools_organizations_invitations;
mod user_pools_organizations_members;
mod user_pools_users;
mod verify_signup_request;
mod virtual_desktops;
mod virtual_desktops_channel_rules;
mod virtual_machine_users;
mod virtual_machines;
mod virtual_machines_disks;
mod volume_backends;
mod volume_backups;
mod volumes;
mod workload_security;
mod workload_security_cve_policies;
mod workload_security_cve_policies_rules;
mod workload_security_settings;
mod workload_security_vulnerabilities;
mod workload_security_workloads;
mod workstation_templates;
mod yggdrasil;
mod yggdrasil_approval_rules;
mod yggdrasil_assist;
mod yggdrasil_builds;
mod yggdrasil_changes;
mod yggdrasil_changes_build;
mod yggdrasil_changes_describe;
mod yggdrasil_changes_instructions;
mod yggdrasil_changes_plan;
mod yggdrasil_changes_proposal;
mod yggdrasil_drafts;
mod yggdrasil_nodes;
mod yggdrasil_products;
mod yggdrasil_products_code;
mod yggdrasil_products_design;
mod yggdrasil_products_environments;
mod yggdrasil_products_releases;
mod yggdrasil_products_style;
mod yggdrasil_releases;
mod yggdrasil_runs;
mod yggdrasil_settings;
mod yggdrasil_style;
mod yggdrasil_style_versions;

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
