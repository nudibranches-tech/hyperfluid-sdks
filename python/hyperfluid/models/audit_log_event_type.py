# this file is @generated
import typing as t

from ..serialization import StrEnum


class AuditLogEventType(StrEnum):
    """The values of `AuditLogEventType`; others are kept as received."""

    DATA_DOCK_OPA_EVALUATION = "data_dock_opa_evaluation"
    SECURITY_DECISION = "security_decision"
    CONSOLE_AUTHZ_DECISION = "console_authz_decision"
    S3_GATEWAY_DECISION = "s3_gateway_decision"
    AUTHZ_ORGANIZATION_POLICY_REVOKED = "authz_organization_policy_revoked"
    AUTHZ_BREAK_GLASS_USED = "authz_break_glass_used"
    S3_GATEWAY_SESSION_ISSUED = "s3_gateway_session_issued"
    S3_GATEWAY_GATE_DENIED = "s3_gateway_gate_denied"
    S3_GATEWAY_ACCESS_SUMMARY = "s3_gateway_access_summary"
    S3_GATEWAY_DELEGATED = "s3_gateway_delegated"
    SFTP_SESSION = "sftp_session"
    PLATFORM_ADMIN_ACTION = "platform_admin_action"
    RUNTIME_SECURITY_ALERT = "runtime_security_alert"
    TRINO_QUERY_COMPLETED = "trino_query_completed"
    WORKSTATION_AGENT_REQUEST = "workstation_agent_request"
    WORKSTATION_TERMINAL_COMMAND = "workstation_terminal_command"
    WORKSTATION_PREVIEW_SESSION = "workstation_preview_session"
    WORKSTATION_FILE_ACCESS = "workstation_file_access"
    MANAGED_POSTGRESQL_IMPORT_CREATED = "managed_postgresql_import_created"
    VIRTUAL_MACHINE_CONSOLE_SESSION = "virtual_machine_console_session"
    CONTAINER_APP_IMAGE_SYNCED = "container_app_image_synced"
    OBJECT_STORAGE_OWNER_KEY_REVEALED = "object_storage_owner_key_revealed"
    OBJECT_STORAGE_USAGE_COLLECTED = "object_storage_usage_collected"
    OBJECT_STORAGE_REPLICATED = "object_storage_replicated"
    SCM_CREDENTIAL_CHANGED = "scm_credential_changed"
    AI_AGENT_MATRIX_RELOGIN_REQUESTED = "ai_agent_matrix_relogin_requested"
    MATRIX_BOT_RELOGIN_REQUESTED = "matrix_bot_relogin_requested"
    VOLUME_BACKUP_WORKSPACE_ACCESSED = "volume_backup_workspace_accessed"
    VOLUME_BACKUP_ACTION = "volume_backup_action"
    SERVICE_LINK_CREATED = "service_link_created"
    SERVICE_LINK_DELETED = "service_link_deleted"
    NETWORK_EDGE_CUT = "network_edge_cut"
    NETWORK_EDGE_RESTORED = "network_edge_restored"
    VOLUME_LIFECYCLE = "volume_lifecycle"
    VIRTUAL_MACHINE_CHANGE = "virtual_machine_change"
    ARCHIVE_TRANSFER = "archive_transfer"
    BUCKET_OBJECTS_COPY = "bucket_objects_copy"
    BUCKET_OBJECTS_MOVE = "bucket_objects_move"
    PORT_FORWARD = "port_forward"
    PLATFORM_UPLINK_EVENT = "platform_uplink_event"
    SERVICE_ACCOUNT_CREDENTIALS_ISSUED = "service_account_credentials_issued"
    KAFKA_DATA_PLANE = "kafka_data_plane"
    RED_TEAM_REPOSITORY_REGISTERED = "red_team_repository_registered"
    RED_TEAM_RUN_REQUESTED = "red_team_run_requested"
    RED_TEAM_RUN_CANCELLED = "red_team_run_cancelled"
    RED_TEAM_FINDING_TRIAGED = "red_team_finding_triaged"
    RED_TEAM_FINDINGS_EXPORTED = "red_team_findings_exported"
    RED_TEAM_FINDING_HANDED_OFF = "red_team_finding_handed_off"
    RED_TEAM_SETTINGS_CHANGED = "red_team_settings_changed"
    RED_TEAM_SCHEDULE_DISABLED = "red_team_schedule_disabled"
    MANIFESTS_APPLIED = "manifests_applied"
    HELM_CONVERSION_REPOSITORY_REGISTERED = "helm_conversion_repository_registered"
    HELM_CONVERSION_REPOSITORY_DELETED = "helm_conversion_repository_deleted"
    HELM_CONVERSION_PULL_REQUESTS_CONSENT = "helm_conversion_pull_requests_consent"
    HELM_CONVERSION_SETTINGS_UPDATED = "helm_conversion_settings_updated"
    HELM_CONVERSION_RUN_STARTED = "helm_conversion_run_started"
    HELM_CONVERSION_RUN_CANCELLED = "helm_conversion_run_cancelled"
    HELM_CONVERSION_DELIVERY_ATTEMPTED = "helm_conversion_delivery_attempted"
    HELM_CONVERSION_BRANCH_PUSHED = "helm_conversion_branch_pushed"
    HELM_CONVERSION_PULL_REQUEST_OPENED = "helm_conversion_pull_request_opened"
    HELM_CONVERSION_DELIVERY_FAILED = "helm_conversion_delivery_failed"
    BUCKET_CREATED = "bucket_created"
    BUCKET_OBJECT_LOCK_UPDATED = "bucket_object_lock_updated"
    BUCKET_LIFECYCLE_UPDATED = "bucket_lifecycle_updated"
    SFTP_EXPOSURE_CHANGED = "sftp_exposure_changed"
    SFTP_ACCOUNT_CREATED = "sftp_account_created"
    SFTP_ACCOUNT_DELETED = "sftp_account_deleted"
    SFTP_ACCOUNT_UPDATED = "sftp_account_updated"
    SFTP_KEY_ADDED = "sftp_key_added"
    SFTP_KEY_REVOKED = "sftp_key_revoked"
    MANAGED_POSTGRESQL_IDENTITY_LOGIN_ENROLLED = (
        "managed_postgresql_identity_login_enrolled"
    )
    MANAGED_POSTGRESQL_IDENTITY_LOGIN_UNENROLLED = (
        "managed_postgresql_identity_login_unenrolled"
    )
    MANAGED_POSTGRESQL_IDENTITY_ROLE_PASSWORD_CLEARED = (
        "managed_postgresql_identity_role_password_cleared"
    )
    MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_ISSUED = (
        "managed_postgresql_temporary_password_issued"
    )
    MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_REVOKED = (
        "managed_postgresql_temporary_password_revoked"
    )
    YGGDRASIL_PROCESS = "yggdrasil_process"
    VIRTUAL_DESKTOP_SESSION = "virtual_desktop_session"
    VIRTUAL_DESKTOP_TRANSPORT = "virtual_desktop_transport"
    VIRTUAL_DESKTOP_CHANNEL_RULES = "virtual_desktop_channel_rules"
    VIRTUAL_DESKTOP_CHANNEL = "virtual_desktop_channel"
    ACCESS_REQUEST_CREATED = "access_request_created"
    ACCESS_REQUEST_APPROVED = "access_request_approved"
    ACCESS_REQUEST_APPROVAL_INVALIDATED = "access_request_approval_invalidated"
    ACCESS_REQUEST_NARROWED = "access_request_narrowed"
    ACCESS_REQUEST_REJECTED = "access_request_rejected"
    ACCESS_REQUEST_CANCELLED = "access_request_cancelled"
    ACCESS_REQUEST_REPLACED = "access_request_replaced"
    ACCESS_RELINQUISHED = "access_relinquished"
    ACCESS_REQUEST_EXPIRED = "access_request_expired"
    ACCESS_REQUEST_APPLIED = "access_request_applied"
    ACCESS_REQUEST_APPLY_FAILED = "access_request_apply_failed"
    ACCESS_REQUEST_RETRIED = "access_request_retried"
    ACCESS_REQUEST_ESCALATED = "access_request_escalated"
    ACCESS_REQUEST_PLATFORM_APPROVED = "access_request_platform_approved"
    QUOTA_TEMPORARY_RAISE_REVERTED = "quota_temporary_raise_reverted"
    APPROVAL_RULE_CHANGED = "approval_rule_changed"
    TEMPORARY_GRANT_EXPIRED = "temporary_grant_expired"
    DIRECT_ACCESS_CHANGE_BYPASSED_RULE = "direct_access_change_bypassed_rule"
    DIRECT_ACCESS_CHANGED = "direct_access_changed"
    DIRECT_ACCESS_CHANGE_ACKNOWLEDGED = "direct_access_change_acknowledged"
    SERVICE_ACCOUNT_SPONSOR_CHANGED = "service_account_sponsor_changed"
    SERVICE_ACCOUNT_SPONSOR_LOST = "service_account_sponsor_lost"
    SPONSORED_ACCESS_REMOVED = "sponsored_access_removed"
    ENVIRONMENT_CLASSIFIED = "environment_classified"
    LOG_INVESTIGATION = "log_investigation"
    CODE_SESSION_ACTION = "code_session_action"
    ARGOCD_CONNECTION_CHANGED = "argocd_connection_changed"
    ARGOCD_SYNC_REQUESTED = "argocd_sync_requested"
    ARGOCD_AUTO_SYNC_PAUSED = "argocd_auto_sync_paused"
    ARGOCD_AUTO_SYNC_RESUMED = "argocd_auto_sync_resumed"
    ARGOCD_REVISION_CHANGED = "argocd_revision_changed"
    ARGOCD_APPLICATION_DELETED = "argocd_application_deleted"
    MCP_TOOL_CALL = "mcp_tool_call"
    MCP_GATEWAY_CALL = "mcp_gateway_call"
    FEDERATION_PEER_CALL = "federation_peer_call"
    SECURITY_RULE_CHANGED = "security_rule_changed"
    CVE_RULE_CHANGED = "cve_rule_changed"
    WORKLOAD_VULNERABILITIES_EXPORTED = "workload_vulnerabilities_exported"
    MCP_SERVER_CHANGED = "mcp_server_changed"
    TAGS_REWRITE = "tags_rewrite"
    EGRESS_LIST_CHANGED = "egress_list_changed"
    EGRESS_ITEM_REVIEWED = "egress_item_reviewed"
    EGRESS_ORGANIZATION_LIST_CHANGED = "egress_organization_list_changed"
    EGRESS_ENVIRONMENT_LIST_CHANGED = "egress_environment_list_changed"
    EGRESS_OFFER_ACCEPTED = "egress_offer_accepted"
    EGRESS_ENTRY_EXPIRING = "egress_entry_expiring"
    EGRESS_ENTRY_EXPIRED = "egress_entry_expired"


AuditLogEventTypeLiteral: t.TypeAlias = t.Literal[
    "data_dock_opa_evaluation",
    "security_decision",
    "console_authz_decision",
    "s3_gateway_decision",
    "authz_organization_policy_revoked",
    "authz_break_glass_used",
    "s3_gateway_session_issued",
    "s3_gateway_gate_denied",
    "s3_gateway_access_summary",
    "s3_gateway_delegated",
    "sftp_session",
    "platform_admin_action",
    "runtime_security_alert",
    "trino_query_completed",
    "workstation_agent_request",
    "workstation_terminal_command",
    "workstation_preview_session",
    "workstation_file_access",
    "managed_postgresql_import_created",
    "virtual_machine_console_session",
    "container_app_image_synced",
    "object_storage_owner_key_revealed",
    "object_storage_usage_collected",
    "object_storage_replicated",
    "scm_credential_changed",
    "ai_agent_matrix_relogin_requested",
    "matrix_bot_relogin_requested",
    "volume_backup_workspace_accessed",
    "volume_backup_action",
    "service_link_created",
    "service_link_deleted",
    "network_edge_cut",
    "network_edge_restored",
    "volume_lifecycle",
    "virtual_machine_change",
    "archive_transfer",
    "bucket_objects_copy",
    "bucket_objects_move",
    "port_forward",
    "platform_uplink_event",
    "service_account_credentials_issued",
    "kafka_data_plane",
    "red_team_repository_registered",
    "red_team_run_requested",
    "red_team_run_cancelled",
    "red_team_finding_triaged",
    "red_team_findings_exported",
    "red_team_finding_handed_off",
    "red_team_settings_changed",
    "red_team_schedule_disabled",
    "manifests_applied",
    "helm_conversion_repository_registered",
    "helm_conversion_repository_deleted",
    "helm_conversion_pull_requests_consent",
    "helm_conversion_settings_updated",
    "helm_conversion_run_started",
    "helm_conversion_run_cancelled",
    "helm_conversion_delivery_attempted",
    "helm_conversion_branch_pushed",
    "helm_conversion_pull_request_opened",
    "helm_conversion_delivery_failed",
    "bucket_created",
    "bucket_object_lock_updated",
    "bucket_lifecycle_updated",
    "sftp_exposure_changed",
    "sftp_account_created",
    "sftp_account_deleted",
    "sftp_account_updated",
    "sftp_key_added",
    "sftp_key_revoked",
    "managed_postgresql_identity_login_enrolled",
    "managed_postgresql_identity_login_unenrolled",
    "managed_postgresql_identity_role_password_cleared",
    "managed_postgresql_temporary_password_issued",
    "managed_postgresql_temporary_password_revoked",
    "yggdrasil_process",
    "virtual_desktop_session",
    "virtual_desktop_transport",
    "virtual_desktop_channel_rules",
    "virtual_desktop_channel",
    "access_request_created",
    "access_request_approved",
    "access_request_approval_invalidated",
    "access_request_narrowed",
    "access_request_rejected",
    "access_request_cancelled",
    "access_request_replaced",
    "access_relinquished",
    "access_request_expired",
    "access_request_applied",
    "access_request_apply_failed",
    "access_request_retried",
    "access_request_escalated",
    "access_request_platform_approved",
    "quota_temporary_raise_reverted",
    "approval_rule_changed",
    "temporary_grant_expired",
    "direct_access_change_bypassed_rule",
    "direct_access_changed",
    "direct_access_change_acknowledged",
    "service_account_sponsor_changed",
    "service_account_sponsor_lost",
    "sponsored_access_removed",
    "environment_classified",
    "log_investigation",
    "code_session_action",
    "argocd_connection_changed",
    "argocd_sync_requested",
    "argocd_auto_sync_paused",
    "argocd_auto_sync_resumed",
    "argocd_revision_changed",
    "argocd_application_deleted",
    "mcp_tool_call",
    "mcp_gateway_call",
    "federation_peer_call",
    "security_rule_changed",
    "cve_rule_changed",
    "workload_vulnerabilities_exported",
    "mcp_server_changed",
    "tags_rewrite",
    "egress_list_changed",
    "egress_item_reviewed",
    "egress_organization_list_changed",
    "egress_environment_list_changed",
    "egress_offer_accepted",
    "egress_entry_expiring",
    "egress_entry_expired",
]
"""The values of :class:`AuditLogEventType`, which arguments take as plain strings too."""
