# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecurityPolicy(StrEnum):
    """Security rules the platform sets for an organization."""

    CONTAINER_APPS_GIT_AUTO_SYNC = "container_apps_git_auto_sync"
    CONTAINER_APPS_COMMAND_OVERRIDE = "container_apps_command_override"
    INVITATION_LINKS = "invitation_links"
    DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER = "dev_workstations_service_link_consumer"
    PORT_FORWARD = "port_forward"
    VIRTUAL_MACHINES_PORT_FORWARD = "virtual_machines_port_forward"
    VIRTUAL_MACHINES_UDP_UNDER_STRICT_MESH = "virtual_machines_udp_under_strict_mesh"
    CONTAINER_APPS_PORT_FORWARD = "container_apps_port_forward"
    MANAGED_POSTGRESQL_PORT_FORWARD = "managed_postgresql_port_forward"
    KEY_VALUE_CACHES_PORT_FORWARD = "key_value_caches_port_forward"
    RED_TEAM_ALLOWED_MODELS = "red_team_allowed_models"
    VIRTUAL_DESKTOPS_CLIPBOARD = "virtual_desktops_clipboard"
    VIRTUAL_DESKTOPS_FILE_TRANSFER = "virtual_desktops_file_transfer"
    VIRTUAL_DESKTOPS_AUDIO = "virtual_desktops_audio"
    VIRTUAL_DESKTOPS_MICROPHONE = "virtual_desktops_microphone"
    VIRTUAL_DESKTOPS_DISPLAY_RESIZE = "virtual_desktops_display_resize"
    VIRTUAL_DESKTOPS_DRIVE = "virtual_desktops_drive"
    VIRTUAL_DESKTOPS_RECORDING_REQUIRED = "virtual_desktops_recording_required"
    RED_TEAM_MAX_PROFILE = "red_team_max_profile"
    RED_TEAM_BRANCH_RUNS = "red_team_branch_runs"
    RED_TEAM_SCHEDULED_RUNS = "red_team_scheduled_runs"
    RED_TEAM_SERVICE_ACCOUNT_RUNS = "red_team_service_account_runs"
    RED_TEAM_PUBLIC_REPOSITORIES = "red_team_public_repositories"
    RED_TEAM_FINDINGS_EXPORT = "red_team_findings_export"
    RED_TEAM_FIX_HANDOFF = "red_team_fix_handoff"
    VOLUME_BACKUPS_REQUIRED = "volume_backups_required"
    HELM_CONVERSION_EXTERNAL_ENGINE = "helm_conversion_external_engine"
    HELM_CONVERSION_PULL_REQUESTS = "helm_conversion_pull_requests"
    CODE_EXTERNAL_MODEL_PROVIDERS = "code_external_model_providers"
    CODE_SESSION_RETENTION_DAYS = "code_session_retention_days"
    ACCESS_REQUESTS_MIN_SENSITIVE_APPROVERS = "access_requests_min_sensitive_approvers"
    ACCESS_REQUESTS_APPROVER_NAMES = "access_requests_approver_names"
    ACCESS_REQUESTS_MAX_DURATION_HOURS = "access_requests_max_duration_hours"
    ACCESS_REQUESTS_PERMANENT = "access_requests_permanent"
    DIRECT_ACCESS_UNDER_DUAL_APPROVAL = "direct_access_under_dual_approval"
    ENVIRONMENT_DIRECTORY = "environment_directory"
    MCP_ACCESS = "mcp_access"
    MCP_WRITE_TOOLS = "mcp_write_tools"
    MCP_HOSTED_AGENTS = "mcp_hosted_agents"
    DATABASES_INTERNET_EXPOSURE = "databases_internet_exposure"
    SIGNED_IMAGES_ONLY = "signed_images_only"
    CRD_DOCS = "crd_docs"
    LOG_INVESTIGATION_AGENT = "log_investigation_agent"
    ALLOWED_IMAGES = "allowed_images"
    ALLOWED_IMAGES_ORG_ADDITIONS = "allowed_images_org_additions"
    USER_POOLS_OPEN_SIGN_UP = "user_pools_open_sign_up"
    USER_POOLS_WITHOUT_MFA = "user_pools_without_mfa"
    USER_POOLS_SOCIAL_CONNECTIONS = "user_pools_social_connections"
    USER_POOLS_ORGANIZATION_CONNECTIONS = "user_pools_organization_connections"
    HFCTL_DEVICE_LOGIN = "hfctl_device_login"
    MANAGED_POSTGRESQL_IDENTITY_LOGIN = "managed_postgresql_identity_login"
    MANAGED_POSTGRESQL_TEMPORARY_PASSWORD_MAX_MINUTES = (
        "managed_postgresql_temporary_password_max_minutes"
    )
    INFERENCE_OVERFLOW_FEDERATION = "inference_overflow_federation"
    INFERENCE_OVERFLOW_EXTERNAL = "inference_overflow_external"
    INFERENCE_REQUIRED_CERTIFICATIONS = "inference_required_certifications"
    INFERENCE_CLIENT_TAGS = "inference_client_tags"
    LLM_ASYNC_RETENTION_HOURS = "llm_async_retention_hours"
    KAFKA_EXTERNAL_ACCESS = "kafka_external_access"
    STREAM_CONNECT_EXTERNAL_ENDPOINTS = "stream_connect_external_endpoints"
    MCP_GATEWAY_WRITE_TOOLS = "mcp_gateway_write_tools"


SecurityPolicyLiteral: t.TypeAlias = t.Literal[
    "container_apps_git_auto_sync",
    "container_apps_command_override",
    "invitation_links",
    "dev_workstations_service_link_consumer",
    "port_forward",
    "virtual_machines_port_forward",
    "virtual_machines_udp_under_strict_mesh",
    "container_apps_port_forward",
    "managed_postgresql_port_forward",
    "key_value_caches_port_forward",
    "red_team_allowed_models",
    "virtual_desktops_clipboard",
    "virtual_desktops_file_transfer",
    "virtual_desktops_audio",
    "virtual_desktops_microphone",
    "virtual_desktops_display_resize",
    "virtual_desktops_drive",
    "virtual_desktops_recording_required",
    "red_team_max_profile",
    "red_team_branch_runs",
    "red_team_scheduled_runs",
    "red_team_service_account_runs",
    "red_team_public_repositories",
    "red_team_findings_export",
    "red_team_fix_handoff",
    "volume_backups_required",
    "helm_conversion_external_engine",
    "helm_conversion_pull_requests",
    "code_external_model_providers",
    "code_session_retention_days",
    "access_requests_min_sensitive_approvers",
    "access_requests_approver_names",
    "access_requests_max_duration_hours",
    "access_requests_permanent",
    "direct_access_under_dual_approval",
    "environment_directory",
    "mcp_access",
    "mcp_write_tools",
    "mcp_hosted_agents",
    "databases_internet_exposure",
    "signed_images_only",
    "crd_docs",
    "log_investigation_agent",
    "allowed_images",
    "allowed_images_org_additions",
    "user_pools_open_sign_up",
    "user_pools_without_mfa",
    "user_pools_social_connections",
    "user_pools_organization_connections",
    "hfctl_device_login",
    "managed_postgresql_identity_login",
    "managed_postgresql_temporary_password_max_minutes",
    "inference_overflow_federation",
    "inference_overflow_external",
    "inference_required_certifications",
    "inference_client_tags",
    "llm_async_retention_hours",
    "kafka_external_access",
    "stream_connect_external_endpoints",
    "mcp_gateway_write_tools",
]
"""The values of :class:`SecurityPolicy`, which arguments take as plain strings too."""
