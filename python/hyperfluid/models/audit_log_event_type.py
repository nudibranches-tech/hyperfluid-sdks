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
]
"""The values of :class:`AuditLogEventType`, which arguments take as plain strings too."""
