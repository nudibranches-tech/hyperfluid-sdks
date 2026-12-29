// this file is @generated
//! The schemas of the API. Structs keep the properties they do not declare in `extra`.
#![allow(
    clippy::too_many_arguments,
    clippy::too_many_lines,
    clippy::default_trait_access,
    clippy::doc_markdown
)]

#[path = "../codec.rs"]
pub(crate) mod codec;
#[path = "../unions.rs"]
pub(crate) mod union_rules;

pub mod abort_incomplete_multipart_upload_input;
pub mod abort_managed_postgresql_import_upload_request_body;
pub mod abort_multipart_upload_request;
pub mod accept_egress_item_request;
pub mod accept_egress_offer_request;
pub mod accept_invitation_body;
pub mod access_binding;
pub mod access_check_item;
pub mod access_check_request_body;
pub mod access_check_result;
pub mod access_entry;
pub mod access_explanation;
pub mod access_facts;
pub mod access_inventory_page;
pub mod access_inventory_sort;
pub mod access_line;
pub mod access_mode;
pub mod access_origin;
pub mod access_origin_direct_variant;
pub mod access_origin_invitation_variant;
pub mod access_origin_request_variant;
pub mod access_origin_system_variant;
pub mod access_origin_unknown_variant;
pub mod access_relinquished_log;
pub mod access_request_applied_log;
pub mod access_request_apply_failed_log;
pub mod access_request_approval_invalidated_log;
pub mod access_request_approved_log;
pub mod access_request_cancelled_log;
pub mod access_request_created_log;
pub mod access_request_escalated_log;
pub mod access_request_expired_log;
pub mod access_request_impact;
pub mod access_request_list_response;
pub mod access_request_narrowed_log;
pub mod access_request_platform_approved_log;
pub mod access_request_preview;
pub mod access_request_register_item;
pub mod access_request_register_page;
pub mod access_request_rejected_log;
pub mod access_request_replaced_log;
pub mod access_request_response;
pub mod access_request_retried_log;
pub mod access_request_summary;
pub mod access_through;
pub mod account_credential;
pub mod account_identity_provider;
pub mod account_overview;
pub mod account_password;
pub mod account_session;
pub mod acknowledge_changelogs_request;
pub mod acknowledge_code_access_asks_request;
pub mod acknowledge_direct_access_change_body;
pub mod acknowledgement;
pub mod action_parameter;
pub mod action_result;
pub mod action_type;
pub mod activity_change;
pub mod activity_event;
pub mod add_egress_item_request;
pub mod add_group_member_request_body;
pub mod add_service_account_attribute_request;
pub mod add_user;
pub mod add_user_attribute_request;
pub mod add_workstation_repository_response;
pub mod affected_image;
pub mod agent_decision_use_dto;
pub mod agent_mode;
pub mod agent_request_kind;
pub mod agent_verdict_dto;
pub mod agent_workspaces;
pub mod agent_worktree;
pub mod ai_agent_budgets_dto;
pub mod ai_agent_capabilities_response;
pub mod ai_agent_capability_response;
pub mod ai_agent_channel_limits_dto;
pub mod ai_agent_channel_phase_dto;
pub mod ai_agent_channel_state_dto;
pub mod ai_agent_channels_response;
pub mod ai_agent_data_source_dto;
pub mod ai_agent_decisions_dto;
pub mod ai_agent_desired_state_dto;
pub mod ai_agent_discord_channel_config;
pub mod ai_agent_discord_channel_view;
pub mod ai_agent_inference_dto;
pub mod ai_agent_mail_dto;
pub mod ai_agent_mail_mode_dto;
pub mod ai_agent_mail_stats_response;
pub mod ai_agent_mail_status_dto;
pub mod ai_agent_mailbox_phase_dto;
pub mod ai_agent_matrix_channel_config;
pub mod ai_agent_matrix_channel_view;
pub mod ai_agent_matrix_relogin_requested_log;
pub mod ai_agent_memory_response;
pub mod ai_agent_response;
pub mod ai_agent_session_summary;
pub mod ai_agent_session_turn;
pub mod ai_agent_session_turns_response;
pub mod ai_agent_sessions_response;
pub mod ai_agent_slack_channel_config;
pub mod ai_agent_slack_channel_view;
pub mod ai_agent_slack_manifest_response;
pub mod ai_agent_status_response;
pub mod ai_agent_widget_config;
pub mod ai_agent_widget_phase_dto;
pub mod ai_agent_widget_response;
pub mod ai_agent_widget_script;
pub mod ai_classification_result_response;
pub mod ai_classify_request_body;
pub mod ai_classify_response_body;
pub mod ai_drafted;
pub mod ai_edit_request;
pub mod ai_edit_response;
pub mod ai_model;
pub mod ai_usage_breakdown_response;
pub mod ai_usage_breakdown_row;
pub mod ai_usage_model_kind;
pub mod ai_usage_point;
pub mod ai_usage_principal_type;
pub mod ai_usage_series;
pub mod ai_usage_summary_response;
pub mod ai_usage_timeseries_response;
pub mod ai_usage_totals;
pub mod airflow_connection_condition_response;
pub mod airflow_connection_permission_level;
pub mod airflow_connection_response;
pub mod airflow_connection_s3_session;
pub mod airflow_crd_spec_response;
pub mod airflow_crd_status_response;
pub mod airflow_egress_request;
pub mod airflow_in_cluster_link_request;
pub mod airflow_link_kind;
pub mod airflow_node_tier;
pub mod airflow_pod_response;
pub mod airflow_response;
pub mod airflow_ui_permissions_response;
pub mod alert_event_dto;
pub mod alert_level;
pub mod alert_rule_body;
pub mod alert_rule_dto;
pub mod alert_rule_template_dto;
pub mod alert_rule_templates_response;
pub mod alertable_panel_dto;
pub mod allow_builder_egress_request;
pub mod analytics_summary;
pub mod analytics_trend_point;
pub mod analytics_trends;
pub mod antivirus_config;
pub mod api_error_body;
pub mod api_key_response;
pub mod app_health;
pub mod app_health_state;
pub mod app_instance_custom_domain;
pub mod app_instance_response;
pub mod app_protocol;
pub mod app_template_response;
pub mod app_usage_ref;
pub mod app_wake;
pub mod applied_effect;
pub mod applied_proposal;
pub mod apply_approval_preset_response;
pub mod apply_bounce;
pub mod apply_manifests_request;
pub mod apply_manifests_response;
pub mod apply_ontology_proposal_request;
pub mod apply_state;
pub mod apply_style;
pub mod apply_view;
pub mod approvable;
pub mod approval_comment_view;
pub mod approval_kind;
pub mod approval_rule;
pub mod approval_rule_change_request;
pub mod approval_rule_changed_log;
pub mod approval_rule_history_entry;
pub mod approval_rule_key;
pub mod approval_rules_response;
pub mod approval_view;
pub mod approve_change_request;
pub mod approve_code_access_ask_request;
pub mod approve_kafka_rebalance_request;
pub mod approver;
pub mod approver_app_owner_variant;
pub mod approver_catalog_admins_variant;
pub mod approver_group;
pub mod approver_group_variant;
pub mod arch_database;
pub mod arch_deployment;
pub mod arch_link;
pub mod arch_part;
pub mod arch_resource;
pub mod arch_volume;
pub mod architecture;
pub mod architecture_facts;
pub mod archive_download_response;
pub mod archive_export_request;
pub mod archive_file_type;
pub mod archive_import_request;
pub mod archive_operation_status;
pub mod archive_operation_type;
pub mod archive_part_urls;
pub mod archive_selection;
pub mod archive_transfer_action;
pub mod archive_transfer_log;
pub mod archive_transit_info;
pub mod argocd_application_deleted_log;
pub mod argocd_application_detail;
pub mod argocd_application_list_response;
pub mod argocd_application_summary;
pub mod argocd_auto_sync;
pub mod argocd_auto_sync_paused_log;
pub mod argocd_auto_sync_resumed_log;
pub mod argocd_auto_sync_state;
pub mod argocd_change_revision_request;
pub mod argocd_connection_action;
pub mod argocd_connection_changed_log;
pub mod argocd_connection_response;
pub mod argocd_connection_summary;
pub mod argocd_connection_test_response;
pub mod argocd_counters;
pub mod argocd_deployed_container_app;
pub mod argocd_error_code;
pub mod argocd_field_change;
pub mod argocd_generator_kind;
pub mod argocd_health_status;
pub mod argocd_last_sync;
pub mod argocd_live_diff_response;
pub mod argocd_notice;
pub mod argocd_notice_auto_sync_reenabled_outside_variant;
pub mod argocd_notice_paused_outside_hyperfluid_variant;
pub mod argocd_notice_revision_reverted_variant;
pub mod argocd_notice_sync_deferred_variant;
pub mod argocd_open_record;
pub mod argocd_open_record_kind;
pub mod argocd_operation_info;
pub mod argocd_operation_phase;
pub mod argocd_origin;
pub mod argocd_origin_app_of_apps_variant;
pub mod argocd_origin_application_set_variant;
pub mod argocd_origin_standalone_variant;
pub mod argocd_pause_info;
pub mod argocd_pause_request;
pub mod argocd_project_warning;
pub mod argocd_project_warning_cluster_resources_allowed_variant;
pub mod argocd_project_warning_destination_outside_environments_variant;
pub mod argocd_project_warning_project_unreadable_variant;
pub mod argocd_read_only_reason;
pub mod argocd_refresh_request;
pub mod argocd_resource_diff;
pub mod argocd_resume_request;
pub mod argocd_revision_changed_log;
pub mod argocd_revision_locked_reason;
pub mod argocd_revision_options_response;
pub mod argocd_revision_override;
pub mod argocd_source_info;
pub mod argocd_source_kind;
pub mod argocd_sync_request;
pub mod argocd_sync_requested_log;
pub mod argocd_sync_status;
pub mod argocd_unresolved_reason;
pub mod argocd_version_warning;
pub mod ask_ai_agent_request;
pub mod ask_ai_agent_response;
pub mod asked_permission;
pub mod assignee;
pub mod assignee_kind;
pub mod assignment_scope_view;
pub mod assignment_view;
pub mod assistant_answer;
pub mod assistant_request;
pub mod assistant_state;
pub mod assistant_state_kind;
pub mod atlas_article;
pub mod atlas_article_summary;
pub mod atlas_assistant_request;
pub mod atlas_assistant_response;
pub mod atlas_assistant_source;
pub mod atlas_assistant_status;
pub mod atlas_entry;
pub mod atlas_entry_kind;
pub mod atlas_localized_text;
pub mod atlas_manifest;
pub mod atlas_persona;
pub mod atlas_procedure_revision;
pub mod atlas_save_entry;
pub mod atlas_search_request;
pub mod atlas_search_response;
pub mod atlas_search_result;
pub mod atlas_status;
pub mod atlas_verification;
pub mod atlas_visibility;
pub mod atlas_workspace;
pub mod attach_virtual_machine_disk_request_body;
pub mod attachment_ref;
pub mod attempt_status;
pub mod attention_item;
pub mod audio_channel_summary;
pub mod audit_actor;
pub mod audit_actor_kind;
pub mod audit_credential;
pub mod audit_credential_api_key_variant;
pub mod audit_credential_service_account_variant;
pub mod audit_entry_kind;
pub mod audit_log_event;
pub mod audit_log_event_access_relinquished_variant;
pub mod audit_log_event_access_request_applied_variant;
pub mod audit_log_event_access_request_apply_failed_variant;
pub mod audit_log_event_access_request_approval_invalidated_variant;
pub mod audit_log_event_access_request_approved_variant;
pub mod audit_log_event_access_request_cancelled_variant;
pub mod audit_log_event_access_request_created_variant;
pub mod audit_log_event_access_request_escalated_variant;
pub mod audit_log_event_access_request_expired_variant;
pub mod audit_log_event_access_request_narrowed_variant;
pub mod audit_log_event_access_request_platform_approved_variant;
pub mod audit_log_event_access_request_rejected_variant;
pub mod audit_log_event_access_request_replaced_variant;
pub mod audit_log_event_access_request_retried_variant;
pub mod audit_log_event_ai_agent_matrix_relogin_requested_variant;
pub mod audit_log_event_approval_rule_changed_variant;
pub mod audit_log_event_archive_transfer_variant;
pub mod audit_log_event_argocd_application_deleted_variant;
pub mod audit_log_event_argocd_auto_sync_paused_variant;
pub mod audit_log_event_argocd_auto_sync_resumed_variant;
pub mod audit_log_event_argocd_connection_changed_variant;
pub mod audit_log_event_argocd_revision_changed_variant;
pub mod audit_log_event_argocd_sync_requested_variant;
pub mod audit_log_event_authz_break_glass_used_variant;
pub mod audit_log_event_authz_organization_policy_revoked_variant;
pub mod audit_log_event_bucket_created_variant;
pub mod audit_log_event_bucket_lifecycle_updated_variant;
pub mod audit_log_event_bucket_object_lock_updated_variant;
pub mod audit_log_event_bucket_objects_copy_variant;
pub mod audit_log_event_bucket_objects_move_variant;
pub mod audit_log_event_code_session_action_variant;
pub mod audit_log_event_console_authz_decision_variant;
pub mod audit_log_event_container_app_image_synced_variant;
pub mod audit_log_event_cve_rule_changed_variant;
pub mod audit_log_event_data_dock_opa_evaluation_variant;
pub mod audit_log_event_direct_access_change_acknowledged_variant;
pub mod audit_log_event_direct_access_change_bypassed_rule_variant;
pub mod audit_log_event_direct_access_changed_variant;
pub mod audit_log_event_egress_entry_expired_variant;
pub mod audit_log_event_egress_entry_expiring_variant;
pub mod audit_log_event_egress_environment_list_changed_variant;
pub mod audit_log_event_egress_item_reviewed_variant;
pub mod audit_log_event_egress_list_changed_variant;
pub mod audit_log_event_egress_offer_accepted_variant;
pub mod audit_log_event_egress_organization_list_changed_variant;
pub mod audit_log_event_environment_classified_variant;
pub mod audit_log_event_federation_peer_call_variant;
pub mod audit_log_event_helm_conversion_branch_pushed_variant;
pub mod audit_log_event_helm_conversion_delivery_attempted_variant;
pub mod audit_log_event_helm_conversion_delivery_failed_variant;
pub mod audit_log_event_helm_conversion_pull_request_opened_variant;
pub mod audit_log_event_helm_conversion_pull_requests_consent_variant;
pub mod audit_log_event_helm_conversion_repository_deleted_variant;
pub mod audit_log_event_helm_conversion_repository_registered_variant;
pub mod audit_log_event_helm_conversion_run_cancelled_variant;
pub mod audit_log_event_helm_conversion_run_started_variant;
pub mod audit_log_event_helm_conversion_settings_updated_variant;
pub mod audit_log_event_kafka_data_plane_variant;
pub mod audit_log_event_log_investigation_variant;
pub mod audit_log_event_managed_postgresql_identity_login_enrolled_variant;
pub mod audit_log_event_managed_postgresql_identity_login_unenrolled_variant;
pub mod audit_log_event_managed_postgresql_identity_role_password_cleared_variant;
pub mod audit_log_event_managed_postgresql_import_created_variant;
pub mod audit_log_event_managed_postgresql_temporary_password_issued_variant;
pub mod audit_log_event_managed_postgresql_temporary_password_revoked_variant;
pub mod audit_log_event_manifests_applied_variant;
pub mod audit_log_event_matrix_bot_relogin_requested_variant;
pub mod audit_log_event_mcp_gateway_call_variant;
pub mod audit_log_event_mcp_server_changed_variant;
pub mod audit_log_event_mcp_tool_call_variant;
pub mod audit_log_event_network_edge_cut_variant;
pub mod audit_log_event_network_edge_restored_variant;
pub mod audit_log_event_object_storage_owner_key_revealed_variant;
pub mod audit_log_event_object_storage_replicated_variant;
pub mod audit_log_event_object_storage_usage_collected_variant;
pub mod audit_log_event_platform_admin_action_variant;
pub mod audit_log_event_platform_uplink_event_variant;
pub mod audit_log_event_port_forward_variant;
pub mod audit_log_event_quota_temporary_raise_reverted_variant;
pub mod audit_log_event_red_team_finding_handed_off_variant;
pub mod audit_log_event_red_team_finding_triaged_variant;
pub mod audit_log_event_red_team_findings_exported_variant;
pub mod audit_log_event_red_team_repository_registered_variant;
pub mod audit_log_event_red_team_run_cancelled_variant;
pub mod audit_log_event_red_team_run_requested_variant;
pub mod audit_log_event_red_team_schedule_disabled_variant;
pub mod audit_log_event_red_team_settings_changed_variant;
pub mod audit_log_event_runtime_security_alert_variant;
pub mod audit_log_event_s3_gateway_access_summary_variant;
pub mod audit_log_event_s3_gateway_decision_variant;
pub mod audit_log_event_s3_gateway_delegated_variant;
pub mod audit_log_event_s3_gateway_gate_denied_variant;
pub mod audit_log_event_s3_gateway_session_issued_variant;
pub mod audit_log_event_scm_credential_changed_variant;
pub mod audit_log_event_security_decision_variant;
pub mod audit_log_event_security_rule_changed_variant;
pub mod audit_log_event_service_account_credentials_issued_variant;
pub mod audit_log_event_service_account_sponsor_changed_variant;
pub mod audit_log_event_service_account_sponsor_lost_variant;
pub mod audit_log_event_service_link_created_variant;
pub mod audit_log_event_service_link_deleted_variant;
pub mod audit_log_event_sftp_account_created_variant;
pub mod audit_log_event_sftp_account_deleted_variant;
pub mod audit_log_event_sftp_account_updated_variant;
pub mod audit_log_event_sftp_exposure_changed_variant;
pub mod audit_log_event_sftp_key_added_variant;
pub mod audit_log_event_sftp_key_revoked_variant;
pub mod audit_log_event_sftp_session_variant;
pub mod audit_log_event_sponsored_access_removed_variant;
pub mod audit_log_event_tags_rewrite_variant;
pub mod audit_log_event_temporary_grant_expired_variant;
pub mod audit_log_event_trino_query_completed_variant;
pub mod audit_log_event_type;
pub mod audit_log_event_virtual_desktop_channel_rules_variant;
pub mod audit_log_event_virtual_desktop_channel_variant;
pub mod audit_log_event_virtual_desktop_session_variant;
pub mod audit_log_event_virtual_desktop_transport_variant;
pub mod audit_log_event_virtual_machine_change_variant;
pub mod audit_log_event_virtual_machine_console_session_variant;
pub mod audit_log_event_volume_backup_action_variant;
pub mod audit_log_event_volume_backup_workspace_accessed_variant;
pub mod audit_log_event_volume_lifecycle_variant;
pub mod audit_log_event_workload_vulnerabilities_exported_variant;
pub mod audit_log_event_workstation_agent_request_variant;
pub mod audit_log_event_workstation_file_access_variant;
pub mod audit_log_event_workstation_preview_session_variant;
pub mod audit_log_event_workstation_terminal_command_variant;
pub mod audit_log_event_yggdrasil_process_variant;
pub mod audit_log_freshness;
pub mod audit_log_page_audit_entry;
pub mod audit_log_page_audit_entry_data_item;
pub mod audit_log_page_list_audit_log_item;
pub mod audit_log_page_list_audit_log_item_data_item;
pub mod audit_log_protocol;
pub mod audit_phase;
pub mod auth_provider;
pub mod auth_spec;
pub mod authorize_preview_response;
pub mod authz_break_glass_used_log;
pub mod authz_organization_policy_revoked_log;
pub mod auto_suspend_input;
pub mod autoscaling_spec;
pub mod availability;
pub mod availability_state;
pub mod available_image;
pub mod backend_driver;
pub mod backup_origin;
pub mod backup_placement;
pub mod backup_policy;
pub mod backup_state;
pub mod backup_target_crd_spec_response;
pub mod backup_target_instance;
pub mod backup_target_response;
pub mod backup_target_source_request;
pub mod backup_target_source_request_external_variant;
pub mod backup_target_source_request_internal_variant;
pub mod backup_target_source_type;
pub mod backup_target_volume_points_response;
pub mod bifrost_event_dto;
pub mod bifrost_event_status;
pub mod bifrost_events_response;
pub mod bifrost_feature_status_response;
pub mod bifrost_info_response;
pub mod bifrost_overview_response;
pub mod bifrost_protocol;
pub mod bifrost_timeseries_point_dto;
pub mod bifrost_timeseries_response;
pub mod bifrost_top_response;
pub mod bifrost_top_row_dto;
pub mod blocker;
pub mod bluewarp_client_kind;
pub mod bluewarp_codec_state;
pub mod bluewarp_grant;
pub mod bluewarp_host_state;
pub mod bluewarp_key_algorithm;
pub mod bluewarp_output;
pub mod bluewarp_session_state;
pub mod bounce_code;
pub mod branch_list;
pub mod branding_spec;
pub mod bucket_archive_operation;
pub mod bucket_created_log;
pub mod bucket_credentials;
pub mod bucket_field;
pub mod bucket_lifecycle_response;
pub mod bucket_lifecycle_updated_log;
pub mod bucket_object;
pub mod bucket_object_details;
pub mod bucket_object_listing;
pub mod bucket_object_lock_response;
pub mod bucket_object_lock_status;
pub mod bucket_object_lock_updated_log;
pub mod bucket_object_version;
pub mod bucket_object_version_listing;
pub mod bucket_option_unavailable;
pub mod bucket_ref_input;
pub mod bucket_ref_spec_response;
pub mod bucket_tag_input;
pub mod bucket_tags_view;
pub mod bucket_transfer;
pub mod bucket_transfer_log;
pub mod bucket_transfer_result;
pub mod bucket_versioning_request_status;
pub mod bucket_versioning_response;
pub mod bucket_versioning_setting;
pub mod bucket_versioning_status;
pub mod budget_author;
pub mod budget_window;
pub mod budgets_overview;
pub mod build_detail;
pub mod build_log_view;
pub mod build_request;
pub mod build_started;
pub mod build_status;
pub mod build_step;
pub mod build_test;
pub mod build_test_state;
pub mod build_view;
pub mod build_waiting;
pub mod builder_egress_view;
pub mod call_outcome;
pub mod canonical_refs;
pub mod capability_view;
pub mod capacity_usage_item_response;
pub mod capture_mode;
pub mod capture_status;
pub mod capture_summary;
pub mod carried_change;
pub mod catalog_exposure_response;
pub mod catalog_exposure_table_entry;
pub mod catalog_failure_kind;
pub mod catalog_introspection_failure;
pub mod catalog_item;
pub mod catalog_model;
pub mod catalog_repository_response;
pub mod catalog_response;
pub mod catalog_settings;
pub mod catalog_style;
pub mod catalogue_mode;
pub mod ceiling_layer;
pub mod ceph_zone_response;
pub mod change;
pub mod change_design_view;
pub mod change_event_view;
pub mod change_kind;
pub mod change_line;
pub mod change_ref;
pub mod change_status;
pub mod change_summary;
pub mod change_view;
pub mod changelog_entry_response;
pub mod channel_body;
pub mod channel_ceiling_view;
pub mod channel_family;
pub mod channel_family_ceiling;
pub mod channel_kind;
pub mod channel_limits;
pub mod channel_right;
pub mod channel_rule_view;
pub mod channel_state;
pub mod channel_test_dto;
pub mod channels_summary;
pub mod chart_encodings;
pub mod chart_options;
pub mod chart_type;
pub mod check_image_source_response;
pub mod check_kafka_schema_compatibility_request;
pub mod check_method;
pub mod check_name_availability_response_data;
pub mod check_organization_name_availability_response_data;
pub mod check_plan;
pub mod check_plan_state;
pub mod check_result;
pub mod check_run;
pub mod check_state;
pub mod check_step;
pub mod checkout_request;
pub mod choice_need;
pub mod choose_request;
pub mod class_source;
pub mod classification_config;
pub mod classification_stats_response;
pub mod cli_version_response;
pub mod clipboard_channel_summary;
pub mod clone_iceberg_table_request_body;
pub mod code_abort_response;
pub mod code_access_ask;
pub mod code_access_ask_state_dto;
pub mod code_always_allowed_dto;
pub mod code_blocked_destination;
pub mod code_change;
pub mod code_changed_file;
pub mod code_changes;
pub mod code_command_kind;
pub mod code_command_output;
pub mod code_commit;
pub mod code_compare;
pub mod code_context_usage;
pub mod code_edit_queued_message_request;
pub mod code_file;
pub mod code_file_change;
pub mod code_file_content;
pub mod code_file_entry;
pub mod code_file_status;
pub mod code_handoff_input;
pub mod code_message;
pub mod code_message_author;
pub mod code_owner_dto;
pub mod code_permission_mode_dto;
pub mod code_principal_kind_dto;
pub mod code_profile_response;
pub mod code_profile_sharing_dto;
pub mod code_pull_request_request;
pub mod code_pull_request_response;
pub mod code_queue_wait;
pub mod code_queued_attachment;
pub mod code_queued_message;
pub mod code_repository_dto;
pub mod code_repository_input;
pub mod code_repository_provider_dto;
pub mod code_sandbox_size_dto;
pub mod code_secret_ref_dto;
pub mod code_secret_scope_dto;
pub mod code_secret_variable_dto;
pub mod code_send_message_request;
pub mod code_send_message_response;
pub mod code_session_access_dto;
pub mod code_session_action_log;
pub mod code_session_activity_dto;
pub mod code_session_condition_dto;
pub mod code_session_environment_dto;
pub mod code_session_network;
pub mod code_session_phase_dto;
pub mod code_session_purpose_dto;
pub mod code_session_resources;
pub mod code_session_response;
pub mod code_session_scope;
pub mod code_session_summary;
pub mod code_setup_dto;
pub mod code_setup_state_dto;
pub mod code_slash_command;
pub mod code_title_source_dto;
pub mod code_tree;
pub mod code_tree_file;
pub mod code_unreadable;
pub mod code_unregistered_dto;
pub mod code_unregistered_state;
pub mod code_variable_dto;
pub mod code_visibility_dto;
pub mod collector_state;
pub mod collector_status;
pub mod comment_request;
pub mod commit_range;
pub mod commit_request;
pub mod commit_response;
pub mod comparator;
pub mod complete_managed_postgresql_import_upload_request_body;
pub mod complete_multipart_upload_request;
pub mod completed_part_info;
pub mod component_origin;
pub mod compute_dock_crd_partition;
pub mod compute_dock_crd_spec_response;
pub mod compute_dock_partition_status;
pub mod compute_dock_response;
pub mod compute_engine_input;
pub mod condition;
pub mod condition_kind;
pub mod condition_principal_attribute_equals_variant;
pub mod condition_request_attribute_equals_variant;
pub mod condition_view;
pub mod confidence;
pub mod confidence_assessment;
pub mod config_applied_state;
pub mod config_applied_view;
pub mod config_key_view;
pub mod configuration_model;
pub mod confirm_request;
pub mod connected_app;
pub mod connected_app_id;
pub mod connected_app_session;
pub mod connection_preset;
pub mod connector_descriptor_response;
pub mod connector_direction_dto;
pub mod console_authz_decision_log;
pub mod console_config_feature_flag;
pub mod console_session_phase;
pub mod container_app_argocd_response;
pub mod container_app_argocd_state;
pub mod container_app_auth_status;
pub mod container_app_crd_spec_response;
pub mod container_app_image_synced_log;
pub mod container_app_metrics;
pub mod container_app_network_input;
pub mod container_app_platform_url_response;
pub mod container_app_pod_info;
pub mod container_app_port_input;
pub mod container_app_port_response;
pub mod container_app_response;
pub mod container_app_usage_dto;
pub mod container_app_volume_usage_dto;
pub mod container_app_volumes_response;
pub mod container_apps_usage_response;
pub mod container_row;
pub mod context_provider_response;
pub mod contextual_restriction_response;
pub mod contrast_pair;
pub mod contrast_report;
pub mod contrast_result;
pub mod copilot_generate_request;
pub mod copilot_generate_response;
pub mod copilot_repair_context;
pub mod copilot_turn;
pub mod copilot_widget_proposal;
pub mod copy_destination_config;
pub mod copy_destination_config_data_container_variant;
pub mod copy_destination_config_external_s3_variant;
pub mod copy_destination_config_harbor_bucket_variant;
pub mod copy_s3_source_config;
pub mod copy_s3_source_config_data_container_variant;
pub mod copy_s3_source_config_external_s3_variant;
pub mod copy_s3_source_config_harbor_bucket_variant;
pub mod copy_source_config;
pub mod count_ref_request;
pub mod count_secrets_response;
pub mod coverage;
pub mod coverage_attempt;
pub mod coverage_status;
pub mod coverage_unit;
pub mod crawl_state;
pub mod crawl_state_kind;
pub mod crd_owner;
pub mod crd_owner_gitops_variant;
pub mod crd_owner_pipeline_variant;
pub mod crd_owner_ui_variant;
pub mod crd_owner_unknown_variant;
pub mod crd_status_snapshot;
pub mod create_access_request_body;
pub mod create_action_type_request;
pub mod create_ai_agent_request;
pub mod create_airflow_connection_request;
pub mod create_airflow_crd_request_body;
pub mod create_api_key_request;
pub mod create_api_key_response;
pub mod create_app_instance_crd_request_body;
pub mod create_backup_target_crd_request_body;
pub mod create_change_request;
pub mod create_code_session_request;
pub mod create_compute_dock_crd_request_body;
pub mod create_connector_ingest_request;
pub mod create_container_app_crd_request_body;
pub mod create_context_enricher_pipeline_request;
pub mod create_context_provider_body;
pub mod create_contextual_restriction_body;
pub mod create_copy_pipeline_request;
pub mod create_dashboard_request;
pub mod create_data_dock_catalog_request;
pub mod create_data_dock_catalog_response;
pub mod create_data_dock_request_body;
pub mod create_decision_scan_pipeline_request;
pub mod create_dev_workstation_request;
pub mod create_domain_verification_request_body;
pub mod create_egress_list_request;
pub mod create_faker_schema_request;
pub mod create_faker_table_request;
pub mod create_faker_table_structured_request;
pub mod create_file_router_pipeline_request;
pub mod create_file_sorter_request;
pub mod create_flink_hf_deployment_request;
pub mod create_folder_request;
pub mod create_forgejo_runner_request;
pub mod create_g_drive_pipeline_request;
pub mod create_github_connection_request;
pub mod create_github_runner_request;
pub mod create_grant_request_body;
pub mod create_group_request_body;
pub mod create_harbor_crd_request_body;
pub mod create_hf_bucket_request;
pub mod create_hf_key_value_cache_crd_request_body;
pub mod create_hf_rabbit_mq_crd_request_body;
pub mod create_iceberg_data_container_request_body;
pub mod create_iceberg_table_metadata_request;
pub mod create_identity_provider_request;
pub mod create_inbound_email_pipeline_request;
pub mod create_invitation_request;
pub mod create_kafka_hf_access_request;
pub mod create_kafka_hf_client_request;
pub mod create_kafka_hf_replication_request;
pub mod create_kafka_hf_service_request;
pub mod create_kafka_hf_topic_request;
pub mod create_link_type_request;
pub mod create_log_investigation_request;
pub mod create_managed_postgresql_backup_crd_request_body;
pub mod create_managed_postgresql_crd_request_body;
pub mod create_managed_postgresql_import_crd_request_body;
pub mod create_managed_postgresql_user_crd_request_body;
pub mod create_medallion_schema_request;
pub mod create_model_serving_request;
pub mod create_nextflow_crd_request_body;
pub mod create_node_request;
pub mod create_object_type_request;
pub mod create_open_data_pipeline_request;
pub mod create_organization_policy_request_body;
pub mod create_organization_request_body;
pub mod create_page_splitter_pipeline_request;
pub mod create_pipeline_request_v2;
pub mod create_pipeline_request_v2_context_enricher_variant;
pub mod create_pipeline_request_v2_copy_variant;
pub mod create_pipeline_request_v2_decision_scan_variant;
pub mod create_pipeline_request_v2_file_router_variant;
pub mod create_pipeline_request_v2_file_sorter_variant;
pub mod create_pipeline_request_v2_inbound_email_variant;
pub mod create_pipeline_request_v2_open_data_variant;
pub mod create_pipeline_request_v2_page_splitter_variant;
pub mod create_pipeline_request_v2_share_point_variant;
pub mod create_pipeline_request_v2_trino_variant;
pub mod create_pipeline_request_v2g_drive_variant;
pub mod create_pipeline_request_v2s3_copy_variant;
pub mod create_postgresql_data_container_request_body;
pub mod create_property_definition_request;
pub mod create_red_team_schedule_request;
pub mod create_ref_request;
pub mod create_registry_project_request_body;
pub mod create_registry_proxy_request_body;
pub mod create_release_request;
pub mod create_role_request_body;
pub mod create_s3_copy_pipeline_request;
pub mod create_saved_query_request;
pub mod create_secret_request_body;
pub mod create_service_account_crd_request_body;
pub mod create_service_link_request_body;
pub mod create_session_request;
pub mod create_session_response;
pub mod create_sftp_account_request;
pub mod create_share_point_pipeline_request;
pub mod create_signup_request_body;
pub mod create_signup_request_response;
pub mod create_skill_registry_request;
pub mod create_skill_request;
pub mod create_stream_connector_request;
pub mod create_stream_request;
pub mod create_support_message_request;
pub mod create_support_ticket_request;
pub mod create_table_classification_body;
pub mod create_trino_pipeline_request;
pub mod create_user;
pub mod create_user_pool_client_request;
pub mod create_user_pool_request;
pub mod create_virtual_machine_crd_request_body;
pub mod create_virtual_machine_desktop_body;
pub mod create_virtual_machine_user_crd_request_body;
pub mod create_volume_backup_request;
pub mod create_volume_crd_request_body;
pub mod create_volume_restore_request;
pub mod create_workstation_template_request;
pub mod credential_location;
pub mod credit_balance;
pub mod credit_budgets_response;
pub mod credit_ledger_line;
pub mod credit_ledger_response;
pub mod credit_ledger_sort;
pub mod credit_spend_by_model;
pub mod credit_spend_by_model_response;
pub mod cron_concurrency_policy;
pub mod cron_job_input;
pub mod cron_job_response;
pub mod custom_domain_availability_response;
pub mod custom_domain_dns_record;
pub mod custom_domain_holder;
pub mod custom_domain_input;
pub mod custom_domain_response;
pub mod custom_domain_target_response;
pub mod custom_domain_tls_mode_input;
pub mod custom_flavor_bounds_dto;
pub mod custom_limit_field;
pub mod custom_metric_names_response;
pub mod custom_metric_series_dto;
pub mod custom_metrics_query_request;
pub mod custom_metrics_query_response;
pub mod custom_resource_input;
pub mod customer_organization;
pub mod customer_organization_update;
pub mod cut_owner;
pub mod cve_action;
pub mod cve_enforcement;
pub mod cve_platform_policy;
pub mod cve_policy_preset;
pub mod cve_rule;
pub mod cve_rule_action;
pub mod cve_rule_changed_log;
pub mod cve_rule_input;
pub mod dags_refresh_response;
pub mod dashboard;
pub mod dashboard_status;
pub mod dashboard_summary;
pub mod dashboard_variable;
pub mod dashboard_version_summary;
pub mod dashboard_widget;
pub mod data_access_baseline;
pub mod data_change;
pub mod data_container_overview;
pub mod data_deletion_gate;
pub mod data_dock;
pub mod data_dock_catalog_info;
pub mod data_dock_catalog_kind;
pub mod data_dock_external_response_data;
pub mod data_dock_internet_exposure_response;
pub mod data_dock_kind;
pub mod data_dock_kind_external_response;
pub mod data_dock_kind_external_response_trino_internal_variant;
pub mod data_dock_kind_request;
pub mod data_dock_kind_request_trino_internal_variant;
pub mod data_dock_kind_trino_internal_variant;
pub mod data_dock_resource_groups_response;
pub mod data_dock_search_filter;
pub mod data_dock_search_filter_operator;
pub mod data_dock_search_request;
pub mod data_dock_search_response;
pub mod data_dock_search_result_item;
pub mod data_dock_security_settings_response;
pub mod data_dock_status;
pub mod data_dock_type;
pub mod data_note;
pub mod data_note_code;
pub mod data_op;
pub mod data_verb;
pub mod data_verb_decision;
pub mod database_engine;
pub mod db_column;
pub mod db_table;
pub mod decide_access_request_body;
pub mod decide_sensitivity;
pub mod decide_step_config;
pub mod decision;
pub mod decision_runner;
pub mod decision_serving_config;
pub mod decision_status;
pub mod decision_surface;
pub mod declared_by;
pub mod declared_extension;
pub mod declared_kind;
pub mod declared_link;
pub mod declared_network;
pub mod decommission_view;
pub mod deduping_strategy;
pub mod default_retention_input;
pub mod delete_directory_response;
pub mod delete_prefix_result;
pub mod delete_preview_downstream;
pub mod delete_preview_response;
pub mod delete_warning;
pub mod delta_op;
pub mod deny_code_access_ask_request;
pub mod deploy_flink_sql_job_request;
pub mod deployment_event;
pub mod deployment_place;
pub mod describe_area;
pub mod describe_counts;
pub mod describe_origin;
pub mod describe_proposal;
pub mod describe_proposal_interface_variant;
pub mod describe_proposal_item_variant;
pub mod describe_proposal_part_variant;
pub mod describe_request;
pub mod describe_row;
pub mod describe_started;
pub mod describe_view;
pub mod design_build;
pub mod design_check;
pub mod design_component;
pub mod design_diff_row;
pub mod design_feature;
pub mod design_finding;
pub mod design_render;
pub mod design_role;
pub mod design_screen;
pub mod design_screen_ref;
pub mod design_side;
pub mod design_source;
pub mod design_source_option;
pub mod design_state;
pub mod design_system_fact;
pub mod design_upgrade;
pub mod design_upgrade_request;
pub mod design_view;
pub mod desktop_transport;
pub mod destination_config;
pub mod detach_image_source_request;
pub mod dev_workstation_audit_status;
pub mod dev_workstation_egress_flows_response;
pub mod dev_workstation_egress_response;
pub mod dev_workstation_metrics;
pub mod dev_workstation_response;
pub mod dev_workstation_setup_report_response;
pub mod dev_workstation_status_response;
pub mod dev_workstation_transcript_entry;
pub mod diff_hunk;
pub mod diff_line;
pub mod diff_line_kind;
pub mod diff_status;
pub mod digest_signature;
pub mod digest_signatures_request;
pub mod digest_signatures_response;
pub mod direct_access_change_acknowledged_log;
pub mod direct_access_change_bypassed_rule_log;
pub mod direct_access_change_page;
pub mod direct_access_change_response;
pub mod direct_access_change_sort;
pub mod direct_access_changed_log;
pub mod direct_change_text;
pub mod discard_request;
pub mod disk_apply_mode;
pub mod display_channel_summary;
pub mod document_kind;
pub mod domain_verification_response;
pub mod domain_verification_state_dto;
pub mod downgrade_offer;
pub mod download_service_account_response;
pub mod draft_answer;
pub mod draft_capability;
pub mod draft_event;
pub mod draft_event_capability_variant;
pub mod draft_event_done_variant;
pub mod draft_event_entity_variant;
pub mod draft_event_error_variant;
pub mod draft_event_field_variant;
pub mod draft_event_hook_variant;
pub mod draft_event_item_variant;
pub mod draft_event_journey_variant;
pub mod draft_event_question_variant;
pub mod draft_event_role_variant;
pub mod draft_event_screen_variant;
pub mod draft_event_state_machine_variant;
pub mod draft_event_task_variant;
pub mod draft_event_term_variant;
pub mod draft_event_version_variant;
pub mod draft_focus;
pub mod draft_preview;
pub mod draft_preview_view;
pub mod draft_question_request;
pub mod draft_reply;
pub mod draft_request;
pub mod draft_spec;
pub mod draft_version;
pub mod drive_channel_summary;
pub mod drop_describe_request;
pub mod drop_proposal_request;
pub mod drop_reason_count;
pub mod dropped_destination_dto;
pub mod duplicate_dashboard_request;
pub mod dynamic_label;
pub mod dynamic_label_placeholder;
pub mod earlier_recovery_window;
pub mod edge;
pub mod edge_action_body;
pub mod edge_action_response;
pub mod edge_class;
pub mod edge_cut;
pub mod edge_link;
pub mod edge_spec;
pub mod edge_traffic_response;
pub mod edge_type;
pub mod edit_kind;
pub mod edit_op;
pub mod edit_plan_request;
pub mod edited_proposal;
pub mod effect;
pub mod effective_channels_view;
pub mod effective_data_access_response;
pub mod effective_security_settings_response;
pub mod effective_volume_backend;
pub mod egress_attacher_dto;
pub mod egress_destination_kind_dto;
pub mod egress_entry_expired_log;
pub mod egress_entry_expiring_log;
pub mod egress_environment_list_changed_log;
pub mod egress_flow_summary_dto;
pub mod egress_item_dto;
pub mod egress_item_reviewed_log;
pub mod egress_item_status_dto;
pub mod egress_level_report_dto;
pub mod egress_level_source_dto;
pub mod egress_list_action;
pub mod egress_list_changed_log;
pub mod egress_list_dto;
pub mod egress_list_impact_response;
pub mod egress_manager_dto;
pub mod egress_mode;
pub mod egress_mode_dto;
pub mod egress_mode_response;
pub mod egress_offer_accepted_log;
pub mod egress_offer_dto;
pub mod egress_opening_dto;
pub mod egress_opening_source_dto;
pub mod egress_organization_list_changed_log;
pub mod egress_port_dto;
pub mod egress_protocol_dto;
pub mod egress_required_rule_dto;
pub mod egress_review_decision;
pub mod egress_review_item_dto;
pub mod egress_rule_dto;
pub mod egress_verdict_dto;
pub mod egress_waiting_for_dto;
pub mod eligibility_basis;
pub mod eligibility_source;
pub mod eligibility_via;
pub mod email_auth_policy;
pub mod enable_mcp_server_body;
pub mod enable_sql_engine_request;
pub mod enable_sql_engine_response;
pub mod encryption_at_rest;
pub mod ending_access_ref;
pub mod enforcement_status;
pub mod engine;
pub mod enroll_identity_login_request;
pub mod entity;
pub mod env_var_input;
pub mod env_var_spec_response;
pub mod environment;
pub mod environment_classification;
pub mod environment_classified_log;
pub mod environment_directory_entry;
pub mod environment_governance;
pub mod environment_harbor;
pub mod environment_kind;
pub mod environment_label;
pub mod environment_map_node;
pub mod environment_map_response;
pub mod environment_ref;
pub mod environment_view;
pub mod escalate_egress_item_request;
pub mod evaluate_rules_request;
pub mod evaluate_rules_request_change_variant;
pub mod evaluate_rules_request_draft_variant;
pub mod event_agent;
pub mod evidence;
pub mod evidence_item;
pub mod evidence_link;
pub mod evidence_link_kind;
pub mod example;
pub mod example_check;
pub mod example_evidence;
pub mod example_state;
pub mod example_test;
pub mod excluded_block;
pub mod execute_action_request;
pub mod execute_flink_sql_statement_request;
pub mod execute_flink_sql_statement_response;
pub mod execute_request;
pub mod execution;
pub mod executor_kind;
pub mod explain_access_body;
pub mod explain_egress_response;
pub mod explain_reason;
pub mod explain_verdict_dto;
pub mod exported_image;
pub mod exported_vulnerability;
pub mod exposed_table_ref;
pub mod exposure_mode;
pub mod extension_catalog_item;
pub mod extension_chain;
pub mod extension_ensure;
pub mod extension_phase;
pub mod extension_request_item;
pub mod extension_status;
pub mod external_destination_port_response;
pub mod external_destination_response;
pub mod external_network_attachment;
pub mod external_network_attachment_status;
pub mod external_network_pod_address;
pub mod external_network_response;
pub mod external_s3_bucket;
pub mod fact_held;
pub mod fact_origin;
pub mod fact_source;
pub mod faker_field_type;
pub mod faker_schema_overview;
pub mod faker_table_field_options;
pub mod faker_table_fields;
pub mod faker_table_overview;
pub mod faker_table_template;
pub mod feature_ref;
pub mod feature_request;
pub mod federation_peer_call_log;
pub mod field;
pub mod field_kind;
pub mod file_channel_summary;
pub mod file_code_access_ask_request;
pub mod file_column;
pub mod file_content;
pub mod file_diff;
pub mod file_import_result;
pub mod file_mount_input;
pub mod file_mount_response;
pub mod file_mount_source_input;
pub mod file_mount_source_input_inline_variant;
pub mod file_mount_source_input_secret_manager_variant;
pub mod file_mount_source_response;
pub mod file_mount_source_response_inline_variant;
pub mod file_mount_source_response_secret_manager_variant;
pub mod file_preview;
pub mod file_sorter_destination_config;
pub mod file_sorter_routing_config;
pub mod file_sorter_source_config;
pub mod file_sorter_source_config_data_container_variant;
pub mod file_sorter_source_config_external_s3_variant;
pub mod file_sorter_source_config_harbor_bucket_variant;
pub mod file_summary;
pub mod final_backup_view;
pub mod finding;
pub mod finding_box;
pub mod finding_filter;
pub mod fix_target;
pub mod fixable_counts;
pub mod flink_artifact_response;
pub mod flink_artifacts_page;
pub mod flink_autoscaler_dto;
pub mod flink_checkpoint_counts_dto;
pub mod flink_checkpoint_dto;
pub mod flink_checkpoints_response;
pub mod flink_component;
pub mod flink_deployment_action;
pub mod flink_deployment_action_request;
pub mod flink_deployment_mode_dto;
pub mod flink_deployment_spec_dto;
pub mod flink_hf_deployment_response;
pub mod flink_hf_deployments_page;
pub mod flink_hf_savepoint_response;
pub mod flink_hf_savepoints_page;
pub mod flink_iceberg_catalog_dto;
pub mod flink_jar_dto;
pub mod flink_job_dto;
pub mod flink_job_graph;
pub mod flink_job_graph_edge;
pub mod flink_job_graph_vertex;
pub mod flink_job_response;
pub mod flink_job_tasks_dto;
pub mod flink_kafka_client_dto;
pub mod flink_postgres_dto;
pub mod flink_resources_dto;
pub mod flink_savepoint_format_dto;
pub mod flink_savepoint_policy_dto;
pub mod flink_savepoint_trigger_dto;
pub mod flink_sql_catalogs_response;
pub mod flink_sql_column_dto;
pub mod flink_sql_dto;
pub mod flink_sql_results_response;
pub mod flink_task_manager_dto;
pub mod flink_upgrade_mode_dto;
pub mod flow_direction;
pub mod flow_verdict;
pub mod follow_up_log_investigation_request;
pub mod font_option;
pub mod foreign_airflow_connection_response;
pub mod foreign_airflow_connections_response;
pub mod foreign_connection_reachability;
pub mod forge_access;
pub mod forge_access_request;
pub mod forge_alignment_response;
pub mod forgejo_repo_entry;
pub mod forgejo_runner_response;
pub mod forgejo_runner_status_response;
pub mod fork_code_session_request;
pub mod functional_spec;
pub mod g_drive_extraction_config;
pub mod g_drive_extraction_type;
pub mod g_drive_source_config;
pub mod gate_approver;
pub mod gate_item;
pub mod gc_status_response;
pub mod generate_ontology_request;
pub mod generate_plan_request;
pub mod generated_file;
pub mod get_console_config_response;
pub mod get_faker_field_types_response;
pub mod get_faker_schema_response;
pub mod get_faker_table_response;
pub mod get_faker_tables_response;
pub mod get_run_response;
pub mod git_diff;
pub mod git_file_status;
pub mod git_image_source;
pub mod git_provider;
pub mod git_ref;
pub mod git_ref_branch_variant;
pub mod git_ref_tag_variant;
pub mod git_repo_status;
pub mod github_connection_credential_dto;
pub mod github_connection_credential_dto_github_app_variant;
pub mod github_connection_credential_dto_pat_variant;
pub mod github_connection_response;
pub mod github_connection_target;
pub mod github_connection_target_kind;
pub mod github_runner_pool_egress_flows_response;
pub mod github_runner_response;
pub mod github_runner_scope;
pub mod github_runner_scope_org_variant;
pub mod github_runner_scope_repo_variant;
pub mod github_runner_status_response;
pub mod gpu_availability_response;
pub mod gpu_consumer_view;
pub mod gpu_fleet_summary;
pub mod gpu_node_view;
pub mod gpu_resources_response;
pub mod grant;
pub mod group;
pub mod group_member;
pub mod group_ref;
pub mod group_view;
pub mod harbor;
pub mod harbor_budget_cell;
pub mod harbor_budget_response;
pub mod harbor_budget_view;
pub mod harbor_budgets_response;
pub mod harbor_egress_entry_dto;
pub mod harbor_egress_response;
pub mod harbor_network_isolation_response;
pub mod harbor_posture;
pub mod harbor_ref;
pub mod harbor_storage_binding_view;
pub mod harbor_storage_budget;
pub mod health_thresholds;
pub mod helm_conversion_branch_pushed_log;
pub mod helm_conversion_delivery_attempted_log;
pub mod helm_conversion_delivery_failed_log;
pub mod helm_conversion_delivery_outcome;
pub mod helm_conversion_delivery_response;
pub mod helm_conversion_engine;
pub mod helm_conversion_inference_key_kind;
pub mod helm_conversion_ledger_entry;
pub mod helm_conversion_ledger_response;
pub mod helm_conversion_ledger_secret;
pub mod helm_conversion_masked_value;
pub mod helm_conversion_object_ref;
pub mod helm_conversion_pull_request_opened_log;
pub mod helm_conversion_pull_requests_consent_log;
pub mod helm_conversion_pull_requests_request;
pub mod helm_conversion_render_response;
pub mod helm_conversion_repository_deleted_log;
pub mod helm_conversion_repository_registered_log;
pub mod helm_conversion_repository_response;
pub mod helm_conversion_run_cancelled_log;
pub mod helm_conversion_run_failure_reason;
pub mod helm_conversion_run_file_response;
pub mod helm_conversion_run_response;
pub mod helm_conversion_run_started_log;
pub mod helm_conversion_run_state;
pub mod helm_conversion_settings_response;
pub mod helm_conversion_settings_updated_log;
pub mod helm_conversion_usage_response;
pub mod helm_conversion_validation_error;
pub mod helm_conversion_validation_errors;
pub mod hf_bucket_detail;
pub mod hf_bucket_view;
pub mod hf_collumn;
pub mod hf_data_type;
pub mod hf_key_value_cache_crd_spec_response;
pub mod hf_key_value_cache_response;
pub mod hf_rabbit_mq_crd_spec_response;
pub mod hf_rabbit_mq_response;
pub mod hf_table;
pub mod hf_volume_attachment_state;
pub mod hf_volume_phase;
pub mod histogram_bucket_dto;
pub mod holders_summary;
pub mod home;
pub mod hook;
pub mod iceberg_column_definition;
pub mod iceberg_connector_data_container;
pub mod iceberg_health_report;
pub mod iceberg_health_scan;
pub mod iceberg_health_summary;
pub mod iceberg_optimize_config;
pub mod iceberg_optimize_run;
pub mod iceberg_optimize_runs_page;
pub mod iceberg_optimize_summary;
pub mod iceberg_schema_metadata;
pub mod iceberg_table_health;
pub mod iceberg_table_metadata;
pub mod iceberg_table_response_data;
pub mod identity_login_endpoint;
pub mod identity_login_endpoint_kind;
pub mod identity_login_info;
pub mod identity_login_level;
pub mod identity_login_unavailable_reason;
pub mod identity_provider;
pub mod identity_provider_kind;
pub mod identity_provider_list;
pub mod identity_role_state;
pub mod image_posture;
pub mod image_ref;
pub mod image_scan;
pub mod image_scan_detail;
pub mod image_source;
pub mod image_source_error;
pub mod image_source_status;
pub mod image_source_syncs_page;
pub mod imap_transport_config;
pub mod impact_key;
pub mod impact_scope;
pub mod import_api_extra_filter;
pub mod import_column_type;
pub mod import_file_format;
pub mod import_saml_metadata_request;
pub mod import_style;
pub mod imported_column;
pub mod in_use_version;
pub mod inbound_email_destination_config;
pub mod inbound_email_destination_config_data_container_variant;
pub mod inbound_email_destination_config_external_s3_variant;
pub mod inbound_email_destination_config_harbor_bucket_variant;
pub mod inbound_email_extraction_config;
pub mod inbound_email_security_config;
pub mod inbound_email_source_config;
pub mod inbound_email_source_config_imap_variant;
pub mod inbox;
pub mod inbox_approval;
pub mod inbox_change;
pub mod inbox_item;
pub mod inbox_kind;
pub mod inbox_unread;
pub mod incomplete_image;
pub mod incomplete_reason;
pub mod inference_provider;
pub mod inference_rule_source;
pub mod inference_rule_view;
pub mod inference_rules_view;
pub mod infra_spec;
pub mod init_container_input;
pub mod init_container_response;
pub mod install_media;
pub mod instance_page;
pub mod instance_usage_dto;
pub mod instantiate_alert_rule_template_body;
pub mod instruct_request;
pub mod instruct_scope;
pub mod instruct_target;
pub mod instruction_build;
pub mod instruction_choice;
pub mod instruction_entry;
pub mod instruction_file;
pub mod instruction_file_status;
pub mod instruction_kind;
pub mod instruction_outcome;
pub mod instruction_refusal;
pub mod instruction_result;
pub mod instruction_row_state;
pub mod instruction_run;
pub mod instruction_state;
pub mod instruction_view;
pub mod intake_format;
pub mod interface;
pub mod internet_exposure_state;
pub mod invalidated_approval_view;
pub mod invalidation_reason;
pub mod invariant_finding;
pub mod invariant_id;
pub mod invariant_result;
pub mod invariant_status;
pub mod inventory_counts;
pub mod inventory_filter;
pub mod inventory_kind;
pub mod inventory_status;
pub mod investigation_confidence;
pub mod investigation_resource_kind;
pub mod investigation_subject;
pub mod investigation_subject_container_app_variant;
pub mod investigation_subject_managed_postgresql_variant;
pub mod investigation_subject_organization_variant;
pub mod investigation_subject_view;
pub mod invitation;
pub mod invitation_access_request;
pub mod invitation_access_summary;
pub mod invitation_access_view;
pub mod invitation_create;
pub mod invitation_delivery;
pub mod invitation_email_status;
pub mod invitation_environment_ref;
pub mod invitation_identity_provider;
pub mod invitation_kind;
pub mod invitation_link;
pub mod invitation_preview;
pub mod invitation_role_assignment;
pub mod invitation_scope;
pub mod invitation_scope_environments_variant;
pub mod invitation_scope_organization_variant;
pub mod issue_s3_key_request;
pub mod issue_scoped_s3_key_request;
pub mod issue_temporary_password_request;
pub mod issued_invitation;
pub mod issued_s3_key;
pub mod issued_scoped_s3_key;
pub mod item_counts;
pub mod item_delta;
pub mod item_edit;
pub mod item_kind;
pub mod item_origin;
pub mod item_record;
pub mod item_status;
pub mod item_step;
pub mod item_test_state;
pub mod journey;
pub mod journey_step;
pub mod journey_step_ref;
pub mod kafka_authorization_mode_dto;
pub mod kafka_broker_node;
pub mod kafka_broker_overview;
pub mod kafka_broker_reachability;
pub mod kafka_client_connection_info;
pub mod kafka_client_quotas_dto;
pub mod kafka_client_role_dto;
pub mod kafka_cluster_ca_response;
pub mod kafka_config_entry;
pub mod kafka_consumer_group;
pub mod kafka_consumer_group_assignment;
pub mod kafka_consumer_group_detail;
pub mod kafka_consumer_group_member;
pub mod kafka_consumer_group_offset;
pub mod kafka_consumer_group_offset_change;
pub mod kafka_consumer_group_summary;
pub mod kafka_consumer_groups_page;
pub mod kafka_data_plane_audit_log;
pub mod kafka_decode_mode;
pub mod kafka_external_access_dto;
pub mod kafka_external_access_mode_dto;
pub mod kafka_external_listener_dto;
pub mod kafka_grant_dto;
pub mod kafka_groups_reachability;
pub mod kafka_header;
pub mod kafka_header_input;
pub mod kafka_hf_access_response;
pub mod kafka_hf_accesses_page;
pub mod kafka_hf_client_response;
pub mod kafka_hf_client_secret_response;
pub mod kafka_hf_clients_page;
pub mod kafka_hf_phase;
pub mod kafka_hf_replication_phase;
pub mod kafka_hf_replication_response;
pub mod kafka_hf_replications_page;
pub mod kafka_hf_service_response;
pub mod kafka_hf_services_page;
pub mod kafka_hf_topic_response;
pub mod kafka_lag_trigger;
pub mod kafka_live_topic;
pub mod kafka_live_topics_page;
pub mod kafka_managed_topic_ref;
pub mod kafka_message;
pub mod kafka_messages_page;
pub mod kafka_metadata;
pub mod kafka_node_pool_migration_response;
pub mod kafka_offset_reset_topic;
pub mod kafka_offset_target;
pub mod kafka_offset_target_kind;
pub mod kafka_operation_dto;
pub mod kafka_pattern_type_dto;
pub mod kafka_payload;
pub mod kafka_payload_encoding;
pub mod kafka_read_from;
pub mod kafka_rebalance_proposal_response;
pub mod kafka_rebalance_response;
pub mod kafka_registry_access_dto;
pub mod kafka_resource_type_dto;
pub mod kafka_schema_compatibility_check_response;
pub mod kafka_schema_compatibility_level;
pub mod kafka_schema_compatibility_response;
pub mod kafka_schema_reference;
pub mod kafka_schema_response;
pub mod kafka_schema_subject_ref;
pub mod kafka_schema_subjects_response;
pub mod kafka_schema_type;
pub mod kafka_schema_versions_response;
pub mod kafka_size_preset_dto;
pub mod kafka_timestamp_type;
pub mod kafka_topic_configs_response;
pub mod kafka_topic_drift;
pub mod kafka_topic_info;
pub mod kafka_topic_schemas_response;
pub mod kafka_value_encoding;
pub mod keep_describe_request;
pub mod keep_proposal_request;
pub mod kept_edit;
pub mod kind_count;
pub mod kpi_threshold;
pub mod label;
pub mod label_type_dynamic_variant;
pub mod label_type_static_variant;
pub mod launch_nextflow_run_request_body;
pub mod layer;
pub mod level_item_dto;
pub mod lifecycle_expiration_input;
pub mod lifecycle_filter_input;
pub mod lifecycle_rule_audit;
pub mod lifecycle_rule_input;
pub mod lifecycle_rule_status_input;
pub mod lifecycle_transition_input;
pub mod lift_agent_verdict_body;
pub mod limit_source;
pub mod line;
pub mod link_forgejo_credential_request;
pub mod link_forgejo_credential_response;
pub mod link_kind;
pub mod link_port;
pub mod link_type;
pub mod list_audit_log_item;
pub mod list_changelogs_response;
pub mod list_connectors_response;
pub mod list_context_providers_response;
pub mod list_contextual_restrictions_response;
pub mod list_external_networks_response;
pub mod list_my_virtual_desktops_response;
pub mod list_quota_profiles_response;
pub mod list_roles_response_data;
pub mod list_runs_response;
pub mod list_secrets_response;
pub mod list_security_decisions_response;
pub mod list_service_accounts_response_data;
pub mod list_table_classifications_response;
pub mod list_user_attributes_response;
pub mod live_audit_log;
pub mod llm_async_counts;
pub mod llm_async_file_list;
pub mod llm_async_file_purpose;
pub mod llm_async_file_state;
pub mod llm_async_file_view;
pub mod llm_async_job_kind;
pub mod llm_async_job_list;
pub mod llm_async_job_state;
pub mod llm_async_job_view;
pub mod llm_async_limits;
pub mod llm_async_retention_source;
pub mod llm_async_retention_view;
pub mod llm_async_run_window;
pub mod llm_async_usage_view;
pub mod llm_key_limit;
pub mod llm_key_limit_budget_variant;
pub mod llm_key_limit_rate_variant;
pub mod llm_key_limit_request;
pub mod load_cell;
pub mod local_check;
pub mod log_entry_dto;
pub mod log_investigation_action;
pub mod log_investigation_event;
pub mod log_investigation_event_masked_total_variant;
pub mod log_investigation_event_reconnect_variant;
pub mod log_investigation_event_result_variant;
pub mod log_investigation_event_run_status_variant;
pub mod log_investigation_event_step_finished_variant;
pub mod log_investigation_event_step_started_variant;
pub mod log_investigation_event_user_message_variant;
pub mod log_investigation_feedback_request;
pub mod log_investigation_log;
pub mod log_investigation_response;
pub mod log_investigation_result;
pub mod log_investigation_result_found_variant;
pub mod log_investigation_result_inconclusive_variant;
pub mod log_investigation_summary;
pub mod log_level;
pub mod log_section;
pub mod log_source_dto;
pub mod log_stream;
pub mod log_view;
pub mod logo_media_type;
pub mod logs_include;
pub mod logs_parts_dto;
pub mod managed_mail_config_response;
pub mod managed_postgresql_backup_crd_response;
pub mod managed_postgresql_backup_response;
pub mod managed_postgresql_backup_sort;
pub mod managed_postgresql_backups_page;
pub mod managed_postgresql_crd_spec_response;
pub mod managed_postgresql_extensions_response;
pub mod managed_postgresql_identity_login_log;
pub mod managed_postgresql_identity_role_password_cleared_log;
pub mod managed_postgresql_import_compression;
pub mod managed_postgresql_import_condition;
pub mod managed_postgresql_import_container_logs;
pub mod managed_postgresql_import_crd_response;
pub mod managed_postgresql_import_created_log;
pub mod managed_postgresql_import_format;
pub mod managed_postgresql_import_logs_response;
pub mod managed_postgresql_import_phase;
pub mod managed_postgresql_import_response;
pub mod managed_postgresql_import_sort;
pub mod managed_postgresql_import_upload;
pub mod managed_postgresql_import_upload_multipart_variant;
pub mod managed_postgresql_import_upload_simple_variant;
pub mod managed_postgresql_imports_page;
pub mod managed_postgresql_response;
pub mod managed_postgresql_temporary_password_log;
pub mod managed_postgresql_user_crd_spec_response;
pub mod managed_postgresql_user_response;
pub mod manifest_outcome;
pub mod manifest_result;
pub mod manifests_applied_log;
pub mod map_badge;
pub mod mapped_token;
pub mod masked_count;
pub mod matched_finding;
pub mod matching_tag;
pub mod matrix_auto_join_dto;
pub mod matrix_bot_body;
pub mod matrix_bot_dto;
pub mod matrix_bot_phase;
pub mod matrix_bot_preset;
pub mod matrix_bot_relogin_requested_log;
pub mod matrix_bot_room_dto;
pub mod matrix_bot_room_state;
pub mod matrix_bot_status_dto;
pub mod matrix_channel_body;
pub mod matrix_channel_dto;
pub mod matrix_preset_dto;
pub mod matrix_unencrypted_rooms_dto;
pub mod mcp_call_counts;
pub mod mcp_call_reason;
pub mod mcp_call_state;
pub mod mcp_caller;
pub mod mcp_caller_kind;
pub mod mcp_caller_usage;
pub mod mcp_certification_state;
pub mod mcp_certification_view;
pub mod mcp_credential_mode;
pub mod mcp_credential_state;
pub mod mcp_effective_limits;
pub mod mcp_gateway_call_log;
pub mod mcp_limits;
pub mod mcp_offered_server;
pub mod mcp_offered_tool;
pub mod mcp_operation;
pub mod mcp_server_action;
pub mod mcp_server_call;
pub mod mcp_server_calls_view;
pub mod mcp_server_change_outcome;
pub mod mcp_server_changed_log;
pub mod mcp_server_choices;
pub mod mcp_server_credential_view;
pub mod mcp_server_detail;
pub mod mcp_server_state;
pub mod mcp_server_summary;
pub mod mcp_server_tool;
pub mod mcp_server_usage;
pub mod mcp_servers_view;
pub mod mcp_tool_call_log;
pub mod mcp_tool_call_outcome;
pub mod mcp_tool_effect;
pub mod mcp_tool_usage;
pub mod mcp_usage_coverage;
pub mod mcp_usage_freshness;
pub mod mcp_usage_point;
pub mod mcp_usage_view;
pub mod medallion_tier;
pub mod member_add;
pub mod member_role_binding;
pub mod member_role_group;
pub mod member_role_scope;
pub mod member_role_scope_environment_variant;
pub mod member_role_scope_organization_variant;
pub mod member_role_scope_other_variant;
pub mod member_roles;
pub mod message_attachment;
pub mod message_author_kind;
pub mod message_part;
pub mod message_part_command_report_variant;
pub mod message_part_file_variant;
pub mod message_part_patch_variant;
pub mod message_part_reasoning_variant;
pub mod message_part_subagent_report_variant;
pub mod message_part_text_variant;
pub mod message_part_tool_variant;
pub mod message_retry;
pub mod message_role;
pub mod metadata_storage_config;
pub mod metric_panel_dto;
pub mod metric_point_dto;
pub mod metric_series_dto;
pub mod metrics_range;
pub mod mfa_mode;
pub mod mfa_spec;
pub mod migration_file;
pub mod mirror_body;
pub mod mirror_image_body;
pub mod mirror_run_response;
pub mod mirror_state_response;
pub mod model_catalog_response;
pub mod model_catalog_sort;
pub mod model_check;
pub mod model_check_status;
pub mod model_config;
pub mod model_fact;
pub mod model_option;
pub mod model_owner;
pub mod model_protocol;
pub mod model_resources;
pub mod model_runtime;
pub mod model_service_class;
pub mod model_serving_phase;
pub mod model_serving_response;
pub mod model_site_view;
pub mod model_sites_response;
pub mod model_type;
pub mod model_usage;
pub mod model_usage_time_point;
pub mod move_workstation_path_request;
pub mod multipart_part_url;
pub mod narrow_access_request_body;
pub mod need;
pub mod needed_approval;
pub mod needs_choice;
pub mod network_condition;
pub mod network_direction;
pub mod network_edge;
pub mod network_edge_audit_log;
pub mod network_isolation_view;
pub mod network_map_response;
pub mod network_node;
pub mod network_node_kind;
pub mod network_protocol;
pub mod network_verdict;
pub mod new_owner_team;
pub mod next_action;
pub mod next_action_keep_digging_variant;
pub mod next_action_widen_window_variant;
pub mod next_step;
pub mod next_version;
pub mod nextflow_crd_response;
pub mod nextflow_crd_status_response;
pub mod nextflow_defaults_response;
pub mod nextflow_egress_request;
pub mod nextflow_head_request;
pub mod nextflow_pod_role;
pub mod nextflow_response;
pub mod nextflow_run_counts_response;
pub mod nextflow_run_detail_response;
pub mod nextflow_run_response;
pub mod nextflow_run_task_response;
pub mod nextflow_scm_platform;
pub mod nextflow_scm_request;
pub mod nextflow_storage_request;
pub mod nextflow_task_quota_request;
pub mod node;
pub mod node_kind;
pub mod node_seed;
pub mod node_tier;
pub mod noncurrent_version_expiration_input;
pub mod noncurrent_version_transition_input;
pub mod normalized_message;
pub mod not_scanned_image;
pub mod not_scanned_reason;
pub mod note_source;
pub mod notification_channel_dto;
pub mod noul_criteria;
pub mod object_delete_failure;
pub mod object_instance;
pub mod object_lock_input;
pub mod object_lock_mode_input;
pub mod object_storage_owner_key_revealed_log;
pub mod object_storage_replicated_log;
pub mod object_storage_usage_collected_log;
pub mod object_type;
pub mod object_type_with_properties;
pub mod observation;
pub mod observation_state;
pub mod observed_flow;
pub mod observed_flows;
pub mod oci_registry_auth;
pub mod oci_registry_config_value;
pub mod ocr_provider_config;
pub mod ocr_provider_config_local_variant;
pub mod ocr_provider_config_mistral_variant;
pub mod off_peak_mode;
pub mod off_peak_state;
pub mod off_peak_window;
pub mod offered_model_view;
pub mod oidc_client_kind;
pub mod ontology_proposal;
pub mod opa_decision_log;
pub mod open_data_catalog_response;
pub mod open_data_column_response;
pub mod open_data_dataset_response;
pub mod open_data_source_config;
pub mod open_flink_sql_session_response;
pub mod open_request_ref_view;
pub mod open_virtual_desktop_bluewarp_session_body;
pub mod open_virtual_desktop_bluewarp_session_response;
pub mod opt_out_of_desktop_channels_body;
pub mod option_availability;
pub mod org;
pub mod org_ai_usage_group_by;
pub mod org_cve_policy_view;
pub mod org_feature;
pub mod org_feature_state;
pub mod org_features_response;
pub mod org_home_response;
pub mod org_posture;
pub mod org_ref;
pub mod org_rescan_request_body;
pub mod org_resources_response;
pub mod org_security_policies_response;
pub mod org_security_policy_state;
pub mod org_security_settings_response;
pub mod org_storage_view;
pub mod org_tag;
pub mod org_tags_response;
pub mod org_user_attributes_response;
pub mod org_workload_scan_settings_response;
pub mod organization_connection;
pub mod organization_connection_spec;
pub mod organization_create;
pub mod organization_domain;
pub mod organization_egress_entry_dto;
pub mod organization_egress_response;
pub mod organization_invitation;
pub mod organization_policies;
pub mod organization_policy;
pub mod organization_quota_response;
pub mod organization_workload_view;
pub mod organizations_spec;
pub mod origin_source;
pub mod outcome;
pub mod own_usage_cell;
pub mod page_customer_organization;
pub mod page_customer_organization_items_item;
pub mod page_member;
pub mod page_member_items_item;
pub mod page_pool_user;
pub mod page_pool_user_items_item;
pub mod page_render;
pub mod panel_kind;
pub mod part_decl;
pub mod part_kind;
pub mod part_status;
pub mod part_view;
pub mod partition_input;
pub mod password_policy_spec;
pub mod patch_airflow_connection_request;
pub mod patch_airflow_crd_request_body;
pub mod patch_app_instance_request_body;
pub mod patch_backup_target_crd_request_body;
pub mod patch_compute_dock_crd_request_body;
pub mod patch_compute_dock_crd_response;
pub mod patch_container_app_crd_request_body;
pub mod patch_container_app_request_body;
pub mod patch_data_dock_catalog_request;
pub mod patch_harbor_storage_binding_request;
pub mod patch_hf_bucket_request;
pub mod patch_hf_key_value_cache_crd_request_body;
pub mod patch_hf_rabbit_mq_crd_request_body;
pub mod patch_managed_postgresql_crd_request_body;
pub mod patch_managed_postgresql_user_crd_request_body;
pub mod patch_model_serving_request;
pub mod patch_nextflow_crd_request_body;
pub mod patch_org_storage_request;
pub mod patch_registry_proxy_request_body;
pub mod patch_sftp_account_request;
pub mod patch_sftp_settings_request;
pub mod patch_virtual_machine_crd_request_body;
pub mod patch_virtual_machine_user_request_body;
pub mod patch_volume_crd_request_body;
pub mod pause_reason;
pub mod peer_call_direction;
pub mod peer_call_report;
pub mod peer_call_usage;
pub mod pending_permission;
pub mod pending_question;
pub mod permission_action;
pub mod permission_catalog_entry;
pub mod permission_key;
pub mod permission_level;
pub mod permission_policy_view;
pub mod permission_reply;
pub mod permission_reply_request;
pub mod permission_request;
pub mod permission_target;
pub mod permission_target_permission_variant;
pub mod permission_target_role_variant;
pub mod persistence;
pub mod persistence_access;
pub mod persistence_input;
pub mod persistence_response;
pub mod person_name;
pub mod person_ref;
pub mod person_role;
pub mod person_view;
pub mod pin_action;
pub mod pin_ledger_row;
pub mod pin_plan;
pub mod pin_request;
pub mod pinned_release;
pub mod pipeline_detail_field;
pub mod pipeline_detail_group;
pub mod pipeline_detail_response;
pub mod pipeline_edit_limit;
pub mod pipeline_edit_scope;
pub mod pipeline_editable_config;
pub mod pipeline_field_reference;
pub mod pipeline_field_reference_bucket_variant;
pub mod pipeline_field_reference_credential_variant;
pub mod pipeline_field_reference_shared_model_variant;
pub mod pipeline_field_reference_table_variant;
pub mod pipeline_metadata;
pub mod pipeline_response_data;
pub mod pipeline_run;
pub mod pipeline_run_status;
pub mod pipeline_sort;
pub mod pipeline_stats;
pub mod pipeline_status_filter;
pub mod pipeline_type;
pub mod pipeline_type_count;
pub mod pipelines_page;
pub mod pipelines_stats;
pub mod pitr_request;
pub mod place_app_view;
pub mod place_model_view;
pub mod place_resource_view;
pub mod placement_default_item;
pub mod placement_defaults;
pub mod placement_edit_dto;
pub mod placement_group_default;
pub mod placement_group_listing;
pub mod placement_group_option;
pub mod placement_product;
pub mod placement_source;
pub mod plan_doc;
pub mod plan_edge;
pub mod plan_scope;
pub mod plan_source;
pub mod plan_task;
pub mod plan_task_doc;
pub mod plan_task_status;
pub mod plan_view;
pub mod planned_effect;
pub mod planned_step;
pub mod planned_write;
pub mod platform;
pub mod platform_admin_action_log;
pub mod platform_role;
pub mod platform_uplink_action;
pub mod platform_uplink_actor_kind;
pub mod platform_uplink_event_log;
pub mod policy_mode;
pub mod policy_preset;
pub mod pool_activity_event;
pub mod pool_connection_spec;
pub mod pool_summary;
pub mod pool_user;
pub mod port_forward_end_reason;
pub mod port_forward_log;
pub mod port_forward_phase;
pub mod port_forward_principal_kind;
pub mod port_protocol;
pub mod portfolio;
pub mod portfolio_app;
pub mod portfolio_counts;
pub mod portfolio_waiting;
pub mod post_message_request;
pub mod postgresql_connector_detail;
pub mod pr_checks;
pub mod pr_request;
pub mod pr_response;
pub mod pr_summary;
pub mod prepare_archive_import_request;
pub mod prepare_archive_import_response;
pub mod prepare_archive_import_response_multipart_variant;
pub mod prepare_archive_import_response_simple_variant;
pub mod prepare_managed_postgresql_import_upload_request_body;
pub mod prepare_managed_postgresql_import_upload_response;
pub mod preset;
pub mod preview_entry;
pub mod preview_frame_view;
pub mod preview_image_source_request;
pub mod preview_image_source_response;
pub mod preview_outcome;
pub mod preview_port;
pub mod preview_ports_response;
pub mod preview_posture;
pub mod preview_power;
pub mod preview_power_view;
pub mod preview_state;
pub mod preview_view;
pub mod previews_choice;
pub mod principal_ref;
pub mod principal_usage;
pub mod principal_usage_time_point;
pub mod prior_status;
pub mod produce_kafka_message_request;
pub mod produce_kafka_message_response;
pub mod product_activity;
pub mod product_draft_slot;
pub mod product_draft_summary;
pub mod product_people;
pub mod product_person;
pub mod product_role;
pub mod product_spec;
pub mod product_style;
pub mod product_summary;
pub mod product_view;
pub mod progress_event;
pub mod progress_event_created_variant;
pub mod progress_event_done_variant;
pub mod progress_event_failed_variant;
pub mod progress_event_started_variant;
pub mod progress_event_step_variant;
pub mod progress_event_steps_variant;
pub mod progress_step;
pub mod property_definition;
pub mod proposal_kind;
pub mod proposal_view;
pub mod proposed_edit_view;
pub mod proposed_item_ref;
pub mod proposed_link_type;
pub mod proposed_object_type;
pub mod proposed_property;
pub mod public_signup_page_copy;
pub mod public_signup_page_settings;
pub mod public_signup_size_option;
pub mod publish_style;
pub mod purge_log_investigations_response;
pub mod purpose;
pub mod put_argocd_connection_request;
pub mod put_virtual_desktop_channel_rules_body;
pub mod query_history_entry;
pub mod query_history_page;
pub mod query_history_sort;
pub mod query_result;
pub mod query_result_column;
pub mod query_run;
pub mod query_run_error;
pub mod query_run_status;
pub mod question_info;
pub mod question_option;
pub mod question_reply_request;
pub mod quota_capacity_dimension;
pub mod quota_profile_response;
pub mod quota_request;
pub mod quota_resource_type;
pub mod quota_status;
pub mod quota_temporary_raise_reverted_log;
pub mod quota_usage_item_response;
pub mod rabbit_mq_plugin;
pub mod rate_axis;
pub mod readiness;
pub mod readiness_fix;
pub mod readiness_item;
pub mod reasoning_kind;
pub mod recent_item;
pub mod red_team_activity_event_response;
pub mod red_team_code_handoff_response;
pub mod red_team_condition;
pub mod red_team_coverage_counts;
pub mod red_team_coverage_summary_response;
pub mod red_team_coverage_unit_response;
pub mod red_team_document_response;
pub mod red_team_environment_overview;
pub mod red_team_exported_run;
pub mod red_team_finding;
pub mod red_team_finding_confirmed_variant;
pub mod red_team_finding_handed_off_log;
pub mod red_team_finding_needs_validation_variant;
pub mod red_team_finding_rejected_variant;
pub mod red_team_finding_response;
pub mod red_team_finding_triaged_log;
pub mod red_team_findings_export;
pub mod red_team_findings_exported_log;
pub mod red_team_handoff_prompt_response;
pub mod red_team_identity_detail_response;
pub mod red_team_identity_response;
pub mod red_team_incomplete_reason;
pub mod red_team_lineage;
pub mod red_team_organization_overview;
pub mod red_team_owner_validation_request;
pub mod red_team_principal_kind;
pub mod red_team_prior_context;
pub mod red_team_profile;
pub mod red_team_repository_registered_log;
pub mod red_team_repository_response;
pub mod red_team_repository_trend_response;
pub mod red_team_run_activity_response;
pub mod red_team_run_cancelled_log;
pub mod red_team_run_failure;
pub mod red_team_run_progress_response;
pub mod red_team_run_requested_log;
pub mod red_team_run_response;
pub mod red_team_run_state;
pub mod red_team_run_summary;
pub mod red_team_run_trigger;
pub mod red_team_schedule_disabled_log;
pub mod red_team_schedule_refusal;
pub mod red_team_schedule_response;
pub mod red_team_scm_provider;
pub mod red_team_settings_changed_log;
pub mod red_team_settings_response;
pub mod red_team_severity;
pub mod red_team_severity_counts;
pub mod red_team_trend_point;
pub mod red_team_triage_actor_kind;
pub mod red_team_triage_event_kind;
pub mod red_team_triage_event_response;
pub mod red_team_triage_request;
pub mod red_team_triage_state;
pub mod red_team_validation_errors_response;
pub mod red_team_verdict_counts;
pub mod r#ref;
pub mod ref_status;
pub mod refresh_airflow_dags_response;
pub mod refresh_credentials_summary;
pub mod refresh_data_docks_response;
pub mod refresh_workstation_scm_credential_request;
pub mod refusal_reason;
pub mod refuse_egress_item_request;
pub mod register_helm_conversion_repository_request;
pub mod register_invitation_request;
pub mod register_kafka_schema_request;
pub mod register_kafka_schema_response;
pub mod register_person;
pub mod register_red_team_repository_request;
pub mod register_route;
pub mod registry_project_response;
pub mod registry_project_usage_response;
pub mod registry_proxies_response;
pub mod registry_proxy_image_response;
pub mod registry_proxy_images_response;
pub mod registry_proxy_response;
pub mod registry_response;
pub mod registry_usage_response;
pub mod reject_access_request_body;
pub mod release_mode;
pub mod release_notes;
pub mod release_ref;
pub mod release_root_disk_request_body;
pub mod release_root_disk_response;
pub mod release_rules;
pub mod release_stage;
pub mod release_status;
pub mod release_summary;
pub mod release_view;
pub mod remediation;
pub mod removal;
pub mod rename_terminal_request;
pub mod render_finding;
pub mod render_status;
pub mod renew_access_request_body;
pub mod renew_virtual_desktop_bluewarp_session_response;
pub mod replace_workstation_scm_credential_request;
pub mod replication_connector_response;
pub mod replication_task_response;
pub mod request_changes_request;
pub mod request_channel;
pub mod request_closure;
pub mod request_kind;
pub mod request_payload;
pub mod request_payload_approval_rule_change_variant;
pub mod request_payload_feature_variant;
pub mod request_payload_llm_key_limit_variant;
pub mod request_payload_permission_variant;
pub mod request_payload_quota_variant;
pub mod request_payload_role_change_variant;
pub mod request_payload_service_account_access_variant;
pub mod request_state;
pub mod requirements_tally;
pub mod rescan_response;
pub mod rescan_scope;
pub mod reset_kafka_consumer_group_offsets_request;
pub mod reset_kafka_consumer_group_offsets_response;
pub mod resolution_source;
pub mod resolve_failure_reason;
pub mod resolved_approver;
pub mod resolved_approver_catalog_admins_variant;
pub mod resolved_approver_nobody_variant;
pub mod resolved_approver_team_variant;
pub mod resolved_grant;
pub mod resolved_image;
pub mod resource;
pub mod resource_change;
pub mod resource_denial_count;
pub mod resource_fact;
pub mod resource_family;
pub mod resource_item;
pub mod resource_kind;
pub mod resource_kind_view;
pub mod resource_kinds_view;
pub mod resource_logs_response;
pub mod resource_metrics_response;
pub mod resource_mode;
pub mod resource_origin;
pub mod resource_ref;
pub mod resource_requirements_spec;
pub mod resource_sort;
pub mod resource_source;
pub mod resource_spec;
pub mod resource_tier;
pub mod resource_tier_catalog_entry;
pub mod resource_tier_catalog_response;
pub mod restart_row;
pub mod restart_virtual_machine_response;
pub mod restore_flink_hf_deployment_request;
pub mod restore_from_backup;
pub mod restriction_evaluation_result;
pub mod results_page;
pub mod retention_audit;
pub mod retry_request;
pub mod review_note;
pub mod review_status_filter_dto;
pub mod revoke_sessions_response;
pub mod revoked_s3_key;
pub mod rightsizing_direction;
pub mod rightsizing_suggestion_response;
pub mod risk_class;
pub mod risk_tag;
pub mod role;
pub mod role_change_preview;
pub mod role_change_request;
pub mod role_holders;
pub mod role_ref;
pub mod row_status;
pub mod rule_action;
pub mod rule_conditions;
pub mod rule_draft;
pub mod rule_gate;
pub mod rule_history_entry;
pub mod rule_id;
pub mod rule_match;
pub mod rule_origin;
pub mod rule_ref;
pub mod rule_snapshot;
pub mod rule_summary;
pub mod ruled_out;
pub mod rules_evaluation;
pub mod run_commits;
pub mod run_error;
pub mod run_error_code;
pub mod run_limits;
pub mod run_limits_view;
pub mod run_outcome;
pub mod run_stage;
pub mod run_stage_entry;
pub mod run_status;
pub mod run_step;
pub mod run_step_state;
pub mod run_timeline_build;
pub mod run_timeline_view;
pub mod run_transcript_view;
pub mod run_usage;
pub mod run_view;
pub mod runner_flavor_catalog_entry;
pub mod runner_flavor_catalog_response;
pub mod runner_flavor_dto;
pub mod runner_flavor_dto_c2_variant;
pub mod runner_flavor_dto_c3_variant;
pub mod runner_flavor_dto_c4_variant;
pub mod runner_flavor_dto_c8_variant;
pub mod runner_flavor_dto_custom_variant;
pub mod runner_flavor_dto_l_variant;
pub mod runner_flavor_dto_m_variant;
pub mod runner_flavor_dto_s_variant;
pub mod runner_flavor_dto_xl_variant;
pub mod runner_flavor_name;
pub mod runner_resources_dto;
pub mod running_app;
pub mod running_volume;
pub mod runtime;
pub mod runtime_alert_priority;
pub mod runtime_security_alert_log;
pub mod s3_gateway_access_summary_log;
pub mod s3_gateway_decision_log;
pub mod s3_gateway_delegated_log;
pub mod s3_gateway_gate_denied_log;
pub mod s3_gateway_session_issued_log;
pub mod s3_key_list_entry;
pub mod s3_session_credentials;
pub mod s3_versioned_key;
pub mod saml_metadata;
pub mod saml_name_id_format;
pub mod saml_settings;
pub mod save_product_draft_request;
pub mod save_style_draft;
pub mod saved_product_draft;
pub mod saved_queries_page;
pub mod saved_query;
pub mod saved_query_sort;
pub mod scan_pipeline_health;
pub mod scan_state;
pub mod scan_status;
pub mod scan_summary;
pub mod scan_trigger;
pub mod schedule_state;
pub mod scheduled_run_status;
pub mod scheduling_policy;
pub mod scm_branch;
pub mod scm_credential_change_action;
pub mod scm_credential_changed_log;
pub mod scm_credential_check;
pub mod scm_credential_source;
pub mod scm_credential_state;
pub mod scm_pod_check;
pub mod scm_pod_repo_check;
pub mod scm_pod_state;
pub mod scm_repo_access;
pub mod scm_repository;
pub mod scm_repository_access;
pub mod scm_secret_scope;
pub mod scm_token_verification;
pub mod scope_budget;
pub mod scope_kind;
pub mod scoped_bucket_request;
pub mod scoped_role_summary;
pub mod scored_reason;
pub mod screen;
pub mod screen_change;
pub mod screen_state;
pub mod screen_test;
pub mod search_mode;
pub mod secret_environment;
pub mod secret_manager_ref;
pub mod secret_manager_type;
pub mod secret_metadata_response;
pub mod secret_origin;
pub mod secret_ref;
pub mod secret_ref_input;
pub mod secret_ref_spec_response;
pub mod secret_scope;
pub mod secret_sort;
pub mod secret_type;
pub mod secret_value;
pub mod secret_value_json_variant;
pub mod secret_value_oci_registry_config_variant;
pub mod secret_value_plaintext_variant;
pub mod secret_value_response;
pub mod security_decision;
pub mod security_decision_log;
pub mod security_decision_log_response;
pub mod security_policy;
pub mod security_policy_value;
pub mod security_policy_value_bool_variant;
pub mod security_policy_value_choice_variant;
pub mod security_policy_value_integer_variant;
pub mod security_policy_value_string_list_variant;
pub mod security_resource_type;
pub mod security_rule_changed_log;
pub mod security_summary_response;
pub mod seed_from;
pub mod selected_log_line;
pub mod self_limit;
pub mod self_limit_input;
pub mod self_limits;
pub mod sender_pattern;
pub mod sensitivity_level;
pub mod service_account;
pub mod service_account_access;
pub mod service_account_access_request;
pub mod service_account_attributes_response;
pub mod service_account_crd_config;
pub mod service_account_credentials_action;
pub mod service_account_credentials_issued_log;
pub mod service_account_impact;
pub mod service_account_sponsor;
pub mod service_account_sponsor_changed_log;
pub mod service_account_sponsor_lost_log;
pub mod service_link_audit_endpoint;
pub mod service_link_audit_log;
pub mod service_link_kind;
pub mod service_link_port;
pub mod service_link_response;
pub mod service_ref;
pub mod session_shared_with;
pub mod session_summary;
pub mod session_workspace;
pub mod session_workspace_request;
pub mod set_bindings_body;
pub mod set_bucket_lifecycle_request;
pub mod set_bucket_object_lock_request;
pub mod set_bucket_tags_request;
pub mod set_bucket_versioning_request;
pub mod set_builder_egress_request;
pub mod set_draft_request;
pub mod set_harbor_egress_request;
pub mod set_harbor_network_isolation_request;
pub mod set_inference_rules_body;
pub mod set_kafka_schema_compatibility_request;
pub mod set_key_budget_body;
pub mod set_llm_async_retention_body;
pub mod set_managed_postgresql_extensions_request_body;
pub mod set_mcp_credential_body;
pub mod set_org_settings_body;
pub mod set_organization_egress_request;
pub mod set_organization_logs_retention_request_body;
pub mod set_pipeline_egress_request;
pub mod set_pipeline_off_peak_request;
pub mod set_placement_default_request;
pub mod set_role_permissions_request_body;
pub mod set_secret_value_request;
pub mod set_self_limits_request;
pub mod set_service_account_attributes_request;
pub mod set_service_account_sponsor_request;
pub mod set_style_editors;
pub mod set_style_logo;
pub mod set_thresholds_body;
pub mod set_user_attributes_request;
pub mod settings_change;
pub mod settings_history_entry;
pub mod setup_outcome;
pub mod setup_readiness;
pub mod severity;
pub mod severity_assessment;
pub mod sftp_access;
pub mod sftp_access_change;
pub mod sftp_access_setting;
pub mod sftp_account_created_log;
pub mod sftp_account_deleted_log;
pub mod sftp_account_updated_log;
pub mod sftp_account_view;
pub mod sftp_bucket_view;
pub mod sftp_client_address;
pub mod sftp_condition_view;
pub mod sftp_exposure;
pub mod sftp_exposure_changed_log;
pub mod sftp_exposure_setting;
pub mod sftp_key_added_log;
pub mod sftp_key_input;
pub mod sftp_key_revoked_log;
pub mod sftp_key_view;
pub mod sftp_session_event_kind;
pub mod sftp_session_event_log;
pub mod sftp_settings_view;
pub mod sftp_source_cidrs_change;
pub mod sftp_text_change;
pub mod sftp_zone_exposure_change;
pub mod sftp_zone_view;
pub mod sha256_hash_deduping_strategy;
pub mod share_point_source_config;
pub mod shared_model_response;
pub mod sheet_preview;
pub mod ship_result;
pub mod sign_archive_part_urls_request;
pub mod sign_compute_dock_ssh_key_request;
pub mod sign_compute_dock_ssh_key_response;
pub mod sign_off_request;
pub mod sign_off_view;
pub mod sign_up_mode;
pub mod sign_up_spec;
pub mod signal_bindings_dto;
pub mod signal_thresholds_dto;
pub mod signup_field_mode;
pub mod signup_intended_use_option;
pub mod signup_requester_kind_option;
pub mod site_usage;
pub mod skill_file_dto;
pub mod skill_registry_catalog_entry;
pub mod skill_registry_ref_dto;
pub mod skill_registry_response;
pub mod skill_registry_scope_dto;
pub mod skill_response;
pub mod skip_reason;
pub mod skipped_preview_port;
pub mod slot_history;
pub mod slot_usage;
pub mod sort_dir;
pub mod source_sync_event;
pub mod source_sync_kind;
pub mod spec;
pub mod spec_edit_request;
pub mod spec_edit_result;
pub mod spec_file;
pub mod spec_role;
pub mod spec_view;
pub mod spend_budget;
pub mod spend_window;
pub mod sponsored_access_removed_log;
pub mod spread_level;
pub mod sql_copilot_repair_context;
pub mod sql_copilot_request;
pub mod sql_copilot_response;
pub mod start_from;
pub mod start_health_scan_response;
pub mod start_helm_conversion_run_request;
pub mod start_red_team_run_request;
pub mod state_machine;
pub mod steer_log_investigation_request;
pub mod stop_cause;
pub mod storage_check;
pub mod storage_check_kind;
pub mod storage_limit_cell;
pub mod storage_limit_matrix;
pub mod storage_limit_scope;
pub mod storage_limits;
pub mod storage_zone_view;
pub mod stored_validation_error;
pub mod stream_connector_action_dto;
pub mod stream_connector_action_request;
pub mod stream_connector_kind_response;
pub mod stream_connector_response;
pub mod stream_connector_state_dto;
pub mod stream_connector_task_response;
pub mod stream_connectors_page;
pub mod style_applied;
pub mod style_apply_ref;
pub mod style_defaults;
pub mod style_draft;
pub mod style_editors;
pub mod style_font;
pub mod style_history_entry;
pub mod style_import;
pub mod style_logo_view;
pub mod style_token;
pub mod style_values;
pub mod style_version;
pub mod style_version_summary;
pub mod suggested_fix;
pub mod summary_role;
pub mod support_ticket_event_response;
pub mod support_ticket_message_response;
pub mod support_ticket_response;
pub mod sync_image_source_request;
pub mod sync_image_source_response;
pub mod sync_policy;
pub mod system_one_answer;
pub mod system_one_answer_choice_variant;
pub mod system_one_answer_noul_variant;
pub mod system_one_answer_score_variant;
pub mod system_one_question;
pub mod system_one_question_choice_variant;
pub mod system_one_question_noul_variant;
pub mod system_one_question_score_variant;
pub mod system_one_request;
pub mod system_one_response;
pub mod system_one_usage;
pub mod system_role;
pub mod table_classification_response;
pub mod table_column_response;
pub mod table_data_product_response;
pub mod table_health_finding;
pub mod table_health_finding_kind;
pub mod table_health_severity;
pub mod tag_certification_requirement;
pub mod tag_options;
pub mod tag_report;
pub mod tag_response;
pub mod tag_rewrite_action;
pub mod tag_rewrite_request;
pub mod tag_rewrite_response;
pub mod tagged_kind;
pub mod tagged_kind_count;
pub mod tagged_resource;
pub mod tagged_resources_response;
pub mod tags_response;
pub mod tags_rewrite_kind_count;
pub mod tags_rewrite_log;
pub mod target_line;
pub mod target_summary;
pub mod task_executor;
pub mod task_kind;
pub mod team;
pub mod technical_spec;
pub mod template;
pub mod template_bucket;
pub mod template_database;
pub mod template_fact;
pub mod template_faker_field;
pub mod template_part;
pub mod template_resource;
pub mod template_resource_kind;
pub mod template_volume;
pub mod temporary_grant_expired_log;
pub mod temporary_password_info;
pub mod temporary_password_state;
pub mod temporary_password_unavailable_reason;
pub mod term;
pub mod test_argocd_connection_request;
pub mod test_git_credential_request;
pub mod test_git_credential_response;
pub mod test_image_pull_failure;
pub mod test_image_pull_failure_reason;
pub mod test_image_pull_request_body;
pub mod test_image_pull_response;
pub mod test_imap_connection_request;
pub mod test_imap_connection_response;
pub mod test_oci_login_failure;
pub mod test_oci_login_failure_reason;
pub mod test_oci_login_request_body;
pub mod test_oci_login_response;
pub mod test_oci_login_verdict;
pub mod test_s3_connection_request;
pub mod test_s3_connection_response;
pub mod tested_item;
pub mod ticket_category;
pub mod ticket_priority;
pub mod ticket_status;
pub mod timeseries_metric;
pub mod tiny_query_limits_response;
pub mod token_lifetimes_spec;
pub mod tool_error_code;
pub mod tool_name;
pub mod tool_permission;
pub mod top_dimension;
pub mod touched;
pub mod touched_item;
pub mod trace_kind;
pub mod trace_step;
pub mod traffic_point;
pub mod traffic_scope;
pub mod transcript_meta;
pub mod transcript_part;
pub mod transcript_part_command_variant;
pub mod transcript_part_edit_variant;
pub mod transcript_part_message_variant;
pub mod transcript_part_omitted_variant;
pub mod transcript_role;
pub mod transcript_shape;
pub mod transfer_conflict;
pub mod transfer_dashboard_request;
pub mod transfer_objects_request;
pub mod transfer_operation;
pub mod transit_unavailable_reason;
pub mod transition;
pub mod translation_missing;
pub mod trigger_at;
pub mod trigger_flink_hf_savepoint_request;
pub mod trino_catalog;
pub mod trino_connector_descriptor_response;
pub mod trino_internal_config;
pub mod trino_internal_config_response;
pub mod trino_metadata;
pub mod trino_query_completed_log;
pub mod trino_resource_group;
pub mod trino_resource_group_selector;
pub mod trino_resource_groups;
pub mod trino_schema;
pub mod unified_catalog_response;
pub mod unit;
pub mod untrusted_text;
pub mod unwritten_reason;
pub mod update_account_profile;
pub mod update_action_type_request;
pub mod update_ai_agent_request;
pub mod update_api_key_request;
pub mod update_catalog_exposure_request_body;
pub mod update_code_session_request;
pub mod update_connector_ingest_request;
pub mod update_context_enricher_pipeline_request;
pub mod update_context_provider_body;
pub mod update_contextual_restriction_body;
pub mod update_dashboard_request;
pub mod update_data_dock_internet_exposure_request_body;
pub mod update_data_dock_request;
pub mod update_data_dock_request_kind;
pub mod update_data_dock_request_kind_trino_internal_variant;
pub mod update_data_dock_resource_groups_request_body;
pub mod update_data_dock_security_settings_body;
pub mod update_decision_scan_pipeline_request;
pub mod update_dev_workstation_network_request;
pub mod update_dev_workstation_request;
pub mod update_egress_list_request;
pub mod update_faker_table_request;
pub mod update_file_sorter_request;
pub mod update_flink_hf_deployment_request;
pub mod update_forgejo_runner_request;
pub mod update_g_drive_pipeline_request;
pub mod update_g_drive_source_config;
pub mod update_github_connection_request;
pub mod update_github_runner_request;
pub mod update_group_request_body;
pub mod update_helm_conversion_settings_request;
pub mod update_identity_provider_request;
pub mod update_imap_transport_config;
pub mod update_inbound_email_pipeline_request;
pub mod update_inbound_email_source_config;
pub mod update_inbound_email_source_config_imap_variant;
pub mod update_kafka_hf_access_request;
pub mod update_kafka_hf_client_request;
pub mod update_kafka_hf_replication_request;
pub mod update_kafka_hf_service_request;
pub mod update_kafka_hf_topic_request;
pub mod update_link_type_request;
pub mod update_mcp_server_body;
pub mod update_node_request;
pub mod update_object_type_request;
pub mod update_open_data_pipeline_request;
pub mod update_org_security_settings_body;
pub mod update_page_splitter_pipeline_request;
pub mod update_permission_policy_request;
pub mod update_pipeline_config_request;
pub mod update_pipeline_config_request_connector_ingest_variant;
pub mod update_pipeline_config_request_context_enricher_variant;
pub mod update_pipeline_config_request_decision_scan_variant;
pub mod update_pipeline_config_request_file_sorter_variant;
pub mod update_pipeline_config_request_g_drive_variant;
pub mod update_pipeline_config_request_inbound_email_variant;
pub mod update_pipeline_config_request_open_data_variant;
pub mod update_pipeline_config_request_page_splitter_variant;
pub mod update_pipeline_config_request_s3_copy_variant;
pub mod update_pipeline_config_request_schedule_variant;
pub mod update_pipeline_config_request_share_point_variant;
pub mod update_pipeline_config_request_trino_variant;
pub mod update_pipeline_request;
pub mod update_pipeline_schedule_request;
pub mod update_product_request;
pub mod update_property_definition_request;
pub mod update_red_team_schedule_request;
pub mod update_red_team_settings_request;
pub mod update_ref_request;
pub mod update_role_request_body;
pub mod update_rule_request;
pub mod update_s3_copy_pipeline_request;
pub mod update_saved_query_request;
pub mod update_secret_request_body;
pub mod update_service_account_crd_request_body;
pub mod update_share_point_pipeline_request;
pub mod update_share_point_source_config;
pub mod update_skill_registry_request;
pub mod update_skill_request;
pub mod update_stream_connector_request;
pub mod update_table_classification_body;
pub mod update_task_request;
pub mod update_ticket_status_request;
pub mod update_trino_pipeline_request;
pub mod update_user_pool_client_request;
pub mod update_workstation_skill_registries_request;
pub mod update_workstation_template_request;
pub mod updated_invitation_access;
pub mod upgrade_edit;
pub mod upgrade_target;
pub mod upload_managed_postgresql_import_response;
pub mod upsert_code_profile_request;
pub mod upsert_optimize_config_request;
pub mod usage_by_site_response;
pub mod usage_source;
pub mod usage_summary;
pub mod user;
pub mod user_attributes_entry;
pub mod user_context_response;
pub mod user_denial_count;
pub mod user_invite;
pub mod user_message_kind;
pub mod user_pool_client_credentials;
pub mod user_pool_client_kind;
pub mod user_pool_client_spec;
pub mod user_pool_client_status;
pub mod user_pool_client_view;
pub mod user_pool_phase;
pub mod user_pool_policy;
pub mod user_pool_spec;
pub mod user_pool_status;
pub mod user_pool_view;
pub mod user_update;
pub mod user_with_roles;
pub mod validation_error;
pub mod validation_plan;
pub mod value;
pub mod value_format;
pub mod verdict;
pub mod verdict_evidence;
pub mod verdict_evidence_catalogue_sweep_variant;
pub mod verdict_evidence_looping_agent_variant;
pub mod verdict_rule;
pub mod verify_scm_token_request;
pub mod verify_signup_request_body;
pub mod version_changes;
pub mod version_entry;
pub mod version_facts;
pub mod version_need;
pub mod versions_response;
pub mod vetted_base_response;
pub mod virtual_desktop_channel_limits;
pub mod virtual_desktop_channel_log;
pub mod virtual_desktop_channel_rule_state;
pub mod virtual_desktop_channel_rules_log;
pub mod virtual_desktop_channel_rules_outcome;
pub mod virtual_desktop_channel_rules_response;
pub mod virtual_desktop_end_reason;
pub mod virtual_desktop_response;
pub mod virtual_desktop_session_log;
pub mod virtual_desktop_session_phase;
pub mod virtual_desktop_transport_log;
pub mod virtual_desktop_transport_response;
pub mod virtual_machine_applied_disk_dto;
pub mod virtual_machine_applied_dto;
pub mod virtual_machine_boot_disk_patch;
pub mod virtual_machine_change_action;
pub mod virtual_machine_change_log;
pub mod virtual_machine_console_session_log;
pub mod virtual_machine_desktop_response;
pub mod virtual_machine_disk_dto;
pub mod virtual_machine_disk_state;
pub mod virtual_machine_image_catalog;
pub mod virtual_machine_image_catalog_image;
pub mod virtual_machine_image_catalog_source;
pub mod virtual_machine_media_dto;
pub mod virtual_machine_network_response;
pub mod virtual_machine_port_dto;
pub mod virtual_machine_port_protocol;
pub mod virtual_machine_resources_patch;
pub mod virtual_machine_response;
pub mod virtual_machine_service_state;
pub mod virtual_machine_sort;
pub mod virtual_machine_usage_dto;
pub mod virtual_machine_user_response;
pub mod virtual_machine_user_sort;
pub mod virtual_machine_users_page;
pub mod virtual_machines_page;
pub mod virtual_machines_usage_response;
pub mod visibility;
pub mod vm_image_kind;
pub mod volume_access_mode;
pub mod volume_attachment_dto;
pub mod volume_backend_default;
pub mod volume_backend_listing;
pub mod volume_backend_view;
pub mod volume_backup_action_log;
pub mod volume_backup_coverage_response;
pub mod volume_backup_coverage_state;
pub mod volume_backup_input;
pub mod volume_backup_location_kind;
pub mod volume_backup_point_origin;
pub mod volume_backup_point_phase;
pub mod volume_backup_response;
pub mod volume_backup_source_kind;
pub mod volume_backup_uncovered_reason;
pub mod volume_backup_workspace_accessed_log;
pub mod volume_default_level;
pub mod volume_fill_dto;
pub mod volume_lifecycle_action;
pub mod volume_lifecycle_log;
pub mod volume_mode;
pub mod volume_product;
pub mod volume_response;
pub mod volume_restore_mode;
pub mod volume_restore_phase;
pub mod volume_restore_response;
pub mod volume_sort;
pub mod volumes_page;
pub mod volumes_usage_response;
pub mod vulnerability_counts;
pub mod vulnerability_export;
pub mod vulnerability_export_format;
pub mod vulnerability_export_request;
pub mod waiting_kind;
pub mod wake_wait;
pub mod warning_severity;
pub mod widen_window_request;
pub mod widget_chart;
pub mod widget_health;
pub mod widget_layout;
pub mod worker_auto_scaling;
pub mod worker_auto_scaling_response;
pub mod workload_detail;
pub mod workload_egress;
pub mod workload_egress_status;
pub mod workload_item_status;
pub mod workload_kind;
pub mod workload_placement_group_ref;
pub mod workload_placement_view;
pub mod workload_ref;
pub mod workload_row;
pub mod workload_scan_trigger;
pub mod workload_selector;
pub mod workload_spread_view;
pub mod workload_vulnerabilities_exported_log;
pub mod workspace_mode;
pub mod workstation_agent_request_log;
pub mod workstation_file;
pub mod workstation_file_access_log;
pub mod workstation_file_find_response;
pub mod workstation_file_op;
pub mod workstation_preview_session_log;
pub mod workstation_repository_input;
pub mod workstation_repository_response;
pub mod workstation_scm_credential_health;
pub mod workstation_scm_credential_refresh_response;
pub mod workstation_search_match;
pub mod workstation_search_response;
pub mod workstation_skill_registries_response;
pub mod workstation_template_response;
pub mod workstation_template_scope_dto;
pub mod workstation_terminal_command_log;
pub mod workstation_tool_dto;
pub mod write_file_request;
pub mod write_file_response;
pub mod ygg_approval_rule;
pub mod ygg_approval_view;
pub mod ygg_next_action;
pub mod ygg_node_view;
pub mod ygg_resource_kind;
pub mod ygg_rule;
pub mod ygg_rule_condition;
pub mod ygg_rule_condition_adds_resource_variant;
pub mod ygg_rule_condition_always_variant;
pub mod ygg_rule_condition_external_variant;
pub mod ygg_rule_condition_over_budget_variant;
pub mod ygg_rule_condition_uses_model_variant;
pub mod ygg_run_status;
pub mod yggdrasil_process_log;
pub mod zone_bucket_options;
pub use self::{
    abort_incomplete_multipart_upload_input::AbortIncompleteMultipartUploadInput,
    abort_managed_postgresql_import_upload_request_body::AbortManagedPostgresqlImportUploadRequestBody,
    abort_multipart_upload_request::AbortMultipartUploadRequest,
    accept_egress_item_request::AcceptEgressItemRequest,
    accept_egress_offer_request::AcceptEgressOfferRequest,
    accept_invitation_body::AcceptInvitationBody, access_binding::AccessBinding,
    access_check_item::AccessCheckItem, access_check_request_body::AccessCheckRequestBody,
    access_check_result::AccessCheckResult, access_entry::AccessEntry,
    access_explanation::AccessExplanation, access_facts::AccessFacts,
    access_inventory_page::AccessInventoryPage, access_inventory_sort::AccessInventorySort,
    access_line::AccessLine, access_mode::AccessMode, access_origin::AccessOrigin,
    access_origin_direct_variant::AccessOriginDirectVariant,
    access_origin_invitation_variant::AccessOriginInvitationVariant,
    access_origin_request_variant::AccessOriginRequestVariant,
    access_origin_system_variant::AccessOriginSystemVariant,
    access_origin_unknown_variant::AccessOriginUnknownVariant,
    access_relinquished_log::AccessRelinquishedLog,
    access_request_applied_log::AccessRequestAppliedLog,
    access_request_apply_failed_log::AccessRequestApplyFailedLog,
    access_request_approval_invalidated_log::AccessRequestApprovalInvalidatedLog,
    access_request_approved_log::AccessRequestApprovedLog,
    access_request_cancelled_log::AccessRequestCancelledLog,
    access_request_created_log::AccessRequestCreatedLog,
    access_request_escalated_log::AccessRequestEscalatedLog,
    access_request_expired_log::AccessRequestExpiredLog,
    access_request_impact::AccessRequestImpact,
    access_request_list_response::AccessRequestListResponse,
    access_request_narrowed_log::AccessRequestNarrowedLog,
    access_request_platform_approved_log::AccessRequestPlatformApprovedLog,
    access_request_preview::AccessRequestPreview,
    access_request_register_item::AccessRequestRegisterItem,
    access_request_register_page::AccessRequestRegisterPage,
    access_request_rejected_log::AccessRequestRejectedLog,
    access_request_replaced_log::AccessRequestReplacedLog,
    access_request_response::AccessRequestResponse,
    access_request_retried_log::AccessRequestRetriedLog,
    access_request_summary::AccessRequestSummary, access_through::AccessThrough,
    account_credential::AccountCredential, account_identity_provider::AccountIdentityProvider,
    account_overview::AccountOverview, account_password::AccountPassword,
    account_session::AccountSession, acknowledge_changelogs_request::AcknowledgeChangelogsRequest,
    acknowledge_code_access_asks_request::AcknowledgeCodeAccessAsksRequest,
    acknowledge_direct_access_change_body::AcknowledgeDirectAccessChangeBody,
    acknowledgement::Acknowledgement, action_parameter::ActionParameter,
    action_result::ActionResult, action_type::ActionType, activity_change::ActivityChange,
    activity_event::ActivityEvent, add_egress_item_request::AddEgressItemRequest,
    add_group_member_request_body::AddGroupMemberRequestBody,
    add_service_account_attribute_request::AddServiceAccountAttributeRequest, add_user::AddUser,
    add_user_attribute_request::AddUserAttributeRequest,
    add_workstation_repository_response::AddWorkstationRepositoryResponse,
    affected_image::AffectedImage, agent_decision_use_dto::AgentDecisionUseDto,
    agent_mode::AgentMode, agent_request_kind::AgentRequestKind,
    agent_verdict_dto::AgentVerdictDto, agent_workspaces::AgentWorkspaces,
    agent_worktree::AgentWorktree, ai_agent_budgets_dto::AiAgentBudgetsDto,
    ai_agent_capabilities_response::AiAgentCapabilitiesResponse,
    ai_agent_capability_response::AiAgentCapabilityResponse,
    ai_agent_channel_limits_dto::AiAgentChannelLimitsDto,
    ai_agent_channel_phase_dto::AiAgentChannelPhaseDto,
    ai_agent_channel_state_dto::AiAgentChannelStateDto,
    ai_agent_channels_response::AiAgentChannelsResponse,
    ai_agent_data_source_dto::AiAgentDataSourceDto, ai_agent_decisions_dto::AiAgentDecisionsDto,
    ai_agent_desired_state_dto::AiAgentDesiredStateDto,
    ai_agent_discord_channel_config::AiAgentDiscordChannelConfig,
    ai_agent_discord_channel_view::AiAgentDiscordChannelView,
    ai_agent_inference_dto::AiAgentInferenceDto, ai_agent_mail_dto::AiAgentMailDto,
    ai_agent_mail_mode_dto::AiAgentMailModeDto,
    ai_agent_mail_stats_response::AiAgentMailStatsResponse,
    ai_agent_mail_status_dto::AiAgentMailStatusDto,
    ai_agent_mailbox_phase_dto::AiAgentMailboxPhaseDto,
    ai_agent_matrix_channel_config::AiAgentMatrixChannelConfig,
    ai_agent_matrix_channel_view::AiAgentMatrixChannelView,
    ai_agent_matrix_relogin_requested_log::AiAgentMatrixReloginRequestedLog,
    ai_agent_memory_response::AiAgentMemoryResponse, ai_agent_response::AiAgentResponse,
    ai_agent_session_summary::AiAgentSessionSummary, ai_agent_session_turn::AiAgentSessionTurn,
    ai_agent_session_turns_response::AiAgentSessionTurnsResponse,
    ai_agent_sessions_response::AiAgentSessionsResponse,
    ai_agent_slack_channel_config::AiAgentSlackChannelConfig,
    ai_agent_slack_channel_view::AiAgentSlackChannelView,
    ai_agent_slack_manifest_response::AiAgentSlackManifestResponse,
    ai_agent_status_response::AiAgentStatusResponse, ai_agent_widget_config::AiAgentWidgetConfig,
    ai_agent_widget_phase_dto::AiAgentWidgetPhaseDto,
    ai_agent_widget_response::AiAgentWidgetResponse, ai_agent_widget_script::AiAgentWidgetScript,
    ai_classification_result_response::AiClassificationResultResponse,
    ai_classify_request_body::AiClassifyRequestBody,
    ai_classify_response_body::AiClassifyResponseBody, ai_drafted::AiDrafted,
    ai_edit_request::AiEditRequest, ai_edit_response::AiEditResponse, ai_model::AiModel,
    ai_usage_breakdown_response::AiUsageBreakdownResponse,
    ai_usage_breakdown_row::AiUsageBreakdownRow, ai_usage_model_kind::AiUsageModelKind,
    ai_usage_point::AiUsagePoint, ai_usage_principal_type::AiUsagePrincipalType,
    ai_usage_series::AiUsageSeries, ai_usage_summary_response::AiUsageSummaryResponse,
    ai_usage_timeseries_response::AiUsageTimeseriesResponse, ai_usage_totals::AiUsageTotals,
    airflow_connection_condition_response::AirflowConnectionConditionResponse,
    airflow_connection_permission_level::AirflowConnectionPermissionLevel,
    airflow_connection_response::AirflowConnectionResponse,
    airflow_connection_s3_session::AirflowConnectionS3Session,
    airflow_crd_spec_response::AirflowCrdSpecResponse,
    airflow_crd_status_response::AirflowCrdStatusResponse,
    airflow_egress_request::AirflowEgressRequest,
    airflow_in_cluster_link_request::AirflowInClusterLinkRequest,
    airflow_link_kind::AirflowLinkKind, airflow_node_tier::AirflowNodeTier,
    airflow_pod_response::AirflowPodResponse, airflow_response::AirflowResponse,
    airflow_ui_permissions_response::AirflowUiPermissionsResponse, alert_event_dto::AlertEventDto,
    alert_level::AlertLevel, alert_rule_body::AlertRuleBody, alert_rule_dto::AlertRuleDto,
    alert_rule_template_dto::AlertRuleTemplateDto,
    alert_rule_templates_response::AlertRuleTemplatesResponse,
    alertable_panel_dto::AlertablePanelDto,
    allow_builder_egress_request::AllowBuilderEgressRequest, analytics_summary::AnalyticsSummary,
    analytics_trend_point::AnalyticsTrendPoint, analytics_trends::AnalyticsTrends,
    antivirus_config::AntivirusConfig, api_error_body::ApiErrorBody,
    api_key_response::ApiKeyResponse, app_health::AppHealth, app_health_state::AppHealthState,
    app_instance_custom_domain::AppInstanceCustomDomain,
    app_instance_response::AppInstanceResponse, app_protocol::AppProtocol,
    app_template_response::AppTemplateResponse, app_usage_ref::AppUsageRef, app_wake::AppWake,
    applied_effect::AppliedEffect, applied_proposal::AppliedProposal,
    apply_approval_preset_response::ApplyApprovalPresetResponse, apply_bounce::ApplyBounce,
    apply_manifests_request::ApplyManifestsRequest,
    apply_manifests_response::ApplyManifestsResponse,
    apply_ontology_proposal_request::ApplyOntologyProposalRequest, apply_state::ApplyState,
    apply_style::ApplyStyle, apply_view::ApplyView, approvable::Approvable,
    approval_comment_view::ApprovalCommentView, approval_kind::ApprovalKind,
    approval_rule::ApprovalRule, approval_rule_change_request::ApprovalRuleChangeRequest,
    approval_rule_changed_log::ApprovalRuleChangedLog,
    approval_rule_history_entry::ApprovalRuleHistoryEntry, approval_rule_key::ApprovalRuleKey,
    approval_rules_response::ApprovalRulesResponse, approval_view::ApprovalView,
    approve_change_request::ApproveChangeRequest,
    approve_code_access_ask_request::ApproveCodeAccessAskRequest,
    approve_kafka_rebalance_request::ApproveKafkaRebalanceRequest, approver::Approver,
    approver_app_owner_variant::ApproverAppOwnerVariant,
    approver_catalog_admins_variant::ApproverCatalogAdminsVariant, approver_group::ApproverGroup,
    approver_group_variant::ApproverGroupVariant, arch_database::ArchDatabase,
    arch_deployment::ArchDeployment, arch_link::ArchLink, arch_part::ArchPart,
    arch_resource::ArchResource, arch_volume::ArchVolume, architecture::Architecture,
    architecture_facts::ArchitectureFacts, archive_download_response::ArchiveDownloadResponse,
    archive_export_request::ArchiveExportRequest, archive_file_type::ArchiveFileType,
    archive_import_request::ArchiveImportRequest, archive_operation_status::ArchiveOperationStatus,
    archive_operation_type::ArchiveOperationType, archive_part_urls::ArchivePartUrls,
    archive_selection::ArchiveSelection, archive_transfer_action::ArchiveTransferAction,
    archive_transfer_log::ArchiveTransferLog, archive_transit_info::ArchiveTransitInfo,
    argocd_application_deleted_log::ArgocdApplicationDeletedLog,
    argocd_application_detail::ArgocdApplicationDetail,
    argocd_application_list_response::ArgocdApplicationListResponse,
    argocd_application_summary::ArgocdApplicationSummary, argocd_auto_sync::ArgocdAutoSync,
    argocd_auto_sync_paused_log::ArgocdAutoSyncPausedLog,
    argocd_auto_sync_resumed_log::ArgocdAutoSyncResumedLog,
    argocd_auto_sync_state::ArgocdAutoSyncState,
    argocd_change_revision_request::ArgocdChangeRevisionRequest,
    argocd_connection_action::ArgocdConnectionAction,
    argocd_connection_changed_log::ArgocdConnectionChangedLog,
    argocd_connection_response::ArgocdConnectionResponse,
    argocd_connection_summary::ArgocdConnectionSummary,
    argocd_connection_test_response::ArgocdConnectionTestResponse, argocd_counters::ArgocdCounters,
    argocd_deployed_container_app::ArgocdDeployedContainerApp, argocd_error_code::ArgocdErrorCode,
    argocd_field_change::ArgocdFieldChange, argocd_generator_kind::ArgocdGeneratorKind,
    argocd_health_status::ArgocdHealthStatus, argocd_last_sync::ArgocdLastSync,
    argocd_live_diff_response::ArgocdLiveDiffResponse, argocd_notice::ArgocdNotice,
    argocd_notice_auto_sync_reenabled_outside_variant::ArgocdNoticeAutoSyncReenabledOutsideVariant,
    argocd_notice_paused_outside_hyperfluid_variant::ArgocdNoticePausedOutsideHyperfluidVariant,
    argocd_notice_revision_reverted_variant::ArgocdNoticeRevisionRevertedVariant,
    argocd_notice_sync_deferred_variant::ArgocdNoticeSyncDeferredVariant,
    argocd_open_record::ArgocdOpenRecord, argocd_open_record_kind::ArgocdOpenRecordKind,
    argocd_operation_info::ArgocdOperationInfo, argocd_operation_phase::ArgocdOperationPhase,
    argocd_origin::ArgocdOrigin, argocd_origin_app_of_apps_variant::ArgocdOriginAppOfAppsVariant,
    argocd_origin_application_set_variant::ArgocdOriginApplicationSetVariant,
    argocd_origin_standalone_variant::ArgocdOriginStandaloneVariant,
    argocd_pause_info::ArgocdPauseInfo, argocd_pause_request::ArgocdPauseRequest,
    argocd_project_warning::ArgocdProjectWarning,
    argocd_project_warning_cluster_resources_allowed_variant::ArgocdProjectWarningClusterResourcesAllowedVariant,
    argocd_project_warning_destination_outside_environments_variant::ArgocdProjectWarningDestinationOutsideEnvironmentsVariant,
    argocd_project_warning_project_unreadable_variant::ArgocdProjectWarningProjectUnreadableVariant,
    argocd_read_only_reason::ArgocdReadOnlyReason, argocd_refresh_request::ArgocdRefreshRequest,
    argocd_resource_diff::ArgocdResourceDiff, argocd_resume_request::ArgocdResumeRequest,
    argocd_revision_changed_log::ArgocdRevisionChangedLog,
    argocd_revision_locked_reason::ArgocdRevisionLockedReason,
    argocd_revision_options_response::ArgocdRevisionOptionsResponse,
    argocd_revision_override::ArgocdRevisionOverride, argocd_source_info::ArgocdSourceInfo,
    argocd_source_kind::ArgocdSourceKind, argocd_sync_request::ArgocdSyncRequest,
    argocd_sync_requested_log::ArgocdSyncRequestedLog, argocd_sync_status::ArgocdSyncStatus,
    argocd_unresolved_reason::ArgocdUnresolvedReason, argocd_version_warning::ArgocdVersionWarning,
    ask_ai_agent_request::AskAiAgentRequest, ask_ai_agent_response::AskAiAgentResponse,
    asked_permission::AskedPermission, assignee::Assignee, assignee_kind::AssigneeKind,
    assignment_scope_view::AssignmentScopeView, assignment_view::AssignmentView,
    assistant_answer::AssistantAnswer, assistant_request::AssistantRequest,
    assistant_state::AssistantState, assistant_state_kind::AssistantStateKind,
    atlas_article::AtlasArticle, atlas_article_summary::AtlasArticleSummary,
    atlas_assistant_request::AtlasAssistantRequest,
    atlas_assistant_response::AtlasAssistantResponse, atlas_assistant_source::AtlasAssistantSource,
    atlas_assistant_status::AtlasAssistantStatus, atlas_entry::AtlasEntry,
    atlas_entry_kind::AtlasEntryKind, atlas_localized_text::AtlasLocalizedText,
    atlas_manifest::AtlasManifest, atlas_persona::AtlasPersona,
    atlas_procedure_revision::AtlasProcedureRevision, atlas_save_entry::AtlasSaveEntry,
    atlas_search_request::AtlasSearchRequest, atlas_search_response::AtlasSearchResponse,
    atlas_search_result::AtlasSearchResult, atlas_status::AtlasStatus,
    atlas_verification::AtlasVerification, atlas_visibility::AtlasVisibility,
    atlas_workspace::AtlasWorkspace,
    attach_virtual_machine_disk_request_body::AttachVirtualMachineDiskRequestBody,
    attachment_ref::AttachmentRef, attempt_status::AttemptStatus, attention_item::AttentionItem,
    audio_channel_summary::AudioChannelSummary, audit_actor::AuditActor,
    audit_actor_kind::AuditActorKind, audit_credential::AuditCredential,
    audit_credential_api_key_variant::AuditCredentialApiKeyVariant,
    audit_credential_service_account_variant::AuditCredentialServiceAccountVariant,
    audit_entry_kind::AuditEntryKind, audit_log_event::AuditLogEvent,
    audit_log_event_access_relinquished_variant::AuditLogEventAccessRelinquishedVariant,
    audit_log_event_access_request_applied_variant::AuditLogEventAccessRequestAppliedVariant,
    audit_log_event_access_request_apply_failed_variant::AuditLogEventAccessRequestApplyFailedVariant,
    audit_log_event_access_request_approval_invalidated_variant::AuditLogEventAccessRequestApprovalInvalidatedVariant,
    audit_log_event_access_request_approved_variant::AuditLogEventAccessRequestApprovedVariant,
    audit_log_event_access_request_cancelled_variant::AuditLogEventAccessRequestCancelledVariant,
    audit_log_event_access_request_created_variant::AuditLogEventAccessRequestCreatedVariant,
    audit_log_event_access_request_escalated_variant::AuditLogEventAccessRequestEscalatedVariant,
    audit_log_event_access_request_expired_variant::AuditLogEventAccessRequestExpiredVariant,
    audit_log_event_access_request_narrowed_variant::AuditLogEventAccessRequestNarrowedVariant,
    audit_log_event_access_request_platform_approved_variant::AuditLogEventAccessRequestPlatformApprovedVariant,
    audit_log_event_access_request_rejected_variant::AuditLogEventAccessRequestRejectedVariant,
    audit_log_event_access_request_replaced_variant::AuditLogEventAccessRequestReplacedVariant,
    audit_log_event_access_request_retried_variant::AuditLogEventAccessRequestRetriedVariant,
    audit_log_event_ai_agent_matrix_relogin_requested_variant::AuditLogEventAiAgentMatrixReloginRequestedVariant,
    audit_log_event_approval_rule_changed_variant::AuditLogEventApprovalRuleChangedVariant,
    audit_log_event_archive_transfer_variant::AuditLogEventArchiveTransferVariant,
    audit_log_event_argocd_application_deleted_variant::AuditLogEventArgocdApplicationDeletedVariant,
    audit_log_event_argocd_auto_sync_paused_variant::AuditLogEventArgocdAutoSyncPausedVariant,
    audit_log_event_argocd_auto_sync_resumed_variant::AuditLogEventArgocdAutoSyncResumedVariant,
    audit_log_event_argocd_connection_changed_variant::AuditLogEventArgocdConnectionChangedVariant,
    audit_log_event_argocd_revision_changed_variant::AuditLogEventArgocdRevisionChangedVariant,
    audit_log_event_argocd_sync_requested_variant::AuditLogEventArgocdSyncRequestedVariant,
    audit_log_event_authz_break_glass_used_variant::AuditLogEventAuthzBreakGlassUsedVariant,
    audit_log_event_authz_organization_policy_revoked_variant::AuditLogEventAuthzOrganizationPolicyRevokedVariant,
    audit_log_event_bucket_created_variant::AuditLogEventBucketCreatedVariant,
    audit_log_event_bucket_lifecycle_updated_variant::AuditLogEventBucketLifecycleUpdatedVariant,
    audit_log_event_bucket_object_lock_updated_variant::AuditLogEventBucketObjectLockUpdatedVariant,
    audit_log_event_bucket_objects_copy_variant::AuditLogEventBucketObjectsCopyVariant,
    audit_log_event_bucket_objects_move_variant::AuditLogEventBucketObjectsMoveVariant,
    audit_log_event_code_session_action_variant::AuditLogEventCodeSessionActionVariant,
    audit_log_event_console_authz_decision_variant::AuditLogEventConsoleAuthzDecisionVariant,
    audit_log_event_container_app_image_synced_variant::AuditLogEventContainerAppImageSyncedVariant,
    audit_log_event_cve_rule_changed_variant::AuditLogEventCveRuleChangedVariant,
    audit_log_event_data_dock_opa_evaluation_variant::AuditLogEventDataDockOpaEvaluationVariant,
    audit_log_event_direct_access_change_acknowledged_variant::AuditLogEventDirectAccessChangeAcknowledgedVariant,
    audit_log_event_direct_access_change_bypassed_rule_variant::AuditLogEventDirectAccessChangeBypassedRuleVariant,
    audit_log_event_direct_access_changed_variant::AuditLogEventDirectAccessChangedVariant,
    audit_log_event_egress_entry_expired_variant::AuditLogEventEgressEntryExpiredVariant,
    audit_log_event_egress_entry_expiring_variant::AuditLogEventEgressEntryExpiringVariant,
    audit_log_event_egress_environment_list_changed_variant::AuditLogEventEgressEnvironmentListChangedVariant,
    audit_log_event_egress_item_reviewed_variant::AuditLogEventEgressItemReviewedVariant,
    audit_log_event_egress_list_changed_variant::AuditLogEventEgressListChangedVariant,
    audit_log_event_egress_offer_accepted_variant::AuditLogEventEgressOfferAcceptedVariant,
    audit_log_event_egress_organization_list_changed_variant::AuditLogEventEgressOrganizationListChangedVariant,
    audit_log_event_environment_classified_variant::AuditLogEventEnvironmentClassifiedVariant,
    audit_log_event_federation_peer_call_variant::AuditLogEventFederationPeerCallVariant,
    audit_log_event_helm_conversion_branch_pushed_variant::AuditLogEventHelmConversionBranchPushedVariant,
    audit_log_event_helm_conversion_delivery_attempted_variant::AuditLogEventHelmConversionDeliveryAttemptedVariant,
    audit_log_event_helm_conversion_delivery_failed_variant::AuditLogEventHelmConversionDeliveryFailedVariant,
    audit_log_event_helm_conversion_pull_request_opened_variant::AuditLogEventHelmConversionPullRequestOpenedVariant,
    audit_log_event_helm_conversion_pull_requests_consent_variant::AuditLogEventHelmConversionPullRequestsConsentVariant,
    audit_log_event_helm_conversion_repository_deleted_variant::AuditLogEventHelmConversionRepositoryDeletedVariant,
    audit_log_event_helm_conversion_repository_registered_variant::AuditLogEventHelmConversionRepositoryRegisteredVariant,
    audit_log_event_helm_conversion_run_cancelled_variant::AuditLogEventHelmConversionRunCancelledVariant,
    audit_log_event_helm_conversion_run_started_variant::AuditLogEventHelmConversionRunStartedVariant,
    audit_log_event_helm_conversion_settings_updated_variant::AuditLogEventHelmConversionSettingsUpdatedVariant,
    audit_log_event_kafka_data_plane_variant::AuditLogEventKafkaDataPlaneVariant,
    audit_log_event_log_investigation_variant::AuditLogEventLogInvestigationVariant,
    audit_log_event_managed_postgresql_identity_login_enrolled_variant::AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant,
    audit_log_event_managed_postgresql_identity_login_unenrolled_variant::AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant,
    audit_log_event_managed_postgresql_identity_role_password_cleared_variant::AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant,
    audit_log_event_managed_postgresql_import_created_variant::AuditLogEventManagedPostgresqlImportCreatedVariant,
    audit_log_event_managed_postgresql_temporary_password_issued_variant::AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant,
    audit_log_event_managed_postgresql_temporary_password_revoked_variant::AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant,
    audit_log_event_manifests_applied_variant::AuditLogEventManifestsAppliedVariant,
    audit_log_event_matrix_bot_relogin_requested_variant::AuditLogEventMatrixBotReloginRequestedVariant,
    audit_log_event_mcp_gateway_call_variant::AuditLogEventMcpGatewayCallVariant,
    audit_log_event_mcp_server_changed_variant::AuditLogEventMcpServerChangedVariant,
    audit_log_event_mcp_tool_call_variant::AuditLogEventMcpToolCallVariant,
    audit_log_event_network_edge_cut_variant::AuditLogEventNetworkEdgeCutVariant,
    audit_log_event_network_edge_restored_variant::AuditLogEventNetworkEdgeRestoredVariant,
    audit_log_event_object_storage_owner_key_revealed_variant::AuditLogEventObjectStorageOwnerKeyRevealedVariant,
    audit_log_event_object_storage_replicated_variant::AuditLogEventObjectStorageReplicatedVariant,
    audit_log_event_object_storage_usage_collected_variant::AuditLogEventObjectStorageUsageCollectedVariant,
    audit_log_event_platform_admin_action_variant::AuditLogEventPlatformAdminActionVariant,
    audit_log_event_platform_uplink_event_variant::AuditLogEventPlatformUplinkEventVariant,
    audit_log_event_port_forward_variant::AuditLogEventPortForwardVariant,
    audit_log_event_quota_temporary_raise_reverted_variant::AuditLogEventQuotaTemporaryRaiseRevertedVariant,
    audit_log_event_red_team_finding_handed_off_variant::AuditLogEventRedTeamFindingHandedOffVariant,
    audit_log_event_red_team_finding_triaged_variant::AuditLogEventRedTeamFindingTriagedVariant,
    audit_log_event_red_team_findings_exported_variant::AuditLogEventRedTeamFindingsExportedVariant,
    audit_log_event_red_team_repository_registered_variant::AuditLogEventRedTeamRepositoryRegisteredVariant,
    audit_log_event_red_team_run_cancelled_variant::AuditLogEventRedTeamRunCancelledVariant,
    audit_log_event_red_team_run_requested_variant::AuditLogEventRedTeamRunRequestedVariant,
    audit_log_event_red_team_schedule_disabled_variant::AuditLogEventRedTeamScheduleDisabledVariant,
    audit_log_event_red_team_settings_changed_variant::AuditLogEventRedTeamSettingsChangedVariant,
    audit_log_event_runtime_security_alert_variant::AuditLogEventRuntimeSecurityAlertVariant,
    audit_log_event_s3_gateway_access_summary_variant::AuditLogEventS3GatewayAccessSummaryVariant,
    audit_log_event_s3_gateway_decision_variant::AuditLogEventS3GatewayDecisionVariant,
    audit_log_event_s3_gateway_delegated_variant::AuditLogEventS3GatewayDelegatedVariant,
    audit_log_event_s3_gateway_gate_denied_variant::AuditLogEventS3GatewayGateDeniedVariant,
    audit_log_event_s3_gateway_session_issued_variant::AuditLogEventS3GatewaySessionIssuedVariant,
    audit_log_event_scm_credential_changed_variant::AuditLogEventScmCredentialChangedVariant,
    audit_log_event_security_decision_variant::AuditLogEventSecurityDecisionVariant,
    audit_log_event_security_rule_changed_variant::AuditLogEventSecurityRuleChangedVariant,
    audit_log_event_service_account_credentials_issued_variant::AuditLogEventServiceAccountCredentialsIssuedVariant,
    audit_log_event_service_account_sponsor_changed_variant::AuditLogEventServiceAccountSponsorChangedVariant,
    audit_log_event_service_account_sponsor_lost_variant::AuditLogEventServiceAccountSponsorLostVariant,
    audit_log_event_service_link_created_variant::AuditLogEventServiceLinkCreatedVariant,
    audit_log_event_service_link_deleted_variant::AuditLogEventServiceLinkDeletedVariant,
    audit_log_event_sftp_account_created_variant::AuditLogEventSftpAccountCreatedVariant,
    audit_log_event_sftp_account_deleted_variant::AuditLogEventSftpAccountDeletedVariant,
    audit_log_event_sftp_account_updated_variant::AuditLogEventSftpAccountUpdatedVariant,
    audit_log_event_sftp_exposure_changed_variant::AuditLogEventSftpExposureChangedVariant,
    audit_log_event_sftp_key_added_variant::AuditLogEventSftpKeyAddedVariant,
    audit_log_event_sftp_key_revoked_variant::AuditLogEventSftpKeyRevokedVariant,
    audit_log_event_sftp_session_variant::AuditLogEventSftpSessionVariant,
    audit_log_event_sponsored_access_removed_variant::AuditLogEventSponsoredAccessRemovedVariant,
    audit_log_event_tags_rewrite_variant::AuditLogEventTagsRewriteVariant,
    audit_log_event_temporary_grant_expired_variant::AuditLogEventTemporaryGrantExpiredVariant,
    audit_log_event_trino_query_completed_variant::AuditLogEventTrinoQueryCompletedVariant,
    audit_log_event_type::AuditLogEventType,
    audit_log_event_virtual_desktop_channel_rules_variant::AuditLogEventVirtualDesktopChannelRulesVariant,
    audit_log_event_virtual_desktop_channel_variant::AuditLogEventVirtualDesktopChannelVariant,
    audit_log_event_virtual_desktop_session_variant::AuditLogEventVirtualDesktopSessionVariant,
    audit_log_event_virtual_desktop_transport_variant::AuditLogEventVirtualDesktopTransportVariant,
    audit_log_event_virtual_machine_change_variant::AuditLogEventVirtualMachineChangeVariant,
    audit_log_event_virtual_machine_console_session_variant::AuditLogEventVirtualMachineConsoleSessionVariant,
    audit_log_event_volume_backup_action_variant::AuditLogEventVolumeBackupActionVariant,
    audit_log_event_volume_backup_workspace_accessed_variant::AuditLogEventVolumeBackupWorkspaceAccessedVariant,
    audit_log_event_volume_lifecycle_variant::AuditLogEventVolumeLifecycleVariant,
    audit_log_event_workload_vulnerabilities_exported_variant::AuditLogEventWorkloadVulnerabilitiesExportedVariant,
    audit_log_event_workstation_agent_request_variant::AuditLogEventWorkstationAgentRequestVariant,
    audit_log_event_workstation_file_access_variant::AuditLogEventWorkstationFileAccessVariant,
    audit_log_event_workstation_preview_session_variant::AuditLogEventWorkstationPreviewSessionVariant,
    audit_log_event_workstation_terminal_command_variant::AuditLogEventWorkstationTerminalCommandVariant,
    audit_log_event_yggdrasil_process_variant::AuditLogEventYggdrasilProcessVariant,
    audit_log_freshness::AuditLogFreshness, audit_log_page_audit_entry::AuditLogPageAuditEntry,
    audit_log_page_audit_entry_data_item::AuditLogPageAuditEntryDataItem,
    audit_log_page_list_audit_log_item::AuditLogPageListAuditLogItem,
    audit_log_page_list_audit_log_item_data_item::AuditLogPageListAuditLogItemDataItem,
    audit_log_protocol::AuditLogProtocol, audit_phase::AuditPhase, auth_provider::AuthProvider,
    auth_spec::AuthSpec, authorize_preview_response::AuthorizePreviewResponse,
    authz_break_glass_used_log::AuthzBreakGlassUsedLog,
    authz_organization_policy_revoked_log::AuthzOrganizationPolicyRevokedLog,
    auto_suspend_input::AutoSuspendInput, autoscaling_spec::AutoscalingSpec,
    availability::Availability, availability_state::AvailabilityState,
    available_image::AvailableImage, backend_driver::BackendDriver, backup_origin::BackupOrigin,
    backup_placement::BackupPlacement, backup_policy::BackupPolicy, backup_state::BackupState,
    backup_target_crd_spec_response::BackupTargetCrdSpecResponse,
    backup_target_instance::BackupTargetInstance, backup_target_response::BackupTargetResponse,
    backup_target_source_request::BackupTargetSourceRequest,
    backup_target_source_request_external_variant::BackupTargetSourceRequestExternalVariant,
    backup_target_source_request_internal_variant::BackupTargetSourceRequestInternalVariant,
    backup_target_source_type::BackupTargetSourceType,
    backup_target_volume_points_response::BackupTargetVolumePointsResponse,
    bifrost_event_dto::BifrostEventDto, bifrost_event_status::BifrostEventStatus,
    bifrost_events_response::BifrostEventsResponse,
    bifrost_feature_status_response::BifrostFeatureStatusResponse,
    bifrost_info_response::BifrostInfoResponse, bifrost_overview_response::BifrostOverviewResponse,
    bifrost_protocol::BifrostProtocol, bifrost_timeseries_point_dto::BifrostTimeseriesPointDto,
    bifrost_timeseries_response::BifrostTimeseriesResponse,
    bifrost_top_response::BifrostTopResponse, bifrost_top_row_dto::BifrostTopRowDto,
    blocker::Blocker, bluewarp_client_kind::BluewarpClientKind,
    bluewarp_codec_state::BluewarpCodecState, bluewarp_grant::BluewarpGrant,
    bluewarp_host_state::BluewarpHostState, bluewarp_key_algorithm::BluewarpKeyAlgorithm,
    bluewarp_output::BluewarpOutput, bluewarp_session_state::BluewarpSessionState,
    bounce_code::BounceCode, branch_list::BranchList, branding_spec::BrandingSpec,
    bucket_archive_operation::BucketArchiveOperation, bucket_created_log::BucketCreatedLog,
    bucket_credentials::BucketCredentials, bucket_field::BucketField,
    bucket_lifecycle_response::BucketLifecycleResponse,
    bucket_lifecycle_updated_log::BucketLifecycleUpdatedLog, bucket_object::BucketObject,
    bucket_object_details::BucketObjectDetails, bucket_object_listing::BucketObjectListing,
    bucket_object_lock_response::BucketObjectLockResponse,
    bucket_object_lock_status::BucketObjectLockStatus,
    bucket_object_lock_updated_log::BucketObjectLockUpdatedLog,
    bucket_object_version::BucketObjectVersion,
    bucket_object_version_listing::BucketObjectVersionListing,
    bucket_option_unavailable::BucketOptionUnavailable, bucket_ref_input::BucketRefInput,
    bucket_ref_spec_response::BucketRefSpecResponse, bucket_tag_input::BucketTagInput,
    bucket_tags_view::BucketTagsView, bucket_transfer::BucketTransfer,
    bucket_transfer_log::BucketTransferLog, bucket_transfer_result::BucketTransferResult,
    bucket_versioning_request_status::BucketVersioningRequestStatus,
    bucket_versioning_response::BucketVersioningResponse,
    bucket_versioning_setting::BucketVersioningSetting,
    bucket_versioning_status::BucketVersioningStatus, budget_author::BudgetAuthor,
    budget_window::BudgetWindow, budgets_overview::BudgetsOverview, build_detail::BuildDetail,
    build_log_view::BuildLogView, build_request::BuildRequest, build_started::BuildStarted,
    build_status::BuildStatus, build_step::BuildStep, build_test::BuildTest,
    build_test_state::BuildTestState, build_view::BuildView, build_waiting::BuildWaiting,
    builder_egress_view::BuilderEgressView, call_outcome::CallOutcome,
    canonical_refs::CanonicalRefs, capability_view::CapabilityView,
    capacity_usage_item_response::CapacityUsageItemResponse, capture_mode::CaptureMode,
    capture_status::CaptureStatus, capture_summary::CaptureSummary, carried_change::CarriedChange,
    catalog_exposure_response::CatalogExposureResponse,
    catalog_exposure_table_entry::CatalogExposureTableEntry,
    catalog_failure_kind::CatalogFailureKind,
    catalog_introspection_failure::CatalogIntrospectionFailure, catalog_item::CatalogItem,
    catalog_model::CatalogModel, catalog_repository_response::CatalogRepositoryResponse,
    catalog_response::CatalogResponse, catalog_settings::CatalogSettings,
    catalog_style::CatalogStyle, catalogue_mode::CatalogueMode, ceiling_layer::CeilingLayer,
    ceph_zone_response::CephZoneResponse, change::Change, change_design_view::ChangeDesignView,
    change_event_view::ChangeEventView, change_kind::ChangeKind, change_line::ChangeLine,
    change_ref::ChangeRef, change_status::ChangeStatus, change_summary::ChangeSummary,
    change_view::ChangeView, changelog_entry_response::ChangelogEntryResponse,
    channel_body::ChannelBody, channel_ceiling_view::ChannelCeilingView,
    channel_family::ChannelFamily, channel_family_ceiling::ChannelFamilyCeiling,
    channel_kind::ChannelKind, channel_limits::ChannelLimits, channel_right::ChannelRight,
    channel_rule_view::ChannelRuleView, channel_state::ChannelState,
    channel_test_dto::ChannelTestDto, channels_summary::ChannelsSummary,
    chart_encodings::ChartEncodings, chart_options::ChartOptions, chart_type::ChartType,
    check_image_source_response::CheckImageSourceResponse,
    check_kafka_schema_compatibility_request::CheckKafkaSchemaCompatibilityRequest,
    check_method::CheckMethod,
    check_name_availability_response_data::CheckNameAvailabilityResponseData,
    check_organization_name_availability_response_data::CheckOrganizationNameAvailabilityResponseData,
    check_plan::CheckPlan, check_plan_state::CheckPlanState, check_result::CheckResult,
    check_run::CheckRun, check_state::CheckState, check_step::CheckStep,
    checkout_request::CheckoutRequest, choice_need::ChoiceNeed, choose_request::ChooseRequest,
    class_source::ClassSource, classification_config::ClassificationConfig,
    classification_stats_response::ClassificationStatsResponse,
    cli_version_response::CliVersionResponse, clipboard_channel_summary::ClipboardChannelSummary,
    clone_iceberg_table_request_body::CloneIcebergTableRequestBody,
    code_abort_response::CodeAbortResponse, code_access_ask::CodeAccessAsk,
    code_access_ask_state_dto::CodeAccessAskStateDto,
    code_always_allowed_dto::CodeAlwaysAllowedDto,
    code_blocked_destination::CodeBlockedDestination, code_change::CodeChange,
    code_changed_file::CodeChangedFile, code_changes::CodeChanges,
    code_command_kind::CodeCommandKind, code_command_output::CodeCommandOutput,
    code_commit::CodeCommit, code_compare::CodeCompare, code_context_usage::CodeContextUsage,
    code_edit_queued_message_request::CodeEditQueuedMessageRequest, code_file::CodeFile,
    code_file_change::CodeFileChange, code_file_content::CodeFileContent,
    code_file_entry::CodeFileEntry, code_file_status::CodeFileStatus,
    code_handoff_input::CodeHandoffInput, code_message::CodeMessage,
    code_message_author::CodeMessageAuthor, code_owner_dto::CodeOwnerDto,
    code_permission_mode_dto::CodePermissionModeDto, code_principal_kind_dto::CodePrincipalKindDto,
    code_profile_response::CodeProfileResponse, code_profile_sharing_dto::CodeProfileSharingDto,
    code_pull_request_request::CodePullRequestRequest,
    code_pull_request_response::CodePullRequestResponse, code_queue_wait::CodeQueueWait,
    code_queued_attachment::CodeQueuedAttachment, code_queued_message::CodeQueuedMessage,
    code_repository_dto::CodeRepositoryDto, code_repository_input::CodeRepositoryInput,
    code_repository_provider_dto::CodeRepositoryProviderDto,
    code_sandbox_size_dto::CodeSandboxSizeDto, code_secret_ref_dto::CodeSecretRefDto,
    code_secret_scope_dto::CodeSecretScopeDto, code_secret_variable_dto::CodeSecretVariableDto,
    code_send_message_request::CodeSendMessageRequest,
    code_send_message_response::CodeSendMessageResponse,
    code_session_access_dto::CodeSessionAccessDto, code_session_action_log::CodeSessionActionLog,
    code_session_activity_dto::CodeSessionActivityDto,
    code_session_condition_dto::CodeSessionConditionDto,
    code_session_environment_dto::CodeSessionEnvironmentDto,
    code_session_network::CodeSessionNetwork, code_session_phase_dto::CodeSessionPhaseDto,
    code_session_purpose_dto::CodeSessionPurposeDto, code_session_resources::CodeSessionResources,
    code_session_response::CodeSessionResponse, code_session_scope::CodeSessionScope,
    code_session_summary::CodeSessionSummary, code_setup_dto::CodeSetupDto,
    code_setup_state_dto::CodeSetupStateDto, code_slash_command::CodeSlashCommand,
    code_title_source_dto::CodeTitleSourceDto, code_tree::CodeTree, code_tree_file::CodeTreeFile,
    code_unreadable::CodeUnreadable, code_unregistered_dto::CodeUnregisteredDto,
    code_unregistered_state::CodeUnregisteredState, code_variable_dto::CodeVariableDto,
    code_visibility_dto::CodeVisibilityDto, collector_state::CollectorState,
    collector_status::CollectorStatus, comment_request::CommentRequest, commit_range::CommitRange,
    commit_request::CommitRequest, commit_response::CommitResponse, comparator::Comparator,
    complete_managed_postgresql_import_upload_request_body::CompleteManagedPostgresqlImportUploadRequestBody,
    complete_multipart_upload_request::CompleteMultipartUploadRequest,
    completed_part_info::CompletedPartInfo, component_origin::ComponentOrigin,
    compute_dock_crd_partition::ComputeDockCrdPartition,
    compute_dock_crd_spec_response::ComputeDockCrdSpecResponse,
    compute_dock_partition_status::ComputeDockPartitionStatus,
    compute_dock_response::ComputeDockResponse, compute_engine_input::ComputeEngineInput,
    condition::Condition, condition_kind::ConditionKind,
    condition_principal_attribute_equals_variant::ConditionPrincipalAttributeEqualsVariant,
    condition_request_attribute_equals_variant::ConditionRequestAttributeEqualsVariant,
    condition_view::ConditionView, confidence::Confidence,
    confidence_assessment::ConfidenceAssessment, config_applied_state::ConfigAppliedState,
    config_applied_view::ConfigAppliedView, config_key_view::ConfigKeyView,
    configuration_model::ConfigurationModel, confirm_request::ConfirmRequest,
    connected_app::ConnectedApp, connected_app_id::ConnectedAppId,
    connected_app_session::ConnectedAppSession, connection_preset::ConnectionPreset,
    connector_descriptor_response::ConnectorDescriptorResponse,
    connector_direction_dto::ConnectorDirectionDto,
    console_authz_decision_log::ConsoleAuthzDecisionLog,
    console_config_feature_flag::ConsoleConfigFeatureFlag,
    console_session_phase::ConsoleSessionPhase,
    container_app_argocd_response::ContainerAppArgocdResponse,
    container_app_argocd_state::ContainerAppArgocdState,
    container_app_auth_status::ContainerAppAuthStatus,
    container_app_crd_spec_response::ContainerAppCrdSpecResponse,
    container_app_image_synced_log::ContainerAppImageSyncedLog,
    container_app_metrics::ContainerAppMetrics,
    container_app_network_input::ContainerAppNetworkInput,
    container_app_platform_url_response::ContainerAppPlatformUrlResponse,
    container_app_pod_info::ContainerAppPodInfo, container_app_port_input::ContainerAppPortInput,
    container_app_port_response::ContainerAppPortResponse,
    container_app_response::ContainerAppResponse, container_app_usage_dto::ContainerAppUsageDto,
    container_app_volume_usage_dto::ContainerAppVolumeUsageDto,
    container_app_volumes_response::ContainerAppVolumesResponse,
    container_apps_usage_response::ContainerAppsUsageResponse, container_row::ContainerRow,
    context_provider_response::ContextProviderResponse,
    contextual_restriction_response::ContextualRestrictionResponse, contrast_pair::ContrastPair,
    contrast_report::ContrastReport, contrast_result::ContrastResult,
    copilot_generate_request::CopilotGenerateRequest,
    copilot_generate_response::CopilotGenerateResponse,
    copilot_repair_context::CopilotRepairContext, copilot_turn::CopilotTurn,
    copilot_widget_proposal::CopilotWidgetProposal, copy_destination_config::CopyDestinationConfig,
    copy_destination_config_data_container_variant::CopyDestinationConfigDataContainerVariant,
    copy_destination_config_external_s3_variant::CopyDestinationConfigExternalS3Variant,
    copy_destination_config_harbor_bucket_variant::CopyDestinationConfigHarborBucketVariant,
    copy_s3_source_config::CopyS3SourceConfig,
    copy_s3_source_config_data_container_variant::CopyS3SourceConfigDataContainerVariant,
    copy_s3_source_config_external_s3_variant::CopyS3SourceConfigExternalS3Variant,
    copy_s3_source_config_harbor_bucket_variant::CopyS3SourceConfigHarborBucketVariant,
    copy_source_config::CopySourceConfig, count_ref_request::CountRefRequest,
    count_secrets_response::CountSecretsResponse, coverage::Coverage,
    coverage_attempt::CoverageAttempt, coverage_status::CoverageStatus,
    coverage_unit::CoverageUnit, crawl_state::CrawlState, crawl_state_kind::CrawlStateKind,
    crd_owner::CrdOwner, crd_owner_gitops_variant::CrdOwnerGitopsVariant,
    crd_owner_pipeline_variant::CrdOwnerPipelineVariant, crd_owner_ui_variant::CrdOwnerUiVariant,
    crd_owner_unknown_variant::CrdOwnerUnknownVariant, crd_status_snapshot::CrdStatusSnapshot,
    create_access_request_body::CreateAccessRequestBody,
    create_action_type_request::CreateActionTypeRequest,
    create_ai_agent_request::CreateAiAgentRequest,
    create_airflow_connection_request::CreateAirflowConnectionRequest,
    create_airflow_crd_request_body::CreateAirflowCrdRequestBody,
    create_api_key_request::CreateApiKeyRequest, create_api_key_response::CreateApiKeyResponse,
    create_app_instance_crd_request_body::CreateAppInstanceCrdRequestBody,
    create_backup_target_crd_request_body::CreateBackupTargetCrdRequestBody,
    create_change_request::CreateChangeRequest,
    create_code_session_request::CreateCodeSessionRequest,
    create_compute_dock_crd_request_body::CreateComputeDockCrdRequestBody,
    create_connector_ingest_request::CreateConnectorIngestRequest,
    create_container_app_crd_request_body::CreateContainerAppCrdRequestBody,
    create_context_enricher_pipeline_request::CreateContextEnricherPipelineRequest,
    create_context_provider_body::CreateContextProviderBody,
    create_contextual_restriction_body::CreateContextualRestrictionBody,
    create_copy_pipeline_request::CreateCopyPipelineRequest,
    create_dashboard_request::CreateDashboardRequest,
    create_data_dock_catalog_request::CreateDataDockCatalogRequest,
    create_data_dock_catalog_response::CreateDataDockCatalogResponse,
    create_data_dock_request_body::CreateDataDockRequestBody,
    create_decision_scan_pipeline_request::CreateDecisionScanPipelineRequest,
    create_dev_workstation_request::CreateDevWorkstationRequest,
    create_domain_verification_request_body::CreateDomainVerificationRequestBody,
    create_egress_list_request::CreateEgressListRequest,
    create_faker_schema_request::CreateFakerSchemaRequest,
    create_faker_table_request::CreateFakerTableRequest,
    create_faker_table_structured_request::CreateFakerTableStructuredRequest,
    create_file_router_pipeline_request::CreateFileRouterPipelineRequest,
    create_file_sorter_request::CreateFileSorterRequest,
    create_flink_hf_deployment_request::CreateFlinkHfDeploymentRequest,
    create_folder_request::CreateFolderRequest,
    create_forgejo_runner_request::CreateForgejoRunnerRequest,
    create_g_drive_pipeline_request::CreateGDrivePipelineRequest,
    create_github_connection_request::CreateGithubConnectionRequest,
    create_github_runner_request::CreateGithubRunnerRequest,
    create_grant_request_body::CreateGrantRequestBody,
    create_group_request_body::CreateGroupRequestBody,
    create_harbor_crd_request_body::CreateHarborCrdRequestBody,
    create_hf_bucket_request::CreateHfBucketRequest,
    create_hf_key_value_cache_crd_request_body::CreateHfKeyValueCacheCrdRequestBody,
    create_hf_rabbit_mq_crd_request_body::CreateHfRabbitMqCrdRequestBody,
    create_iceberg_data_container_request_body::CreateIcebergDataContainerRequestBody,
    create_iceberg_table_metadata_request::CreateIcebergTableMetadataRequest,
    create_identity_provider_request::CreateIdentityProviderRequest,
    create_inbound_email_pipeline_request::CreateInboundEmailPipelineRequest,
    create_invitation_request::CreateInvitationRequest,
    create_kafka_hf_access_request::CreateKafkaHfAccessRequest,
    create_kafka_hf_client_request::CreateKafkaHfClientRequest,
    create_kafka_hf_replication_request::CreateKafkaHfReplicationRequest,
    create_kafka_hf_service_request::CreateKafkaHfServiceRequest,
    create_kafka_hf_topic_request::CreateKafkaHfTopicRequest,
    create_link_type_request::CreateLinkTypeRequest,
    create_log_investigation_request::CreateLogInvestigationRequest,
    create_managed_postgresql_backup_crd_request_body::CreateManagedPostgresqlBackupCrdRequestBody,
    create_managed_postgresql_crd_request_body::CreateManagedPostgresqlCrdRequestBody,
    create_managed_postgresql_import_crd_request_body::CreateManagedPostgresqlImportCrdRequestBody,
    create_managed_postgresql_user_crd_request_body::CreateManagedPostgresqlUserCrdRequestBody,
    create_medallion_schema_request::CreateMedallionSchemaRequest,
    create_model_serving_request::CreateModelServingRequest,
    create_nextflow_crd_request_body::CreateNextflowCrdRequestBody,
    create_node_request::CreateNodeRequest, create_object_type_request::CreateObjectTypeRequest,
    create_open_data_pipeline_request::CreateOpenDataPipelineRequest,
    create_organization_policy_request_body::CreateOrganizationPolicyRequestBody,
    create_organization_request_body::CreateOrganizationRequestBody,
    create_page_splitter_pipeline_request::CreatePageSplitterPipelineRequest,
    create_pipeline_request_v2::CreatePipelineRequestV2,
    create_pipeline_request_v2_context_enricher_variant::CreatePipelineRequestV2ContextEnricherVariant,
    create_pipeline_request_v2_copy_variant::CreatePipelineRequestV2CopyVariant,
    create_pipeline_request_v2_decision_scan_variant::CreatePipelineRequestV2DecisionScanVariant,
    create_pipeline_request_v2_file_router_variant::CreatePipelineRequestV2FileRouterVariant,
    create_pipeline_request_v2_file_sorter_variant::CreatePipelineRequestV2FileSorterVariant,
    create_pipeline_request_v2_inbound_email_variant::CreatePipelineRequestV2InboundEmailVariant,
    create_pipeline_request_v2_open_data_variant::CreatePipelineRequestV2OpenDataVariant,
    create_pipeline_request_v2_page_splitter_variant::CreatePipelineRequestV2PageSplitterVariant,
    create_pipeline_request_v2_share_point_variant::CreatePipelineRequestV2SharePointVariant,
    create_pipeline_request_v2_trino_variant::CreatePipelineRequestV2TrinoVariant,
    create_pipeline_request_v2g_drive_variant::CreatePipelineRequestV2gDriveVariant,
    create_pipeline_request_v2s3_copy_variant::CreatePipelineRequestV2s3CopyVariant,
    create_postgresql_data_container_request_body::CreatePostgresqlDataContainerRequestBody,
    create_property_definition_request::CreatePropertyDefinitionRequest,
    create_red_team_schedule_request::CreateRedTeamScheduleRequest,
    create_ref_request::CreateRefRequest,
    create_registry_project_request_body::CreateRegistryProjectRequestBody,
    create_registry_proxy_request_body::CreateRegistryProxyRequestBody,
    create_release_request::CreateReleaseRequest, create_role_request_body::CreateRoleRequestBody,
    create_s3_copy_pipeline_request::CreateS3CopyPipelineRequest,
    create_saved_query_request::CreateSavedQueryRequest,
    create_secret_request_body::CreateSecretRequestBody,
    create_service_account_crd_request_body::CreateServiceAccountCrdRequestBody,
    create_service_link_request_body::CreateServiceLinkRequestBody,
    create_session_request::CreateSessionRequest, create_session_response::CreateSessionResponse,
    create_sftp_account_request::CreateSftpAccountRequest,
    create_share_point_pipeline_request::CreateSharePointPipelineRequest,
    create_signup_request_body::CreateSignupRequestBody,
    create_signup_request_response::CreateSignupRequestResponse,
    create_skill_registry_request::CreateSkillRegistryRequest,
    create_skill_request::CreateSkillRequest,
    create_stream_connector_request::CreateStreamConnectorRequest,
    create_stream_request::CreateStreamRequest,
    create_support_message_request::CreateSupportMessageRequest,
    create_support_ticket_request::CreateSupportTicketRequest,
    create_table_classification_body::CreateTableClassificationBody,
    create_trino_pipeline_request::CreateTrinoPipelineRequest, create_user::CreateUser,
    create_user_pool_client_request::CreateUserPoolClientRequest,
    create_user_pool_request::CreateUserPoolRequest,
    create_virtual_machine_crd_request_body::CreateVirtualMachineCrdRequestBody,
    create_virtual_machine_desktop_body::CreateVirtualMachineDesktopBody,
    create_virtual_machine_user_crd_request_body::CreateVirtualMachineUserCrdRequestBody,
    create_volume_backup_request::CreateVolumeBackupRequest,
    create_volume_crd_request_body::CreateVolumeCrdRequestBody,
    create_volume_restore_request::CreateVolumeRestoreRequest,
    create_workstation_template_request::CreateWorkstationTemplateRequest,
    credential_location::CredentialLocation, credit_balance::CreditBalance,
    credit_budgets_response::CreditBudgetsResponse, credit_ledger_line::CreditLedgerLine,
    credit_ledger_response::CreditLedgerResponse, credit_ledger_sort::CreditLedgerSort,
    credit_spend_by_model::CreditSpendByModel,
    credit_spend_by_model_response::CreditSpendByModelResponse,
    cron_concurrency_policy::CronConcurrencyPolicy, cron_job_input::CronJobInput,
    cron_job_response::CronJobResponse,
    custom_domain_availability_response::CustomDomainAvailabilityResponse,
    custom_domain_dns_record::CustomDomainDnsRecord, custom_domain_holder::CustomDomainHolder,
    custom_domain_input::CustomDomainInput, custom_domain_response::CustomDomainResponse,
    custom_domain_target_response::CustomDomainTargetResponse,
    custom_domain_tls_mode_input::CustomDomainTlsModeInput,
    custom_flavor_bounds_dto::CustomFlavorBoundsDto, custom_limit_field::CustomLimitField,
    custom_metric_names_response::CustomMetricNamesResponse,
    custom_metric_series_dto::CustomMetricSeriesDto,
    custom_metrics_query_request::CustomMetricsQueryRequest,
    custom_metrics_query_response::CustomMetricsQueryResponse,
    custom_resource_input::CustomResourceInput, customer_organization::CustomerOrganization,
    customer_organization_update::CustomerOrganizationUpdate, cut_owner::CutOwner,
    cve_action::CveAction, cve_enforcement::CveEnforcement, cve_platform_policy::CvePlatformPolicy,
    cve_policy_preset::CvePolicyPreset, cve_rule::CveRule, cve_rule_action::CveRuleAction,
    cve_rule_changed_log::CveRuleChangedLog, cve_rule_input::CveRuleInput,
    dags_refresh_response::DagsRefreshResponse, dashboard::Dashboard,
    dashboard_status::DashboardStatus, dashboard_summary::DashboardSummary,
    dashboard_variable::DashboardVariable, dashboard_version_summary::DashboardVersionSummary,
    dashboard_widget::DashboardWidget, data_access_baseline::DataAccessBaseline,
    data_change::DataChange, data_container_overview::DataContainerOverview,
    data_deletion_gate::DataDeletionGate, data_dock::DataDock,
    data_dock_catalog_info::DataDockCatalogInfo, data_dock_catalog_kind::DataDockCatalogKind,
    data_dock_external_response_data::DataDockExternalResponseData,
    data_dock_internet_exposure_response::DataDockInternetExposureResponse,
    data_dock_kind::DataDockKind, data_dock_kind_external_response::DataDockKindExternalResponse,
    data_dock_kind_external_response_trino_internal_variant::DataDockKindExternalResponseTrinoInternalVariant,
    data_dock_kind_request::DataDockKindRequest,
    data_dock_kind_request_trino_internal_variant::DataDockKindRequestTrinoInternalVariant,
    data_dock_kind_trino_internal_variant::DataDockKindTrinoInternalVariant,
    data_dock_resource_groups_response::DataDockResourceGroupsResponse,
    data_dock_search_filter::DataDockSearchFilter,
    data_dock_search_filter_operator::DataDockSearchFilterOperator,
    data_dock_search_request::DataDockSearchRequest,
    data_dock_search_response::DataDockSearchResponse,
    data_dock_search_result_item::DataDockSearchResultItem,
    data_dock_security_settings_response::DataDockSecuritySettingsResponse,
    data_dock_status::DataDockStatus, data_dock_type::DataDockType, data_note::DataNote,
    data_note_code::DataNoteCode, data_op::DataOp, data_verb::DataVerb,
    data_verb_decision::DataVerbDecision, database_engine::DatabaseEngine, db_column::DbColumn,
    db_table::DbTable, decide_access_request_body::DecideAccessRequestBody,
    decide_sensitivity::DecideSensitivity, decide_step_config::DecideStepConfig,
    decision::Decision, decision_runner::DecisionRunner,
    decision_serving_config::DecisionServingConfig, decision_status::DecisionStatus,
    decision_surface::DecisionSurface, declared_by::DeclaredBy,
    declared_extension::DeclaredExtension, declared_kind::DeclaredKind,
    declared_link::DeclaredLink, declared_network::DeclaredNetwork,
    decommission_view::DecommissionView, deduping_strategy::DedupingStrategy,
    default_retention_input::DefaultRetentionInput,
    delete_directory_response::DeleteDirectoryResponse, delete_prefix_result::DeletePrefixResult,
    delete_preview_downstream::DeletePreviewDownstream,
    delete_preview_response::DeletePreviewResponse, delete_warning::DeleteWarning,
    delta_op::DeltaOp, deny_code_access_ask_request::DenyCodeAccessAskRequest,
    deploy_flink_sql_job_request::DeployFlinkSqlJobRequest, deployment_event::DeploymentEvent,
    deployment_place::DeploymentPlace, describe_area::DescribeArea,
    describe_counts::DescribeCounts, describe_origin::DescribeOrigin,
    describe_proposal::DescribeProposal,
    describe_proposal_interface_variant::DescribeProposalInterfaceVariant,
    describe_proposal_item_variant::DescribeProposalItemVariant,
    describe_proposal_part_variant::DescribeProposalPartVariant, describe_request::DescribeRequest,
    describe_row::DescribeRow, describe_started::DescribeStarted, describe_view::DescribeView,
    design_build::DesignBuild, design_check::DesignCheck, design_component::DesignComponent,
    design_diff_row::DesignDiffRow, design_feature::DesignFeature, design_finding::DesignFinding,
    design_render::DesignRender, design_role::DesignRole, design_screen::DesignScreen,
    design_screen_ref::DesignScreenRef, design_side::DesignSide, design_source::DesignSource,
    design_source_option::DesignSourceOption, design_state::DesignState,
    design_system_fact::DesignSystemFact, design_upgrade::DesignUpgrade,
    design_upgrade_request::DesignUpgradeRequest, design_view::DesignView,
    desktop_transport::DesktopTransport, destination_config::DestinationConfig,
    detach_image_source_request::DetachImageSourceRequest,
    dev_workstation_audit_status::DevWorkstationAuditStatus,
    dev_workstation_egress_flows_response::DevWorkstationEgressFlowsResponse,
    dev_workstation_egress_response::DevWorkstationEgressResponse,
    dev_workstation_metrics::DevWorkstationMetrics,
    dev_workstation_response::DevWorkstationResponse,
    dev_workstation_setup_report_response::DevWorkstationSetupReportResponse,
    dev_workstation_status_response::DevWorkstationStatusResponse,
    dev_workstation_transcript_entry::DevWorkstationTranscriptEntry, diff_hunk::DiffHunk,
    diff_line::DiffLine, diff_line_kind::DiffLineKind, diff_status::DiffStatus,
    digest_signature::DigestSignature, digest_signatures_request::DigestSignaturesRequest,
    digest_signatures_response::DigestSignaturesResponse,
    direct_access_change_acknowledged_log::DirectAccessChangeAcknowledgedLog,
    direct_access_change_bypassed_rule_log::DirectAccessChangeBypassedRuleLog,
    direct_access_change_page::DirectAccessChangePage,
    direct_access_change_response::DirectAccessChangeResponse,
    direct_access_change_sort::DirectAccessChangeSort,
    direct_access_changed_log::DirectAccessChangedLog, direct_change_text::DirectChangeText,
    discard_request::DiscardRequest, disk_apply_mode::DiskApplyMode,
    display_channel_summary::DisplayChannelSummary, document_kind::DocumentKind,
    domain_verification_response::DomainVerificationResponse,
    domain_verification_state_dto::DomainVerificationStateDto, downgrade_offer::DowngradeOffer,
    download_service_account_response::DownloadServiceAccountResponse, draft_answer::DraftAnswer,
    draft_capability::DraftCapability, draft_event::DraftEvent,
    draft_event_capability_variant::DraftEventCapabilityVariant,
    draft_event_done_variant::DraftEventDoneVariant,
    draft_event_entity_variant::DraftEventEntityVariant,
    draft_event_error_variant::DraftEventErrorVariant,
    draft_event_field_variant::DraftEventFieldVariant,
    draft_event_hook_variant::DraftEventHookVariant,
    draft_event_item_variant::DraftEventItemVariant,
    draft_event_journey_variant::DraftEventJourneyVariant,
    draft_event_question_variant::DraftEventQuestionVariant,
    draft_event_role_variant::DraftEventRoleVariant,
    draft_event_screen_variant::DraftEventScreenVariant,
    draft_event_state_machine_variant::DraftEventStateMachineVariant,
    draft_event_task_variant::DraftEventTaskVariant,
    draft_event_term_variant::DraftEventTermVariant,
    draft_event_version_variant::DraftEventVersionVariant, draft_focus::DraftFocus,
    draft_preview::DraftPreview, draft_preview_view::DraftPreviewView,
    draft_question_request::DraftQuestionRequest, draft_reply::DraftReply,
    draft_request::DraftRequest, draft_spec::DraftSpec, draft_version::DraftVersion,
    drive_channel_summary::DriveChannelSummary, drop_describe_request::DropDescribeRequest,
    drop_proposal_request::DropProposalRequest, drop_reason_count::DropReasonCount,
    dropped_destination_dto::DroppedDestinationDto,
    duplicate_dashboard_request::DuplicateDashboardRequest, dynamic_label::DynamicLabel,
    dynamic_label_placeholder::DynamicLabelPlaceholder,
    earlier_recovery_window::EarlierRecoveryWindow, edge::Edge, edge_action_body::EdgeActionBody,
    edge_action_response::EdgeActionResponse, edge_class::EdgeClass, edge_cut::EdgeCut,
    edge_link::EdgeLink, edge_spec::EdgeSpec, edge_traffic_response::EdgeTrafficResponse,
    edge_type::EdgeType, edit_kind::EditKind, edit_op::EditOp, edit_plan_request::EditPlanRequest,
    edited_proposal::EditedProposal, effect::Effect,
    effective_channels_view::EffectiveChannelsView,
    effective_data_access_response::EffectiveDataAccessResponse,
    effective_security_settings_response::EffectiveSecuritySettingsResponse,
    effective_volume_backend::EffectiveVolumeBackend, egress_attacher_dto::EgressAttacherDto,
    egress_destination_kind_dto::EgressDestinationKindDto,
    egress_entry_expired_log::EgressEntryExpiredLog,
    egress_entry_expiring_log::EgressEntryExpiringLog,
    egress_environment_list_changed_log::EgressEnvironmentListChangedLog,
    egress_flow_summary_dto::EgressFlowSummaryDto, egress_item_dto::EgressItemDto,
    egress_item_reviewed_log::EgressItemReviewedLog, egress_item_status_dto::EgressItemStatusDto,
    egress_level_report_dto::EgressLevelReportDto, egress_level_source_dto::EgressLevelSourceDto,
    egress_list_action::EgressListAction, egress_list_changed_log::EgressListChangedLog,
    egress_list_dto::EgressListDto, egress_list_impact_response::EgressListImpactResponse,
    egress_manager_dto::EgressManagerDto, egress_mode::EgressMode, egress_mode_dto::EgressModeDto,
    egress_mode_response::EgressModeResponse, egress_offer_accepted_log::EgressOfferAcceptedLog,
    egress_offer_dto::EgressOfferDto, egress_opening_dto::EgressOpeningDto,
    egress_opening_source_dto::EgressOpeningSourceDto,
    egress_organization_list_changed_log::EgressOrganizationListChangedLog,
    egress_port_dto::EgressPortDto, egress_protocol_dto::EgressProtocolDto,
    egress_required_rule_dto::EgressRequiredRuleDto, egress_review_decision::EgressReviewDecision,
    egress_review_item_dto::EgressReviewItemDto, egress_rule_dto::EgressRuleDto,
    egress_verdict_dto::EgressVerdictDto, egress_waiting_for_dto::EgressWaitingForDto,
    eligibility_basis::EligibilityBasis, eligibility_source::EligibilitySource,
    eligibility_via::EligibilityVia, email_auth_policy::EmailAuthPolicy,
    enable_mcp_server_body::EnableMcpServerBody, enable_sql_engine_request::EnableSqlEngineRequest,
    enable_sql_engine_response::EnableSqlEngineResponse, encryption_at_rest::EncryptionAtRest,
    ending_access_ref::EndingAccessRef, enforcement_status::EnforcementStatus, engine::Engine,
    enroll_identity_login_request::EnrollIdentityLoginRequest, entity::Entity,
    env_var_input::EnvVarInput, env_var_spec_response::EnvVarSpecResponse,
    environment::Environment, environment_classification::EnvironmentClassification,
    environment_classified_log::EnvironmentClassifiedLog,
    environment_directory_entry::EnvironmentDirectoryEntry,
    environment_governance::EnvironmentGovernance, environment_harbor::EnvironmentHarbor,
    environment_kind::EnvironmentKind, environment_label::EnvironmentLabel,
    environment_map_node::EnvironmentMapNode, environment_map_response::EnvironmentMapResponse,
    environment_ref::EnvironmentRef, environment_view::EnvironmentView,
    escalate_egress_item_request::EscalateEgressItemRequest,
    evaluate_rules_request::EvaluateRulesRequest,
    evaluate_rules_request_change_variant::EvaluateRulesRequestChangeVariant,
    evaluate_rules_request_draft_variant::EvaluateRulesRequestDraftVariant,
    event_agent::EventAgent, evidence::Evidence, evidence_item::EvidenceItem,
    evidence_link::EvidenceLink, evidence_link_kind::EvidenceLinkKind, example::Example,
    example_check::ExampleCheck, example_evidence::ExampleEvidence, example_state::ExampleState,
    example_test::ExampleTest, excluded_block::ExcludedBlock,
    execute_action_request::ExecuteActionRequest,
    execute_flink_sql_statement_request::ExecuteFlinkSqlStatementRequest,
    execute_flink_sql_statement_response::ExecuteFlinkSqlStatementResponse,
    execute_request::ExecuteRequest, execution::Execution, executor_kind::ExecutorKind,
    explain_access_body::ExplainAccessBody, explain_egress_response::ExplainEgressResponse,
    explain_reason::ExplainReason, explain_verdict_dto::ExplainVerdictDto,
    exported_image::ExportedImage, exported_vulnerability::ExportedVulnerability,
    exposed_table_ref::ExposedTableRef, exposure_mode::ExposureMode,
    extension_catalog_item::ExtensionCatalogItem, extension_chain::ExtensionChain,
    extension_ensure::ExtensionEnsure, extension_phase::ExtensionPhase,
    extension_request_item::ExtensionRequestItem, extension_status::ExtensionStatus,
    external_destination_port_response::ExternalDestinationPortResponse,
    external_destination_response::ExternalDestinationResponse,
    external_network_attachment::ExternalNetworkAttachment,
    external_network_attachment_status::ExternalNetworkAttachmentStatus,
    external_network_pod_address::ExternalNetworkPodAddress,
    external_network_response::ExternalNetworkResponse, external_s3_bucket::ExternalS3Bucket,
    fact_held::FactHeld, fact_origin::FactOrigin, fact_source::FactSource,
    faker_field_type::FakerFieldType, faker_schema_overview::FakerSchemaOverview,
    faker_table_field_options::FakerTableFieldOptions, faker_table_fields::FakerTableFields,
    faker_table_overview::FakerTableOverview, faker_table_template::FakerTableTemplate,
    feature_ref::FeatureRef, feature_request::FeatureRequest,
    federation_peer_call_log::FederationPeerCallLog, field::Field, field_kind::FieldKind,
    file_channel_summary::FileChannelSummary,
    file_code_access_ask_request::FileCodeAccessAskRequest, file_column::FileColumn,
    file_content::FileContent, file_diff::FileDiff, file_import_result::FileImportResult,
    file_mount_input::FileMountInput, file_mount_response::FileMountResponse,
    file_mount_source_input::FileMountSourceInput,
    file_mount_source_input_inline_variant::FileMountSourceInputInlineVariant,
    file_mount_source_input_secret_manager_variant::FileMountSourceInputSecretManagerVariant,
    file_mount_source_response::FileMountSourceResponse,
    file_mount_source_response_inline_variant::FileMountSourceResponseInlineVariant,
    file_mount_source_response_secret_manager_variant::FileMountSourceResponseSecretManagerVariant,
    file_preview::FilePreview, file_sorter_destination_config::FileSorterDestinationConfig,
    file_sorter_routing_config::FileSorterRoutingConfig,
    file_sorter_source_config::FileSorterSourceConfig,
    file_sorter_source_config_data_container_variant::FileSorterSourceConfigDataContainerVariant,
    file_sorter_source_config_external_s3_variant::FileSorterSourceConfigExternalS3Variant,
    file_sorter_source_config_harbor_bucket_variant::FileSorterSourceConfigHarborBucketVariant,
    file_summary::FileSummary, final_backup_view::FinalBackupView, finding::Finding,
    finding_box::FindingBox, finding_filter::FindingFilter, fix_target::FixTarget,
    fixable_counts::FixableCounts, flink_artifact_response::FlinkArtifactResponse,
    flink_artifacts_page::FlinkArtifactsPage, flink_autoscaler_dto::FlinkAutoscalerDto,
    flink_checkpoint_counts_dto::FlinkCheckpointCountsDto,
    flink_checkpoint_dto::FlinkCheckpointDto, flink_checkpoints_response::FlinkCheckpointsResponse,
    flink_component::FlinkComponent, flink_deployment_action::FlinkDeploymentAction,
    flink_deployment_action_request::FlinkDeploymentActionRequest,
    flink_deployment_mode_dto::FlinkDeploymentModeDto,
    flink_deployment_spec_dto::FlinkDeploymentSpecDto,
    flink_hf_deployment_response::FlinkHfDeploymentResponse,
    flink_hf_deployments_page::FlinkHfDeploymentsPage,
    flink_hf_savepoint_response::FlinkHfSavepointResponse,
    flink_hf_savepoints_page::FlinkHfSavepointsPage,
    flink_iceberg_catalog_dto::FlinkIcebergCatalogDto, flink_jar_dto::FlinkJarDto,
    flink_job_dto::FlinkJobDto, flink_job_graph::FlinkJobGraph,
    flink_job_graph_edge::FlinkJobGraphEdge, flink_job_graph_vertex::FlinkJobGraphVertex,
    flink_job_response::FlinkJobResponse, flink_job_tasks_dto::FlinkJobTasksDto,
    flink_kafka_client_dto::FlinkKafkaClientDto, flink_postgres_dto::FlinkPostgresDto,
    flink_resources_dto::FlinkResourcesDto, flink_savepoint_format_dto::FlinkSavepointFormatDto,
    flink_savepoint_policy_dto::FlinkSavepointPolicyDto,
    flink_savepoint_trigger_dto::FlinkSavepointTriggerDto,
    flink_sql_catalogs_response::FlinkSqlCatalogsResponse, flink_sql_column_dto::FlinkSqlColumnDto,
    flink_sql_dto::FlinkSqlDto, flink_sql_results_response::FlinkSqlResultsResponse,
    flink_task_manager_dto::FlinkTaskManagerDto, flink_upgrade_mode_dto::FlinkUpgradeModeDto,
    flow_direction::FlowDirection, flow_verdict::FlowVerdict,
    follow_up_log_investigation_request::FollowUpLogInvestigationRequest, font_option::FontOption,
    foreign_airflow_connection_response::ForeignAirflowConnectionResponse,
    foreign_airflow_connections_response::ForeignAirflowConnectionsResponse,
    foreign_connection_reachability::ForeignConnectionReachability, forge_access::ForgeAccess,
    forge_access_request::ForgeAccessRequest, forge_alignment_response::ForgeAlignmentResponse,
    forgejo_repo_entry::ForgejoRepoEntry, forgejo_runner_response::ForgejoRunnerResponse,
    forgejo_runner_status_response::ForgejoRunnerStatusResponse,
    fork_code_session_request::ForkCodeSessionRequest, functional_spec::FunctionalSpec,
    g_drive_extraction_config::GDriveExtractionConfig,
    g_drive_extraction_type::GDriveExtractionType, g_drive_source_config::GDriveSourceConfig,
    gate_approver::GateApprover, gate_item::GateItem, gc_status_response::GcStatusResponse,
    generate_ontology_request::GenerateOntologyRequest, generate_plan_request::GeneratePlanRequest,
    generated_file::GeneratedFile, get_console_config_response::GetConsoleConfigResponse,
    get_faker_field_types_response::GetFakerFieldTypesResponse,
    get_faker_schema_response::GetFakerSchemaResponse,
    get_faker_table_response::GetFakerTableResponse,
    get_faker_tables_response::GetFakerTablesResponse, get_run_response::GetRunResponse,
    git_diff::GitDiff, git_file_status::GitFileStatus, git_image_source::GitImageSource,
    git_provider::GitProvider, git_ref::GitRef, git_ref_branch_variant::GitRefBranchVariant,
    git_ref_tag_variant::GitRefTagVariant, git_repo_status::GitRepoStatus,
    github_connection_credential_dto::GithubConnectionCredentialDto,
    github_connection_credential_dto_github_app_variant::GithubConnectionCredentialDtoGithubAppVariant,
    github_connection_credential_dto_pat_variant::GithubConnectionCredentialDtoPatVariant,
    github_connection_response::GithubConnectionResponse,
    github_connection_target::GithubConnectionTarget,
    github_connection_target_kind::GithubConnectionTargetKind,
    github_runner_pool_egress_flows_response::GithubRunnerPoolEgressFlowsResponse,
    github_runner_response::GithubRunnerResponse, github_runner_scope::GithubRunnerScope,
    github_runner_scope_org_variant::GithubRunnerScopeOrgVariant,
    github_runner_scope_repo_variant::GithubRunnerScopeRepoVariant,
    github_runner_status_response::GithubRunnerStatusResponse,
    gpu_availability_response::GpuAvailabilityResponse, gpu_consumer_view::GpuConsumerView,
    gpu_fleet_summary::GpuFleetSummary, gpu_node_view::GpuNodeView,
    gpu_resources_response::GpuResourcesResponse, grant::Grant, group::Group,
    group_member::GroupMember, group_ref::GroupRef, group_view::GroupView, harbor::Harbor,
    harbor_budget_cell::HarborBudgetCell, harbor_budget_response::HarborBudgetResponse,
    harbor_budget_view::HarborBudgetView, harbor_budgets_response::HarborBudgetsResponse,
    harbor_egress_entry_dto::HarborEgressEntryDto, harbor_egress_response::HarborEgressResponse,
    harbor_network_isolation_response::HarborNetworkIsolationResponse,
    harbor_posture::HarborPosture, harbor_ref::HarborRef,
    harbor_storage_binding_view::HarborStorageBindingView,
    harbor_storage_budget::HarborStorageBudget, health_thresholds::HealthThresholds,
    helm_conversion_branch_pushed_log::HelmConversionBranchPushedLog,
    helm_conversion_delivery_attempted_log::HelmConversionDeliveryAttemptedLog,
    helm_conversion_delivery_failed_log::HelmConversionDeliveryFailedLog,
    helm_conversion_delivery_outcome::HelmConversionDeliveryOutcome,
    helm_conversion_delivery_response::HelmConversionDeliveryResponse,
    helm_conversion_engine::HelmConversionEngine,
    helm_conversion_inference_key_kind::HelmConversionInferenceKeyKind,
    helm_conversion_ledger_entry::HelmConversionLedgerEntry,
    helm_conversion_ledger_response::HelmConversionLedgerResponse,
    helm_conversion_ledger_secret::HelmConversionLedgerSecret,
    helm_conversion_masked_value::HelmConversionMaskedValue,
    helm_conversion_object_ref::HelmConversionObjectRef,
    helm_conversion_pull_request_opened_log::HelmConversionPullRequestOpenedLog,
    helm_conversion_pull_requests_consent_log::HelmConversionPullRequestsConsentLog,
    helm_conversion_pull_requests_request::HelmConversionPullRequestsRequest,
    helm_conversion_render_response::HelmConversionRenderResponse,
    helm_conversion_repository_deleted_log::HelmConversionRepositoryDeletedLog,
    helm_conversion_repository_registered_log::HelmConversionRepositoryRegisteredLog,
    helm_conversion_repository_response::HelmConversionRepositoryResponse,
    helm_conversion_run_cancelled_log::HelmConversionRunCancelledLog,
    helm_conversion_run_failure_reason::HelmConversionRunFailureReason,
    helm_conversion_run_file_response::HelmConversionRunFileResponse,
    helm_conversion_run_response::HelmConversionRunResponse,
    helm_conversion_run_started_log::HelmConversionRunStartedLog,
    helm_conversion_run_state::HelmConversionRunState,
    helm_conversion_settings_response::HelmConversionSettingsResponse,
    helm_conversion_settings_updated_log::HelmConversionSettingsUpdatedLog,
    helm_conversion_usage_response::HelmConversionUsageResponse,
    helm_conversion_validation_error::HelmConversionValidationError,
    helm_conversion_validation_errors::HelmConversionValidationErrors,
    hf_bucket_detail::HfBucketDetail, hf_bucket_view::HfBucketView, hf_collumn::HfCollumn,
    hf_data_type::HfDataType, hf_key_value_cache_crd_spec_response::HfKeyValueCacheCrdSpecResponse,
    hf_key_value_cache_response::HfKeyValueCacheResponse,
    hf_rabbit_mq_crd_spec_response::HfRabbitMqCrdSpecResponse,
    hf_rabbit_mq_response::HfRabbitMqResponse, hf_table::HfTable,
    hf_volume_attachment_state::HfVolumeAttachmentState, hf_volume_phase::HfVolumePhase,
    histogram_bucket_dto::HistogramBucketDto, holders_summary::HoldersSummary, home::Home,
    hook::Hook, iceberg_column_definition::IcebergColumnDefinition,
    iceberg_connector_data_container::IcebergConnectorDataContainer,
    iceberg_health_report::IcebergHealthReport, iceberg_health_scan::IcebergHealthScan,
    iceberg_health_summary::IcebergHealthSummary, iceberg_optimize_config::IcebergOptimizeConfig,
    iceberg_optimize_run::IcebergOptimizeRun, iceberg_optimize_runs_page::IcebergOptimizeRunsPage,
    iceberg_optimize_summary::IcebergOptimizeSummary,
    iceberg_schema_metadata::IcebergSchemaMetadata, iceberg_table_health::IcebergTableHealth,
    iceberg_table_metadata::IcebergTableMetadata,
    iceberg_table_response_data::IcebergTableResponseData,
    identity_login_endpoint::IdentityLoginEndpoint,
    identity_login_endpoint_kind::IdentityLoginEndpointKind,
    identity_login_info::IdentityLoginInfo, identity_login_level::IdentityLoginLevel,
    identity_login_unavailable_reason::IdentityLoginUnavailableReason,
    identity_provider::IdentityProvider, identity_provider_kind::IdentityProviderKind,
    identity_provider_list::IdentityProviderList, identity_role_state::IdentityRoleState,
    image_posture::ImagePosture, image_ref::ImageRef, image_scan::ImageScan,
    image_scan_detail::ImageScanDetail, image_source::ImageSource,
    image_source_error::ImageSourceError, image_source_status::ImageSourceStatus,
    image_source_syncs_page::ImageSourceSyncsPage, imap_transport_config::ImapTransportConfig,
    impact_key::ImpactKey, impact_scope::ImpactScope,
    import_api_extra_filter::ImportApiExtraFilter, import_column_type::ImportColumnType,
    import_file_format::ImportFileFormat, import_saml_metadata_request::ImportSamlMetadataRequest,
    import_style::ImportStyle, imported_column::ImportedColumn, in_use_version::InUseVersion,
    inbound_email_destination_config::InboundEmailDestinationConfig,
    inbound_email_destination_config_data_container_variant::InboundEmailDestinationConfigDataContainerVariant,
    inbound_email_destination_config_external_s3_variant::InboundEmailDestinationConfigExternalS3Variant,
    inbound_email_destination_config_harbor_bucket_variant::InboundEmailDestinationConfigHarborBucketVariant,
    inbound_email_extraction_config::InboundEmailExtractionConfig,
    inbound_email_security_config::InboundEmailSecurityConfig,
    inbound_email_source_config::InboundEmailSourceConfig,
    inbound_email_source_config_imap_variant::InboundEmailSourceConfigImapVariant, inbox::Inbox,
    inbox_approval::InboxApproval, inbox_change::InboxChange, inbox_item::InboxItem,
    inbox_kind::InboxKind, inbox_unread::InboxUnread, incomplete_image::IncompleteImage,
    incomplete_reason::IncompleteReason, inference_provider::InferenceProvider,
    inference_rule_source::InferenceRuleSource, inference_rule_view::InferenceRuleView,
    inference_rules_view::InferenceRulesView, infra_spec::InfraSpec,
    init_container_input::InitContainerInput, init_container_response::InitContainerResponse,
    install_media::InstallMedia, instance_page::InstancePage, instance_usage_dto::InstanceUsageDto,
    instantiate_alert_rule_template_body::InstantiateAlertRuleTemplateBody,
    instruct_request::InstructRequest, instruct_scope::InstructScope,
    instruct_target::InstructTarget, instruction_build::InstructionBuild,
    instruction_choice::InstructionChoice, instruction_entry::InstructionEntry,
    instruction_file::InstructionFile, instruction_file_status::InstructionFileStatus,
    instruction_kind::InstructionKind, instruction_outcome::InstructionOutcome,
    instruction_refusal::InstructionRefusal, instruction_result::InstructionResult,
    instruction_row_state::InstructionRowState, instruction_run::InstructionRun,
    instruction_state::InstructionState, instruction_view::InstructionView,
    intake_format::IntakeFormat, interface::Interface,
    internet_exposure_state::InternetExposureState,
    invalidated_approval_view::InvalidatedApprovalView, invalidation_reason::InvalidationReason,
    invariant_finding::InvariantFinding, invariant_id::InvariantId,
    invariant_result::InvariantResult, invariant_status::InvariantStatus,
    inventory_counts::InventoryCounts, inventory_filter::InventoryFilter,
    inventory_kind::InventoryKind, inventory_status::InventoryStatus,
    investigation_confidence::InvestigationConfidence,
    investigation_resource_kind::InvestigationResourceKind,
    investigation_subject::InvestigationSubject,
    investigation_subject_container_app_variant::InvestigationSubjectContainerAppVariant,
    investigation_subject_managed_postgresql_variant::InvestigationSubjectManagedPostgresqlVariant,
    investigation_subject_organization_variant::InvestigationSubjectOrganizationVariant,
    investigation_subject_view::InvestigationSubjectView, invitation::Invitation,
    invitation_access_request::InvitationAccessRequest,
    invitation_access_summary::InvitationAccessSummary,
    invitation_access_view::InvitationAccessView, invitation_create::InvitationCreate,
    invitation_delivery::InvitationDelivery, invitation_email_status::InvitationEmailStatus,
    invitation_environment_ref::InvitationEnvironmentRef,
    invitation_identity_provider::InvitationIdentityProvider, invitation_kind::InvitationKind,
    invitation_link::InvitationLink, invitation_preview::InvitationPreview,
    invitation_role_assignment::InvitationRoleAssignment, invitation_scope::InvitationScope,
    invitation_scope_environments_variant::InvitationScopeEnvironmentsVariant,
    invitation_scope_organization_variant::InvitationScopeOrganizationVariant,
    issue_s3_key_request::IssueS3KeyRequest, issue_scoped_s3_key_request::IssueScopedS3KeyRequest,
    issue_temporary_password_request::IssueTemporaryPasswordRequest,
    issued_invitation::IssuedInvitation, issued_s3_key::IssuedS3Key,
    issued_scoped_s3_key::IssuedScopedS3Key, item_counts::ItemCounts, item_delta::ItemDelta,
    item_edit::ItemEdit, item_kind::ItemKind, item_origin::ItemOrigin, item_record::ItemRecord,
    item_status::ItemStatus, item_step::ItemStep, item_test_state::ItemTestState, journey::Journey,
    journey_step::JourneyStep, journey_step_ref::JourneyStepRef,
    kafka_authorization_mode_dto::KafkaAuthorizationModeDto, kafka_broker_node::KafkaBrokerNode,
    kafka_broker_overview::KafkaBrokerOverview, kafka_broker_reachability::KafkaBrokerReachability,
    kafka_client_connection_info::KafkaClientConnectionInfo,
    kafka_client_quotas_dto::KafkaClientQuotasDto, kafka_client_role_dto::KafkaClientRoleDto,
    kafka_cluster_ca_response::KafkaClusterCaResponse, kafka_config_entry::KafkaConfigEntry,
    kafka_consumer_group::KafkaConsumerGroup,
    kafka_consumer_group_assignment::KafkaConsumerGroupAssignment,
    kafka_consumer_group_detail::KafkaConsumerGroupDetail,
    kafka_consumer_group_member::KafkaConsumerGroupMember,
    kafka_consumer_group_offset::KafkaConsumerGroupOffset,
    kafka_consumer_group_offset_change::KafkaConsumerGroupOffsetChange,
    kafka_consumer_group_summary::KafkaConsumerGroupSummary,
    kafka_consumer_groups_page::KafkaConsumerGroupsPage,
    kafka_data_plane_audit_log::KafkaDataPlaneAuditLog, kafka_decode_mode::KafkaDecodeMode,
    kafka_external_access_dto::KafkaExternalAccessDto,
    kafka_external_access_mode_dto::KafkaExternalAccessModeDto,
    kafka_external_listener_dto::KafkaExternalListenerDto, kafka_grant_dto::KafkaGrantDto,
    kafka_groups_reachability::KafkaGroupsReachability, kafka_header::KafkaHeader,
    kafka_header_input::KafkaHeaderInput, kafka_hf_access_response::KafkaHfAccessResponse,
    kafka_hf_accesses_page::KafkaHfAccessesPage, kafka_hf_client_response::KafkaHfClientResponse,
    kafka_hf_client_secret_response::KafkaHfClientSecretResponse,
    kafka_hf_clients_page::KafkaHfClientsPage, kafka_hf_phase::KafkaHfPhase,
    kafka_hf_replication_phase::KafkaHfReplicationPhase,
    kafka_hf_replication_response::KafkaHfReplicationResponse,
    kafka_hf_replications_page::KafkaHfReplicationsPage,
    kafka_hf_service_response::KafkaHfServiceResponse, kafka_hf_services_page::KafkaHfServicesPage,
    kafka_hf_topic_response::KafkaHfTopicResponse, kafka_lag_trigger::KafkaLagTrigger,
    kafka_live_topic::KafkaLiveTopic, kafka_live_topics_page::KafkaLiveTopicsPage,
    kafka_managed_topic_ref::KafkaManagedTopicRef, kafka_message::KafkaMessage,
    kafka_messages_page::KafkaMessagesPage, kafka_metadata::KafkaMetadata,
    kafka_node_pool_migration_response::KafkaNodePoolMigrationResponse,
    kafka_offset_reset_topic::KafkaOffsetResetTopic, kafka_offset_target::KafkaOffsetTarget,
    kafka_offset_target_kind::KafkaOffsetTargetKind, kafka_operation_dto::KafkaOperationDto,
    kafka_pattern_type_dto::KafkaPatternTypeDto, kafka_payload::KafkaPayload,
    kafka_payload_encoding::KafkaPayloadEncoding, kafka_read_from::KafkaReadFrom,
    kafka_rebalance_proposal_response::KafkaRebalanceProposalResponse,
    kafka_rebalance_response::KafkaRebalanceResponse,
    kafka_registry_access_dto::KafkaRegistryAccessDto,
    kafka_resource_type_dto::KafkaResourceTypeDto,
    kafka_schema_compatibility_check_response::KafkaSchemaCompatibilityCheckResponse,
    kafka_schema_compatibility_level::KafkaSchemaCompatibilityLevel,
    kafka_schema_compatibility_response::KafkaSchemaCompatibilityResponse,
    kafka_schema_reference::KafkaSchemaReference, kafka_schema_response::KafkaSchemaResponse,
    kafka_schema_subject_ref::KafkaSchemaSubjectRef,
    kafka_schema_subjects_response::KafkaSchemaSubjectsResponse,
    kafka_schema_type::KafkaSchemaType,
    kafka_schema_versions_response::KafkaSchemaVersionsResponse,
    kafka_size_preset_dto::KafkaSizePresetDto, kafka_timestamp_type::KafkaTimestampType,
    kafka_topic_configs_response::KafkaTopicConfigsResponse, kafka_topic_drift::KafkaTopicDrift,
    kafka_topic_info::KafkaTopicInfo, kafka_topic_schemas_response::KafkaTopicSchemasResponse,
    kafka_value_encoding::KafkaValueEncoding, keep_describe_request::KeepDescribeRequest,
    keep_proposal_request::KeepProposalRequest, kept_edit::KeptEdit, kind_count::KindCount,
    kpi_threshold::KpiThreshold, label::Label, label_type_dynamic_variant::LabelTypeDynamicVariant,
    label_type_static_variant::LabelTypeStaticVariant,
    launch_nextflow_run_request_body::LaunchNextflowRunRequestBody, layer::Layer,
    level_item_dto::LevelItemDto, lifecycle_expiration_input::LifecycleExpirationInput,
    lifecycle_filter_input::LifecycleFilterInput, lifecycle_rule_audit::LifecycleRuleAudit,
    lifecycle_rule_input::LifecycleRuleInput,
    lifecycle_rule_status_input::LifecycleRuleStatusInput,
    lifecycle_transition_input::LifecycleTransitionInput,
    lift_agent_verdict_body::LiftAgentVerdictBody, limit_source::LimitSource, line::Line,
    link_forgejo_credential_request::LinkForgejoCredentialRequest,
    link_forgejo_credential_response::LinkForgejoCredentialResponse, link_kind::LinkKind,
    link_port::LinkPort, link_type::LinkType, list_audit_log_item::ListAuditLogItem,
    list_changelogs_response::ListChangelogsResponse,
    list_connectors_response::ListConnectorsResponse,
    list_context_providers_response::ListContextProvidersResponse,
    list_contextual_restrictions_response::ListContextualRestrictionsResponse,
    list_external_networks_response::ListExternalNetworksResponse,
    list_my_virtual_desktops_response::ListMyVirtualDesktopsResponse,
    list_quota_profiles_response::ListQuotaProfilesResponse,
    list_roles_response_data::ListRolesResponseData, list_runs_response::ListRunsResponse,
    list_secrets_response::ListSecretsResponse,
    list_security_decisions_response::ListSecurityDecisionsResponse,
    list_service_accounts_response_data::ListServiceAccountsResponseData,
    list_table_classifications_response::ListTableClassificationsResponse,
    list_user_attributes_response::ListUserAttributesResponse, live_audit_log::LiveAuditLog,
    llm_async_counts::LlmAsyncCounts, llm_async_file_list::LlmAsyncFileList,
    llm_async_file_purpose::LlmAsyncFilePurpose, llm_async_file_state::LlmAsyncFileState,
    llm_async_file_view::LlmAsyncFileView, llm_async_job_kind::LlmAsyncJobKind,
    llm_async_job_list::LlmAsyncJobList, llm_async_job_state::LlmAsyncJobState,
    llm_async_job_view::LlmAsyncJobView, llm_async_limits::LlmAsyncLimits,
    llm_async_retention_source::LlmAsyncRetentionSource,
    llm_async_retention_view::LlmAsyncRetentionView, llm_async_run_window::LlmAsyncRunWindow,
    llm_async_usage_view::LlmAsyncUsageView, llm_key_limit::LlmKeyLimit,
    llm_key_limit_budget_variant::LlmKeyLimitBudgetVariant,
    llm_key_limit_rate_variant::LlmKeyLimitRateVariant, llm_key_limit_request::LlmKeyLimitRequest,
    load_cell::LoadCell, local_check::LocalCheck, log_entry_dto::LogEntryDto,
    log_investigation_action::LogInvestigationAction,
    log_investigation_event::LogInvestigationEvent,
    log_investigation_event_masked_total_variant::LogInvestigationEventMaskedTotalVariant,
    log_investigation_event_reconnect_variant::LogInvestigationEventReconnectVariant,
    log_investigation_event_result_variant::LogInvestigationEventResultVariant,
    log_investigation_event_run_status_variant::LogInvestigationEventRunStatusVariant,
    log_investigation_event_step_finished_variant::LogInvestigationEventStepFinishedVariant,
    log_investigation_event_step_started_variant::LogInvestigationEventStepStartedVariant,
    log_investigation_event_user_message_variant::LogInvestigationEventUserMessageVariant,
    log_investigation_feedback_request::LogInvestigationFeedbackRequest,
    log_investigation_log::LogInvestigationLog,
    log_investigation_response::LogInvestigationResponse,
    log_investigation_result::LogInvestigationResult,
    log_investigation_result_found_variant::LogInvestigationResultFoundVariant,
    log_investigation_result_inconclusive_variant::LogInvestigationResultInconclusiveVariant,
    log_investigation_summary::LogInvestigationSummary, log_level::LogLevel,
    log_section::LogSection, log_source_dto::LogSourceDto, log_stream::LogStream,
    log_view::LogView, logo_media_type::LogoMediaType, logs_include::LogsInclude,
    logs_parts_dto::LogsPartsDto, managed_mail_config_response::ManagedMailConfigResponse,
    managed_postgresql_backup_crd_response::ManagedPostgresqlBackupCrdResponse,
    managed_postgresql_backup_response::ManagedPostgresqlBackupResponse,
    managed_postgresql_backup_sort::ManagedPostgresqlBackupSort,
    managed_postgresql_backups_page::ManagedPostgresqlBackupsPage,
    managed_postgresql_crd_spec_response::ManagedPostgresqlCrdSpecResponse,
    managed_postgresql_extensions_response::ManagedPostgresqlExtensionsResponse,
    managed_postgresql_identity_login_log::ManagedPostgresqlIdentityLoginLog,
    managed_postgresql_identity_role_password_cleared_log::ManagedPostgresqlIdentityRolePasswordClearedLog,
    managed_postgresql_import_compression::ManagedPostgresqlImportCompression,
    managed_postgresql_import_condition::ManagedPostgresqlImportCondition,
    managed_postgresql_import_container_logs::ManagedPostgresqlImportContainerLogs,
    managed_postgresql_import_crd_response::ManagedPostgresqlImportCrdResponse,
    managed_postgresql_import_created_log::ManagedPostgresqlImportCreatedLog,
    managed_postgresql_import_format::ManagedPostgresqlImportFormat,
    managed_postgresql_import_logs_response::ManagedPostgresqlImportLogsResponse,
    managed_postgresql_import_phase::ManagedPostgresqlImportPhase,
    managed_postgresql_import_response::ManagedPostgresqlImportResponse,
    managed_postgresql_import_sort::ManagedPostgresqlImportSort,
    managed_postgresql_import_upload::ManagedPostgresqlImportUpload,
    managed_postgresql_import_upload_multipart_variant::ManagedPostgresqlImportUploadMultipartVariant,
    managed_postgresql_import_upload_simple_variant::ManagedPostgresqlImportUploadSimpleVariant,
    managed_postgresql_imports_page::ManagedPostgresqlImportsPage,
    managed_postgresql_response::ManagedPostgresqlResponse,
    managed_postgresql_temporary_password_log::ManagedPostgresqlTemporaryPasswordLog,
    managed_postgresql_user_crd_spec_response::ManagedPostgresqlUserCrdSpecResponse,
    managed_postgresql_user_response::ManagedPostgresqlUserResponse,
    manifest_outcome::ManifestOutcome, manifest_result::ManifestResult,
    manifests_applied_log::ManifestsAppliedLog, map_badge::MapBadge, mapped_token::MappedToken,
    masked_count::MaskedCount, matched_finding::MatchedFinding, matching_tag::MatchingTag,
    matrix_auto_join_dto::MatrixAutoJoinDto, matrix_bot_body::MatrixBotBody,
    matrix_bot_dto::MatrixBotDto, matrix_bot_phase::MatrixBotPhase,
    matrix_bot_preset::MatrixBotPreset,
    matrix_bot_relogin_requested_log::MatrixBotReloginRequestedLog,
    matrix_bot_room_dto::MatrixBotRoomDto, matrix_bot_room_state::MatrixBotRoomState,
    matrix_bot_status_dto::MatrixBotStatusDto, matrix_channel_body::MatrixChannelBody,
    matrix_channel_dto::MatrixChannelDto, matrix_preset_dto::MatrixPresetDto,
    matrix_unencrypted_rooms_dto::MatrixUnencryptedRoomsDto, mcp_call_counts::McpCallCounts,
    mcp_call_reason::McpCallReason, mcp_call_state::McpCallState, mcp_caller::McpCaller,
    mcp_caller_kind::McpCallerKind, mcp_caller_usage::McpCallerUsage,
    mcp_certification_state::McpCertificationState, mcp_certification_view::McpCertificationView,
    mcp_credential_mode::McpCredentialMode, mcp_credential_state::McpCredentialState,
    mcp_effective_limits::McpEffectiveLimits, mcp_gateway_call_log::McpGatewayCallLog,
    mcp_limits::McpLimits, mcp_offered_server::McpOfferedServer, mcp_offered_tool::McpOfferedTool,
    mcp_operation::McpOperation, mcp_server_action::McpServerAction,
    mcp_server_call::McpServerCall, mcp_server_calls_view::McpServerCallsView,
    mcp_server_change_outcome::McpServerChangeOutcome, mcp_server_changed_log::McpServerChangedLog,
    mcp_server_choices::McpServerChoices, mcp_server_credential_view::McpServerCredentialView,
    mcp_server_detail::McpServerDetail, mcp_server_state::McpServerState,
    mcp_server_summary::McpServerSummary, mcp_server_tool::McpServerTool,
    mcp_server_usage::McpServerUsage, mcp_servers_view::McpServersView,
    mcp_tool_call_log::McpToolCallLog, mcp_tool_call_outcome::McpToolCallOutcome,
    mcp_tool_effect::McpToolEffect, mcp_tool_usage::McpToolUsage,
    mcp_usage_coverage::McpUsageCoverage, mcp_usage_freshness::McpUsageFreshness,
    mcp_usage_point::McpUsagePoint, mcp_usage_view::McpUsageView, medallion_tier::MedallionTier,
    member_add::MemberAdd, member_role_binding::MemberRoleBinding,
    member_role_group::MemberRoleGroup, member_role_scope::MemberRoleScope,
    member_role_scope_environment_variant::MemberRoleScopeEnvironmentVariant,
    member_role_scope_organization_variant::MemberRoleScopeOrganizationVariant,
    member_role_scope_other_variant::MemberRoleScopeOtherVariant, member_roles::MemberRoles,
    message_attachment::MessageAttachment, message_author_kind::MessageAuthorKind,
    message_part::MessagePart,
    message_part_command_report_variant::MessagePartCommandReportVariant,
    message_part_file_variant::MessagePartFileVariant,
    message_part_patch_variant::MessagePartPatchVariant,
    message_part_reasoning_variant::MessagePartReasoningVariant,
    message_part_subagent_report_variant::MessagePartSubagentReportVariant,
    message_part_text_variant::MessagePartTextVariant,
    message_part_tool_variant::MessagePartToolVariant, message_retry::MessageRetry,
    message_role::MessageRole, metadata_storage_config::MetadataStorageConfig,
    metric_panel_dto::MetricPanelDto, metric_point_dto::MetricPointDto,
    metric_series_dto::MetricSeriesDto, metrics_range::MetricsRange, mfa_mode::MfaMode,
    mfa_spec::MfaSpec, migration_file::MigrationFile, mirror_body::MirrorBody,
    mirror_image_body::MirrorImageBody, mirror_run_response::MirrorRunResponse,
    mirror_state_response::MirrorStateResponse, model_catalog_response::ModelCatalogResponse,
    model_catalog_sort::ModelCatalogSort, model_check::ModelCheck,
    model_check_status::ModelCheckStatus, model_config::ModelConfig, model_fact::ModelFact,
    model_option::ModelOption, model_owner::ModelOwner, model_protocol::ModelProtocol,
    model_resources::ModelResources, model_runtime::ModelRuntime,
    model_service_class::ModelServiceClass, model_serving_phase::ModelServingPhase,
    model_serving_response::ModelServingResponse, model_site_view::ModelSiteView,
    model_sites_response::ModelSitesResponse, model_type::ModelType, model_usage::ModelUsage,
    model_usage_time_point::ModelUsageTimePoint,
    move_workstation_path_request::MoveWorkstationPathRequest,
    multipart_part_url::MultipartPartUrl, narrow_access_request_body::NarrowAccessRequestBody,
    need::Need, needed_approval::NeededApproval, needs_choice::NeedsChoice,
    network_condition::NetworkCondition, network_direction::NetworkDirection,
    network_edge::NetworkEdge, network_edge_audit_log::NetworkEdgeAuditLog,
    network_isolation_view::NetworkIsolationView, network_map_response::NetworkMapResponse,
    network_node::NetworkNode, network_node_kind::NetworkNodeKind,
    network_protocol::NetworkProtocol, network_verdict::NetworkVerdict,
    new_owner_team::NewOwnerTeam, next_action::NextAction,
    next_action_keep_digging_variant::NextActionKeepDiggingVariant,
    next_action_widen_window_variant::NextActionWidenWindowVariant, next_step::NextStep,
    next_version::NextVersion, nextflow_crd_response::NextflowCrdResponse,
    nextflow_crd_status_response::NextflowCrdStatusResponse,
    nextflow_defaults_response::NextflowDefaultsResponse,
    nextflow_egress_request::NextflowEgressRequest, nextflow_head_request::NextflowHeadRequest,
    nextflow_pod_role::NextflowPodRole, nextflow_response::NextflowResponse,
    nextflow_run_counts_response::NextflowRunCountsResponse,
    nextflow_run_detail_response::NextflowRunDetailResponse,
    nextflow_run_response::NextflowRunResponse,
    nextflow_run_task_response::NextflowRunTaskResponse,
    nextflow_scm_platform::NextflowScmPlatform, nextflow_scm_request::NextflowScmRequest,
    nextflow_storage_request::NextflowStorageRequest,
    nextflow_task_quota_request::NextflowTaskQuotaRequest, node::Node, node_kind::NodeKind,
    node_seed::NodeSeed, node_tier::NodeTier,
    noncurrent_version_expiration_input::NoncurrentVersionExpirationInput,
    noncurrent_version_transition_input::NoncurrentVersionTransitionInput,
    normalized_message::NormalizedMessage, not_scanned_image::NotScannedImage,
    not_scanned_reason::NotScannedReason, note_source::NoteSource,
    notification_channel_dto::NotificationChannelDto, noul_criteria::NoulCriteria,
    object_delete_failure::ObjectDeleteFailure, object_instance::ObjectInstance,
    object_lock_input::ObjectLockInput, object_lock_mode_input::ObjectLockModeInput,
    object_storage_owner_key_revealed_log::ObjectStorageOwnerKeyRevealedLog,
    object_storage_replicated_log::ObjectStorageReplicatedLog,
    object_storage_usage_collected_log::ObjectStorageUsageCollectedLog, object_type::ObjectType,
    object_type_with_properties::ObjectTypeWithProperties, observation::Observation,
    observation_state::ObservationState, observed_flow::ObservedFlow,
    observed_flows::ObservedFlows, oci_registry_auth::OciRegistryAuth,
    oci_registry_config_value::OciRegistryConfigValue, ocr_provider_config::OcrProviderConfig,
    ocr_provider_config_local_variant::OcrProviderConfigLocalVariant,
    ocr_provider_config_mistral_variant::OcrProviderConfigMistralVariant,
    off_peak_mode::OffPeakMode, off_peak_state::OffPeakState, off_peak_window::OffPeakWindow,
    offered_model_view::OfferedModelView, oidc_client_kind::OidcClientKind,
    ontology_proposal::OntologyProposal, opa_decision_log::OpaDecisionLog,
    open_data_catalog_response::OpenDataCatalogResponse,
    open_data_column_response::OpenDataColumnResponse,
    open_data_dataset_response::OpenDataDatasetResponse,
    open_data_source_config::OpenDataSourceConfig,
    open_flink_sql_session_response::OpenFlinkSqlSessionResponse,
    open_request_ref_view::OpenRequestRefView,
    open_virtual_desktop_bluewarp_session_body::OpenVirtualDesktopBluewarpSessionBody,
    open_virtual_desktop_bluewarp_session_response::OpenVirtualDesktopBluewarpSessionResponse,
    opt_out_of_desktop_channels_body::OptOutOfDesktopChannelsBody,
    option_availability::OptionAvailability, org::Org, org_ai_usage_group_by::OrgAiUsageGroupBy,
    org_cve_policy_view::OrgCvePolicyView, org_feature::OrgFeature,
    org_feature_state::OrgFeatureState, org_features_response::OrgFeaturesResponse,
    org_home_response::OrgHomeResponse, org_posture::OrgPosture, org_ref::OrgRef,
    org_rescan_request_body::OrgRescanRequestBody, org_resources_response::OrgResourcesResponse,
    org_security_policies_response::OrgSecurityPoliciesResponse,
    org_security_policy_state::OrgSecurityPolicyState,
    org_security_settings_response::OrgSecuritySettingsResponse, org_storage_view::OrgStorageView,
    org_tag::OrgTag, org_tags_response::OrgTagsResponse,
    org_user_attributes_response::OrgUserAttributesResponse,
    org_workload_scan_settings_response::OrgWorkloadScanSettingsResponse,
    organization_connection::OrganizationConnection,
    organization_connection_spec::OrganizationConnectionSpec,
    organization_create::OrganizationCreate, organization_domain::OrganizationDomain,
    organization_egress_entry_dto::OrganizationEgressEntryDto,
    organization_egress_response::OrganizationEgressResponse,
    organization_invitation::OrganizationInvitation, organization_policies::OrganizationPolicies,
    organization_policy::OrganizationPolicy,
    organization_quota_response::OrganizationQuotaResponse,
    organization_workload_view::OrganizationWorkloadView, organizations_spec::OrganizationsSpec,
    origin_source::OriginSource, outcome::Outcome, own_usage_cell::OwnUsageCell,
    page_customer_organization::PageCustomerOrganization,
    page_customer_organization_items_item::PageCustomerOrganizationItemsItem,
    page_member::PageMember, page_member_items_item::PageMemberItemsItem,
    page_pool_user::PagePoolUser, page_pool_user_items_item::PagePoolUserItemsItem,
    page_render::PageRender, panel_kind::PanelKind, part_decl::PartDecl, part_kind::PartKind,
    part_status::PartStatus, part_view::PartView, partition_input::PartitionInput,
    password_policy_spec::PasswordPolicySpec,
    patch_airflow_connection_request::PatchAirflowConnectionRequest,
    patch_airflow_crd_request_body::PatchAirflowCrdRequestBody,
    patch_app_instance_request_body::PatchAppInstanceRequestBody,
    patch_backup_target_crd_request_body::PatchBackupTargetCrdRequestBody,
    patch_compute_dock_crd_request_body::PatchComputeDockCrdRequestBody,
    patch_compute_dock_crd_response::PatchComputeDockCrdResponse,
    patch_container_app_crd_request_body::PatchContainerAppCrdRequestBody,
    patch_container_app_request_body::PatchContainerAppRequestBody,
    patch_data_dock_catalog_request::PatchDataDockCatalogRequest,
    patch_harbor_storage_binding_request::PatchHarborStorageBindingRequest,
    patch_hf_bucket_request::PatchHfBucketRequest,
    patch_hf_key_value_cache_crd_request_body::PatchHfKeyValueCacheCrdRequestBody,
    patch_hf_rabbit_mq_crd_request_body::PatchHfRabbitMqCrdRequestBody,
    patch_managed_postgresql_crd_request_body::PatchManagedPostgresqlCrdRequestBody,
    patch_managed_postgresql_user_crd_request_body::PatchManagedPostgresqlUserCrdRequestBody,
    patch_model_serving_request::PatchModelServingRequest,
    patch_nextflow_crd_request_body::PatchNextflowCrdRequestBody,
    patch_org_storage_request::PatchOrgStorageRequest,
    patch_registry_proxy_request_body::PatchRegistryProxyRequestBody,
    patch_sftp_account_request::PatchSftpAccountRequest,
    patch_sftp_settings_request::PatchSftpSettingsRequest,
    patch_virtual_machine_crd_request_body::PatchVirtualMachineCrdRequestBody,
    patch_virtual_machine_user_request_body::PatchVirtualMachineUserRequestBody,
    patch_volume_crd_request_body::PatchVolumeCrdRequestBody, pause_reason::PauseReason,
    peer_call_direction::PeerCallDirection, peer_call_report::PeerCallReport,
    peer_call_usage::PeerCallUsage, pending_permission::PendingPermission,
    pending_question::PendingQuestion, permission_action::PermissionAction,
    permission_catalog_entry::PermissionCatalogEntry, permission_key::PermissionKey,
    permission_level::PermissionLevel, permission_policy_view::PermissionPolicyView,
    permission_reply::PermissionReply, permission_reply_request::PermissionReplyRequest,
    permission_request::PermissionRequest, permission_target::PermissionTarget,
    permission_target_permission_variant::PermissionTargetPermissionVariant,
    permission_target_role_variant::PermissionTargetRoleVariant, persistence::Persistence,
    persistence_access::PersistenceAccess, persistence_input::PersistenceInput,
    persistence_response::PersistenceResponse, person_name::PersonName, person_ref::PersonRef,
    person_role::PersonRole, person_view::PersonView, pin_action::PinAction,
    pin_ledger_row::PinLedgerRow, pin_plan::PinPlan, pin_request::PinRequest,
    pinned_release::PinnedRelease, pipeline_detail_field::PipelineDetailField,
    pipeline_detail_group::PipelineDetailGroup, pipeline_detail_response::PipelineDetailResponse,
    pipeline_edit_limit::PipelineEditLimit, pipeline_edit_scope::PipelineEditScope,
    pipeline_editable_config::PipelineEditableConfig,
    pipeline_field_reference::PipelineFieldReference,
    pipeline_field_reference_bucket_variant::PipelineFieldReferenceBucketVariant,
    pipeline_field_reference_credential_variant::PipelineFieldReferenceCredentialVariant,
    pipeline_field_reference_shared_model_variant::PipelineFieldReferenceSharedModelVariant,
    pipeline_field_reference_table_variant::PipelineFieldReferenceTableVariant,
    pipeline_metadata::PipelineMetadata, pipeline_response_data::PipelineResponseData,
    pipeline_run::PipelineRun, pipeline_run_status::PipelineRunStatus, pipeline_sort::PipelineSort,
    pipeline_stats::PipelineStats, pipeline_status_filter::PipelineStatusFilter,
    pipeline_type::PipelineType, pipeline_type_count::PipelineTypeCount,
    pipelines_page::PipelinesPage, pipelines_stats::PipelinesStats, pitr_request::PitrRequest,
    place_app_view::PlaceAppView, place_model_view::PlaceModelView,
    place_resource_view::PlaceResourceView, placement_default_item::PlacementDefaultItem,
    placement_defaults::PlacementDefaults, placement_edit_dto::PlacementEditDto,
    placement_group_default::PlacementGroupDefault, placement_group_listing::PlacementGroupListing,
    placement_group_option::PlacementGroupOption, placement_product::PlacementProduct,
    placement_source::PlacementSource, plan_doc::PlanDoc, plan_edge::PlanEdge,
    plan_scope::PlanScope, plan_source::PlanSource, plan_task::PlanTask,
    plan_task_doc::PlanTaskDoc, plan_task_status::PlanTaskStatus, plan_view::PlanView,
    planned_effect::PlannedEffect, planned_step::PlannedStep, planned_write::PlannedWrite,
    platform::Platform, platform_admin_action_log::PlatformAdminActionLog,
    platform_role::PlatformRole, platform_uplink_action::PlatformUplinkAction,
    platform_uplink_actor_kind::PlatformUplinkActorKind,
    platform_uplink_event_log::PlatformUplinkEventLog, policy_mode::PolicyMode,
    policy_preset::PolicyPreset, pool_activity_event::PoolActivityEvent,
    pool_connection_spec::PoolConnectionSpec, pool_summary::PoolSummary, pool_user::PoolUser,
    port_forward_end_reason::PortForwardEndReason, port_forward_log::PortForwardLog,
    port_forward_phase::PortForwardPhase, port_forward_principal_kind::PortForwardPrincipalKind,
    port_protocol::PortProtocol, portfolio::Portfolio, portfolio_app::PortfolioApp,
    portfolio_counts::PortfolioCounts, portfolio_waiting::PortfolioWaiting,
    post_message_request::PostMessageRequest,
    postgresql_connector_detail::PostgresqlConnectorDetail, pr_checks::PrChecks,
    pr_request::PrRequest, pr_response::PrResponse, pr_summary::PrSummary,
    prepare_archive_import_request::PrepareArchiveImportRequest,
    prepare_archive_import_response::PrepareArchiveImportResponse,
    prepare_archive_import_response_multipart_variant::PrepareArchiveImportResponseMultipartVariant,
    prepare_archive_import_response_simple_variant::PrepareArchiveImportResponseSimpleVariant,
    prepare_managed_postgresql_import_upload_request_body::PrepareManagedPostgresqlImportUploadRequestBody,
    prepare_managed_postgresql_import_upload_response::PrepareManagedPostgresqlImportUploadResponse,
    preset::Preset, preview_entry::PreviewEntry, preview_frame_view::PreviewFrameView,
    preview_image_source_request::PreviewImageSourceRequest,
    preview_image_source_response::PreviewImageSourceResponse, preview_outcome::PreviewOutcome,
    preview_port::PreviewPort, preview_ports_response::PreviewPortsResponse,
    preview_posture::PreviewPosture, preview_power::PreviewPower,
    preview_power_view::PreviewPowerView, preview_state::PreviewState, preview_view::PreviewView,
    previews_choice::PreviewsChoice, principal_ref::PrincipalRef, principal_usage::PrincipalUsage,
    principal_usage_time_point::PrincipalUsageTimePoint, prior_status::PriorStatus,
    produce_kafka_message_request::ProduceKafkaMessageRequest,
    produce_kafka_message_response::ProduceKafkaMessageResponse, product_activity::ProductActivity,
    product_draft_slot::ProductDraftSlot, product_draft_summary::ProductDraftSummary,
    product_people::ProductPeople, product_person::ProductPerson, product_role::ProductRole,
    product_spec::ProductSpec, product_style::ProductStyle, product_summary::ProductSummary,
    product_view::ProductView, progress_event::ProgressEvent,
    progress_event_created_variant::ProgressEventCreatedVariant,
    progress_event_done_variant::ProgressEventDoneVariant,
    progress_event_failed_variant::ProgressEventFailedVariant,
    progress_event_started_variant::ProgressEventStartedVariant,
    progress_event_step_variant::ProgressEventStepVariant,
    progress_event_steps_variant::ProgressEventStepsVariant, progress_step::ProgressStep,
    property_definition::PropertyDefinition, proposal_kind::ProposalKind,
    proposal_view::ProposalView, proposed_edit_view::ProposedEditView,
    proposed_item_ref::ProposedItemRef, proposed_link_type::ProposedLinkType,
    proposed_object_type::ProposedObjectType, proposed_property::ProposedProperty,
    public_signup_page_copy::PublicSignupPageCopy,
    public_signup_page_settings::PublicSignupPageSettings,
    public_signup_size_option::PublicSignupSizeOption, publish_style::PublishStyle,
    purge_log_investigations_response::PurgeLogInvestigationsResponse, purpose::Purpose,
    put_argocd_connection_request::PutArgocdConnectionRequest,
    put_virtual_desktop_channel_rules_body::PutVirtualDesktopChannelRulesBody,
    query_history_entry::QueryHistoryEntry, query_history_page::QueryHistoryPage,
    query_history_sort::QueryHistorySort, query_result::QueryResult,
    query_result_column::QueryResultColumn, query_run::QueryRun, query_run_error::QueryRunError,
    query_run_status::QueryRunStatus, question_info::QuestionInfo, question_option::QuestionOption,
    question_reply_request::QuestionReplyRequest, quota_capacity_dimension::QuotaCapacityDimension,
    quota_profile_response::QuotaProfileResponse, quota_request::QuotaRequest,
    quota_resource_type::QuotaResourceType, quota_status::QuotaStatus,
    quota_temporary_raise_reverted_log::QuotaTemporaryRaiseRevertedLog,
    quota_usage_item_response::QuotaUsageItemResponse, r#ref::Ref,
    rabbit_mq_plugin::RabbitMqPlugin, rate_axis::RateAxis, readiness::Readiness,
    readiness_fix::ReadinessFix, readiness_item::ReadinessItem, reasoning_kind::ReasoningKind,
    recent_item::RecentItem, red_team_activity_event_response::RedTeamActivityEventResponse,
    red_team_code_handoff_response::RedTeamCodeHandoffResponse,
    red_team_condition::RedTeamCondition, red_team_coverage_counts::RedTeamCoverageCounts,
    red_team_coverage_summary_response::RedTeamCoverageSummaryResponse,
    red_team_coverage_unit_response::RedTeamCoverageUnitResponse,
    red_team_document_response::RedTeamDocumentResponse,
    red_team_environment_overview::RedTeamEnvironmentOverview,
    red_team_exported_run::RedTeamExportedRun, red_team_finding::RedTeamFinding,
    red_team_finding_confirmed_variant::RedTeamFindingConfirmedVariant,
    red_team_finding_handed_off_log::RedTeamFindingHandedOffLog,
    red_team_finding_needs_validation_variant::RedTeamFindingNeedsValidationVariant,
    red_team_finding_rejected_variant::RedTeamFindingRejectedVariant,
    red_team_finding_response::RedTeamFindingResponse,
    red_team_finding_triaged_log::RedTeamFindingTriagedLog,
    red_team_findings_export::RedTeamFindingsExport,
    red_team_findings_exported_log::RedTeamFindingsExportedLog,
    red_team_handoff_prompt_response::RedTeamHandoffPromptResponse,
    red_team_identity_detail_response::RedTeamIdentityDetailResponse,
    red_team_identity_response::RedTeamIdentityResponse,
    red_team_incomplete_reason::RedTeamIncompleteReason, red_team_lineage::RedTeamLineage,
    red_team_organization_overview::RedTeamOrganizationOverview,
    red_team_owner_validation_request::RedTeamOwnerValidationRequest,
    red_team_principal_kind::RedTeamPrincipalKind, red_team_prior_context::RedTeamPriorContext,
    red_team_profile::RedTeamProfile,
    red_team_repository_registered_log::RedTeamRepositoryRegisteredLog,
    red_team_repository_response::RedTeamRepositoryResponse,
    red_team_repository_trend_response::RedTeamRepositoryTrendResponse,
    red_team_run_activity_response::RedTeamRunActivityResponse,
    red_team_run_cancelled_log::RedTeamRunCancelledLog, red_team_run_failure::RedTeamRunFailure,
    red_team_run_progress_response::RedTeamRunProgressResponse,
    red_team_run_requested_log::RedTeamRunRequestedLog, red_team_run_response::RedTeamRunResponse,
    red_team_run_state::RedTeamRunState, red_team_run_summary::RedTeamRunSummary,
    red_team_run_trigger::RedTeamRunTrigger,
    red_team_schedule_disabled_log::RedTeamScheduleDisabledLog,
    red_team_schedule_refusal::RedTeamScheduleRefusal,
    red_team_schedule_response::RedTeamScheduleResponse, red_team_scm_provider::RedTeamScmProvider,
    red_team_settings_changed_log::RedTeamSettingsChangedLog,
    red_team_settings_response::RedTeamSettingsResponse, red_team_severity::RedTeamSeverity,
    red_team_severity_counts::RedTeamSeverityCounts, red_team_trend_point::RedTeamTrendPoint,
    red_team_triage_actor_kind::RedTeamTriageActorKind,
    red_team_triage_event_kind::RedTeamTriageEventKind,
    red_team_triage_event_response::RedTeamTriageEventResponse,
    red_team_triage_request::RedTeamTriageRequest, red_team_triage_state::RedTeamTriageState,
    red_team_validation_errors_response::RedTeamValidationErrorsResponse,
    red_team_verdict_counts::RedTeamVerdictCounts, ref_status::RefStatus,
    refresh_airflow_dags_response::RefreshAirflowDagsResponse,
    refresh_credentials_summary::RefreshCredentialsSummary,
    refresh_data_docks_response::RefreshDataDocksResponse,
    refresh_workstation_scm_credential_request::RefreshWorkstationScmCredentialRequest,
    refusal_reason::RefusalReason, refuse_egress_item_request::RefuseEgressItemRequest,
    register_helm_conversion_repository_request::RegisterHelmConversionRepositoryRequest,
    register_invitation_request::RegisterInvitationRequest,
    register_kafka_schema_request::RegisterKafkaSchemaRequest,
    register_kafka_schema_response::RegisterKafkaSchemaResponse, register_person::RegisterPerson,
    register_red_team_repository_request::RegisterRedTeamRepositoryRequest,
    register_route::RegisterRoute, registry_project_response::RegistryProjectResponse,
    registry_project_usage_response::RegistryProjectUsageResponse,
    registry_proxies_response::RegistryProxiesResponse,
    registry_proxy_image_response::RegistryProxyImageResponse,
    registry_proxy_images_response::RegistryProxyImagesResponse,
    registry_proxy_response::RegistryProxyResponse, registry_response::RegistryResponse,
    registry_usage_response::RegistryUsageResponse,
    reject_access_request_body::RejectAccessRequestBody, release_mode::ReleaseMode,
    release_notes::ReleaseNotes, release_ref::ReleaseRef,
    release_root_disk_request_body::ReleaseRootDiskRequestBody,
    release_root_disk_response::ReleaseRootDiskResponse, release_rules::ReleaseRules,
    release_stage::ReleaseStage, release_status::ReleaseStatus, release_summary::ReleaseSummary,
    release_view::ReleaseView, remediation::Remediation, removal::Removal,
    rename_terminal_request::RenameTerminalRequest, render_finding::RenderFinding,
    render_status::RenderStatus, renew_access_request_body::RenewAccessRequestBody,
    renew_virtual_desktop_bluewarp_session_response::RenewVirtualDesktopBluewarpSessionResponse,
    replace_workstation_scm_credential_request::ReplaceWorkstationScmCredentialRequest,
    replication_connector_response::ReplicationConnectorResponse,
    replication_task_response::ReplicationTaskResponse,
    request_changes_request::RequestChangesRequest, request_channel::RequestChannel,
    request_closure::RequestClosure, request_kind::RequestKind, request_payload::RequestPayload,
    request_payload_approval_rule_change_variant::RequestPayloadApprovalRuleChangeVariant,
    request_payload_feature_variant::RequestPayloadFeatureVariant,
    request_payload_llm_key_limit_variant::RequestPayloadLlmKeyLimitVariant,
    request_payload_permission_variant::RequestPayloadPermissionVariant,
    request_payload_quota_variant::RequestPayloadQuotaVariant,
    request_payload_role_change_variant::RequestPayloadRoleChangeVariant,
    request_payload_service_account_access_variant::RequestPayloadServiceAccountAccessVariant,
    request_state::RequestState, requirements_tally::RequirementsTally,
    rescan_response::RescanResponse, rescan_scope::RescanScope,
    reset_kafka_consumer_group_offsets_request::ResetKafkaConsumerGroupOffsetsRequest,
    reset_kafka_consumer_group_offsets_response::ResetKafkaConsumerGroupOffsetsResponse,
    resolution_source::ResolutionSource, resolve_failure_reason::ResolveFailureReason,
    resolved_approver::ResolvedApprover,
    resolved_approver_catalog_admins_variant::ResolvedApproverCatalogAdminsVariant,
    resolved_approver_nobody_variant::ResolvedApproverNobodyVariant,
    resolved_approver_team_variant::ResolvedApproverTeamVariant, resolved_grant::ResolvedGrant,
    resolved_image::ResolvedImage, resource::Resource, resource_change::ResourceChange,
    resource_denial_count::ResourceDenialCount, resource_fact::ResourceFact,
    resource_family::ResourceFamily, resource_item::ResourceItem, resource_kind::ResourceKind,
    resource_kind_view::ResourceKindView, resource_kinds_view::ResourceKindsView,
    resource_logs_response::ResourceLogsResponse,
    resource_metrics_response::ResourceMetricsResponse, resource_mode::ResourceMode,
    resource_origin::ResourceOrigin, resource_ref::ResourceRef,
    resource_requirements_spec::ResourceRequirementsSpec, resource_sort::ResourceSort,
    resource_source::ResourceSource, resource_spec::ResourceSpec, resource_tier::ResourceTier,
    resource_tier_catalog_entry::ResourceTierCatalogEntry,
    resource_tier_catalog_response::ResourceTierCatalogResponse, restart_row::RestartRow,
    restart_virtual_machine_response::RestartVirtualMachineResponse,
    restore_flink_hf_deployment_request::RestoreFlinkHfDeploymentRequest,
    restore_from_backup::RestoreFromBackup,
    restriction_evaluation_result::RestrictionEvaluationResult, results_page::ResultsPage,
    retention_audit::RetentionAudit, retry_request::RetryRequest, review_note::ReviewNote,
    review_status_filter_dto::ReviewStatusFilterDto,
    revoke_sessions_response::RevokeSessionsResponse, revoked_s3_key::RevokedS3Key,
    rightsizing_direction::RightsizingDirection,
    rightsizing_suggestion_response::RightsizingSuggestionResponse, risk_class::RiskClass,
    risk_tag::RiskTag, role::Role, role_change_preview::RoleChangePreview,
    role_change_request::RoleChangeRequest, role_holders::RoleHolders, role_ref::RoleRef,
    row_status::RowStatus, rule_action::RuleAction, rule_conditions::RuleConditions,
    rule_draft::RuleDraft, rule_gate::RuleGate, rule_history_entry::RuleHistoryEntry,
    rule_id::RuleId, rule_match::RuleMatch, rule_origin::RuleOrigin, rule_ref::RuleRef,
    rule_snapshot::RuleSnapshot, rule_summary::RuleSummary, ruled_out::RuledOut,
    rules_evaluation::RulesEvaluation, run_commits::RunCommits, run_error::RunError,
    run_error_code::RunErrorCode, run_limits::RunLimits, run_limits_view::RunLimitsView,
    run_outcome::RunOutcome, run_stage::RunStage, run_stage_entry::RunStageEntry,
    run_status::RunStatus, run_step::RunStep, run_step_state::RunStepState,
    run_timeline_build::RunTimelineBuild, run_timeline_view::RunTimelineView,
    run_transcript_view::RunTranscriptView, run_usage::RunUsage, run_view::RunView,
    runner_flavor_catalog_entry::RunnerFlavorCatalogEntry,
    runner_flavor_catalog_response::RunnerFlavorCatalogResponse,
    runner_flavor_dto::RunnerFlavorDto, runner_flavor_dto_c2_variant::RunnerFlavorDtoC2Variant,
    runner_flavor_dto_c3_variant::RunnerFlavorDtoC3Variant,
    runner_flavor_dto_c4_variant::RunnerFlavorDtoC4Variant,
    runner_flavor_dto_c8_variant::RunnerFlavorDtoC8Variant,
    runner_flavor_dto_custom_variant::RunnerFlavorDtoCustomVariant,
    runner_flavor_dto_l_variant::RunnerFlavorDtoLVariant,
    runner_flavor_dto_m_variant::RunnerFlavorDtoMVariant,
    runner_flavor_dto_s_variant::RunnerFlavorDtoSVariant,
    runner_flavor_dto_xl_variant::RunnerFlavorDtoXlVariant, runner_flavor_name::RunnerFlavorName,
    runner_resources_dto::RunnerResourcesDto, running_app::RunningApp,
    running_volume::RunningVolume, runtime::Runtime, runtime_alert_priority::RuntimeAlertPriority,
    runtime_security_alert_log::RuntimeSecurityAlertLog,
    s3_gateway_access_summary_log::S3GatewayAccessSummaryLog,
    s3_gateway_decision_log::S3GatewayDecisionLog, s3_gateway_delegated_log::S3GatewayDelegatedLog,
    s3_gateway_gate_denied_log::S3GatewayGateDeniedLog,
    s3_gateway_session_issued_log::S3GatewaySessionIssuedLog, s3_key_list_entry::S3KeyListEntry,
    s3_session_credentials::S3SessionCredentials, s3_versioned_key::S3VersionedKey,
    saml_metadata::SamlMetadata, saml_name_id_format::SamlNameIdFormat,
    saml_settings::SamlSettings, save_product_draft_request::SaveProductDraftRequest,
    save_style_draft::SaveStyleDraft, saved_product_draft::SavedProductDraft,
    saved_queries_page::SavedQueriesPage, saved_query::SavedQuery,
    saved_query_sort::SavedQuerySort, scan_pipeline_health::ScanPipelineHealth,
    scan_state::ScanState, scan_status::ScanStatus, scan_summary::ScanSummary,
    scan_trigger::ScanTrigger, schedule_state::ScheduleState,
    scheduled_run_status::ScheduledRunStatus, scheduling_policy::SchedulingPolicy,
    scm_branch::ScmBranch, scm_credential_change_action::ScmCredentialChangeAction,
    scm_credential_changed_log::ScmCredentialChangedLog, scm_credential_check::ScmCredentialCheck,
    scm_credential_source::ScmCredentialSource, scm_credential_state::ScmCredentialState,
    scm_pod_check::ScmPodCheck, scm_pod_repo_check::ScmPodRepoCheck, scm_pod_state::ScmPodState,
    scm_repo_access::ScmRepoAccess, scm_repository::ScmRepository,
    scm_repository_access::ScmRepositoryAccess, scm_secret_scope::ScmSecretScope,
    scm_token_verification::ScmTokenVerification, scope_budget::ScopeBudget, scope_kind::ScopeKind,
    scoped_bucket_request::ScopedBucketRequest, scoped_role_summary::ScopedRoleSummary,
    scored_reason::ScoredReason, screen::Screen, screen_change::ScreenChange,
    screen_state::ScreenState, screen_test::ScreenTest, search_mode::SearchMode,
    secret_environment::SecretEnvironment, secret_manager_ref::SecretManagerRef,
    secret_manager_type::SecretManagerType, secret_metadata_response::SecretMetadataResponse,
    secret_origin::SecretOrigin, secret_ref::SecretRef, secret_ref_input::SecretRefInput,
    secret_ref_spec_response::SecretRefSpecResponse, secret_scope::SecretScope,
    secret_sort::SecretSort, secret_type::SecretType, secret_value::SecretValue,
    secret_value_json_variant::SecretValueJsonVariant,
    secret_value_oci_registry_config_variant::SecretValueOciRegistryConfigVariant,
    secret_value_plaintext_variant::SecretValuePlaintextVariant,
    secret_value_response::SecretValueResponse, security_decision::SecurityDecision,
    security_decision_log::SecurityDecisionLog,
    security_decision_log_response::SecurityDecisionLogResponse, security_policy::SecurityPolicy,
    security_policy_value::SecurityPolicyValue,
    security_policy_value_bool_variant::SecurityPolicyValueBoolVariant,
    security_policy_value_choice_variant::SecurityPolicyValueChoiceVariant,
    security_policy_value_integer_variant::SecurityPolicyValueIntegerVariant,
    security_policy_value_string_list_variant::SecurityPolicyValueStringListVariant,
    security_resource_type::SecurityResourceType,
    security_rule_changed_log::SecurityRuleChangedLog,
    security_summary_response::SecuritySummaryResponse, seed_from::SeedFrom,
    selected_log_line::SelectedLogLine, self_limit::SelfLimit, self_limit_input::SelfLimitInput,
    self_limits::SelfLimits, sender_pattern::SenderPattern, sensitivity_level::SensitivityLevel,
    service_account::ServiceAccount, service_account_access::ServiceAccountAccess,
    service_account_access_request::ServiceAccountAccessRequest,
    service_account_attributes_response::ServiceAccountAttributesResponse,
    service_account_crd_config::ServiceAccountCrdConfig,
    service_account_credentials_action::ServiceAccountCredentialsAction,
    service_account_credentials_issued_log::ServiceAccountCredentialsIssuedLog,
    service_account_impact::ServiceAccountImpact, service_account_sponsor::ServiceAccountSponsor,
    service_account_sponsor_changed_log::ServiceAccountSponsorChangedLog,
    service_account_sponsor_lost_log::ServiceAccountSponsorLostLog,
    service_link_audit_endpoint::ServiceLinkAuditEndpoint,
    service_link_audit_log::ServiceLinkAuditLog, service_link_kind::ServiceLinkKind,
    service_link_port::ServiceLinkPort, service_link_response::ServiceLinkResponse,
    service_ref::ServiceRef, session_shared_with::SessionSharedWith,
    session_summary::SessionSummary, session_workspace::SessionWorkspace,
    session_workspace_request::SessionWorkspaceRequest, set_bindings_body::SetBindingsBody,
    set_bucket_lifecycle_request::SetBucketLifecycleRequest,
    set_bucket_object_lock_request::SetBucketObjectLockRequest,
    set_bucket_tags_request::SetBucketTagsRequest,
    set_bucket_versioning_request::SetBucketVersioningRequest,
    set_builder_egress_request::SetBuilderEgressRequest, set_draft_request::SetDraftRequest,
    set_harbor_egress_request::SetHarborEgressRequest,
    set_harbor_network_isolation_request::SetHarborNetworkIsolationRequest,
    set_inference_rules_body::SetInferenceRulesBody,
    set_kafka_schema_compatibility_request::SetKafkaSchemaCompatibilityRequest,
    set_key_budget_body::SetKeyBudgetBody, set_llm_async_retention_body::SetLlmAsyncRetentionBody,
    set_managed_postgresql_extensions_request_body::SetManagedPostgresqlExtensionsRequestBody,
    set_mcp_credential_body::SetMcpCredentialBody, set_org_settings_body::SetOrgSettingsBody,
    set_organization_egress_request::SetOrganizationEgressRequest,
    set_organization_logs_retention_request_body::SetOrganizationLogsRetentionRequestBody,
    set_pipeline_egress_request::SetPipelineEgressRequest,
    set_pipeline_off_peak_request::SetPipelineOffPeakRequest,
    set_placement_default_request::SetPlacementDefaultRequest,
    set_role_permissions_request_body::SetRolePermissionsRequestBody,
    set_secret_value_request::SetSecretValueRequest, set_self_limits_request::SetSelfLimitsRequest,
    set_service_account_attributes_request::SetServiceAccountAttributesRequest,
    set_service_account_sponsor_request::SetServiceAccountSponsorRequest,
    set_style_editors::SetStyleEditors, set_style_logo::SetStyleLogo,
    set_thresholds_body::SetThresholdsBody, set_user_attributes_request::SetUserAttributesRequest,
    settings_change::SettingsChange, settings_history_entry::SettingsHistoryEntry,
    setup_outcome::SetupOutcome, setup_readiness::SetupReadiness, severity::Severity,
    severity_assessment::SeverityAssessment, sftp_access::SftpAccess,
    sftp_access_change::SftpAccessChange, sftp_access_setting::SftpAccessSetting,
    sftp_account_created_log::SftpAccountCreatedLog,
    sftp_account_deleted_log::SftpAccountDeletedLog,
    sftp_account_updated_log::SftpAccountUpdatedLog, sftp_account_view::SftpAccountView,
    sftp_bucket_view::SftpBucketView, sftp_client_address::SftpClientAddress,
    sftp_condition_view::SftpConditionView, sftp_exposure::SftpExposure,
    sftp_exposure_changed_log::SftpExposureChangedLog, sftp_exposure_setting::SftpExposureSetting,
    sftp_key_added_log::SftpKeyAddedLog, sftp_key_input::SftpKeyInput,
    sftp_key_revoked_log::SftpKeyRevokedLog, sftp_key_view::SftpKeyView,
    sftp_session_event_kind::SftpSessionEventKind, sftp_session_event_log::SftpSessionEventLog,
    sftp_settings_view::SftpSettingsView, sftp_source_cidrs_change::SftpSourceCidrsChange,
    sftp_text_change::SftpTextChange, sftp_zone_exposure_change::SftpZoneExposureChange,
    sftp_zone_view::SftpZoneView, sha256_hash_deduping_strategy::Sha256HashDedupingStrategy,
    share_point_source_config::SharePointSourceConfig, shared_model_response::SharedModelResponse,
    sheet_preview::SheetPreview, ship_result::ShipResult,
    sign_archive_part_urls_request::SignArchivePartUrlsRequest,
    sign_compute_dock_ssh_key_request::SignComputeDockSshKeyRequest,
    sign_compute_dock_ssh_key_response::SignComputeDockSshKeyResponse,
    sign_off_request::SignOffRequest, sign_off_view::SignOffView, sign_up_mode::SignUpMode,
    sign_up_spec::SignUpSpec, signal_bindings_dto::SignalBindingsDto,
    signal_thresholds_dto::SignalThresholdsDto, signup_field_mode::SignupFieldMode,
    signup_intended_use_option::SignupIntendedUseOption,
    signup_requester_kind_option::SignupRequesterKindOption, site_usage::SiteUsage,
    skill_file_dto::SkillFileDto, skill_registry_catalog_entry::SkillRegistryCatalogEntry,
    skill_registry_ref_dto::SkillRegistryRefDto, skill_registry_response::SkillRegistryResponse,
    skill_registry_scope_dto::SkillRegistryScopeDto, skill_response::SkillResponse,
    skip_reason::SkipReason, skipped_preview_port::SkippedPreviewPort, slot_history::SlotHistory,
    slot_usage::SlotUsage, sort_dir::SortDir, source_sync_event::SourceSyncEvent,
    source_sync_kind::SourceSyncKind, spec::Spec, spec_edit_request::SpecEditRequest,
    spec_edit_result::SpecEditResult, spec_file::SpecFile, spec_role::SpecRole,
    spec_view::SpecView, spend_budget::SpendBudget, spend_window::SpendWindow,
    sponsored_access_removed_log::SponsoredAccessRemovedLog, spread_level::SpreadLevel,
    sql_copilot_repair_context::SqlCopilotRepairContext, sql_copilot_request::SqlCopilotRequest,
    sql_copilot_response::SqlCopilotResponse, start_from::StartFrom,
    start_health_scan_response::StartHealthScanResponse,
    start_helm_conversion_run_request::StartHelmConversionRunRequest,
    start_red_team_run_request::StartRedTeamRunRequest, state_machine::StateMachine,
    steer_log_investigation_request::SteerLogInvestigationRequest, stop_cause::StopCause,
    storage_check::StorageCheck, storage_check_kind::StorageCheckKind,
    storage_limit_cell::StorageLimitCell, storage_limit_matrix::StorageLimitMatrix,
    storage_limit_scope::StorageLimitScope, storage_limits::StorageLimits,
    storage_zone_view::StorageZoneView, stored_validation_error::StoredValidationError,
    stream_connector_action_dto::StreamConnectorActionDto,
    stream_connector_action_request::StreamConnectorActionRequest,
    stream_connector_kind_response::StreamConnectorKindResponse,
    stream_connector_response::StreamConnectorResponse,
    stream_connector_state_dto::StreamConnectorStateDto,
    stream_connector_task_response::StreamConnectorTaskResponse,
    stream_connectors_page::StreamConnectorsPage, style_applied::StyleApplied,
    style_apply_ref::StyleApplyRef, style_defaults::StyleDefaults, style_draft::StyleDraft,
    style_editors::StyleEditors, style_font::StyleFont, style_history_entry::StyleHistoryEntry,
    style_import::StyleImport, style_logo_view::StyleLogoView, style_token::StyleToken,
    style_values::StyleValues, style_version::StyleVersion,
    style_version_summary::StyleVersionSummary, suggested_fix::SuggestedFix,
    summary_role::SummaryRole, support_ticket_event_response::SupportTicketEventResponse,
    support_ticket_message_response::SupportTicketMessageResponse,
    support_ticket_response::SupportTicketResponse,
    sync_image_source_request::SyncImageSourceRequest,
    sync_image_source_response::SyncImageSourceResponse, sync_policy::SyncPolicy,
    system_one_answer::SystemOneAnswer,
    system_one_answer_choice_variant::SystemOneAnswerChoiceVariant,
    system_one_answer_noul_variant::SystemOneAnswerNoulVariant,
    system_one_answer_score_variant::SystemOneAnswerScoreVariant,
    system_one_question::SystemOneQuestion,
    system_one_question_choice_variant::SystemOneQuestionChoiceVariant,
    system_one_question_noul_variant::SystemOneQuestionNoulVariant,
    system_one_question_score_variant::SystemOneQuestionScoreVariant,
    system_one_request::SystemOneRequest, system_one_response::SystemOneResponse,
    system_one_usage::SystemOneUsage, system_role::SystemRole,
    table_classification_response::TableClassificationResponse,
    table_column_response::TableColumnResponse,
    table_data_product_response::TableDataProductResponse,
    table_health_finding::TableHealthFinding, table_health_finding_kind::TableHealthFindingKind,
    table_health_severity::TableHealthSeverity,
    tag_certification_requirement::TagCertificationRequirement, tag_options::TagOptions,
    tag_report::TagReport, tag_response::TagResponse, tag_rewrite_action::TagRewriteAction,
    tag_rewrite_request::TagRewriteRequest, tag_rewrite_response::TagRewriteResponse,
    tagged_kind::TaggedKind, tagged_kind_count::TaggedKindCount, tagged_resource::TaggedResource,
    tagged_resources_response::TaggedResourcesResponse, tags_response::TagsResponse,
    tags_rewrite_kind_count::TagsRewriteKindCount, tags_rewrite_log::TagsRewriteLog,
    target_line::TargetLine, target_summary::TargetSummary, task_executor::TaskExecutor,
    task_kind::TaskKind, team::Team, technical_spec::TechnicalSpec, template::Template,
    template_bucket::TemplateBucket, template_database::TemplateDatabase,
    template_fact::TemplateFact, template_faker_field::TemplateFakerField,
    template_part::TemplatePart, template_resource::TemplateResource,
    template_resource_kind::TemplateResourceKind, template_volume::TemplateVolume,
    temporary_grant_expired_log::TemporaryGrantExpiredLog,
    temporary_password_info::TemporaryPasswordInfo,
    temporary_password_state::TemporaryPasswordState,
    temporary_password_unavailable_reason::TemporaryPasswordUnavailableReason, term::Term,
    test_argocd_connection_request::TestArgocdConnectionRequest,
    test_git_credential_request::TestGitCredentialRequest,
    test_git_credential_response::TestGitCredentialResponse,
    test_image_pull_failure::TestImagePullFailure,
    test_image_pull_failure_reason::TestImagePullFailureReason,
    test_image_pull_request_body::TestImagePullRequestBody,
    test_image_pull_response::TestImagePullResponse,
    test_imap_connection_request::TestImapConnectionRequest,
    test_imap_connection_response::TestImapConnectionResponse,
    test_oci_login_failure::TestOciLoginFailure,
    test_oci_login_failure_reason::TestOciLoginFailureReason,
    test_oci_login_request_body::TestOciLoginRequestBody,
    test_oci_login_response::TestOciLoginResponse, test_oci_login_verdict::TestOciLoginVerdict,
    test_s3_connection_request::TestS3ConnectionRequest,
    test_s3_connection_response::TestS3ConnectionResponse, tested_item::TestedItem,
    ticket_category::TicketCategory, ticket_priority::TicketPriority, ticket_status::TicketStatus,
    timeseries_metric::TimeseriesMetric, tiny_query_limits_response::TinyQueryLimitsResponse,
    token_lifetimes_spec::TokenLifetimesSpec, tool_error_code::ToolErrorCode, tool_name::ToolName,
    tool_permission::ToolPermission, top_dimension::TopDimension, touched::Touched,
    touched_item::TouchedItem, trace_kind::TraceKind, trace_step::TraceStep,
    traffic_point::TrafficPoint, traffic_scope::TrafficScope, transcript_meta::TranscriptMeta,
    transcript_part::TranscriptPart, transcript_part_command_variant::TranscriptPartCommandVariant,
    transcript_part_edit_variant::TranscriptPartEditVariant,
    transcript_part_message_variant::TranscriptPartMessageVariant,
    transcript_part_omitted_variant::TranscriptPartOmittedVariant, transcript_role::TranscriptRole,
    transcript_shape::TranscriptShape, transfer_conflict::TransferConflict,
    transfer_dashboard_request::TransferDashboardRequest,
    transfer_objects_request::TransferObjectsRequest, transfer_operation::TransferOperation,
    transit_unavailable_reason::TransitUnavailableReason, transition::Transition,
    translation_missing::TranslationMissing, trigger_at::TriggerAt,
    trigger_flink_hf_savepoint_request::TriggerFlinkHfSavepointRequest,
    trino_catalog::TrinoCatalog,
    trino_connector_descriptor_response::TrinoConnectorDescriptorResponse,
    trino_internal_config::TrinoInternalConfig,
    trino_internal_config_response::TrinoInternalConfigResponse, trino_metadata::TrinoMetadata,
    trino_query_completed_log::TrinoQueryCompletedLog, trino_resource_group::TrinoResourceGroup,
    trino_resource_group_selector::TrinoResourceGroupSelector,
    trino_resource_groups::TrinoResourceGroups, trino_schema::TrinoSchema,
    unified_catalog_response::UnifiedCatalogResponse, unit::Unit, untrusted_text::UntrustedText,
    unwritten_reason::UnwrittenReason, update_account_profile::UpdateAccountProfile,
    update_action_type_request::UpdateActionTypeRequest,
    update_ai_agent_request::UpdateAiAgentRequest, update_api_key_request::UpdateApiKeyRequest,
    update_catalog_exposure_request_body::UpdateCatalogExposureRequestBody,
    update_code_session_request::UpdateCodeSessionRequest,
    update_connector_ingest_request::UpdateConnectorIngestRequest,
    update_context_enricher_pipeline_request::UpdateContextEnricherPipelineRequest,
    update_context_provider_body::UpdateContextProviderBody,
    update_contextual_restriction_body::UpdateContextualRestrictionBody,
    update_dashboard_request::UpdateDashboardRequest,
    update_data_dock_internet_exposure_request_body::UpdateDataDockInternetExposureRequestBody,
    update_data_dock_request::UpdateDataDockRequest,
    update_data_dock_request_kind::UpdateDataDockRequestKind,
    update_data_dock_request_kind_trino_internal_variant::UpdateDataDockRequestKindTrinoInternalVariant,
    update_data_dock_resource_groups_request_body::UpdateDataDockResourceGroupsRequestBody,
    update_data_dock_security_settings_body::UpdateDataDockSecuritySettingsBody,
    update_decision_scan_pipeline_request::UpdateDecisionScanPipelineRequest,
    update_dev_workstation_network_request::UpdateDevWorkstationNetworkRequest,
    update_dev_workstation_request::UpdateDevWorkstationRequest,
    update_egress_list_request::UpdateEgressListRequest,
    update_faker_table_request::UpdateFakerTableRequest,
    update_file_sorter_request::UpdateFileSorterRequest,
    update_flink_hf_deployment_request::UpdateFlinkHfDeploymentRequest,
    update_forgejo_runner_request::UpdateForgejoRunnerRequest,
    update_g_drive_pipeline_request::UpdateGDrivePipelineRequest,
    update_g_drive_source_config::UpdateGDriveSourceConfig,
    update_github_connection_request::UpdateGithubConnectionRequest,
    update_github_runner_request::UpdateGithubRunnerRequest,
    update_group_request_body::UpdateGroupRequestBody,
    update_helm_conversion_settings_request::UpdateHelmConversionSettingsRequest,
    update_identity_provider_request::UpdateIdentityProviderRequest,
    update_imap_transport_config::UpdateImapTransportConfig,
    update_inbound_email_pipeline_request::UpdateInboundEmailPipelineRequest,
    update_inbound_email_source_config::UpdateInboundEmailSourceConfig,
    update_inbound_email_source_config_imap_variant::UpdateInboundEmailSourceConfigImapVariant,
    update_kafka_hf_access_request::UpdateKafkaHfAccessRequest,
    update_kafka_hf_client_request::UpdateKafkaHfClientRequest,
    update_kafka_hf_replication_request::UpdateKafkaHfReplicationRequest,
    update_kafka_hf_service_request::UpdateKafkaHfServiceRequest,
    update_kafka_hf_topic_request::UpdateKafkaHfTopicRequest,
    update_link_type_request::UpdateLinkTypeRequest, update_mcp_server_body::UpdateMcpServerBody,
    update_node_request::UpdateNodeRequest, update_object_type_request::UpdateObjectTypeRequest,
    update_open_data_pipeline_request::UpdateOpenDataPipelineRequest,
    update_org_security_settings_body::UpdateOrgSecuritySettingsBody,
    update_page_splitter_pipeline_request::UpdatePageSplitterPipelineRequest,
    update_permission_policy_request::UpdatePermissionPolicyRequest,
    update_pipeline_config_request::UpdatePipelineConfigRequest,
    update_pipeline_config_request_connector_ingest_variant::UpdatePipelineConfigRequestConnectorIngestVariant,
    update_pipeline_config_request_context_enricher_variant::UpdatePipelineConfigRequestContextEnricherVariant,
    update_pipeline_config_request_decision_scan_variant::UpdatePipelineConfigRequestDecisionScanVariant,
    update_pipeline_config_request_file_sorter_variant::UpdatePipelineConfigRequestFileSorterVariant,
    update_pipeline_config_request_g_drive_variant::UpdatePipelineConfigRequestGDriveVariant,
    update_pipeline_config_request_inbound_email_variant::UpdatePipelineConfigRequestInboundEmailVariant,
    update_pipeline_config_request_open_data_variant::UpdatePipelineConfigRequestOpenDataVariant,
    update_pipeline_config_request_page_splitter_variant::UpdatePipelineConfigRequestPageSplitterVariant,
    update_pipeline_config_request_s3_copy_variant::UpdatePipelineConfigRequestS3CopyVariant,
    update_pipeline_config_request_schedule_variant::UpdatePipelineConfigRequestScheduleVariant,
    update_pipeline_config_request_share_point_variant::UpdatePipelineConfigRequestSharePointVariant,
    update_pipeline_config_request_trino_variant::UpdatePipelineConfigRequestTrinoVariant,
    update_pipeline_request::UpdatePipelineRequest,
    update_pipeline_schedule_request::UpdatePipelineScheduleRequest,
    update_product_request::UpdateProductRequest,
    update_property_definition_request::UpdatePropertyDefinitionRequest,
    update_red_team_schedule_request::UpdateRedTeamScheduleRequest,
    update_red_team_settings_request::UpdateRedTeamSettingsRequest,
    update_ref_request::UpdateRefRequest, update_role_request_body::UpdateRoleRequestBody,
    update_rule_request::UpdateRuleRequest,
    update_s3_copy_pipeline_request::UpdateS3CopyPipelineRequest,
    update_saved_query_request::UpdateSavedQueryRequest,
    update_secret_request_body::UpdateSecretRequestBody,
    update_service_account_crd_request_body::UpdateServiceAccountCrdRequestBody,
    update_share_point_pipeline_request::UpdateSharePointPipelineRequest,
    update_share_point_source_config::UpdateSharePointSourceConfig,
    update_skill_registry_request::UpdateSkillRegistryRequest,
    update_skill_request::UpdateSkillRequest,
    update_stream_connector_request::UpdateStreamConnectorRequest,
    update_table_classification_body::UpdateTableClassificationBody,
    update_task_request::UpdateTaskRequest,
    update_ticket_status_request::UpdateTicketStatusRequest,
    update_trino_pipeline_request::UpdateTrinoPipelineRequest,
    update_user_pool_client_request::UpdateUserPoolClientRequest,
    update_workstation_skill_registries_request::UpdateWorkstationSkillRegistriesRequest,
    update_workstation_template_request::UpdateWorkstationTemplateRequest,
    updated_invitation_access::UpdatedInvitationAccess, upgrade_edit::UpgradeEdit,
    upgrade_target::UpgradeTarget,
    upload_managed_postgresql_import_response::UploadManagedPostgresqlImportResponse,
    upsert_code_profile_request::UpsertCodeProfileRequest,
    upsert_optimize_config_request::UpsertOptimizeConfigRequest,
    usage_by_site_response::UsageBySiteResponse, usage_source::UsageSource,
    usage_summary::UsageSummary, user::User, user_attributes_entry::UserAttributesEntry,
    user_context_response::UserContextResponse, user_denial_count::UserDenialCount,
    user_invite::UserInvite, user_message_kind::UserMessageKind,
    user_pool_client_credentials::UserPoolClientCredentials,
    user_pool_client_kind::UserPoolClientKind, user_pool_client_spec::UserPoolClientSpec,
    user_pool_client_status::UserPoolClientStatus, user_pool_client_view::UserPoolClientView,
    user_pool_phase::UserPoolPhase, user_pool_policy::UserPoolPolicy, user_pool_spec::UserPoolSpec,
    user_pool_status::UserPoolStatus, user_pool_view::UserPoolView, user_update::UserUpdate,
    user_with_roles::UserWithRoles, validation_error::ValidationError,
    validation_plan::ValidationPlan, value::Value, value_format::ValueFormat, verdict::Verdict,
    verdict_evidence::VerdictEvidence,
    verdict_evidence_catalogue_sweep_variant::VerdictEvidenceCatalogueSweepVariant,
    verdict_evidence_looping_agent_variant::VerdictEvidenceLoopingAgentVariant,
    verdict_rule::VerdictRule, verify_scm_token_request::VerifyScmTokenRequest,
    verify_signup_request_body::VerifySignupRequestBody, version_changes::VersionChanges,
    version_entry::VersionEntry, version_facts::VersionFacts, version_need::VersionNeed,
    versions_response::VersionsResponse, vetted_base_response::VettedBaseResponse,
    virtual_desktop_channel_limits::VirtualDesktopChannelLimits,
    virtual_desktop_channel_log::VirtualDesktopChannelLog,
    virtual_desktop_channel_rule_state::VirtualDesktopChannelRuleState,
    virtual_desktop_channel_rules_log::VirtualDesktopChannelRulesLog,
    virtual_desktop_channel_rules_outcome::VirtualDesktopChannelRulesOutcome,
    virtual_desktop_channel_rules_response::VirtualDesktopChannelRulesResponse,
    virtual_desktop_end_reason::VirtualDesktopEndReason,
    virtual_desktop_response::VirtualDesktopResponse,
    virtual_desktop_session_log::VirtualDesktopSessionLog,
    virtual_desktop_session_phase::VirtualDesktopSessionPhase,
    virtual_desktop_transport_log::VirtualDesktopTransportLog,
    virtual_desktop_transport_response::VirtualDesktopTransportResponse,
    virtual_machine_applied_disk_dto::VirtualMachineAppliedDiskDto,
    virtual_machine_applied_dto::VirtualMachineAppliedDto,
    virtual_machine_boot_disk_patch::VirtualMachineBootDiskPatch,
    virtual_machine_change_action::VirtualMachineChangeAction,
    virtual_machine_change_log::VirtualMachineChangeLog,
    virtual_machine_console_session_log::VirtualMachineConsoleSessionLog,
    virtual_machine_desktop_response::VirtualMachineDesktopResponse,
    virtual_machine_disk_dto::VirtualMachineDiskDto,
    virtual_machine_disk_state::VirtualMachineDiskState,
    virtual_machine_image_catalog::VirtualMachineImageCatalog,
    virtual_machine_image_catalog_image::VirtualMachineImageCatalogImage,
    virtual_machine_image_catalog_source::VirtualMachineImageCatalogSource,
    virtual_machine_media_dto::VirtualMachineMediaDto,
    virtual_machine_network_response::VirtualMachineNetworkResponse,
    virtual_machine_port_dto::VirtualMachinePortDto,
    virtual_machine_port_protocol::VirtualMachinePortProtocol,
    virtual_machine_resources_patch::VirtualMachineResourcesPatch,
    virtual_machine_response::VirtualMachineResponse,
    virtual_machine_service_state::VirtualMachineServiceState,
    virtual_machine_sort::VirtualMachineSort, virtual_machine_usage_dto::VirtualMachineUsageDto,
    virtual_machine_user_response::VirtualMachineUserResponse,
    virtual_machine_user_sort::VirtualMachineUserSort,
    virtual_machine_users_page::VirtualMachineUsersPage,
    virtual_machines_page::VirtualMachinesPage,
    virtual_machines_usage_response::VirtualMachinesUsageResponse, visibility::Visibility,
    vm_image_kind::VmImageKind, volume_access_mode::VolumeAccessMode,
    volume_attachment_dto::VolumeAttachmentDto, volume_backend_default::VolumeBackendDefault,
    volume_backend_listing::VolumeBackendListing, volume_backend_view::VolumeBackendView,
    volume_backup_action_log::VolumeBackupActionLog,
    volume_backup_coverage_response::VolumeBackupCoverageResponse,
    volume_backup_coverage_state::VolumeBackupCoverageState,
    volume_backup_input::VolumeBackupInput, volume_backup_location_kind::VolumeBackupLocationKind,
    volume_backup_point_origin::VolumeBackupPointOrigin,
    volume_backup_point_phase::VolumeBackupPointPhase,
    volume_backup_response::VolumeBackupResponse,
    volume_backup_source_kind::VolumeBackupSourceKind,
    volume_backup_uncovered_reason::VolumeBackupUncoveredReason,
    volume_backup_workspace_accessed_log::VolumeBackupWorkspaceAccessedLog,
    volume_default_level::VolumeDefaultLevel, volume_fill_dto::VolumeFillDto,
    volume_lifecycle_action::VolumeLifecycleAction, volume_lifecycle_log::VolumeLifecycleLog,
    volume_mode::VolumeMode, volume_product::VolumeProduct, volume_response::VolumeResponse,
    volume_restore_mode::VolumeRestoreMode, volume_restore_phase::VolumeRestorePhase,
    volume_restore_response::VolumeRestoreResponse, volume_sort::VolumeSort,
    volumes_page::VolumesPage, volumes_usage_response::VolumesUsageResponse,
    vulnerability_counts::VulnerabilityCounts, vulnerability_export::VulnerabilityExport,
    vulnerability_export_format::VulnerabilityExportFormat,
    vulnerability_export_request::VulnerabilityExportRequest, waiting_kind::WaitingKind,
    wake_wait::WakeWait, warning_severity::WarningSeverity,
    widen_window_request::WidenWindowRequest, widget_chart::WidgetChart,
    widget_health::WidgetHealth, widget_layout::WidgetLayout,
    worker_auto_scaling::WorkerAutoScaling,
    worker_auto_scaling_response::WorkerAutoScalingResponse, workload_detail::WorkloadDetail,
    workload_egress::WorkloadEgress, workload_egress_status::WorkloadEgressStatus,
    workload_item_status::WorkloadItemStatus, workload_kind::WorkloadKind,
    workload_placement_group_ref::WorkloadPlacementGroupRef,
    workload_placement_view::WorkloadPlacementView, workload_ref::WorkloadRef,
    workload_row::WorkloadRow, workload_scan_trigger::WorkloadScanTrigger,
    workload_selector::WorkloadSelector, workload_spread_view::WorkloadSpreadView,
    workload_vulnerabilities_exported_log::WorkloadVulnerabilitiesExportedLog,
    workspace_mode::WorkspaceMode, workstation_agent_request_log::WorkstationAgentRequestLog,
    workstation_file::WorkstationFile, workstation_file_access_log::WorkstationFileAccessLog,
    workstation_file_find_response::WorkstationFileFindResponse,
    workstation_file_op::WorkstationFileOp,
    workstation_preview_session_log::WorkstationPreviewSessionLog,
    workstation_repository_input::WorkstationRepositoryInput,
    workstation_repository_response::WorkstationRepositoryResponse,
    workstation_scm_credential_health::WorkstationScmCredentialHealth,
    workstation_scm_credential_refresh_response::WorkstationScmCredentialRefreshResponse,
    workstation_search_match::WorkstationSearchMatch,
    workstation_search_response::WorkstationSearchResponse,
    workstation_skill_registries_response::WorkstationSkillRegistriesResponse,
    workstation_template_response::WorkstationTemplateResponse,
    workstation_template_scope_dto::WorkstationTemplateScopeDto,
    workstation_terminal_command_log::WorkstationTerminalCommandLog,
    workstation_tool_dto::WorkstationToolDto, write_file_request::WriteFileRequest,
    write_file_response::WriteFileResponse, ygg_approval_rule::YggApprovalRule,
    ygg_approval_view::YggApprovalView, ygg_next_action::YggNextAction, ygg_node_view::YggNodeView,
    ygg_resource_kind::YggResourceKind, ygg_rule::YggRule, ygg_rule_condition::YggRuleCondition,
    ygg_rule_condition_adds_resource_variant::YggRuleConditionAddsResourceVariant,
    ygg_rule_condition_always_variant::YggRuleConditionAlwaysVariant,
    ygg_rule_condition_external_variant::YggRuleConditionExternalVariant,
    ygg_rule_condition_over_budget_variant::YggRuleConditionOverBudgetVariant,
    ygg_rule_condition_uses_model_variant::YggRuleConditionUsesModelVariant,
    ygg_run_status::YggRunStatus, yggdrasil_process_log::YggdrasilProcessLog,
    zone_bucket_options::ZoneBucketOptions,
};

impl crate::request::QueryParamValue for chrono::DateTime<chrono::Utc> {
    fn encode(&self) -> String {
        self.to_rfc3339_opts(chrono::SecondsFormat::AutoSi, true)
    }
}

impl crate::request::QueryParamValue for chrono::NaiveDate {
    fn encode(&self) -> String {
        self.to_string()
    }
}
