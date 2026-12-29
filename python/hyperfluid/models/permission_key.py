# this file is @generated
import typing as t

from ..serialization import StrEnum


class PermissionKey(StrEnum):
    """A control-plane permission key, `<resource_type>:<action>`."""

    ORGANIZATION_READ = "organization:read"
    ORGANIZATION_UPDATE = "organization:update"
    ORGANIZATION_DELETE = "organization:delete"
    ORGANIZATION_SET_INFERENCE_RULES = "organization:set_inference_rules"
    HARBOR_CREATE = "harbor:create"
    HARBOR_READ = "harbor:read"
    HARBOR_DELETE = "harbor:delete"
    HARBOR_NETWORK_ISOLATION_UPDATE = "harbor:network_isolation_update"
    DATA_DOCK_CREATE = "data_dock:create"
    DATA_DOCK_READ = "data_dock:read"
    DATA_DOCK_UPDATE = "data_dock:update"
    DATA_DOCK_DELETE = "data_dock:delete"
    DATA_CONTAINER_CREATE = "data_container:create"
    DATA_CONTAINER_READ = "data_container:read"
    DATA_CONTAINER_UPDATE = "data_container:update"
    DATA_CONTAINER_DELETE = "data_container:delete"
    QUERY_READ = "query:read"
    QUERY_EXECUTE = "query:execute"
    QUERY_CANCEL = "query:cancel"
    QUERY_CREATE = "query:create"
    QUERY_UPDATE = "query:update"
    QUERY_DELETE = "query:delete"
    PIPELINE_CREATE = "pipeline:create"
    PIPELINE_READ = "pipeline:read"
    PIPELINE_UPDATE = "pipeline:update"
    PIPELINE_DELETE = "pipeline:delete"
    PIPELINE_RUN = "pipeline:run"
    SECRET_CREATE = "secret:create"
    SECRET_READ = "secret:read"
    SECRET_ACCESS = "secret:access"
    SECRET_UPDATE = "secret:update"
    SECRET_DELETE = "secret:delete"
    INFERENCE_SERVICE_CREATE = "inference_service:create"
    INFERENCE_SERVICE_READ = "inference_service:read"
    INFERENCE_SERVICE_UPDATE = "inference_service:update"
    INFERENCE_SERVICE_DELETE = "inference_service:delete"
    INFERENCE_SERVICE_INVOKE = "inference_service:invoke"
    BUCKET_CREATE = "bucket:create"
    BUCKET_READ = "bucket:read"
    BUCKET_UPDATE = "bucket:update"
    BUCKET_DELETE = "bucket:delete"
    BUCKET_PROTECTION_UPDATE = "bucket:protection_update"
    BUCKET_OBJECT_LOCK_UPDATE = "bucket:object_lock_update"
    BUCKET_CREDENTIALS_READ = "bucket:credentials_read"
    BUCKET_READ_OBJECTS = "bucket:read_objects"
    BUCKET_LIST_OBJECTS = "bucket:list_objects"
    BUCKET_WRITE_OBJECTS = "bucket:write_objects"
    BUCKET_CREATE_OBJECTS = "bucket:create_objects"
    BUCKET_DELETE_OBJECTS = "bucket:delete_objects"
    BUCKET_DELETE_OBJECT_VERSIONS = "bucket:delete_object_versions"
    BUCKET_WRITE_OBJECT_TAGS = "bucket:write_object_tags"
    BUCKET_WRITE_OBJECT_RETENTION = "bucket:write_object_retention"
    BUCKET_WRITE_OBJECT_LEGAL_HOLD = "bucket:write_object_legal_hold"
    ORG_STORAGE_READ = "org_storage:read"
    ORG_STORAGE_UPDATE = "org_storage:update"
    BACKUP_TARGET_CREATE = "backup_target:create"
    BACKUP_TARGET_READ = "backup_target:read"
    BACKUP_TARGET_UPDATE = "backup_target:update"
    BACKUP_TARGET_DELETE = "backup_target:delete"
    KAFKA_HF_SERVICE_CREATE = "kafka_hf_service:create"
    KAFKA_HF_SERVICE_READ = "kafka_hf_service:read"
    KAFKA_HF_SERVICE_UPDATE = "kafka_hf_service:update"
    KAFKA_HF_SERVICE_DELETE = "kafka_hf_service:delete"
    KAFKA_HF_SERVICE_REBALANCE = "kafka_hf_service:rebalance"
    KAFKA_HF_TOPIC_READ_MESSAGES = "kafka_hf_topic:read_messages"
    KAFKA_HF_TOPIC_PRODUCE = "kafka_hf_topic:produce"
    KAFKA_HF_CONSUMER_GROUP_READ = "kafka_hf_consumer_group:read"
    KAFKA_HF_CONSUMER_GROUP_RESET_OFFSETS = "kafka_hf_consumer_group:reset_offsets"
    KAFKA_HF_CONSUMER_GROUP_DELETE = "kafka_hf_consumer_group:delete"
    KAFKA_HF_CLIENT_READ = "kafka_hf_client:read"
    KAFKA_HF_CLIENT_CREATE = "kafka_hf_client:create"
    KAFKA_HF_CLIENT_UPDATE = "kafka_hf_client:update"
    KAFKA_HF_CLIENT_DELETE = "kafka_hf_client:delete"
    KAFKA_HF_CLIENT_ROTATE_SECRET = "kafka_hf_client:rotate_secret"
    KAFKA_HF_ACCESS_READ = "kafka_hf_access:read"
    KAFKA_HF_ACCESS_CREATE = "kafka_hf_access:create"
    KAFKA_HF_ACCESS_UPDATE = "kafka_hf_access:update"
    KAFKA_HF_ACCESS_DELETE = "kafka_hf_access:delete"
    KAFKA_HF_SCHEMA_READ = "kafka_hf_schema:read"
    KAFKA_HF_SCHEMA_WRITE = "kafka_hf_schema:write"
    KAFKA_HF_REPLICATION_READ = "kafka_hf_replication:read"
    KAFKA_HF_REPLICATION_CREATE = "kafka_hf_replication:create"
    KAFKA_HF_REPLICATION_UPDATE = "kafka_hf_replication:update"
    KAFKA_HF_REPLICATION_DELETE = "kafka_hf_replication:delete"
    STREAM_CONNECTOR_READ = "stream_connector:read"
    STREAM_CONNECTOR_CREATE = "stream_connector:create"
    STREAM_CONNECTOR_UPDATE = "stream_connector:update"
    STREAM_CONNECTOR_DELETE = "stream_connector:delete"
    FLINK_HF_DEPLOYMENT_READ = "flink_hf_deployment:read"
    FLINK_HF_DEPLOYMENT_CREATE = "flink_hf_deployment:create"
    FLINK_HF_DEPLOYMENT_UPDATE = "flink_hf_deployment:update"
    FLINK_HF_DEPLOYMENT_DELETE = "flink_hf_deployment:delete"
    STREAM_CONNECTOR_OPERATE = "stream_connector:operate"
    FLINK_HF_DEPLOYMENT_OPERATE = "flink_hf_deployment:operate"
    FLINK_HF_DEPLOYMENT_EXECUTE_SQL = "flink_hf_deployment:execute_sql"
    FLINK_ARTIFACT_READ = "flink_artifact:read"
    FLINK_ARTIFACT_CREATE = "flink_artifact:create"
    FLINK_ARTIFACT_DELETE = "flink_artifact:delete"
    MANAGED_POSTGRESQL_CREATE = "managed_postgresql:create"
    MANAGED_POSTGRESQL_READ = "managed_postgresql:read"
    MANAGED_POSTGRESQL_UPDATE = "managed_postgresql:update"
    MANAGED_POSTGRESQL_DELETE = "managed_postgresql:delete"
    MANAGED_POSTGRESQL_PORT_FORWARD = "managed_postgresql:port_forward"
    MANAGED_POSTGRESQL_SQL_READ = "managed_postgresql:sql_read"
    MANAGED_POSTGRESQL_SQL_WRITE = "managed_postgresql:sql_write"
    MANAGED_POSTGRESQL_USER_CREATE = "managed_postgresql_user:create"
    MANAGED_POSTGRESQL_USER_READ = "managed_postgresql_user:read"
    MANAGED_POSTGRESQL_USER_UPDATE = "managed_postgresql_user:update"
    MANAGED_POSTGRESQL_USER_DELETE = "managed_postgresql_user:delete"
    MANAGED_POSTGRESQL_BACKUP_CREATE = "managed_postgresql_backup:create"
    MANAGED_POSTGRESQL_BACKUP_READ = "managed_postgresql_backup:read"
    MANAGED_POSTGRESQL_BACKUP_DELETE = "managed_postgresql_backup:delete"
    VOLUME_BACKUP_READ = "volume_backup:read"
    VOLUME_BACKUP_CREATE = "volume_backup:create"
    VOLUME_BACKUP_RESTORE = "volume_backup:restore"
    VOLUME_BACKUP_MANAGE_WORKSPACES = "volume_backup:manage_workspaces"
    MANAGED_POSTGRESQL_IMPORT_CREATE = "managed_postgresql_import:create"
    MANAGED_POSTGRESQL_IMPORT_READ = "managed_postgresql_import:read"
    MANAGED_POSTGRESQL_IMPORT_DELETE = "managed_postgresql_import:delete"
    USER_POOL_CREATE = "user_pool:create"
    USER_POOL_READ = "user_pool:read"
    USER_POOL_UPDATE = "user_pool:update"
    USER_POOL_DELETE = "user_pool:delete"
    USER_POOL_MANAGE_USERS = "user_pool:manage_users"
    VIRTUAL_MACHINE_CREATE = "virtual_machine:create"
    VIRTUAL_MACHINE_READ = "virtual_machine:read"
    VIRTUAL_MACHINE_UPDATE = "virtual_machine:update"
    VIRTUAL_MACHINE_DELETE = "virtual_machine:delete"
    VIRTUAL_MACHINE_CONSOLE = "virtual_machine:console"
    VIRTUAL_MACHINE_PORT_FORWARD = "virtual_machine:port_forward"
    VIRTUAL_MACHINE_DESKTOP = "virtual_machine:desktop"
    VIRTUAL_MACHINE_DESKTOP_BREAK_GLASS = "virtual_machine:desktop_break_glass"
    VIRTUAL_MACHINE_USER_CREATE = "virtual_machine_user:create"
    VIRTUAL_MACHINE_USER_READ = "virtual_machine_user:read"
    VIRTUAL_MACHINE_USER_UPDATE = "virtual_machine_user:update"
    VIRTUAL_MACHINE_USER_DELETE = "virtual_machine_user:delete"
    VOLUME_CREATE = "volume:create"
    VOLUME_READ = "volume:read"
    VOLUME_UPDATE = "volume:update"
    VOLUME_ATTACH = "volume:attach"
    VOLUME_DELETE = "volume:delete"
    AIRFLOW_CREATE = "airflow:create"
    AIRFLOW_READ = "airflow:read"
    AIRFLOW_UPDATE = "airflow:update"
    AIRFLOW_DELETE = "airflow:delete"
    AIRFLOW_OPERATE = "airflow:operate"
    AIRFLOW_DAGS_WRITE = "airflow:dags_write"
    AIRFLOW_CONNECTIONS_MANAGE = "airflow:connections_manage"
    AIRFLOW_ENVIRONMENT_LOGS_READ = "airflow:environment_logs_read"
    AIRFLOW_RUN_LOGS_READ = "airflow:run_logs_read"
    AIRFLOW_UI_ACCESS = "airflow:ui_access"
    AIRFLOW_DAG_RUN = "airflow:dag_run"
    AIRFLOW_UI_OPERATE = "airflow:ui_operate"
    AIRFLOW_UI_ADMIN = "airflow:ui_admin"
    CONTAINER_APP_CREATE = "container_app:create"
    CONTAINER_APP_READ = "container_app:read"
    CONTAINER_APP_UPDATE = "container_app:update"
    CONTAINER_APP_RESTART = "container_app:restart"
    CONTAINER_APP_DELETE = "container_app:delete"
    CONTAINER_APP_PORT_FORWARD = "container_app:port_forward"
    COMPUTE_DOCK_CREATE = "compute_dock:create"
    COMPUTE_DOCK_READ = "compute_dock:read"
    COMPUTE_DOCK_UPDATE = "compute_dock:update"
    COMPUTE_DOCK_DELETE = "compute_dock:delete"
    NEXTFLOW_CREATE = "nextflow:create"
    NEXTFLOW_READ = "nextflow:read"
    NEXTFLOW_UPDATE = "nextflow:update"
    NEXTFLOW_DELETE = "nextflow:delete"
    NEXTFLOW_RUN = "nextflow:run"
    APP_INSTANCE_CREATE = "app_instance:create"
    APP_INSTANCE_READ = "app_instance:read"
    APP_INSTANCE_UPDATE = "app_instance:update"
    APP_INSTANCE_DELETE = "app_instance:delete"
    DOMAIN_VERIFICATION_CREATE = "domain_verification:create"
    DOMAIN_VERIFICATION_READ = "domain_verification:read"
    DOMAIN_VERIFICATION_UPDATE = "domain_verification:update"
    DOMAIN_VERIFICATION_DELETE = "domain_verification:delete"
    WORKSTATION_TEMPLATE_CREATE = "workstation_template:create"
    WORKSTATION_TEMPLATE_UPDATE = "workstation_template:update"
    WORKSTATION_TEMPLATE_DELETE = "workstation_template:delete"
    DEV_WORKSTATION_CREATE = "dev_workstation:create"
    DEV_WORKSTATION_READ = "dev_workstation:read"
    DEV_WORKSTATION_UPDATE = "dev_workstation:update"
    DEV_WORKSTATION_DELETE = "dev_workstation:delete"
    DEV_WORKSTATION_AUDIT_READ = "dev_workstation:audit_read"
    CODE_SESSION_READ = "code_session:read"
    CODE_SESSION_CREATE = "code_session:create"
    CODE_SESSION_UPDATE = "code_session:update"
    CODE_SESSION_DELETE = "code_session:delete"
    CODE_PROFILE_CREATE = "code_profile:create"
    CODE_PROFILE_UPDATE = "code_profile:update"
    CODE_PROFILE_DELETE = "code_profile:delete"
    AGENT_VERDICTS_READ = "agent_verdicts:read"
    AGENT_VERDICTS_LIFT = "agent_verdicts:lift"
    AI_AGENT_CREATE = "ai_agent:create"
    AI_AGENT_READ = "ai_agent:read"
    AI_AGENT_UPDATE = "ai_agent:update"
    AI_AGENT_DELETE = "ai_agent:delete"
    API_KEY_CREATE = "api_key:create"
    API_KEY_CREATE_ORGANIZATION_KEY = "api_key:create_organization_key"
    API_KEY_UPDATE_ANY = "api_key:update_any"
    API_KEY_READ = "api_key:read"
    API_KEY_DELETE = "api_key:delete"
    API_KEY_SET_DATA_TAGS = "api_key:set_data_tags"
    LLM_ASYNC_JOB_READ = "llm_async_job:read"
    LLM_ASYNC_JOB_CANCEL = "llm_async_job:cancel"
    LLM_ASYNC_JOB_SET_RETENTION = "llm_async_job:set_retention"
    MCP_SERVER_READ = "mcp_server:read"
    MCP_SERVER_MANAGE = "mcp_server:manage"
    MCP_SERVER_INVOKE = "mcp_server:invoke"
    USER_INVITE = "user:invite"
    USER_READ = "user:read"
    USER_UPDATE = "user:update"
    USER_REMOVE = "user:remove"
    SERVICE_ACCOUNT_CREATE = "service_account:create"
    SERVICE_ACCOUNT_READ = "service_account:read"
    SERVICE_ACCOUNT_UPDATE = "service_account:update"
    SERVICE_ACCOUNT_DELETE = "service_account:delete"
    SERVICE_ACCOUNT_ISSUE_S3_KEY = "service_account:issue_s3_key"
    SERVICE_ACCOUNT_MANAGE_CREDENTIALS = "service_account:manage_credentials"
    GROUP_CREATE = "group:create"
    GROUP_READ = "group:read"
    GROUP_UPDATE = "group:update"
    GROUP_DELETE = "group:delete"
    ROLE_CREATE = "role:create"
    ROLE_READ = "role:read"
    ROLE_UPDATE = "role:update"
    ROLE_DELETE = "role:delete"
    GRANT_READ = "grant:read"
    GRANT_CREATE = "grant:create"
    GRANT_DELETE = "grant:delete"
    ORGANIZATION_POLICY_READ = "organization_policy:read"
    ORGANIZATION_POLICY_CREATE = "organization_policy:create"
    ORGANIZATION_POLICY_DELETE = "organization_policy:delete"
    USER_ATTRIBUTE_READ = "user_attribute:read"
    USER_ATTRIBUTE_ASSIGN = "user_attribute:assign"
    AUDIT_LOG_READ = "audit_log:read"
    VAUBAN_RULE_CREATE = "vauban_rule:create"
    VAUBAN_RULE_READ = "vauban_rule:read"
    VAUBAN_RULE_UPDATE = "vauban_rule:update"
    VAUBAN_RULE_DELETE = "vauban_rule:delete"
    LABEL_CREATE = "label:create"
    LABEL_READ = "label:read"
    LABEL_UPDATE = "label:update"
    LABEL_DELETE = "label:delete"
    MONITORING_READ = "monitoring:read"
    ALERTING_READ = "alerting:read"
    ALERTING_MANAGE = "alerting:manage"
    SUPPORT_READ = "support:read"
    SUPPORT_READ_ALL = "support:read_all"
    SUPPORT_WRITE = "support:write"
    REQUEST_READ = "request:read"
    REQUEST_WRITE = "request:write"
    REQUEST_AUDIT = "request:audit"
    LOG_INVESTIGATION_USE = "log_investigation:use"
    LOG_INVESTIGATION_PURGE = "log_investigation:purge"
    DOCS_READ = "docs:read"
    DOCS_MANAGE = "docs:manage"
    YGGDRASIL_READ = "yggdrasil:read"
    YGGDRASIL_WRITE = "yggdrasil:write"
    REGISTRY_PULL = "registry:pull"
    REGISTRY_PUSH = "registry:push"
    REGISTRY_DELETE = "registry:delete"
    REGISTRY_READ = "registry:read"
    REGISTRY_MANAGE = "registry:manage"
    REGISTRY_ADMIN = "registry:admin"
    FORGEJO_RUNNER_READ = "forgejo_runner:read"
    FORGEJO_RUNNER_MANAGE = "forgejo_runner:manage"
    HF_KEY_VALUE_CACHE_READ = "hf_key_value_cache:read"
    HF_KEY_VALUE_CACHE_MANAGE = "hf_key_value_cache:manage"
    HF_KEY_VALUE_CACHE_PORT_FORWARD = "hf_key_value_cache:port_forward"
    HF_RABBITMQ_READ = "hf_rabbitmq:read"
    HF_RABBITMQ_MANAGE = "hf_rabbitmq:manage"
    SERVICE_LINK_READ = "service_link:read"
    SERVICE_LINK_MANAGE = "service_link:manage"
    DASHBOARD_READ = "dashboard:read"
    DASHBOARD_WRITE = "dashboard:write"
    ONTOLOGY_CREATE = "ontology:create"
    ONTOLOGY_READ = "ontology:read"
    ONTOLOGY_UPDATE = "ontology:update"
    ONTOLOGY_DELETE = "ontology:delete"
    ONTOLOGY_EXECUTE = "ontology:execute"
    WORKLOAD_SECURITY_READ = "workload_security:read"
    WORKLOAD_SECURITY_SCAN = "workload_security:scan"
    RED_TEAM_READ = "red_team:read"
    RED_TEAM_RUN = "red_team:run"
    RED_TEAM_FINDINGS_READ = "red_team:findings_read"
    RED_TEAM_TRIAGE = "red_team:triage"
    RED_TEAM_MANAGE = "red_team:manage"
    HELM_CONVERSION_READ = "helm_conversion:read"
    HELM_CONVERSION_RUN = "helm_conversion:run"
    HELM_CONVERSION_MANAGE = "helm_conversion:manage"
    SQL_ENGINE_TABLE_DESCRIBE = "sql_engine_table:describe"
    SQL_ENGINE_TABLE_SELECT = "sql_engine_table:select"
    SQL_ENGINE_TABLE_INSERT = "sql_engine_table:insert"
    SQL_ENGINE_TABLE_UPDATE = "sql_engine_table:update"
    SQL_ENGINE_TABLE_DELETE = "sql_engine_table:delete"
    SQL_ENGINE_TABLE_ANNOTATE = "sql_engine_table:annotate"
    SQL_ENGINE_TABLE_ALTER = "sql_engine_table:alter"
    SQL_ENGINE_TABLE_CREATE = "sql_engine_table:create"
    SQL_ENGINE_TABLE_DROP = "sql_engine_table:drop"
    ARGOCD_READ = "argocd:read"
    ARGOCD_OPERATE = "argocd:operate"
    ARGOCD_DELETE = "argocd:delete"
    EXTERNAL_NETWORK_ATTACH = "external_network:attach"
    EGRESS_POLICY_READ = "egress_policy:read"
    EGRESS_POLICY_MANAGE = "egress_policy:manage"
    ORGANIZATION_EGRESS_MANAGE = "organization_egress:manage"
    ORGANIZATION_EGRESS_REVIEW = "organization_egress:review"


PermissionKeyLiteral: t.TypeAlias = t.Literal[
    "organization:read",
    "organization:update",
    "organization:delete",
    "organization:set_inference_rules",
    "harbor:create",
    "harbor:read",
    "harbor:delete",
    "harbor:network_isolation_update",
    "data_dock:create",
    "data_dock:read",
    "data_dock:update",
    "data_dock:delete",
    "data_container:create",
    "data_container:read",
    "data_container:update",
    "data_container:delete",
    "query:read",
    "query:execute",
    "query:cancel",
    "query:create",
    "query:update",
    "query:delete",
    "pipeline:create",
    "pipeline:read",
    "pipeline:update",
    "pipeline:delete",
    "pipeline:run",
    "secret:create",
    "secret:read",
    "secret:access",
    "secret:update",
    "secret:delete",
    "inference_service:create",
    "inference_service:read",
    "inference_service:update",
    "inference_service:delete",
    "inference_service:invoke",
    "bucket:create",
    "bucket:read",
    "bucket:update",
    "bucket:delete",
    "bucket:protection_update",
    "bucket:object_lock_update",
    "bucket:credentials_read",
    "bucket:read_objects",
    "bucket:list_objects",
    "bucket:write_objects",
    "bucket:create_objects",
    "bucket:delete_objects",
    "bucket:delete_object_versions",
    "bucket:write_object_tags",
    "bucket:write_object_retention",
    "bucket:write_object_legal_hold",
    "org_storage:read",
    "org_storage:update",
    "backup_target:create",
    "backup_target:read",
    "backup_target:update",
    "backup_target:delete",
    "kafka_hf_service:create",
    "kafka_hf_service:read",
    "kafka_hf_service:update",
    "kafka_hf_service:delete",
    "kafka_hf_service:rebalance",
    "kafka_hf_topic:read_messages",
    "kafka_hf_topic:produce",
    "kafka_hf_consumer_group:read",
    "kafka_hf_consumer_group:reset_offsets",
    "kafka_hf_consumer_group:delete",
    "kafka_hf_client:read",
    "kafka_hf_client:create",
    "kafka_hf_client:update",
    "kafka_hf_client:delete",
    "kafka_hf_client:rotate_secret",
    "kafka_hf_access:read",
    "kafka_hf_access:create",
    "kafka_hf_access:update",
    "kafka_hf_access:delete",
    "kafka_hf_schema:read",
    "kafka_hf_schema:write",
    "kafka_hf_replication:read",
    "kafka_hf_replication:create",
    "kafka_hf_replication:update",
    "kafka_hf_replication:delete",
    "stream_connector:read",
    "stream_connector:create",
    "stream_connector:update",
    "stream_connector:delete",
    "flink_hf_deployment:read",
    "flink_hf_deployment:create",
    "flink_hf_deployment:update",
    "flink_hf_deployment:delete",
    "stream_connector:operate",
    "flink_hf_deployment:operate",
    "flink_hf_deployment:execute_sql",
    "flink_artifact:read",
    "flink_artifact:create",
    "flink_artifact:delete",
    "managed_postgresql:create",
    "managed_postgresql:read",
    "managed_postgresql:update",
    "managed_postgresql:delete",
    "managed_postgresql:port_forward",
    "managed_postgresql:sql_read",
    "managed_postgresql:sql_write",
    "managed_postgresql_user:create",
    "managed_postgresql_user:read",
    "managed_postgresql_user:update",
    "managed_postgresql_user:delete",
    "managed_postgresql_backup:create",
    "managed_postgresql_backup:read",
    "managed_postgresql_backup:delete",
    "volume_backup:read",
    "volume_backup:create",
    "volume_backup:restore",
    "volume_backup:manage_workspaces",
    "managed_postgresql_import:create",
    "managed_postgresql_import:read",
    "managed_postgresql_import:delete",
    "user_pool:create",
    "user_pool:read",
    "user_pool:update",
    "user_pool:delete",
    "user_pool:manage_users",
    "virtual_machine:create",
    "virtual_machine:read",
    "virtual_machine:update",
    "virtual_machine:delete",
    "virtual_machine:console",
    "virtual_machine:port_forward",
    "virtual_machine:desktop",
    "virtual_machine:desktop_break_glass",
    "virtual_machine_user:create",
    "virtual_machine_user:read",
    "virtual_machine_user:update",
    "virtual_machine_user:delete",
    "volume:create",
    "volume:read",
    "volume:update",
    "volume:attach",
    "volume:delete",
    "airflow:create",
    "airflow:read",
    "airflow:update",
    "airflow:delete",
    "airflow:operate",
    "airflow:dags_write",
    "airflow:connections_manage",
    "airflow:environment_logs_read",
    "airflow:run_logs_read",
    "airflow:ui_access",
    "airflow:dag_run",
    "airflow:ui_operate",
    "airflow:ui_admin",
    "container_app:create",
    "container_app:read",
    "container_app:update",
    "container_app:restart",
    "container_app:delete",
    "container_app:port_forward",
    "compute_dock:create",
    "compute_dock:read",
    "compute_dock:update",
    "compute_dock:delete",
    "nextflow:create",
    "nextflow:read",
    "nextflow:update",
    "nextflow:delete",
    "nextflow:run",
    "app_instance:create",
    "app_instance:read",
    "app_instance:update",
    "app_instance:delete",
    "domain_verification:create",
    "domain_verification:read",
    "domain_verification:update",
    "domain_verification:delete",
    "workstation_template:create",
    "workstation_template:update",
    "workstation_template:delete",
    "dev_workstation:create",
    "dev_workstation:read",
    "dev_workstation:update",
    "dev_workstation:delete",
    "dev_workstation:audit_read",
    "code_session:read",
    "code_session:create",
    "code_session:update",
    "code_session:delete",
    "code_profile:create",
    "code_profile:update",
    "code_profile:delete",
    "agent_verdicts:read",
    "agent_verdicts:lift",
    "ai_agent:create",
    "ai_agent:read",
    "ai_agent:update",
    "ai_agent:delete",
    "api_key:create",
    "api_key:create_organization_key",
    "api_key:update_any",
    "api_key:read",
    "api_key:delete",
    "api_key:set_data_tags",
    "llm_async_job:read",
    "llm_async_job:cancel",
    "llm_async_job:set_retention",
    "mcp_server:read",
    "mcp_server:manage",
    "mcp_server:invoke",
    "user:invite",
    "user:read",
    "user:update",
    "user:remove",
    "service_account:create",
    "service_account:read",
    "service_account:update",
    "service_account:delete",
    "service_account:issue_s3_key",
    "service_account:manage_credentials",
    "group:create",
    "group:read",
    "group:update",
    "group:delete",
    "role:create",
    "role:read",
    "role:update",
    "role:delete",
    "grant:read",
    "grant:create",
    "grant:delete",
    "organization_policy:read",
    "organization_policy:create",
    "organization_policy:delete",
    "user_attribute:read",
    "user_attribute:assign",
    "audit_log:read",
    "vauban_rule:create",
    "vauban_rule:read",
    "vauban_rule:update",
    "vauban_rule:delete",
    "label:create",
    "label:read",
    "label:update",
    "label:delete",
    "monitoring:read",
    "alerting:read",
    "alerting:manage",
    "support:read",
    "support:read_all",
    "support:write",
    "request:read",
    "request:write",
    "request:audit",
    "log_investigation:use",
    "log_investigation:purge",
    "docs:read",
    "docs:manage",
    "yggdrasil:read",
    "yggdrasil:write",
    "registry:pull",
    "registry:push",
    "registry:delete",
    "registry:read",
    "registry:manage",
    "registry:admin",
    "forgejo_runner:read",
    "forgejo_runner:manage",
    "hf_key_value_cache:read",
    "hf_key_value_cache:manage",
    "hf_key_value_cache:port_forward",
    "hf_rabbitmq:read",
    "hf_rabbitmq:manage",
    "service_link:read",
    "service_link:manage",
    "dashboard:read",
    "dashboard:write",
    "ontology:create",
    "ontology:read",
    "ontology:update",
    "ontology:delete",
    "ontology:execute",
    "workload_security:read",
    "workload_security:scan",
    "red_team:read",
    "red_team:run",
    "red_team:findings_read",
    "red_team:triage",
    "red_team:manage",
    "helm_conversion:read",
    "helm_conversion:run",
    "helm_conversion:manage",
    "sql_engine_table:describe",
    "sql_engine_table:select",
    "sql_engine_table:insert",
    "sql_engine_table:update",
    "sql_engine_table:delete",
    "sql_engine_table:annotate",
    "sql_engine_table:alter",
    "sql_engine_table:create",
    "sql_engine_table:drop",
    "argocd:read",
    "argocd:operate",
    "argocd:delete",
    "external_network:attach",
    "egress_policy:read",
    "egress_policy:manage",
    "organization_egress:manage",
    "organization_egress:review",
]
"""The values of :class:`PermissionKey`, which arguments take as plain strings too."""
