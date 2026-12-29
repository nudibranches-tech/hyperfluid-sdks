// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class AuditLogEventType implements ToQueryParam {
    /** The value {@code "data_dock_opa_evaluation"}. */
    public static final AuditLogEventType DATA_DOCK_OPA_EVALUATION =
            new AuditLogEventType("data_dock_opa_evaluation", Value.DATA_DOCK_OPA_EVALUATION);

    /** The value {@code "security_decision"}. */
    public static final AuditLogEventType SECURITY_DECISION =
            new AuditLogEventType("security_decision", Value.SECURITY_DECISION);

    /** The value {@code "console_authz_decision"}. */
    public static final AuditLogEventType CONSOLE_AUTHZ_DECISION =
            new AuditLogEventType("console_authz_decision", Value.CONSOLE_AUTHZ_DECISION);

    /** The value {@code "s3_gateway_decision"}. */
    public static final AuditLogEventType S3_GATEWAY_DECISION =
            new AuditLogEventType("s3_gateway_decision", Value.S3_GATEWAY_DECISION);

    /** The value {@code "authz_organization_policy_revoked"}. */
    public static final AuditLogEventType AUTHZ_ORGANIZATION_POLICY_REVOKED =
            new AuditLogEventType(
                    "authz_organization_policy_revoked", Value.AUTHZ_ORGANIZATION_POLICY_REVOKED);

    /** The value {@code "authz_break_glass_used"}. */
    public static final AuditLogEventType AUTHZ_BREAK_GLASS_USED =
            new AuditLogEventType("authz_break_glass_used", Value.AUTHZ_BREAK_GLASS_USED);

    /** The value {@code "s3_gateway_session_issued"}. */
    public static final AuditLogEventType S3_GATEWAY_SESSION_ISSUED =
            new AuditLogEventType("s3_gateway_session_issued", Value.S3_GATEWAY_SESSION_ISSUED);

    /** The value {@code "s3_gateway_gate_denied"}. */
    public static final AuditLogEventType S3_GATEWAY_GATE_DENIED =
            new AuditLogEventType("s3_gateway_gate_denied", Value.S3_GATEWAY_GATE_DENIED);

    /** The value {@code "s3_gateway_access_summary"}. */
    public static final AuditLogEventType S3_GATEWAY_ACCESS_SUMMARY =
            new AuditLogEventType("s3_gateway_access_summary", Value.S3_GATEWAY_ACCESS_SUMMARY);

    /** The value {@code "s3_gateway_delegated"}. */
    public static final AuditLogEventType S3_GATEWAY_DELEGATED =
            new AuditLogEventType("s3_gateway_delegated", Value.S3_GATEWAY_DELEGATED);

    /** The value {@code "sftp_session"}. */
    public static final AuditLogEventType SFTP_SESSION =
            new AuditLogEventType("sftp_session", Value.SFTP_SESSION);

    /** The value {@code "platform_admin_action"}. */
    public static final AuditLogEventType PLATFORM_ADMIN_ACTION =
            new AuditLogEventType("platform_admin_action", Value.PLATFORM_ADMIN_ACTION);

    /** The value {@code "runtime_security_alert"}. */
    public static final AuditLogEventType RUNTIME_SECURITY_ALERT =
            new AuditLogEventType("runtime_security_alert", Value.RUNTIME_SECURITY_ALERT);

    /** The value {@code "trino_query_completed"}. */
    public static final AuditLogEventType TRINO_QUERY_COMPLETED =
            new AuditLogEventType("trino_query_completed", Value.TRINO_QUERY_COMPLETED);

    /** The value {@code "workstation_agent_request"}. */
    public static final AuditLogEventType WORKSTATION_AGENT_REQUEST =
            new AuditLogEventType("workstation_agent_request", Value.WORKSTATION_AGENT_REQUEST);

    /** The value {@code "workstation_terminal_command"}. */
    public static final AuditLogEventType WORKSTATION_TERMINAL_COMMAND =
            new AuditLogEventType(
                    "workstation_terminal_command", Value.WORKSTATION_TERMINAL_COMMAND);

    /** The value {@code "workstation_preview_session"}. */
    public static final AuditLogEventType WORKSTATION_PREVIEW_SESSION =
            new AuditLogEventType("workstation_preview_session", Value.WORKSTATION_PREVIEW_SESSION);

    /** The value {@code "workstation_file_access"}. */
    public static final AuditLogEventType WORKSTATION_FILE_ACCESS =
            new AuditLogEventType("workstation_file_access", Value.WORKSTATION_FILE_ACCESS);

    /** The value {@code "managed_postgresql_import_created"}. */
    public static final AuditLogEventType MANAGED_POSTGRESQL_IMPORT_CREATED =
            new AuditLogEventType(
                    "managed_postgresql_import_created", Value.MANAGED_POSTGRESQL_IMPORT_CREATED);

    /** The value {@code "virtual_machine_console_session"}. */
    public static final AuditLogEventType VIRTUAL_MACHINE_CONSOLE_SESSION =
            new AuditLogEventType(
                    "virtual_machine_console_session", Value.VIRTUAL_MACHINE_CONSOLE_SESSION);

    /** The value {@code "container_app_image_synced"}. */
    public static final AuditLogEventType CONTAINER_APP_IMAGE_SYNCED =
            new AuditLogEventType("container_app_image_synced", Value.CONTAINER_APP_IMAGE_SYNCED);

    /** The value {@code "object_storage_owner_key_revealed"}. */
    public static final AuditLogEventType OBJECT_STORAGE_OWNER_KEY_REVEALED =
            new AuditLogEventType(
                    "object_storage_owner_key_revealed", Value.OBJECT_STORAGE_OWNER_KEY_REVEALED);

    /** The value {@code "object_storage_usage_collected"}. */
    public static final AuditLogEventType OBJECT_STORAGE_USAGE_COLLECTED =
            new AuditLogEventType(
                    "object_storage_usage_collected", Value.OBJECT_STORAGE_USAGE_COLLECTED);

    /** The value {@code "object_storage_replicated"}. */
    public static final AuditLogEventType OBJECT_STORAGE_REPLICATED =
            new AuditLogEventType("object_storage_replicated", Value.OBJECT_STORAGE_REPLICATED);

    /** The value {@code "scm_credential_changed"}. */
    public static final AuditLogEventType SCM_CREDENTIAL_CHANGED =
            new AuditLogEventType("scm_credential_changed", Value.SCM_CREDENTIAL_CHANGED);

    /** The value {@code "ai_agent_matrix_relogin_requested"}. */
    public static final AuditLogEventType AI_AGENT_MATRIX_RELOGIN_REQUESTED =
            new AuditLogEventType(
                    "ai_agent_matrix_relogin_requested", Value.AI_AGENT_MATRIX_RELOGIN_REQUESTED);

    /** The value {@code "matrix_bot_relogin_requested"}. */
    public static final AuditLogEventType MATRIX_BOT_RELOGIN_REQUESTED =
            new AuditLogEventType(
                    "matrix_bot_relogin_requested", Value.MATRIX_BOT_RELOGIN_REQUESTED);

    /** The value {@code "volume_backup_workspace_accessed"}. */
    public static final AuditLogEventType VOLUME_BACKUP_WORKSPACE_ACCESSED =
            new AuditLogEventType(
                    "volume_backup_workspace_accessed", Value.VOLUME_BACKUP_WORKSPACE_ACCESSED);

    /** The value {@code "volume_backup_action"}. */
    public static final AuditLogEventType VOLUME_BACKUP_ACTION =
            new AuditLogEventType("volume_backup_action", Value.VOLUME_BACKUP_ACTION);

    /** The value {@code "service_link_created"}. */
    public static final AuditLogEventType SERVICE_LINK_CREATED =
            new AuditLogEventType("service_link_created", Value.SERVICE_LINK_CREATED);

    /** The value {@code "service_link_deleted"}. */
    public static final AuditLogEventType SERVICE_LINK_DELETED =
            new AuditLogEventType("service_link_deleted", Value.SERVICE_LINK_DELETED);

    /** The value {@code "network_edge_cut"}. */
    public static final AuditLogEventType NETWORK_EDGE_CUT =
            new AuditLogEventType("network_edge_cut", Value.NETWORK_EDGE_CUT);

    /** The value {@code "network_edge_restored"}. */
    public static final AuditLogEventType NETWORK_EDGE_RESTORED =
            new AuditLogEventType("network_edge_restored", Value.NETWORK_EDGE_RESTORED);

    /** The value {@code "volume_lifecycle"}. */
    public static final AuditLogEventType VOLUME_LIFECYCLE =
            new AuditLogEventType("volume_lifecycle", Value.VOLUME_LIFECYCLE);

    /** The value {@code "virtual_machine_change"}. */
    public static final AuditLogEventType VIRTUAL_MACHINE_CHANGE =
            new AuditLogEventType("virtual_machine_change", Value.VIRTUAL_MACHINE_CHANGE);

    /** The value {@code "archive_transfer"}. */
    public static final AuditLogEventType ARCHIVE_TRANSFER =
            new AuditLogEventType("archive_transfer", Value.ARCHIVE_TRANSFER);

    /** The value {@code "bucket_objects_copy"}. */
    public static final AuditLogEventType BUCKET_OBJECTS_COPY =
            new AuditLogEventType("bucket_objects_copy", Value.BUCKET_OBJECTS_COPY);

    /** The value {@code "bucket_objects_move"}. */
    public static final AuditLogEventType BUCKET_OBJECTS_MOVE =
            new AuditLogEventType("bucket_objects_move", Value.BUCKET_OBJECTS_MOVE);

    /** The value {@code "port_forward"}. */
    public static final AuditLogEventType PORT_FORWARD =
            new AuditLogEventType("port_forward", Value.PORT_FORWARD);

    /** The value {@code "platform_uplink_event"}. */
    public static final AuditLogEventType PLATFORM_UPLINK_EVENT =
            new AuditLogEventType("platform_uplink_event", Value.PLATFORM_UPLINK_EVENT);

    /** The value {@code "service_account_credentials_issued"}. */
    public static final AuditLogEventType SERVICE_ACCOUNT_CREDENTIALS_ISSUED =
            new AuditLogEventType(
                    "service_account_credentials_issued", Value.SERVICE_ACCOUNT_CREDENTIALS_ISSUED);

    /** The value {@code "kafka_data_plane"}. */
    public static final AuditLogEventType KAFKA_DATA_PLANE =
            new AuditLogEventType("kafka_data_plane", Value.KAFKA_DATA_PLANE);

    /** The value {@code "red_team_repository_registered"}. */
    public static final AuditLogEventType RED_TEAM_REPOSITORY_REGISTERED =
            new AuditLogEventType(
                    "red_team_repository_registered", Value.RED_TEAM_REPOSITORY_REGISTERED);

    /** The value {@code "red_team_run_requested"}. */
    public static final AuditLogEventType RED_TEAM_RUN_REQUESTED =
            new AuditLogEventType("red_team_run_requested", Value.RED_TEAM_RUN_REQUESTED);

    /** The value {@code "red_team_run_cancelled"}. */
    public static final AuditLogEventType RED_TEAM_RUN_CANCELLED =
            new AuditLogEventType("red_team_run_cancelled", Value.RED_TEAM_RUN_CANCELLED);

    /** The value {@code "red_team_finding_triaged"}. */
    public static final AuditLogEventType RED_TEAM_FINDING_TRIAGED =
            new AuditLogEventType("red_team_finding_triaged", Value.RED_TEAM_FINDING_TRIAGED);

    /** The value {@code "red_team_findings_exported"}. */
    public static final AuditLogEventType RED_TEAM_FINDINGS_EXPORTED =
            new AuditLogEventType("red_team_findings_exported", Value.RED_TEAM_FINDINGS_EXPORTED);

    /** The value {@code "red_team_finding_handed_off"}. */
    public static final AuditLogEventType RED_TEAM_FINDING_HANDED_OFF =
            new AuditLogEventType("red_team_finding_handed_off", Value.RED_TEAM_FINDING_HANDED_OFF);

    /** The value {@code "red_team_settings_changed"}. */
    public static final AuditLogEventType RED_TEAM_SETTINGS_CHANGED =
            new AuditLogEventType("red_team_settings_changed", Value.RED_TEAM_SETTINGS_CHANGED);

    /** The value {@code "red_team_schedule_disabled"}. */
    public static final AuditLogEventType RED_TEAM_SCHEDULE_DISABLED =
            new AuditLogEventType("red_team_schedule_disabled", Value.RED_TEAM_SCHEDULE_DISABLED);

    /** The value {@code "manifests_applied"}. */
    public static final AuditLogEventType MANIFESTS_APPLIED =
            new AuditLogEventType("manifests_applied", Value.MANIFESTS_APPLIED);

    /** The value {@code "helm_conversion_repository_registered"}. */
    public static final AuditLogEventType HELM_CONVERSION_REPOSITORY_REGISTERED =
            new AuditLogEventType(
                    "helm_conversion_repository_registered",
                    Value.HELM_CONVERSION_REPOSITORY_REGISTERED);

    /** The value {@code "helm_conversion_repository_deleted"}. */
    public static final AuditLogEventType HELM_CONVERSION_REPOSITORY_DELETED =
            new AuditLogEventType(
                    "helm_conversion_repository_deleted", Value.HELM_CONVERSION_REPOSITORY_DELETED);

    /** The value {@code "helm_conversion_pull_requests_consent"}. */
    public static final AuditLogEventType HELM_CONVERSION_PULL_REQUESTS_CONSENT =
            new AuditLogEventType(
                    "helm_conversion_pull_requests_consent",
                    Value.HELM_CONVERSION_PULL_REQUESTS_CONSENT);

    /** The value {@code "helm_conversion_settings_updated"}. */
    public static final AuditLogEventType HELM_CONVERSION_SETTINGS_UPDATED =
            new AuditLogEventType(
                    "helm_conversion_settings_updated", Value.HELM_CONVERSION_SETTINGS_UPDATED);

    /** The value {@code "helm_conversion_run_started"}. */
    public static final AuditLogEventType HELM_CONVERSION_RUN_STARTED =
            new AuditLogEventType("helm_conversion_run_started", Value.HELM_CONVERSION_RUN_STARTED);

    /** The value {@code "helm_conversion_run_cancelled"}. */
    public static final AuditLogEventType HELM_CONVERSION_RUN_CANCELLED =
            new AuditLogEventType(
                    "helm_conversion_run_cancelled", Value.HELM_CONVERSION_RUN_CANCELLED);

    /** The value {@code "helm_conversion_delivery_attempted"}. */
    public static final AuditLogEventType HELM_CONVERSION_DELIVERY_ATTEMPTED =
            new AuditLogEventType(
                    "helm_conversion_delivery_attempted", Value.HELM_CONVERSION_DELIVERY_ATTEMPTED);

    /** The value {@code "helm_conversion_branch_pushed"}. */
    public static final AuditLogEventType HELM_CONVERSION_BRANCH_PUSHED =
            new AuditLogEventType(
                    "helm_conversion_branch_pushed", Value.HELM_CONVERSION_BRANCH_PUSHED);

    /** The value {@code "helm_conversion_pull_request_opened"}. */
    public static final AuditLogEventType HELM_CONVERSION_PULL_REQUEST_OPENED =
            new AuditLogEventType(
                    "helm_conversion_pull_request_opened",
                    Value.HELM_CONVERSION_PULL_REQUEST_OPENED);

    /** The value {@code "helm_conversion_delivery_failed"}. */
    public static final AuditLogEventType HELM_CONVERSION_DELIVERY_FAILED =
            new AuditLogEventType(
                    "helm_conversion_delivery_failed", Value.HELM_CONVERSION_DELIVERY_FAILED);

    /** The value {@code "bucket_created"}. */
    public static final AuditLogEventType BUCKET_CREATED =
            new AuditLogEventType("bucket_created", Value.BUCKET_CREATED);

    /** The value {@code "bucket_object_lock_updated"}. */
    public static final AuditLogEventType BUCKET_OBJECT_LOCK_UPDATED =
            new AuditLogEventType("bucket_object_lock_updated", Value.BUCKET_OBJECT_LOCK_UPDATED);

    /** The value {@code "bucket_lifecycle_updated"}. */
    public static final AuditLogEventType BUCKET_LIFECYCLE_UPDATED =
            new AuditLogEventType("bucket_lifecycle_updated", Value.BUCKET_LIFECYCLE_UPDATED);

    /** The value {@code "sftp_exposure_changed"}. */
    public static final AuditLogEventType SFTP_EXPOSURE_CHANGED =
            new AuditLogEventType("sftp_exposure_changed", Value.SFTP_EXPOSURE_CHANGED);

    /** The value {@code "sftp_account_created"}. */
    public static final AuditLogEventType SFTP_ACCOUNT_CREATED =
            new AuditLogEventType("sftp_account_created", Value.SFTP_ACCOUNT_CREATED);

    /** The value {@code "sftp_account_deleted"}. */
    public static final AuditLogEventType SFTP_ACCOUNT_DELETED =
            new AuditLogEventType("sftp_account_deleted", Value.SFTP_ACCOUNT_DELETED);

    /** The value {@code "sftp_account_updated"}. */
    public static final AuditLogEventType SFTP_ACCOUNT_UPDATED =
            new AuditLogEventType("sftp_account_updated", Value.SFTP_ACCOUNT_UPDATED);

    /** The value {@code "sftp_key_added"}. */
    public static final AuditLogEventType SFTP_KEY_ADDED =
            new AuditLogEventType("sftp_key_added", Value.SFTP_KEY_ADDED);

    /** The value {@code "sftp_key_revoked"}. */
    public static final AuditLogEventType SFTP_KEY_REVOKED =
            new AuditLogEventType("sftp_key_revoked", Value.SFTP_KEY_REVOKED);

    /** The value {@code "managed_postgresql_identity_login_enrolled"}. */
    public static final AuditLogEventType MANAGED_POSTGRESQL_IDENTITY_LOGIN_ENROLLED =
            new AuditLogEventType(
                    "managed_postgresql_identity_login_enrolled",
                    Value.MANAGED_POSTGRESQL_IDENTITY_LOGIN_ENROLLED);

    /** The value {@code "managed_postgresql_identity_login_unenrolled"}. */
    public static final AuditLogEventType MANAGED_POSTGRESQL_IDENTITY_LOGIN_UNENROLLED =
            new AuditLogEventType(
                    "managed_postgresql_identity_login_unenrolled",
                    Value.MANAGED_POSTGRESQL_IDENTITY_LOGIN_UNENROLLED);

    /** The value {@code "managed_postgresql_identity_role_password_cleared"}. */
    public static final AuditLogEventType MANAGED_POSTGRESQL_IDENTITY_ROLE_PASSWORD_CLEARED =
            new AuditLogEventType(
                    "managed_postgresql_identity_role_password_cleared",
                    Value.MANAGED_POSTGRESQL_IDENTITY_ROLE_PASSWORD_CLEARED);

    /** The value {@code "managed_postgresql_temporary_password_issued"}. */
    public static final AuditLogEventType MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_ISSUED =
            new AuditLogEventType(
                    "managed_postgresql_temporary_password_issued",
                    Value.MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_ISSUED);

    /** The value {@code "managed_postgresql_temporary_password_revoked"}. */
    public static final AuditLogEventType MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_REVOKED =
            new AuditLogEventType(
                    "managed_postgresql_temporary_password_revoked",
                    Value.MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_REVOKED);

    /** The value {@code "yggdrasil_process"}. */
    public static final AuditLogEventType YGGDRASIL_PROCESS =
            new AuditLogEventType("yggdrasil_process", Value.YGGDRASIL_PROCESS);

    /** The value {@code "virtual_desktop_session"}. */
    public static final AuditLogEventType VIRTUAL_DESKTOP_SESSION =
            new AuditLogEventType("virtual_desktop_session", Value.VIRTUAL_DESKTOP_SESSION);

    /** The value {@code "virtual_desktop_transport"}. */
    public static final AuditLogEventType VIRTUAL_DESKTOP_TRANSPORT =
            new AuditLogEventType("virtual_desktop_transport", Value.VIRTUAL_DESKTOP_TRANSPORT);

    /** The value {@code "virtual_desktop_channel_rules"}. */
    public static final AuditLogEventType VIRTUAL_DESKTOP_CHANNEL_RULES =
            new AuditLogEventType(
                    "virtual_desktop_channel_rules", Value.VIRTUAL_DESKTOP_CHANNEL_RULES);

    /** The value {@code "virtual_desktop_channel"}. */
    public static final AuditLogEventType VIRTUAL_DESKTOP_CHANNEL =
            new AuditLogEventType("virtual_desktop_channel", Value.VIRTUAL_DESKTOP_CHANNEL);

    /** The value {@code "access_request_created"}. */
    public static final AuditLogEventType ACCESS_REQUEST_CREATED =
            new AuditLogEventType("access_request_created", Value.ACCESS_REQUEST_CREATED);

    /** The value {@code "access_request_approved"}. */
    public static final AuditLogEventType ACCESS_REQUEST_APPROVED =
            new AuditLogEventType("access_request_approved", Value.ACCESS_REQUEST_APPROVED);

    /** The value {@code "access_request_approval_invalidated"}. */
    public static final AuditLogEventType ACCESS_REQUEST_APPROVAL_INVALIDATED =
            new AuditLogEventType(
                    "access_request_approval_invalidated",
                    Value.ACCESS_REQUEST_APPROVAL_INVALIDATED);

    /** The value {@code "access_request_narrowed"}. */
    public static final AuditLogEventType ACCESS_REQUEST_NARROWED =
            new AuditLogEventType("access_request_narrowed", Value.ACCESS_REQUEST_NARROWED);

    /** The value {@code "access_request_rejected"}. */
    public static final AuditLogEventType ACCESS_REQUEST_REJECTED =
            new AuditLogEventType("access_request_rejected", Value.ACCESS_REQUEST_REJECTED);

    /** The value {@code "access_request_cancelled"}. */
    public static final AuditLogEventType ACCESS_REQUEST_CANCELLED =
            new AuditLogEventType("access_request_cancelled", Value.ACCESS_REQUEST_CANCELLED);

    /** The value {@code "access_request_replaced"}. */
    public static final AuditLogEventType ACCESS_REQUEST_REPLACED =
            new AuditLogEventType("access_request_replaced", Value.ACCESS_REQUEST_REPLACED);

    /** The value {@code "access_relinquished"}. */
    public static final AuditLogEventType ACCESS_RELINQUISHED =
            new AuditLogEventType("access_relinquished", Value.ACCESS_RELINQUISHED);

    /** The value {@code "access_request_expired"}. */
    public static final AuditLogEventType ACCESS_REQUEST_EXPIRED =
            new AuditLogEventType("access_request_expired", Value.ACCESS_REQUEST_EXPIRED);

    /** The value {@code "access_request_applied"}. */
    public static final AuditLogEventType ACCESS_REQUEST_APPLIED =
            new AuditLogEventType("access_request_applied", Value.ACCESS_REQUEST_APPLIED);

    /** The value {@code "access_request_apply_failed"}. */
    public static final AuditLogEventType ACCESS_REQUEST_APPLY_FAILED =
            new AuditLogEventType("access_request_apply_failed", Value.ACCESS_REQUEST_APPLY_FAILED);

    /** The value {@code "access_request_retried"}. */
    public static final AuditLogEventType ACCESS_REQUEST_RETRIED =
            new AuditLogEventType("access_request_retried", Value.ACCESS_REQUEST_RETRIED);

    /** The value {@code "access_request_escalated"}. */
    public static final AuditLogEventType ACCESS_REQUEST_ESCALATED =
            new AuditLogEventType("access_request_escalated", Value.ACCESS_REQUEST_ESCALATED);

    /** The value {@code "access_request_platform_approved"}. */
    public static final AuditLogEventType ACCESS_REQUEST_PLATFORM_APPROVED =
            new AuditLogEventType(
                    "access_request_platform_approved", Value.ACCESS_REQUEST_PLATFORM_APPROVED);

    /** The value {@code "quota_temporary_raise_reverted"}. */
    public static final AuditLogEventType QUOTA_TEMPORARY_RAISE_REVERTED =
            new AuditLogEventType(
                    "quota_temporary_raise_reverted", Value.QUOTA_TEMPORARY_RAISE_REVERTED);

    /** The value {@code "approval_rule_changed"}. */
    public static final AuditLogEventType APPROVAL_RULE_CHANGED =
            new AuditLogEventType("approval_rule_changed", Value.APPROVAL_RULE_CHANGED);

    /** The value {@code "temporary_grant_expired"}. */
    public static final AuditLogEventType TEMPORARY_GRANT_EXPIRED =
            new AuditLogEventType("temporary_grant_expired", Value.TEMPORARY_GRANT_EXPIRED);

    /** The value {@code "direct_access_change_bypassed_rule"}. */
    public static final AuditLogEventType DIRECT_ACCESS_CHANGE_BYPASSED_RULE =
            new AuditLogEventType(
                    "direct_access_change_bypassed_rule", Value.DIRECT_ACCESS_CHANGE_BYPASSED_RULE);

    /** The value {@code "direct_access_changed"}. */
    public static final AuditLogEventType DIRECT_ACCESS_CHANGED =
            new AuditLogEventType("direct_access_changed", Value.DIRECT_ACCESS_CHANGED);

    /** The value {@code "direct_access_change_acknowledged"}. */
    public static final AuditLogEventType DIRECT_ACCESS_CHANGE_ACKNOWLEDGED =
            new AuditLogEventType(
                    "direct_access_change_acknowledged", Value.DIRECT_ACCESS_CHANGE_ACKNOWLEDGED);

    /** The value {@code "service_account_sponsor_changed"}. */
    public static final AuditLogEventType SERVICE_ACCOUNT_SPONSOR_CHANGED =
            new AuditLogEventType(
                    "service_account_sponsor_changed", Value.SERVICE_ACCOUNT_SPONSOR_CHANGED);

    /** The value {@code "service_account_sponsor_lost"}. */
    public static final AuditLogEventType SERVICE_ACCOUNT_SPONSOR_LOST =
            new AuditLogEventType(
                    "service_account_sponsor_lost", Value.SERVICE_ACCOUNT_SPONSOR_LOST);

    /** The value {@code "sponsored_access_removed"}. */
    public static final AuditLogEventType SPONSORED_ACCESS_REMOVED =
            new AuditLogEventType("sponsored_access_removed", Value.SPONSORED_ACCESS_REMOVED);

    /** The value {@code "environment_classified"}. */
    public static final AuditLogEventType ENVIRONMENT_CLASSIFIED =
            new AuditLogEventType("environment_classified", Value.ENVIRONMENT_CLASSIFIED);

    /** The value {@code "log_investigation"}. */
    public static final AuditLogEventType LOG_INVESTIGATION =
            new AuditLogEventType("log_investigation", Value.LOG_INVESTIGATION);

    /** The value {@code "code_session_action"}. */
    public static final AuditLogEventType CODE_SESSION_ACTION =
            new AuditLogEventType("code_session_action", Value.CODE_SESSION_ACTION);

    /** The value {@code "argocd_connection_changed"}. */
    public static final AuditLogEventType ARGOCD_CONNECTION_CHANGED =
            new AuditLogEventType("argocd_connection_changed", Value.ARGOCD_CONNECTION_CHANGED);

    /** The value {@code "argocd_sync_requested"}. */
    public static final AuditLogEventType ARGOCD_SYNC_REQUESTED =
            new AuditLogEventType("argocd_sync_requested", Value.ARGOCD_SYNC_REQUESTED);

    /** The value {@code "argocd_auto_sync_paused"}. */
    public static final AuditLogEventType ARGOCD_AUTO_SYNC_PAUSED =
            new AuditLogEventType("argocd_auto_sync_paused", Value.ARGOCD_AUTO_SYNC_PAUSED);

    /** The value {@code "argocd_auto_sync_resumed"}. */
    public static final AuditLogEventType ARGOCD_AUTO_SYNC_RESUMED =
            new AuditLogEventType("argocd_auto_sync_resumed", Value.ARGOCD_AUTO_SYNC_RESUMED);

    /** The value {@code "argocd_revision_changed"}. */
    public static final AuditLogEventType ARGOCD_REVISION_CHANGED =
            new AuditLogEventType("argocd_revision_changed", Value.ARGOCD_REVISION_CHANGED);

    /** The value {@code "argocd_application_deleted"}. */
    public static final AuditLogEventType ARGOCD_APPLICATION_DELETED =
            new AuditLogEventType("argocd_application_deleted", Value.ARGOCD_APPLICATION_DELETED);

    /** The value {@code "mcp_tool_call"}. */
    public static final AuditLogEventType MCP_TOOL_CALL =
            new AuditLogEventType("mcp_tool_call", Value.MCP_TOOL_CALL);

    /** The value {@code "mcp_gateway_call"}. */
    public static final AuditLogEventType MCP_GATEWAY_CALL =
            new AuditLogEventType("mcp_gateway_call", Value.MCP_GATEWAY_CALL);

    /** The value {@code "federation_peer_call"}. */
    public static final AuditLogEventType FEDERATION_PEER_CALL =
            new AuditLogEventType("federation_peer_call", Value.FEDERATION_PEER_CALL);

    /** The value {@code "security_rule_changed"}. */
    public static final AuditLogEventType SECURITY_RULE_CHANGED =
            new AuditLogEventType("security_rule_changed", Value.SECURITY_RULE_CHANGED);

    /** The value {@code "cve_rule_changed"}. */
    public static final AuditLogEventType CVE_RULE_CHANGED =
            new AuditLogEventType("cve_rule_changed", Value.CVE_RULE_CHANGED);

    /** The value {@code "workload_vulnerabilities_exported"}. */
    public static final AuditLogEventType WORKLOAD_VULNERABILITIES_EXPORTED =
            new AuditLogEventType(
                    "workload_vulnerabilities_exported", Value.WORKLOAD_VULNERABILITIES_EXPORTED);

    /** The value {@code "mcp_server_changed"}. */
    public static final AuditLogEventType MCP_SERVER_CHANGED =
            new AuditLogEventType("mcp_server_changed", Value.MCP_SERVER_CHANGED);

    /** The value {@code "tags_rewrite"}. */
    public static final AuditLogEventType TAGS_REWRITE =
            new AuditLogEventType("tags_rewrite", Value.TAGS_REWRITE);

    /** The value {@code "egress_list_changed"}. */
    public static final AuditLogEventType EGRESS_LIST_CHANGED =
            new AuditLogEventType("egress_list_changed", Value.EGRESS_LIST_CHANGED);

    /** The value {@code "egress_item_reviewed"}. */
    public static final AuditLogEventType EGRESS_ITEM_REVIEWED =
            new AuditLogEventType("egress_item_reviewed", Value.EGRESS_ITEM_REVIEWED);

    /** The value {@code "egress_organization_list_changed"}. */
    public static final AuditLogEventType EGRESS_ORGANIZATION_LIST_CHANGED =
            new AuditLogEventType(
                    "egress_organization_list_changed", Value.EGRESS_ORGANIZATION_LIST_CHANGED);

    /** The value {@code "egress_environment_list_changed"}. */
    public static final AuditLogEventType EGRESS_ENVIRONMENT_LIST_CHANGED =
            new AuditLogEventType(
                    "egress_environment_list_changed", Value.EGRESS_ENVIRONMENT_LIST_CHANGED);

    /** The value {@code "egress_offer_accepted"}. */
    public static final AuditLogEventType EGRESS_OFFER_ACCEPTED =
            new AuditLogEventType("egress_offer_accepted", Value.EGRESS_OFFER_ACCEPTED);

    /** The value {@code "egress_entry_expiring"}. */
    public static final AuditLogEventType EGRESS_ENTRY_EXPIRING =
            new AuditLogEventType("egress_entry_expiring", Value.EGRESS_ENTRY_EXPIRING);

    /** The value {@code "egress_entry_expired"}. */
    public static final AuditLogEventType EGRESS_ENTRY_EXPIRED =
            new AuditLogEventType("egress_entry_expired", Value.EGRESS_ENTRY_EXPIRED);

    private static final Map<String, AuditLogEventType> constants =
            Map.ofEntries(
                    Map.entry("data_dock_opa_evaluation", DATA_DOCK_OPA_EVALUATION),
                    Map.entry("security_decision", SECURITY_DECISION),
                    Map.entry("console_authz_decision", CONSOLE_AUTHZ_DECISION),
                    Map.entry("s3_gateway_decision", S3_GATEWAY_DECISION),
                    Map.entry(
                            "authz_organization_policy_revoked", AUTHZ_ORGANIZATION_POLICY_REVOKED),
                    Map.entry("authz_break_glass_used", AUTHZ_BREAK_GLASS_USED),
                    Map.entry("s3_gateway_session_issued", S3_GATEWAY_SESSION_ISSUED),
                    Map.entry("s3_gateway_gate_denied", S3_GATEWAY_GATE_DENIED),
                    Map.entry("s3_gateway_access_summary", S3_GATEWAY_ACCESS_SUMMARY),
                    Map.entry("s3_gateway_delegated", S3_GATEWAY_DELEGATED),
                    Map.entry("sftp_session", SFTP_SESSION),
                    Map.entry("platform_admin_action", PLATFORM_ADMIN_ACTION),
                    Map.entry("runtime_security_alert", RUNTIME_SECURITY_ALERT),
                    Map.entry("trino_query_completed", TRINO_QUERY_COMPLETED),
                    Map.entry("workstation_agent_request", WORKSTATION_AGENT_REQUEST),
                    Map.entry("workstation_terminal_command", WORKSTATION_TERMINAL_COMMAND),
                    Map.entry("workstation_preview_session", WORKSTATION_PREVIEW_SESSION),
                    Map.entry("workstation_file_access", WORKSTATION_FILE_ACCESS),
                    Map.entry(
                            "managed_postgresql_import_created", MANAGED_POSTGRESQL_IMPORT_CREATED),
                    Map.entry("virtual_machine_console_session", VIRTUAL_MACHINE_CONSOLE_SESSION),
                    Map.entry("container_app_image_synced", CONTAINER_APP_IMAGE_SYNCED),
                    Map.entry(
                            "object_storage_owner_key_revealed", OBJECT_STORAGE_OWNER_KEY_REVEALED),
                    Map.entry("object_storage_usage_collected", OBJECT_STORAGE_USAGE_COLLECTED),
                    Map.entry("object_storage_replicated", OBJECT_STORAGE_REPLICATED),
                    Map.entry("scm_credential_changed", SCM_CREDENTIAL_CHANGED),
                    Map.entry(
                            "ai_agent_matrix_relogin_requested", AI_AGENT_MATRIX_RELOGIN_REQUESTED),
                    Map.entry("matrix_bot_relogin_requested", MATRIX_BOT_RELOGIN_REQUESTED),
                    Map.entry("volume_backup_workspace_accessed", VOLUME_BACKUP_WORKSPACE_ACCESSED),
                    Map.entry("volume_backup_action", VOLUME_BACKUP_ACTION),
                    Map.entry("service_link_created", SERVICE_LINK_CREATED),
                    Map.entry("service_link_deleted", SERVICE_LINK_DELETED),
                    Map.entry("network_edge_cut", NETWORK_EDGE_CUT),
                    Map.entry("network_edge_restored", NETWORK_EDGE_RESTORED),
                    Map.entry("volume_lifecycle", VOLUME_LIFECYCLE),
                    Map.entry("virtual_machine_change", VIRTUAL_MACHINE_CHANGE),
                    Map.entry("archive_transfer", ARCHIVE_TRANSFER),
                    Map.entry("bucket_objects_copy", BUCKET_OBJECTS_COPY),
                    Map.entry("bucket_objects_move", BUCKET_OBJECTS_MOVE),
                    Map.entry("port_forward", PORT_FORWARD),
                    Map.entry("platform_uplink_event", PLATFORM_UPLINK_EVENT),
                    Map.entry(
                            "service_account_credentials_issued",
                            SERVICE_ACCOUNT_CREDENTIALS_ISSUED),
                    Map.entry("kafka_data_plane", KAFKA_DATA_PLANE),
                    Map.entry("red_team_repository_registered", RED_TEAM_REPOSITORY_REGISTERED),
                    Map.entry("red_team_run_requested", RED_TEAM_RUN_REQUESTED),
                    Map.entry("red_team_run_cancelled", RED_TEAM_RUN_CANCELLED),
                    Map.entry("red_team_finding_triaged", RED_TEAM_FINDING_TRIAGED),
                    Map.entry("red_team_findings_exported", RED_TEAM_FINDINGS_EXPORTED),
                    Map.entry("red_team_finding_handed_off", RED_TEAM_FINDING_HANDED_OFF),
                    Map.entry("red_team_settings_changed", RED_TEAM_SETTINGS_CHANGED),
                    Map.entry("red_team_schedule_disabled", RED_TEAM_SCHEDULE_DISABLED),
                    Map.entry("manifests_applied", MANIFESTS_APPLIED),
                    Map.entry(
                            "helm_conversion_repository_registered",
                            HELM_CONVERSION_REPOSITORY_REGISTERED),
                    Map.entry(
                            "helm_conversion_repository_deleted",
                            HELM_CONVERSION_REPOSITORY_DELETED),
                    Map.entry(
                            "helm_conversion_pull_requests_consent",
                            HELM_CONVERSION_PULL_REQUESTS_CONSENT),
                    Map.entry("helm_conversion_settings_updated", HELM_CONVERSION_SETTINGS_UPDATED),
                    Map.entry("helm_conversion_run_started", HELM_CONVERSION_RUN_STARTED),
                    Map.entry("helm_conversion_run_cancelled", HELM_CONVERSION_RUN_CANCELLED),
                    Map.entry(
                            "helm_conversion_delivery_attempted",
                            HELM_CONVERSION_DELIVERY_ATTEMPTED),
                    Map.entry("helm_conversion_branch_pushed", HELM_CONVERSION_BRANCH_PUSHED),
                    Map.entry(
                            "helm_conversion_pull_request_opened",
                            HELM_CONVERSION_PULL_REQUEST_OPENED),
                    Map.entry("helm_conversion_delivery_failed", HELM_CONVERSION_DELIVERY_FAILED),
                    Map.entry("bucket_created", BUCKET_CREATED),
                    Map.entry("bucket_object_lock_updated", BUCKET_OBJECT_LOCK_UPDATED),
                    Map.entry("bucket_lifecycle_updated", BUCKET_LIFECYCLE_UPDATED),
                    Map.entry("sftp_exposure_changed", SFTP_EXPOSURE_CHANGED),
                    Map.entry("sftp_account_created", SFTP_ACCOUNT_CREATED),
                    Map.entry("sftp_account_deleted", SFTP_ACCOUNT_DELETED),
                    Map.entry("sftp_account_updated", SFTP_ACCOUNT_UPDATED),
                    Map.entry("sftp_key_added", SFTP_KEY_ADDED),
                    Map.entry("sftp_key_revoked", SFTP_KEY_REVOKED),
                    Map.entry(
                            "managed_postgresql_identity_login_enrolled",
                            MANAGED_POSTGRESQL_IDENTITY_LOGIN_ENROLLED),
                    Map.entry(
                            "managed_postgresql_identity_login_unenrolled",
                            MANAGED_POSTGRESQL_IDENTITY_LOGIN_UNENROLLED),
                    Map.entry(
                            "managed_postgresql_identity_role_password_cleared",
                            MANAGED_POSTGRESQL_IDENTITY_ROLE_PASSWORD_CLEARED),
                    Map.entry(
                            "managed_postgresql_temporary_password_issued",
                            MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_ISSUED),
                    Map.entry(
                            "managed_postgresql_temporary_password_revoked",
                            MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_REVOKED),
                    Map.entry("yggdrasil_process", YGGDRASIL_PROCESS),
                    Map.entry("virtual_desktop_session", VIRTUAL_DESKTOP_SESSION),
                    Map.entry("virtual_desktop_transport", VIRTUAL_DESKTOP_TRANSPORT),
                    Map.entry("virtual_desktop_channel_rules", VIRTUAL_DESKTOP_CHANNEL_RULES),
                    Map.entry("virtual_desktop_channel", VIRTUAL_DESKTOP_CHANNEL),
                    Map.entry("access_request_created", ACCESS_REQUEST_CREATED),
                    Map.entry("access_request_approved", ACCESS_REQUEST_APPROVED),
                    Map.entry(
                            "access_request_approval_invalidated",
                            ACCESS_REQUEST_APPROVAL_INVALIDATED),
                    Map.entry("access_request_narrowed", ACCESS_REQUEST_NARROWED),
                    Map.entry("access_request_rejected", ACCESS_REQUEST_REJECTED),
                    Map.entry("access_request_cancelled", ACCESS_REQUEST_CANCELLED),
                    Map.entry("access_request_replaced", ACCESS_REQUEST_REPLACED),
                    Map.entry("access_relinquished", ACCESS_RELINQUISHED),
                    Map.entry("access_request_expired", ACCESS_REQUEST_EXPIRED),
                    Map.entry("access_request_applied", ACCESS_REQUEST_APPLIED),
                    Map.entry("access_request_apply_failed", ACCESS_REQUEST_APPLY_FAILED),
                    Map.entry("access_request_retried", ACCESS_REQUEST_RETRIED),
                    Map.entry("access_request_escalated", ACCESS_REQUEST_ESCALATED),
                    Map.entry("access_request_platform_approved", ACCESS_REQUEST_PLATFORM_APPROVED),
                    Map.entry("quota_temporary_raise_reverted", QUOTA_TEMPORARY_RAISE_REVERTED),
                    Map.entry("approval_rule_changed", APPROVAL_RULE_CHANGED),
                    Map.entry("temporary_grant_expired", TEMPORARY_GRANT_EXPIRED),
                    Map.entry(
                            "direct_access_change_bypassed_rule",
                            DIRECT_ACCESS_CHANGE_BYPASSED_RULE),
                    Map.entry("direct_access_changed", DIRECT_ACCESS_CHANGED),
                    Map.entry(
                            "direct_access_change_acknowledged", DIRECT_ACCESS_CHANGE_ACKNOWLEDGED),
                    Map.entry("service_account_sponsor_changed", SERVICE_ACCOUNT_SPONSOR_CHANGED),
                    Map.entry("service_account_sponsor_lost", SERVICE_ACCOUNT_SPONSOR_LOST),
                    Map.entry("sponsored_access_removed", SPONSORED_ACCESS_REMOVED),
                    Map.entry("environment_classified", ENVIRONMENT_CLASSIFIED),
                    Map.entry("log_investigation", LOG_INVESTIGATION),
                    Map.entry("code_session_action", CODE_SESSION_ACTION),
                    Map.entry("argocd_connection_changed", ARGOCD_CONNECTION_CHANGED),
                    Map.entry("argocd_sync_requested", ARGOCD_SYNC_REQUESTED),
                    Map.entry("argocd_auto_sync_paused", ARGOCD_AUTO_SYNC_PAUSED),
                    Map.entry("argocd_auto_sync_resumed", ARGOCD_AUTO_SYNC_RESUMED),
                    Map.entry("argocd_revision_changed", ARGOCD_REVISION_CHANGED),
                    Map.entry("argocd_application_deleted", ARGOCD_APPLICATION_DELETED),
                    Map.entry("mcp_tool_call", MCP_TOOL_CALL),
                    Map.entry("mcp_gateway_call", MCP_GATEWAY_CALL),
                    Map.entry("federation_peer_call", FEDERATION_PEER_CALL),
                    Map.entry("security_rule_changed", SECURITY_RULE_CHANGED),
                    Map.entry("cve_rule_changed", CVE_RULE_CHANGED),
                    Map.entry(
                            "workload_vulnerabilities_exported", WORKLOAD_VULNERABILITIES_EXPORTED),
                    Map.entry("mcp_server_changed", MCP_SERVER_CHANGED),
                    Map.entry("tags_rewrite", TAGS_REWRITE),
                    Map.entry("egress_list_changed", EGRESS_LIST_CHANGED),
                    Map.entry("egress_item_reviewed", EGRESS_ITEM_REVIEWED),
                    Map.entry("egress_organization_list_changed", EGRESS_ORGANIZATION_LIST_CHANGED),
                    Map.entry("egress_environment_list_changed", EGRESS_ENVIRONMENT_LIST_CHANGED),
                    Map.entry("egress_offer_accepted", EGRESS_OFFER_ACCEPTED),
                    Map.entry("egress_entry_expiring", EGRESS_ENTRY_EXPIRING),
                    Map.entry("egress_entry_expired", EGRESS_ENTRY_EXPIRED));

    private final String value;
    private final Value variant;

    private AuditLogEventType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AuditLogEventType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AuditLogEventType of(String value) {
        AuditLogEventType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AuditLogEventType(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown AuditLogEventType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AuditLogEventType
                && Objects.equals(value, ((AuditLogEventType) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code DATA_DOCK_OPA_EVALUATION} constant. */
        DATA_DOCK_OPA_EVALUATION,
        /** The {@code SECURITY_DECISION} constant. */
        SECURITY_DECISION,
        /** The {@code CONSOLE_AUTHZ_DECISION} constant. */
        CONSOLE_AUTHZ_DECISION,
        /** The {@code S3_GATEWAY_DECISION} constant. */
        S3_GATEWAY_DECISION,
        /** The {@code AUTHZ_ORGANIZATION_POLICY_REVOKED} constant. */
        AUTHZ_ORGANIZATION_POLICY_REVOKED,
        /** The {@code AUTHZ_BREAK_GLASS_USED} constant. */
        AUTHZ_BREAK_GLASS_USED,
        /** The {@code S3_GATEWAY_SESSION_ISSUED} constant. */
        S3_GATEWAY_SESSION_ISSUED,
        /** The {@code S3_GATEWAY_GATE_DENIED} constant. */
        S3_GATEWAY_GATE_DENIED,
        /** The {@code S3_GATEWAY_ACCESS_SUMMARY} constant. */
        S3_GATEWAY_ACCESS_SUMMARY,
        /** The {@code S3_GATEWAY_DELEGATED} constant. */
        S3_GATEWAY_DELEGATED,
        /** The {@code SFTP_SESSION} constant. */
        SFTP_SESSION,
        /** The {@code PLATFORM_ADMIN_ACTION} constant. */
        PLATFORM_ADMIN_ACTION,
        /** The {@code RUNTIME_SECURITY_ALERT} constant. */
        RUNTIME_SECURITY_ALERT,
        /** The {@code TRINO_QUERY_COMPLETED} constant. */
        TRINO_QUERY_COMPLETED,
        /** The {@code WORKSTATION_AGENT_REQUEST} constant. */
        WORKSTATION_AGENT_REQUEST,
        /** The {@code WORKSTATION_TERMINAL_COMMAND} constant. */
        WORKSTATION_TERMINAL_COMMAND,
        /** The {@code WORKSTATION_PREVIEW_SESSION} constant. */
        WORKSTATION_PREVIEW_SESSION,
        /** The {@code WORKSTATION_FILE_ACCESS} constant. */
        WORKSTATION_FILE_ACCESS,
        /** The {@code MANAGED_POSTGRESQL_IMPORT_CREATED} constant. */
        MANAGED_POSTGRESQL_IMPORT_CREATED,
        /** The {@code VIRTUAL_MACHINE_CONSOLE_SESSION} constant. */
        VIRTUAL_MACHINE_CONSOLE_SESSION,
        /** The {@code CONTAINER_APP_IMAGE_SYNCED} constant. */
        CONTAINER_APP_IMAGE_SYNCED,
        /** The {@code OBJECT_STORAGE_OWNER_KEY_REVEALED} constant. */
        OBJECT_STORAGE_OWNER_KEY_REVEALED,
        /** The {@code OBJECT_STORAGE_USAGE_COLLECTED} constant. */
        OBJECT_STORAGE_USAGE_COLLECTED,
        /** The {@code OBJECT_STORAGE_REPLICATED} constant. */
        OBJECT_STORAGE_REPLICATED,
        /** The {@code SCM_CREDENTIAL_CHANGED} constant. */
        SCM_CREDENTIAL_CHANGED,
        /** The {@code AI_AGENT_MATRIX_RELOGIN_REQUESTED} constant. */
        AI_AGENT_MATRIX_RELOGIN_REQUESTED,
        /** The {@code MATRIX_BOT_RELOGIN_REQUESTED} constant. */
        MATRIX_BOT_RELOGIN_REQUESTED,
        /** The {@code VOLUME_BACKUP_WORKSPACE_ACCESSED} constant. */
        VOLUME_BACKUP_WORKSPACE_ACCESSED,
        /** The {@code VOLUME_BACKUP_ACTION} constant. */
        VOLUME_BACKUP_ACTION,
        /** The {@code SERVICE_LINK_CREATED} constant. */
        SERVICE_LINK_CREATED,
        /** The {@code SERVICE_LINK_DELETED} constant. */
        SERVICE_LINK_DELETED,
        /** The {@code NETWORK_EDGE_CUT} constant. */
        NETWORK_EDGE_CUT,
        /** The {@code NETWORK_EDGE_RESTORED} constant. */
        NETWORK_EDGE_RESTORED,
        /** The {@code VOLUME_LIFECYCLE} constant. */
        VOLUME_LIFECYCLE,
        /** The {@code VIRTUAL_MACHINE_CHANGE} constant. */
        VIRTUAL_MACHINE_CHANGE,
        /** The {@code ARCHIVE_TRANSFER} constant. */
        ARCHIVE_TRANSFER,
        /** The {@code BUCKET_OBJECTS_COPY} constant. */
        BUCKET_OBJECTS_COPY,
        /** The {@code BUCKET_OBJECTS_MOVE} constant. */
        BUCKET_OBJECTS_MOVE,
        /** The {@code PORT_FORWARD} constant. */
        PORT_FORWARD,
        /** The {@code PLATFORM_UPLINK_EVENT} constant. */
        PLATFORM_UPLINK_EVENT,
        /** The {@code SERVICE_ACCOUNT_CREDENTIALS_ISSUED} constant. */
        SERVICE_ACCOUNT_CREDENTIALS_ISSUED,
        /** The {@code KAFKA_DATA_PLANE} constant. */
        KAFKA_DATA_PLANE,
        /** The {@code RED_TEAM_REPOSITORY_REGISTERED} constant. */
        RED_TEAM_REPOSITORY_REGISTERED,
        /** The {@code RED_TEAM_RUN_REQUESTED} constant. */
        RED_TEAM_RUN_REQUESTED,
        /** The {@code RED_TEAM_RUN_CANCELLED} constant. */
        RED_TEAM_RUN_CANCELLED,
        /** The {@code RED_TEAM_FINDING_TRIAGED} constant. */
        RED_TEAM_FINDING_TRIAGED,
        /** The {@code RED_TEAM_FINDINGS_EXPORTED} constant. */
        RED_TEAM_FINDINGS_EXPORTED,
        /** The {@code RED_TEAM_FINDING_HANDED_OFF} constant. */
        RED_TEAM_FINDING_HANDED_OFF,
        /** The {@code RED_TEAM_SETTINGS_CHANGED} constant. */
        RED_TEAM_SETTINGS_CHANGED,
        /** The {@code RED_TEAM_SCHEDULE_DISABLED} constant. */
        RED_TEAM_SCHEDULE_DISABLED,
        /** The {@code MANIFESTS_APPLIED} constant. */
        MANIFESTS_APPLIED,
        /** The {@code HELM_CONVERSION_REPOSITORY_REGISTERED} constant. */
        HELM_CONVERSION_REPOSITORY_REGISTERED,
        /** The {@code HELM_CONVERSION_REPOSITORY_DELETED} constant. */
        HELM_CONVERSION_REPOSITORY_DELETED,
        /** The {@code HELM_CONVERSION_PULL_REQUESTS_CONSENT} constant. */
        HELM_CONVERSION_PULL_REQUESTS_CONSENT,
        /** The {@code HELM_CONVERSION_SETTINGS_UPDATED} constant. */
        HELM_CONVERSION_SETTINGS_UPDATED,
        /** The {@code HELM_CONVERSION_RUN_STARTED} constant. */
        HELM_CONVERSION_RUN_STARTED,
        /** The {@code HELM_CONVERSION_RUN_CANCELLED} constant. */
        HELM_CONVERSION_RUN_CANCELLED,
        /** The {@code HELM_CONVERSION_DELIVERY_ATTEMPTED} constant. */
        HELM_CONVERSION_DELIVERY_ATTEMPTED,
        /** The {@code HELM_CONVERSION_BRANCH_PUSHED} constant. */
        HELM_CONVERSION_BRANCH_PUSHED,
        /** The {@code HELM_CONVERSION_PULL_REQUEST_OPENED} constant. */
        HELM_CONVERSION_PULL_REQUEST_OPENED,
        /** The {@code HELM_CONVERSION_DELIVERY_FAILED} constant. */
        HELM_CONVERSION_DELIVERY_FAILED,
        /** The {@code BUCKET_CREATED} constant. */
        BUCKET_CREATED,
        /** The {@code BUCKET_OBJECT_LOCK_UPDATED} constant. */
        BUCKET_OBJECT_LOCK_UPDATED,
        /** The {@code BUCKET_LIFECYCLE_UPDATED} constant. */
        BUCKET_LIFECYCLE_UPDATED,
        /** The {@code SFTP_EXPOSURE_CHANGED} constant. */
        SFTP_EXPOSURE_CHANGED,
        /** The {@code SFTP_ACCOUNT_CREATED} constant. */
        SFTP_ACCOUNT_CREATED,
        /** The {@code SFTP_ACCOUNT_DELETED} constant. */
        SFTP_ACCOUNT_DELETED,
        /** The {@code SFTP_ACCOUNT_UPDATED} constant. */
        SFTP_ACCOUNT_UPDATED,
        /** The {@code SFTP_KEY_ADDED} constant. */
        SFTP_KEY_ADDED,
        /** The {@code SFTP_KEY_REVOKED} constant. */
        SFTP_KEY_REVOKED,
        /** The {@code MANAGED_POSTGRESQL_IDENTITY_LOGIN_ENROLLED} constant. */
        MANAGED_POSTGRESQL_IDENTITY_LOGIN_ENROLLED,
        /** The {@code MANAGED_POSTGRESQL_IDENTITY_LOGIN_UNENROLLED} constant. */
        MANAGED_POSTGRESQL_IDENTITY_LOGIN_UNENROLLED,
        /** The {@code MANAGED_POSTGRESQL_IDENTITY_ROLE_PASSWORD_CLEARED} constant. */
        MANAGED_POSTGRESQL_IDENTITY_ROLE_PASSWORD_CLEARED,
        /** The {@code MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_ISSUED} constant. */
        MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_ISSUED,
        /** The {@code MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_REVOKED} constant. */
        MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_REVOKED,
        /** The {@code YGGDRASIL_PROCESS} constant. */
        YGGDRASIL_PROCESS,
        /** The {@code VIRTUAL_DESKTOP_SESSION} constant. */
        VIRTUAL_DESKTOP_SESSION,
        /** The {@code VIRTUAL_DESKTOP_TRANSPORT} constant. */
        VIRTUAL_DESKTOP_TRANSPORT,
        /** The {@code VIRTUAL_DESKTOP_CHANNEL_RULES} constant. */
        VIRTUAL_DESKTOP_CHANNEL_RULES,
        /** The {@code VIRTUAL_DESKTOP_CHANNEL} constant. */
        VIRTUAL_DESKTOP_CHANNEL,
        /** The {@code ACCESS_REQUEST_CREATED} constant. */
        ACCESS_REQUEST_CREATED,
        /** The {@code ACCESS_REQUEST_APPROVED} constant. */
        ACCESS_REQUEST_APPROVED,
        /** The {@code ACCESS_REQUEST_APPROVAL_INVALIDATED} constant. */
        ACCESS_REQUEST_APPROVAL_INVALIDATED,
        /** The {@code ACCESS_REQUEST_NARROWED} constant. */
        ACCESS_REQUEST_NARROWED,
        /** The {@code ACCESS_REQUEST_REJECTED} constant. */
        ACCESS_REQUEST_REJECTED,
        /** The {@code ACCESS_REQUEST_CANCELLED} constant. */
        ACCESS_REQUEST_CANCELLED,
        /** The {@code ACCESS_REQUEST_REPLACED} constant. */
        ACCESS_REQUEST_REPLACED,
        /** The {@code ACCESS_RELINQUISHED} constant. */
        ACCESS_RELINQUISHED,
        /** The {@code ACCESS_REQUEST_EXPIRED} constant. */
        ACCESS_REQUEST_EXPIRED,
        /** The {@code ACCESS_REQUEST_APPLIED} constant. */
        ACCESS_REQUEST_APPLIED,
        /** The {@code ACCESS_REQUEST_APPLY_FAILED} constant. */
        ACCESS_REQUEST_APPLY_FAILED,
        /** The {@code ACCESS_REQUEST_RETRIED} constant. */
        ACCESS_REQUEST_RETRIED,
        /** The {@code ACCESS_REQUEST_ESCALATED} constant. */
        ACCESS_REQUEST_ESCALATED,
        /** The {@code ACCESS_REQUEST_PLATFORM_APPROVED} constant. */
        ACCESS_REQUEST_PLATFORM_APPROVED,
        /** The {@code QUOTA_TEMPORARY_RAISE_REVERTED} constant. */
        QUOTA_TEMPORARY_RAISE_REVERTED,
        /** The {@code APPROVAL_RULE_CHANGED} constant. */
        APPROVAL_RULE_CHANGED,
        /** The {@code TEMPORARY_GRANT_EXPIRED} constant. */
        TEMPORARY_GRANT_EXPIRED,
        /** The {@code DIRECT_ACCESS_CHANGE_BYPASSED_RULE} constant. */
        DIRECT_ACCESS_CHANGE_BYPASSED_RULE,
        /** The {@code DIRECT_ACCESS_CHANGED} constant. */
        DIRECT_ACCESS_CHANGED,
        /** The {@code DIRECT_ACCESS_CHANGE_ACKNOWLEDGED} constant. */
        DIRECT_ACCESS_CHANGE_ACKNOWLEDGED,
        /** The {@code SERVICE_ACCOUNT_SPONSOR_CHANGED} constant. */
        SERVICE_ACCOUNT_SPONSOR_CHANGED,
        /** The {@code SERVICE_ACCOUNT_SPONSOR_LOST} constant. */
        SERVICE_ACCOUNT_SPONSOR_LOST,
        /** The {@code SPONSORED_ACCESS_REMOVED} constant. */
        SPONSORED_ACCESS_REMOVED,
        /** The {@code ENVIRONMENT_CLASSIFIED} constant. */
        ENVIRONMENT_CLASSIFIED,
        /** The {@code LOG_INVESTIGATION} constant. */
        LOG_INVESTIGATION,
        /** The {@code CODE_SESSION_ACTION} constant. */
        CODE_SESSION_ACTION,
        /** The {@code ARGOCD_CONNECTION_CHANGED} constant. */
        ARGOCD_CONNECTION_CHANGED,
        /** The {@code ARGOCD_SYNC_REQUESTED} constant. */
        ARGOCD_SYNC_REQUESTED,
        /** The {@code ARGOCD_AUTO_SYNC_PAUSED} constant. */
        ARGOCD_AUTO_SYNC_PAUSED,
        /** The {@code ARGOCD_AUTO_SYNC_RESUMED} constant. */
        ARGOCD_AUTO_SYNC_RESUMED,
        /** The {@code ARGOCD_REVISION_CHANGED} constant. */
        ARGOCD_REVISION_CHANGED,
        /** The {@code ARGOCD_APPLICATION_DELETED} constant. */
        ARGOCD_APPLICATION_DELETED,
        /** The {@code MCP_TOOL_CALL} constant. */
        MCP_TOOL_CALL,
        /** The {@code MCP_GATEWAY_CALL} constant. */
        MCP_GATEWAY_CALL,
        /** The {@code FEDERATION_PEER_CALL} constant. */
        FEDERATION_PEER_CALL,
        /** The {@code SECURITY_RULE_CHANGED} constant. */
        SECURITY_RULE_CHANGED,
        /** The {@code CVE_RULE_CHANGED} constant. */
        CVE_RULE_CHANGED,
        /** The {@code WORKLOAD_VULNERABILITIES_EXPORTED} constant. */
        WORKLOAD_VULNERABILITIES_EXPORTED,
        /** The {@code MCP_SERVER_CHANGED} constant. */
        MCP_SERVER_CHANGED,
        /** The {@code TAGS_REWRITE} constant. */
        TAGS_REWRITE,
        /** The {@code EGRESS_LIST_CHANGED} constant. */
        EGRESS_LIST_CHANGED,
        /** The {@code EGRESS_ITEM_REVIEWED} constant. */
        EGRESS_ITEM_REVIEWED,
        /** The {@code EGRESS_ORGANIZATION_LIST_CHANGED} constant. */
        EGRESS_ORGANIZATION_LIST_CHANGED,
        /** The {@code EGRESS_ENVIRONMENT_LIST_CHANGED} constant. */
        EGRESS_ENVIRONMENT_LIST_CHANGED,
        /** The {@code EGRESS_OFFER_ACCEPTED} constant. */
        EGRESS_OFFER_ACCEPTED,
        /** The {@code EGRESS_ENTRY_EXPIRING} constant. */
        EGRESS_ENTRY_EXPIRING,
        /** The {@code EGRESS_ENTRY_EXPIRED} constant. */
        EGRESS_ENTRY_EXPIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DATA_DOCK_OPA_EVALUATION} constant. */
        DATA_DOCK_OPA_EVALUATION,
        /** The {@code SECURITY_DECISION} constant. */
        SECURITY_DECISION,
        /** The {@code CONSOLE_AUTHZ_DECISION} constant. */
        CONSOLE_AUTHZ_DECISION,
        /** The {@code S3_GATEWAY_DECISION} constant. */
        S3_GATEWAY_DECISION,
        /** The {@code AUTHZ_ORGANIZATION_POLICY_REVOKED} constant. */
        AUTHZ_ORGANIZATION_POLICY_REVOKED,
        /** The {@code AUTHZ_BREAK_GLASS_USED} constant. */
        AUTHZ_BREAK_GLASS_USED,
        /** The {@code S3_GATEWAY_SESSION_ISSUED} constant. */
        S3_GATEWAY_SESSION_ISSUED,
        /** The {@code S3_GATEWAY_GATE_DENIED} constant. */
        S3_GATEWAY_GATE_DENIED,
        /** The {@code S3_GATEWAY_ACCESS_SUMMARY} constant. */
        S3_GATEWAY_ACCESS_SUMMARY,
        /** The {@code S3_GATEWAY_DELEGATED} constant. */
        S3_GATEWAY_DELEGATED,
        /** The {@code SFTP_SESSION} constant. */
        SFTP_SESSION,
        /** The {@code PLATFORM_ADMIN_ACTION} constant. */
        PLATFORM_ADMIN_ACTION,
        /** The {@code RUNTIME_SECURITY_ALERT} constant. */
        RUNTIME_SECURITY_ALERT,
        /** The {@code TRINO_QUERY_COMPLETED} constant. */
        TRINO_QUERY_COMPLETED,
        /** The {@code WORKSTATION_AGENT_REQUEST} constant. */
        WORKSTATION_AGENT_REQUEST,
        /** The {@code WORKSTATION_TERMINAL_COMMAND} constant. */
        WORKSTATION_TERMINAL_COMMAND,
        /** The {@code WORKSTATION_PREVIEW_SESSION} constant. */
        WORKSTATION_PREVIEW_SESSION,
        /** The {@code WORKSTATION_FILE_ACCESS} constant. */
        WORKSTATION_FILE_ACCESS,
        /** The {@code MANAGED_POSTGRESQL_IMPORT_CREATED} constant. */
        MANAGED_POSTGRESQL_IMPORT_CREATED,
        /** The {@code VIRTUAL_MACHINE_CONSOLE_SESSION} constant. */
        VIRTUAL_MACHINE_CONSOLE_SESSION,
        /** The {@code CONTAINER_APP_IMAGE_SYNCED} constant. */
        CONTAINER_APP_IMAGE_SYNCED,
        /** The {@code OBJECT_STORAGE_OWNER_KEY_REVEALED} constant. */
        OBJECT_STORAGE_OWNER_KEY_REVEALED,
        /** The {@code OBJECT_STORAGE_USAGE_COLLECTED} constant. */
        OBJECT_STORAGE_USAGE_COLLECTED,
        /** The {@code OBJECT_STORAGE_REPLICATED} constant. */
        OBJECT_STORAGE_REPLICATED,
        /** The {@code SCM_CREDENTIAL_CHANGED} constant. */
        SCM_CREDENTIAL_CHANGED,
        /** The {@code AI_AGENT_MATRIX_RELOGIN_REQUESTED} constant. */
        AI_AGENT_MATRIX_RELOGIN_REQUESTED,
        /** The {@code MATRIX_BOT_RELOGIN_REQUESTED} constant. */
        MATRIX_BOT_RELOGIN_REQUESTED,
        /** The {@code VOLUME_BACKUP_WORKSPACE_ACCESSED} constant. */
        VOLUME_BACKUP_WORKSPACE_ACCESSED,
        /** The {@code VOLUME_BACKUP_ACTION} constant. */
        VOLUME_BACKUP_ACTION,
        /** The {@code SERVICE_LINK_CREATED} constant. */
        SERVICE_LINK_CREATED,
        /** The {@code SERVICE_LINK_DELETED} constant. */
        SERVICE_LINK_DELETED,
        /** The {@code NETWORK_EDGE_CUT} constant. */
        NETWORK_EDGE_CUT,
        /** The {@code NETWORK_EDGE_RESTORED} constant. */
        NETWORK_EDGE_RESTORED,
        /** The {@code VOLUME_LIFECYCLE} constant. */
        VOLUME_LIFECYCLE,
        /** The {@code VIRTUAL_MACHINE_CHANGE} constant. */
        VIRTUAL_MACHINE_CHANGE,
        /** The {@code ARCHIVE_TRANSFER} constant. */
        ARCHIVE_TRANSFER,
        /** The {@code BUCKET_OBJECTS_COPY} constant. */
        BUCKET_OBJECTS_COPY,
        /** The {@code BUCKET_OBJECTS_MOVE} constant. */
        BUCKET_OBJECTS_MOVE,
        /** The {@code PORT_FORWARD} constant. */
        PORT_FORWARD,
        /** The {@code PLATFORM_UPLINK_EVENT} constant. */
        PLATFORM_UPLINK_EVENT,
        /** The {@code SERVICE_ACCOUNT_CREDENTIALS_ISSUED} constant. */
        SERVICE_ACCOUNT_CREDENTIALS_ISSUED,
        /** The {@code KAFKA_DATA_PLANE} constant. */
        KAFKA_DATA_PLANE,
        /** The {@code RED_TEAM_REPOSITORY_REGISTERED} constant. */
        RED_TEAM_REPOSITORY_REGISTERED,
        /** The {@code RED_TEAM_RUN_REQUESTED} constant. */
        RED_TEAM_RUN_REQUESTED,
        /** The {@code RED_TEAM_RUN_CANCELLED} constant. */
        RED_TEAM_RUN_CANCELLED,
        /** The {@code RED_TEAM_FINDING_TRIAGED} constant. */
        RED_TEAM_FINDING_TRIAGED,
        /** The {@code RED_TEAM_FINDINGS_EXPORTED} constant. */
        RED_TEAM_FINDINGS_EXPORTED,
        /** The {@code RED_TEAM_FINDING_HANDED_OFF} constant. */
        RED_TEAM_FINDING_HANDED_OFF,
        /** The {@code RED_TEAM_SETTINGS_CHANGED} constant. */
        RED_TEAM_SETTINGS_CHANGED,
        /** The {@code RED_TEAM_SCHEDULE_DISABLED} constant. */
        RED_TEAM_SCHEDULE_DISABLED,
        /** The {@code MANIFESTS_APPLIED} constant. */
        MANIFESTS_APPLIED,
        /** The {@code HELM_CONVERSION_REPOSITORY_REGISTERED} constant. */
        HELM_CONVERSION_REPOSITORY_REGISTERED,
        /** The {@code HELM_CONVERSION_REPOSITORY_DELETED} constant. */
        HELM_CONVERSION_REPOSITORY_DELETED,
        /** The {@code HELM_CONVERSION_PULL_REQUESTS_CONSENT} constant. */
        HELM_CONVERSION_PULL_REQUESTS_CONSENT,
        /** The {@code HELM_CONVERSION_SETTINGS_UPDATED} constant. */
        HELM_CONVERSION_SETTINGS_UPDATED,
        /** The {@code HELM_CONVERSION_RUN_STARTED} constant. */
        HELM_CONVERSION_RUN_STARTED,
        /** The {@code HELM_CONVERSION_RUN_CANCELLED} constant. */
        HELM_CONVERSION_RUN_CANCELLED,
        /** The {@code HELM_CONVERSION_DELIVERY_ATTEMPTED} constant. */
        HELM_CONVERSION_DELIVERY_ATTEMPTED,
        /** The {@code HELM_CONVERSION_BRANCH_PUSHED} constant. */
        HELM_CONVERSION_BRANCH_PUSHED,
        /** The {@code HELM_CONVERSION_PULL_REQUEST_OPENED} constant. */
        HELM_CONVERSION_PULL_REQUEST_OPENED,
        /** The {@code HELM_CONVERSION_DELIVERY_FAILED} constant. */
        HELM_CONVERSION_DELIVERY_FAILED,
        /** The {@code BUCKET_CREATED} constant. */
        BUCKET_CREATED,
        /** The {@code BUCKET_OBJECT_LOCK_UPDATED} constant. */
        BUCKET_OBJECT_LOCK_UPDATED,
        /** The {@code BUCKET_LIFECYCLE_UPDATED} constant. */
        BUCKET_LIFECYCLE_UPDATED,
        /** The {@code SFTP_EXPOSURE_CHANGED} constant. */
        SFTP_EXPOSURE_CHANGED,
        /** The {@code SFTP_ACCOUNT_CREATED} constant. */
        SFTP_ACCOUNT_CREATED,
        /** The {@code SFTP_ACCOUNT_DELETED} constant. */
        SFTP_ACCOUNT_DELETED,
        /** The {@code SFTP_ACCOUNT_UPDATED} constant. */
        SFTP_ACCOUNT_UPDATED,
        /** The {@code SFTP_KEY_ADDED} constant. */
        SFTP_KEY_ADDED,
        /** The {@code SFTP_KEY_REVOKED} constant. */
        SFTP_KEY_REVOKED,
        /** The {@code MANAGED_POSTGRESQL_IDENTITY_LOGIN_ENROLLED} constant. */
        MANAGED_POSTGRESQL_IDENTITY_LOGIN_ENROLLED,
        /** The {@code MANAGED_POSTGRESQL_IDENTITY_LOGIN_UNENROLLED} constant. */
        MANAGED_POSTGRESQL_IDENTITY_LOGIN_UNENROLLED,
        /** The {@code MANAGED_POSTGRESQL_IDENTITY_ROLE_PASSWORD_CLEARED} constant. */
        MANAGED_POSTGRESQL_IDENTITY_ROLE_PASSWORD_CLEARED,
        /** The {@code MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_ISSUED} constant. */
        MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_ISSUED,
        /** The {@code MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_REVOKED} constant. */
        MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_REVOKED,
        /** The {@code YGGDRASIL_PROCESS} constant. */
        YGGDRASIL_PROCESS,
        /** The {@code VIRTUAL_DESKTOP_SESSION} constant. */
        VIRTUAL_DESKTOP_SESSION,
        /** The {@code VIRTUAL_DESKTOP_TRANSPORT} constant. */
        VIRTUAL_DESKTOP_TRANSPORT,
        /** The {@code VIRTUAL_DESKTOP_CHANNEL_RULES} constant. */
        VIRTUAL_DESKTOP_CHANNEL_RULES,
        /** The {@code VIRTUAL_DESKTOP_CHANNEL} constant. */
        VIRTUAL_DESKTOP_CHANNEL,
        /** The {@code ACCESS_REQUEST_CREATED} constant. */
        ACCESS_REQUEST_CREATED,
        /** The {@code ACCESS_REQUEST_APPROVED} constant. */
        ACCESS_REQUEST_APPROVED,
        /** The {@code ACCESS_REQUEST_APPROVAL_INVALIDATED} constant. */
        ACCESS_REQUEST_APPROVAL_INVALIDATED,
        /** The {@code ACCESS_REQUEST_NARROWED} constant. */
        ACCESS_REQUEST_NARROWED,
        /** The {@code ACCESS_REQUEST_REJECTED} constant. */
        ACCESS_REQUEST_REJECTED,
        /** The {@code ACCESS_REQUEST_CANCELLED} constant. */
        ACCESS_REQUEST_CANCELLED,
        /** The {@code ACCESS_REQUEST_REPLACED} constant. */
        ACCESS_REQUEST_REPLACED,
        /** The {@code ACCESS_RELINQUISHED} constant. */
        ACCESS_RELINQUISHED,
        /** The {@code ACCESS_REQUEST_EXPIRED} constant. */
        ACCESS_REQUEST_EXPIRED,
        /** The {@code ACCESS_REQUEST_APPLIED} constant. */
        ACCESS_REQUEST_APPLIED,
        /** The {@code ACCESS_REQUEST_APPLY_FAILED} constant. */
        ACCESS_REQUEST_APPLY_FAILED,
        /** The {@code ACCESS_REQUEST_RETRIED} constant. */
        ACCESS_REQUEST_RETRIED,
        /** The {@code ACCESS_REQUEST_ESCALATED} constant. */
        ACCESS_REQUEST_ESCALATED,
        /** The {@code ACCESS_REQUEST_PLATFORM_APPROVED} constant. */
        ACCESS_REQUEST_PLATFORM_APPROVED,
        /** The {@code QUOTA_TEMPORARY_RAISE_REVERTED} constant. */
        QUOTA_TEMPORARY_RAISE_REVERTED,
        /** The {@code APPROVAL_RULE_CHANGED} constant. */
        APPROVAL_RULE_CHANGED,
        /** The {@code TEMPORARY_GRANT_EXPIRED} constant. */
        TEMPORARY_GRANT_EXPIRED,
        /** The {@code DIRECT_ACCESS_CHANGE_BYPASSED_RULE} constant. */
        DIRECT_ACCESS_CHANGE_BYPASSED_RULE,
        /** The {@code DIRECT_ACCESS_CHANGED} constant. */
        DIRECT_ACCESS_CHANGED,
        /** The {@code DIRECT_ACCESS_CHANGE_ACKNOWLEDGED} constant. */
        DIRECT_ACCESS_CHANGE_ACKNOWLEDGED,
        /** The {@code SERVICE_ACCOUNT_SPONSOR_CHANGED} constant. */
        SERVICE_ACCOUNT_SPONSOR_CHANGED,
        /** The {@code SERVICE_ACCOUNT_SPONSOR_LOST} constant. */
        SERVICE_ACCOUNT_SPONSOR_LOST,
        /** The {@code SPONSORED_ACCESS_REMOVED} constant. */
        SPONSORED_ACCESS_REMOVED,
        /** The {@code ENVIRONMENT_CLASSIFIED} constant. */
        ENVIRONMENT_CLASSIFIED,
        /** The {@code LOG_INVESTIGATION} constant. */
        LOG_INVESTIGATION,
        /** The {@code CODE_SESSION_ACTION} constant. */
        CODE_SESSION_ACTION,
        /** The {@code ARGOCD_CONNECTION_CHANGED} constant. */
        ARGOCD_CONNECTION_CHANGED,
        /** The {@code ARGOCD_SYNC_REQUESTED} constant. */
        ARGOCD_SYNC_REQUESTED,
        /** The {@code ARGOCD_AUTO_SYNC_PAUSED} constant. */
        ARGOCD_AUTO_SYNC_PAUSED,
        /** The {@code ARGOCD_AUTO_SYNC_RESUMED} constant. */
        ARGOCD_AUTO_SYNC_RESUMED,
        /** The {@code ARGOCD_REVISION_CHANGED} constant. */
        ARGOCD_REVISION_CHANGED,
        /** The {@code ARGOCD_APPLICATION_DELETED} constant. */
        ARGOCD_APPLICATION_DELETED,
        /** The {@code MCP_TOOL_CALL} constant. */
        MCP_TOOL_CALL,
        /** The {@code MCP_GATEWAY_CALL} constant. */
        MCP_GATEWAY_CALL,
        /** The {@code FEDERATION_PEER_CALL} constant. */
        FEDERATION_PEER_CALL,
        /** The {@code SECURITY_RULE_CHANGED} constant. */
        SECURITY_RULE_CHANGED,
        /** The {@code CVE_RULE_CHANGED} constant. */
        CVE_RULE_CHANGED,
        /** The {@code WORKLOAD_VULNERABILITIES_EXPORTED} constant. */
        WORKLOAD_VULNERABILITIES_EXPORTED,
        /** The {@code MCP_SERVER_CHANGED} constant. */
        MCP_SERVER_CHANGED,
        /** The {@code TAGS_REWRITE} constant. */
        TAGS_REWRITE,
        /** The {@code EGRESS_LIST_CHANGED} constant. */
        EGRESS_LIST_CHANGED,
        /** The {@code EGRESS_ITEM_REVIEWED} constant. */
        EGRESS_ITEM_REVIEWED,
        /** The {@code EGRESS_ORGANIZATION_LIST_CHANGED} constant. */
        EGRESS_ORGANIZATION_LIST_CHANGED,
        /** The {@code EGRESS_ENVIRONMENT_LIST_CHANGED} constant. */
        EGRESS_ENVIRONMENT_LIST_CHANGED,
        /** The {@code EGRESS_OFFER_ACCEPTED} constant. */
        EGRESS_OFFER_ACCEPTED,
        /** The {@code EGRESS_ENTRY_EXPIRING} constant. */
        EGRESS_ENTRY_EXPIRING,
        /** The {@code EGRESS_ENTRY_EXPIRED} constant. */
        EGRESS_ENTRY_EXPIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
