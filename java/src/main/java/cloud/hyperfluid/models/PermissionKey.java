// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A control-plane permission key, <code>&lt;resource_type&gt;:&lt;action&gt;</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PermissionKey implements ToQueryParam {
    /** The value {@code "organization:read"}. */
    public static final PermissionKey ORGANIZATION_READ =
            new PermissionKey("organization:read", Value.ORGANIZATION_READ);

    /** The value {@code "organization:update"}. */
    public static final PermissionKey ORGANIZATION_UPDATE =
            new PermissionKey("organization:update", Value.ORGANIZATION_UPDATE);

    /** The value {@code "organization:delete"}. */
    public static final PermissionKey ORGANIZATION_DELETE =
            new PermissionKey("organization:delete", Value.ORGANIZATION_DELETE);

    /** The value {@code "organization:set_inference_rules"}. */
    public static final PermissionKey ORGANIZATION_SET_INFERENCE_RULES =
            new PermissionKey(
                    "organization:set_inference_rules", Value.ORGANIZATION_SET_INFERENCE_RULES);

    /** The value {@code "harbor:create"}. */
    public static final PermissionKey HARBOR_CREATE =
            new PermissionKey("harbor:create", Value.HARBOR_CREATE);

    /** The value {@code "harbor:read"}. */
    public static final PermissionKey HARBOR_READ =
            new PermissionKey("harbor:read", Value.HARBOR_READ);

    /** The value {@code "harbor:delete"}. */
    public static final PermissionKey HARBOR_DELETE =
            new PermissionKey("harbor:delete", Value.HARBOR_DELETE);

    /** The value {@code "harbor:network_isolation_update"}. */
    public static final PermissionKey HARBOR_NETWORK_ISOLATION_UPDATE =
            new PermissionKey(
                    "harbor:network_isolation_update", Value.HARBOR_NETWORK_ISOLATION_UPDATE);

    /** The value {@code "data_dock:create"}. */
    public static final PermissionKey DATA_DOCK_CREATE =
            new PermissionKey("data_dock:create", Value.DATA_DOCK_CREATE);

    /** The value {@code "data_dock:read"}. */
    public static final PermissionKey DATA_DOCK_READ =
            new PermissionKey("data_dock:read", Value.DATA_DOCK_READ);

    /** The value {@code "data_dock:update"}. */
    public static final PermissionKey DATA_DOCK_UPDATE =
            new PermissionKey("data_dock:update", Value.DATA_DOCK_UPDATE);

    /** The value {@code "data_dock:delete"}. */
    public static final PermissionKey DATA_DOCK_DELETE =
            new PermissionKey("data_dock:delete", Value.DATA_DOCK_DELETE);

    /** The value {@code "data_container:create"}. */
    public static final PermissionKey DATA_CONTAINER_CREATE =
            new PermissionKey("data_container:create", Value.DATA_CONTAINER_CREATE);

    /** The value {@code "data_container:read"}. */
    public static final PermissionKey DATA_CONTAINER_READ =
            new PermissionKey("data_container:read", Value.DATA_CONTAINER_READ);

    /** The value {@code "data_container:update"}. */
    public static final PermissionKey DATA_CONTAINER_UPDATE =
            new PermissionKey("data_container:update", Value.DATA_CONTAINER_UPDATE);

    /** The value {@code "data_container:delete"}. */
    public static final PermissionKey DATA_CONTAINER_DELETE =
            new PermissionKey("data_container:delete", Value.DATA_CONTAINER_DELETE);

    /** The value {@code "query:read"}. */
    public static final PermissionKey QUERY_READ =
            new PermissionKey("query:read", Value.QUERY_READ);

    /** The value {@code "query:execute"}. */
    public static final PermissionKey QUERY_EXECUTE =
            new PermissionKey("query:execute", Value.QUERY_EXECUTE);

    /** The value {@code "query:cancel"}. */
    public static final PermissionKey QUERY_CANCEL =
            new PermissionKey("query:cancel", Value.QUERY_CANCEL);

    /** The value {@code "query:create"}. */
    public static final PermissionKey QUERY_CREATE =
            new PermissionKey("query:create", Value.QUERY_CREATE);

    /** The value {@code "query:update"}. */
    public static final PermissionKey QUERY_UPDATE =
            new PermissionKey("query:update", Value.QUERY_UPDATE);

    /** The value {@code "query:delete"}. */
    public static final PermissionKey QUERY_DELETE =
            new PermissionKey("query:delete", Value.QUERY_DELETE);

    /** The value {@code "pipeline:create"}. */
    public static final PermissionKey PIPELINE_CREATE =
            new PermissionKey("pipeline:create", Value.PIPELINE_CREATE);

    /** The value {@code "pipeline:read"}. */
    public static final PermissionKey PIPELINE_READ =
            new PermissionKey("pipeline:read", Value.PIPELINE_READ);

    /** The value {@code "pipeline:update"}. */
    public static final PermissionKey PIPELINE_UPDATE =
            new PermissionKey("pipeline:update", Value.PIPELINE_UPDATE);

    /** The value {@code "pipeline:delete"}. */
    public static final PermissionKey PIPELINE_DELETE =
            new PermissionKey("pipeline:delete", Value.PIPELINE_DELETE);

    /** The value {@code "pipeline:run"}. */
    public static final PermissionKey PIPELINE_RUN =
            new PermissionKey("pipeline:run", Value.PIPELINE_RUN);

    /** The value {@code "secret:create"}. */
    public static final PermissionKey SECRET_CREATE =
            new PermissionKey("secret:create", Value.SECRET_CREATE);

    /** The value {@code "secret:read"}. */
    public static final PermissionKey SECRET_READ =
            new PermissionKey("secret:read", Value.SECRET_READ);

    /** The value {@code "secret:access"}. */
    public static final PermissionKey SECRET_ACCESS =
            new PermissionKey("secret:access", Value.SECRET_ACCESS);

    /** The value {@code "secret:update"}. */
    public static final PermissionKey SECRET_UPDATE =
            new PermissionKey("secret:update", Value.SECRET_UPDATE);

    /** The value {@code "secret:delete"}. */
    public static final PermissionKey SECRET_DELETE =
            new PermissionKey("secret:delete", Value.SECRET_DELETE);

    /** The value {@code "inference_service:create"}. */
    public static final PermissionKey INFERENCE_SERVICE_CREATE =
            new PermissionKey("inference_service:create", Value.INFERENCE_SERVICE_CREATE);

    /** The value {@code "inference_service:read"}. */
    public static final PermissionKey INFERENCE_SERVICE_READ =
            new PermissionKey("inference_service:read", Value.INFERENCE_SERVICE_READ);

    /** The value {@code "inference_service:update"}. */
    public static final PermissionKey INFERENCE_SERVICE_UPDATE =
            new PermissionKey("inference_service:update", Value.INFERENCE_SERVICE_UPDATE);

    /** The value {@code "inference_service:delete"}. */
    public static final PermissionKey INFERENCE_SERVICE_DELETE =
            new PermissionKey("inference_service:delete", Value.INFERENCE_SERVICE_DELETE);

    /** The value {@code "inference_service:invoke"}. */
    public static final PermissionKey INFERENCE_SERVICE_INVOKE =
            new PermissionKey("inference_service:invoke", Value.INFERENCE_SERVICE_INVOKE);

    /** The value {@code "bucket:create"}. */
    public static final PermissionKey BUCKET_CREATE =
            new PermissionKey("bucket:create", Value.BUCKET_CREATE);

    /** The value {@code "bucket:read"}. */
    public static final PermissionKey BUCKET_READ =
            new PermissionKey("bucket:read", Value.BUCKET_READ);

    /** The value {@code "bucket:update"}. */
    public static final PermissionKey BUCKET_UPDATE =
            new PermissionKey("bucket:update", Value.BUCKET_UPDATE);

    /** The value {@code "bucket:delete"}. */
    public static final PermissionKey BUCKET_DELETE =
            new PermissionKey("bucket:delete", Value.BUCKET_DELETE);

    /** The value {@code "bucket:protection_update"}. */
    public static final PermissionKey BUCKET_PROTECTION_UPDATE =
            new PermissionKey("bucket:protection_update", Value.BUCKET_PROTECTION_UPDATE);

    /** The value {@code "bucket:object_lock_update"}. */
    public static final PermissionKey BUCKET_OBJECT_LOCK_UPDATE =
            new PermissionKey("bucket:object_lock_update", Value.BUCKET_OBJECT_LOCK_UPDATE);

    /** The value {@code "bucket:credentials_read"}. */
    public static final PermissionKey BUCKET_CREDENTIALS_READ =
            new PermissionKey("bucket:credentials_read", Value.BUCKET_CREDENTIALS_READ);

    /** The value {@code "bucket:read_objects"}. */
    public static final PermissionKey BUCKET_READ_OBJECTS =
            new PermissionKey("bucket:read_objects", Value.BUCKET_READ_OBJECTS);

    /** The value {@code "bucket:list_objects"}. */
    public static final PermissionKey BUCKET_LIST_OBJECTS =
            new PermissionKey("bucket:list_objects", Value.BUCKET_LIST_OBJECTS);

    /** The value {@code "bucket:write_objects"}. */
    public static final PermissionKey BUCKET_WRITE_OBJECTS =
            new PermissionKey("bucket:write_objects", Value.BUCKET_WRITE_OBJECTS);

    /** The value {@code "bucket:create_objects"}. */
    public static final PermissionKey BUCKET_CREATE_OBJECTS =
            new PermissionKey("bucket:create_objects", Value.BUCKET_CREATE_OBJECTS);

    /** The value {@code "bucket:delete_objects"}. */
    public static final PermissionKey BUCKET_DELETE_OBJECTS =
            new PermissionKey("bucket:delete_objects", Value.BUCKET_DELETE_OBJECTS);

    /** The value {@code "bucket:delete_object_versions"}. */
    public static final PermissionKey BUCKET_DELETE_OBJECT_VERSIONS =
            new PermissionKey("bucket:delete_object_versions", Value.BUCKET_DELETE_OBJECT_VERSIONS);

    /** The value {@code "bucket:write_object_tags"}. */
    public static final PermissionKey BUCKET_WRITE_OBJECT_TAGS =
            new PermissionKey("bucket:write_object_tags", Value.BUCKET_WRITE_OBJECT_TAGS);

    /** The value {@code "bucket:write_object_retention"}. */
    public static final PermissionKey BUCKET_WRITE_OBJECT_RETENTION =
            new PermissionKey("bucket:write_object_retention", Value.BUCKET_WRITE_OBJECT_RETENTION);

    /** The value {@code "bucket:write_object_legal_hold"}. */
    public static final PermissionKey BUCKET_WRITE_OBJECT_LEGAL_HOLD =
            new PermissionKey(
                    "bucket:write_object_legal_hold", Value.BUCKET_WRITE_OBJECT_LEGAL_HOLD);

    /** The value {@code "org_storage:read"}. */
    public static final PermissionKey ORG_STORAGE_READ =
            new PermissionKey("org_storage:read", Value.ORG_STORAGE_READ);

    /** The value {@code "org_storage:update"}. */
    public static final PermissionKey ORG_STORAGE_UPDATE =
            new PermissionKey("org_storage:update", Value.ORG_STORAGE_UPDATE);

    /** The value {@code "backup_target:create"}. */
    public static final PermissionKey BACKUP_TARGET_CREATE =
            new PermissionKey("backup_target:create", Value.BACKUP_TARGET_CREATE);

    /** The value {@code "backup_target:read"}. */
    public static final PermissionKey BACKUP_TARGET_READ =
            new PermissionKey("backup_target:read", Value.BACKUP_TARGET_READ);

    /** The value {@code "backup_target:update"}. */
    public static final PermissionKey BACKUP_TARGET_UPDATE =
            new PermissionKey("backup_target:update", Value.BACKUP_TARGET_UPDATE);

    /** The value {@code "backup_target:delete"}. */
    public static final PermissionKey BACKUP_TARGET_DELETE =
            new PermissionKey("backup_target:delete", Value.BACKUP_TARGET_DELETE);

    /** The value {@code "kafka_hf_service:create"}. */
    public static final PermissionKey KAFKA_HF_SERVICE_CREATE =
            new PermissionKey("kafka_hf_service:create", Value.KAFKA_HF_SERVICE_CREATE);

    /** The value {@code "kafka_hf_service:read"}. */
    public static final PermissionKey KAFKA_HF_SERVICE_READ =
            new PermissionKey("kafka_hf_service:read", Value.KAFKA_HF_SERVICE_READ);

    /** The value {@code "kafka_hf_service:update"}. */
    public static final PermissionKey KAFKA_HF_SERVICE_UPDATE =
            new PermissionKey("kafka_hf_service:update", Value.KAFKA_HF_SERVICE_UPDATE);

    /** The value {@code "kafka_hf_service:delete"}. */
    public static final PermissionKey KAFKA_HF_SERVICE_DELETE =
            new PermissionKey("kafka_hf_service:delete", Value.KAFKA_HF_SERVICE_DELETE);

    /** The value {@code "kafka_hf_service:rebalance"}. */
    public static final PermissionKey KAFKA_HF_SERVICE_REBALANCE =
            new PermissionKey("kafka_hf_service:rebalance", Value.KAFKA_HF_SERVICE_REBALANCE);

    /** The value {@code "kafka_hf_topic:read_messages"}. */
    public static final PermissionKey KAFKA_HF_TOPIC_READ_MESSAGES =
            new PermissionKey("kafka_hf_topic:read_messages", Value.KAFKA_HF_TOPIC_READ_MESSAGES);

    /** The value {@code "kafka_hf_topic:produce"}. */
    public static final PermissionKey KAFKA_HF_TOPIC_PRODUCE =
            new PermissionKey("kafka_hf_topic:produce", Value.KAFKA_HF_TOPIC_PRODUCE);

    /** The value {@code "kafka_hf_consumer_group:read"}. */
    public static final PermissionKey KAFKA_HF_CONSUMER_GROUP_READ =
            new PermissionKey("kafka_hf_consumer_group:read", Value.KAFKA_HF_CONSUMER_GROUP_READ);

    /** The value {@code "kafka_hf_consumer_group:reset_offsets"}. */
    public static final PermissionKey KAFKA_HF_CONSUMER_GROUP_RESET_OFFSETS =
            new PermissionKey(
                    "kafka_hf_consumer_group:reset_offsets",
                    Value.KAFKA_HF_CONSUMER_GROUP_RESET_OFFSETS);

    /** The value {@code "kafka_hf_consumer_group:delete"}. */
    public static final PermissionKey KAFKA_HF_CONSUMER_GROUP_DELETE =
            new PermissionKey(
                    "kafka_hf_consumer_group:delete", Value.KAFKA_HF_CONSUMER_GROUP_DELETE);

    /** The value {@code "kafka_hf_client:read"}. */
    public static final PermissionKey KAFKA_HF_CLIENT_READ =
            new PermissionKey("kafka_hf_client:read", Value.KAFKA_HF_CLIENT_READ);

    /** The value {@code "kafka_hf_client:create"}. */
    public static final PermissionKey KAFKA_HF_CLIENT_CREATE =
            new PermissionKey("kafka_hf_client:create", Value.KAFKA_HF_CLIENT_CREATE);

    /** The value {@code "kafka_hf_client:update"}. */
    public static final PermissionKey KAFKA_HF_CLIENT_UPDATE =
            new PermissionKey("kafka_hf_client:update", Value.KAFKA_HF_CLIENT_UPDATE);

    /** The value {@code "kafka_hf_client:delete"}. */
    public static final PermissionKey KAFKA_HF_CLIENT_DELETE =
            new PermissionKey("kafka_hf_client:delete", Value.KAFKA_HF_CLIENT_DELETE);

    /** The value {@code "kafka_hf_client:rotate_secret"}. */
    public static final PermissionKey KAFKA_HF_CLIENT_ROTATE_SECRET =
            new PermissionKey("kafka_hf_client:rotate_secret", Value.KAFKA_HF_CLIENT_ROTATE_SECRET);

    /** The value {@code "kafka_hf_access:read"}. */
    public static final PermissionKey KAFKA_HF_ACCESS_READ =
            new PermissionKey("kafka_hf_access:read", Value.KAFKA_HF_ACCESS_READ);

    /** The value {@code "kafka_hf_access:create"}. */
    public static final PermissionKey KAFKA_HF_ACCESS_CREATE =
            new PermissionKey("kafka_hf_access:create", Value.KAFKA_HF_ACCESS_CREATE);

    /** The value {@code "kafka_hf_access:update"}. */
    public static final PermissionKey KAFKA_HF_ACCESS_UPDATE =
            new PermissionKey("kafka_hf_access:update", Value.KAFKA_HF_ACCESS_UPDATE);

    /** The value {@code "kafka_hf_access:delete"}. */
    public static final PermissionKey KAFKA_HF_ACCESS_DELETE =
            new PermissionKey("kafka_hf_access:delete", Value.KAFKA_HF_ACCESS_DELETE);

    /** The value {@code "kafka_hf_schema:read"}. */
    public static final PermissionKey KAFKA_HF_SCHEMA_READ =
            new PermissionKey("kafka_hf_schema:read", Value.KAFKA_HF_SCHEMA_READ);

    /** The value {@code "kafka_hf_schema:write"}. */
    public static final PermissionKey KAFKA_HF_SCHEMA_WRITE =
            new PermissionKey("kafka_hf_schema:write", Value.KAFKA_HF_SCHEMA_WRITE);

    /** The value {@code "kafka_hf_replication:read"}. */
    public static final PermissionKey KAFKA_HF_REPLICATION_READ =
            new PermissionKey("kafka_hf_replication:read", Value.KAFKA_HF_REPLICATION_READ);

    /** The value {@code "kafka_hf_replication:create"}. */
    public static final PermissionKey KAFKA_HF_REPLICATION_CREATE =
            new PermissionKey("kafka_hf_replication:create", Value.KAFKA_HF_REPLICATION_CREATE);

    /** The value {@code "kafka_hf_replication:update"}. */
    public static final PermissionKey KAFKA_HF_REPLICATION_UPDATE =
            new PermissionKey("kafka_hf_replication:update", Value.KAFKA_HF_REPLICATION_UPDATE);

    /** The value {@code "kafka_hf_replication:delete"}. */
    public static final PermissionKey KAFKA_HF_REPLICATION_DELETE =
            new PermissionKey("kafka_hf_replication:delete", Value.KAFKA_HF_REPLICATION_DELETE);

    /** The value {@code "stream_connector:read"}. */
    public static final PermissionKey STREAM_CONNECTOR_READ =
            new PermissionKey("stream_connector:read", Value.STREAM_CONNECTOR_READ);

    /** The value {@code "stream_connector:create"}. */
    public static final PermissionKey STREAM_CONNECTOR_CREATE =
            new PermissionKey("stream_connector:create", Value.STREAM_CONNECTOR_CREATE);

    /** The value {@code "stream_connector:update"}. */
    public static final PermissionKey STREAM_CONNECTOR_UPDATE =
            new PermissionKey("stream_connector:update", Value.STREAM_CONNECTOR_UPDATE);

    /** The value {@code "stream_connector:delete"}. */
    public static final PermissionKey STREAM_CONNECTOR_DELETE =
            new PermissionKey("stream_connector:delete", Value.STREAM_CONNECTOR_DELETE);

    /** The value {@code "flink_hf_deployment:read"}. */
    public static final PermissionKey FLINK_HF_DEPLOYMENT_READ =
            new PermissionKey("flink_hf_deployment:read", Value.FLINK_HF_DEPLOYMENT_READ);

    /** The value {@code "flink_hf_deployment:create"}. */
    public static final PermissionKey FLINK_HF_DEPLOYMENT_CREATE =
            new PermissionKey("flink_hf_deployment:create", Value.FLINK_HF_DEPLOYMENT_CREATE);

    /** The value {@code "flink_hf_deployment:update"}. */
    public static final PermissionKey FLINK_HF_DEPLOYMENT_UPDATE =
            new PermissionKey("flink_hf_deployment:update", Value.FLINK_HF_DEPLOYMENT_UPDATE);

    /** The value {@code "flink_hf_deployment:delete"}. */
    public static final PermissionKey FLINK_HF_DEPLOYMENT_DELETE =
            new PermissionKey("flink_hf_deployment:delete", Value.FLINK_HF_DEPLOYMENT_DELETE);

    /** The value {@code "stream_connector:operate"}. */
    public static final PermissionKey STREAM_CONNECTOR_OPERATE =
            new PermissionKey("stream_connector:operate", Value.STREAM_CONNECTOR_OPERATE);

    /** The value {@code "flink_hf_deployment:operate"}. */
    public static final PermissionKey FLINK_HF_DEPLOYMENT_OPERATE =
            new PermissionKey("flink_hf_deployment:operate", Value.FLINK_HF_DEPLOYMENT_OPERATE);

    /** The value {@code "flink_hf_deployment:execute_sql"}. */
    public static final PermissionKey FLINK_HF_DEPLOYMENT_EXECUTE_SQL =
            new PermissionKey(
                    "flink_hf_deployment:execute_sql", Value.FLINK_HF_DEPLOYMENT_EXECUTE_SQL);

    /** The value {@code "flink_artifact:read"}. */
    public static final PermissionKey FLINK_ARTIFACT_READ =
            new PermissionKey("flink_artifact:read", Value.FLINK_ARTIFACT_READ);

    /** The value {@code "flink_artifact:create"}. */
    public static final PermissionKey FLINK_ARTIFACT_CREATE =
            new PermissionKey("flink_artifact:create", Value.FLINK_ARTIFACT_CREATE);

    /** The value {@code "flink_artifact:delete"}. */
    public static final PermissionKey FLINK_ARTIFACT_DELETE =
            new PermissionKey("flink_artifact:delete", Value.FLINK_ARTIFACT_DELETE);

    /** The value {@code "managed_postgresql:create"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_CREATE =
            new PermissionKey("managed_postgresql:create", Value.MANAGED_POSTGRESQL_CREATE);

    /** The value {@code "managed_postgresql:read"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_READ =
            new PermissionKey("managed_postgresql:read", Value.MANAGED_POSTGRESQL_READ);

    /** The value {@code "managed_postgresql:update"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_UPDATE =
            new PermissionKey("managed_postgresql:update", Value.MANAGED_POSTGRESQL_UPDATE);

    /** The value {@code "managed_postgresql:delete"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_DELETE =
            new PermissionKey("managed_postgresql:delete", Value.MANAGED_POSTGRESQL_DELETE);

    /** The value {@code "managed_postgresql:port_forward"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_PORT_FORWARD =
            new PermissionKey(
                    "managed_postgresql:port_forward", Value.MANAGED_POSTGRESQL_PORT_FORWARD);

    /** The value {@code "managed_postgresql:sql_read"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_SQL_READ =
            new PermissionKey("managed_postgresql:sql_read", Value.MANAGED_POSTGRESQL_SQL_READ);

    /** The value {@code "managed_postgresql:sql_write"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_SQL_WRITE =
            new PermissionKey("managed_postgresql:sql_write", Value.MANAGED_POSTGRESQL_SQL_WRITE);

    /** The value {@code "managed_postgresql_user:create"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_USER_CREATE =
            new PermissionKey(
                    "managed_postgresql_user:create", Value.MANAGED_POSTGRESQL_USER_CREATE);

    /** The value {@code "managed_postgresql_user:read"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_USER_READ =
            new PermissionKey("managed_postgresql_user:read", Value.MANAGED_POSTGRESQL_USER_READ);

    /** The value {@code "managed_postgresql_user:update"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_USER_UPDATE =
            new PermissionKey(
                    "managed_postgresql_user:update", Value.MANAGED_POSTGRESQL_USER_UPDATE);

    /** The value {@code "managed_postgresql_user:delete"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_USER_DELETE =
            new PermissionKey(
                    "managed_postgresql_user:delete", Value.MANAGED_POSTGRESQL_USER_DELETE);

    /** The value {@code "managed_postgresql_backup:create"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_BACKUP_CREATE =
            new PermissionKey(
                    "managed_postgresql_backup:create", Value.MANAGED_POSTGRESQL_BACKUP_CREATE);

    /** The value {@code "managed_postgresql_backup:read"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_BACKUP_READ =
            new PermissionKey(
                    "managed_postgresql_backup:read", Value.MANAGED_POSTGRESQL_BACKUP_READ);

    /** The value {@code "managed_postgresql_backup:delete"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_BACKUP_DELETE =
            new PermissionKey(
                    "managed_postgresql_backup:delete", Value.MANAGED_POSTGRESQL_BACKUP_DELETE);

    /** The value {@code "volume_backup:read"}. */
    public static final PermissionKey VOLUME_BACKUP_READ =
            new PermissionKey("volume_backup:read", Value.VOLUME_BACKUP_READ);

    /** The value {@code "volume_backup:create"}. */
    public static final PermissionKey VOLUME_BACKUP_CREATE =
            new PermissionKey("volume_backup:create", Value.VOLUME_BACKUP_CREATE);

    /** The value {@code "volume_backup:restore"}. */
    public static final PermissionKey VOLUME_BACKUP_RESTORE =
            new PermissionKey("volume_backup:restore", Value.VOLUME_BACKUP_RESTORE);

    /** The value {@code "volume_backup:manage_workspaces"}. */
    public static final PermissionKey VOLUME_BACKUP_MANAGE_WORKSPACES =
            new PermissionKey(
                    "volume_backup:manage_workspaces", Value.VOLUME_BACKUP_MANAGE_WORKSPACES);

    /** The value {@code "managed_postgresql_import:create"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_IMPORT_CREATE =
            new PermissionKey(
                    "managed_postgresql_import:create", Value.MANAGED_POSTGRESQL_IMPORT_CREATE);

    /** The value {@code "managed_postgresql_import:read"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_IMPORT_READ =
            new PermissionKey(
                    "managed_postgresql_import:read", Value.MANAGED_POSTGRESQL_IMPORT_READ);

    /** The value {@code "managed_postgresql_import:delete"}. */
    public static final PermissionKey MANAGED_POSTGRESQL_IMPORT_DELETE =
            new PermissionKey(
                    "managed_postgresql_import:delete", Value.MANAGED_POSTGRESQL_IMPORT_DELETE);

    /** The value {@code "user_pool:create"}. */
    public static final PermissionKey USER_POOL_CREATE =
            new PermissionKey("user_pool:create", Value.USER_POOL_CREATE);

    /** The value {@code "user_pool:read"}. */
    public static final PermissionKey USER_POOL_READ =
            new PermissionKey("user_pool:read", Value.USER_POOL_READ);

    /** The value {@code "user_pool:update"}. */
    public static final PermissionKey USER_POOL_UPDATE =
            new PermissionKey("user_pool:update", Value.USER_POOL_UPDATE);

    /** The value {@code "user_pool:delete"}. */
    public static final PermissionKey USER_POOL_DELETE =
            new PermissionKey("user_pool:delete", Value.USER_POOL_DELETE);

    /** The value {@code "user_pool:manage_users"}. */
    public static final PermissionKey USER_POOL_MANAGE_USERS =
            new PermissionKey("user_pool:manage_users", Value.USER_POOL_MANAGE_USERS);

    /** The value {@code "virtual_machine:create"}. */
    public static final PermissionKey VIRTUAL_MACHINE_CREATE =
            new PermissionKey("virtual_machine:create", Value.VIRTUAL_MACHINE_CREATE);

    /** The value {@code "virtual_machine:read"}. */
    public static final PermissionKey VIRTUAL_MACHINE_READ =
            new PermissionKey("virtual_machine:read", Value.VIRTUAL_MACHINE_READ);

    /** The value {@code "virtual_machine:update"}. */
    public static final PermissionKey VIRTUAL_MACHINE_UPDATE =
            new PermissionKey("virtual_machine:update", Value.VIRTUAL_MACHINE_UPDATE);

    /** The value {@code "virtual_machine:delete"}. */
    public static final PermissionKey VIRTUAL_MACHINE_DELETE =
            new PermissionKey("virtual_machine:delete", Value.VIRTUAL_MACHINE_DELETE);

    /** The value {@code "virtual_machine:console"}. */
    public static final PermissionKey VIRTUAL_MACHINE_CONSOLE =
            new PermissionKey("virtual_machine:console", Value.VIRTUAL_MACHINE_CONSOLE);

    /** The value {@code "virtual_machine:port_forward"}. */
    public static final PermissionKey VIRTUAL_MACHINE_PORT_FORWARD =
            new PermissionKey("virtual_machine:port_forward", Value.VIRTUAL_MACHINE_PORT_FORWARD);

    /** The value {@code "virtual_machine:desktop"}. */
    public static final PermissionKey VIRTUAL_MACHINE_DESKTOP =
            new PermissionKey("virtual_machine:desktop", Value.VIRTUAL_MACHINE_DESKTOP);

    /** The value {@code "virtual_machine:desktop_break_glass"}. */
    public static final PermissionKey VIRTUAL_MACHINE_DESKTOP_BREAK_GLASS =
            new PermissionKey(
                    "virtual_machine:desktop_break_glass",
                    Value.VIRTUAL_MACHINE_DESKTOP_BREAK_GLASS);

    /** The value {@code "virtual_machine_user:create"}. */
    public static final PermissionKey VIRTUAL_MACHINE_USER_CREATE =
            new PermissionKey("virtual_machine_user:create", Value.VIRTUAL_MACHINE_USER_CREATE);

    /** The value {@code "virtual_machine_user:read"}. */
    public static final PermissionKey VIRTUAL_MACHINE_USER_READ =
            new PermissionKey("virtual_machine_user:read", Value.VIRTUAL_MACHINE_USER_READ);

    /** The value {@code "virtual_machine_user:update"}. */
    public static final PermissionKey VIRTUAL_MACHINE_USER_UPDATE =
            new PermissionKey("virtual_machine_user:update", Value.VIRTUAL_MACHINE_USER_UPDATE);

    /** The value {@code "virtual_machine_user:delete"}. */
    public static final PermissionKey VIRTUAL_MACHINE_USER_DELETE =
            new PermissionKey("virtual_machine_user:delete", Value.VIRTUAL_MACHINE_USER_DELETE);

    /** The value {@code "volume:create"}. */
    public static final PermissionKey VOLUME_CREATE =
            new PermissionKey("volume:create", Value.VOLUME_CREATE);

    /** The value {@code "volume:read"}. */
    public static final PermissionKey VOLUME_READ =
            new PermissionKey("volume:read", Value.VOLUME_READ);

    /** The value {@code "volume:update"}. */
    public static final PermissionKey VOLUME_UPDATE =
            new PermissionKey("volume:update", Value.VOLUME_UPDATE);

    /** The value {@code "volume:attach"}. */
    public static final PermissionKey VOLUME_ATTACH =
            new PermissionKey("volume:attach", Value.VOLUME_ATTACH);

    /** The value {@code "volume:delete"}. */
    public static final PermissionKey VOLUME_DELETE =
            new PermissionKey("volume:delete", Value.VOLUME_DELETE);

    /** The value {@code "airflow:create"}. */
    public static final PermissionKey AIRFLOW_CREATE =
            new PermissionKey("airflow:create", Value.AIRFLOW_CREATE);

    /** The value {@code "airflow:read"}. */
    public static final PermissionKey AIRFLOW_READ =
            new PermissionKey("airflow:read", Value.AIRFLOW_READ);

    /** The value {@code "airflow:update"}. */
    public static final PermissionKey AIRFLOW_UPDATE =
            new PermissionKey("airflow:update", Value.AIRFLOW_UPDATE);

    /** The value {@code "airflow:delete"}. */
    public static final PermissionKey AIRFLOW_DELETE =
            new PermissionKey("airflow:delete", Value.AIRFLOW_DELETE);

    /** The value {@code "airflow:operate"}. */
    public static final PermissionKey AIRFLOW_OPERATE =
            new PermissionKey("airflow:operate", Value.AIRFLOW_OPERATE);

    /** The value {@code "airflow:dags_write"}. */
    public static final PermissionKey AIRFLOW_DAGS_WRITE =
            new PermissionKey("airflow:dags_write", Value.AIRFLOW_DAGS_WRITE);

    /** The value {@code "airflow:connections_manage"}. */
    public static final PermissionKey AIRFLOW_CONNECTIONS_MANAGE =
            new PermissionKey("airflow:connections_manage", Value.AIRFLOW_CONNECTIONS_MANAGE);

    /** The value {@code "airflow:environment_logs_read"}. */
    public static final PermissionKey AIRFLOW_ENVIRONMENT_LOGS_READ =
            new PermissionKey("airflow:environment_logs_read", Value.AIRFLOW_ENVIRONMENT_LOGS_READ);

    /** The value {@code "airflow:run_logs_read"}. */
    public static final PermissionKey AIRFLOW_RUN_LOGS_READ =
            new PermissionKey("airflow:run_logs_read", Value.AIRFLOW_RUN_LOGS_READ);

    /** The value {@code "airflow:ui_access"}. */
    public static final PermissionKey AIRFLOW_UI_ACCESS =
            new PermissionKey("airflow:ui_access", Value.AIRFLOW_UI_ACCESS);

    /** The value {@code "airflow:dag_run"}. */
    public static final PermissionKey AIRFLOW_DAG_RUN =
            new PermissionKey("airflow:dag_run", Value.AIRFLOW_DAG_RUN);

    /** The value {@code "airflow:ui_operate"}. */
    public static final PermissionKey AIRFLOW_UI_OPERATE =
            new PermissionKey("airflow:ui_operate", Value.AIRFLOW_UI_OPERATE);

    /** The value {@code "airflow:ui_admin"}. */
    public static final PermissionKey AIRFLOW_UI_ADMIN =
            new PermissionKey("airflow:ui_admin", Value.AIRFLOW_UI_ADMIN);

    /** The value {@code "container_app:create"}. */
    public static final PermissionKey CONTAINER_APP_CREATE =
            new PermissionKey("container_app:create", Value.CONTAINER_APP_CREATE);

    /** The value {@code "container_app:read"}. */
    public static final PermissionKey CONTAINER_APP_READ =
            new PermissionKey("container_app:read", Value.CONTAINER_APP_READ);

    /** The value {@code "container_app:update"}. */
    public static final PermissionKey CONTAINER_APP_UPDATE =
            new PermissionKey("container_app:update", Value.CONTAINER_APP_UPDATE);

    /** The value {@code "container_app:restart"}. */
    public static final PermissionKey CONTAINER_APP_RESTART =
            new PermissionKey("container_app:restart", Value.CONTAINER_APP_RESTART);

    /** The value {@code "container_app:delete"}. */
    public static final PermissionKey CONTAINER_APP_DELETE =
            new PermissionKey("container_app:delete", Value.CONTAINER_APP_DELETE);

    /** The value {@code "container_app:port_forward"}. */
    public static final PermissionKey CONTAINER_APP_PORT_FORWARD =
            new PermissionKey("container_app:port_forward", Value.CONTAINER_APP_PORT_FORWARD);

    /** The value {@code "compute_dock:create"}. */
    public static final PermissionKey COMPUTE_DOCK_CREATE =
            new PermissionKey("compute_dock:create", Value.COMPUTE_DOCK_CREATE);

    /** The value {@code "compute_dock:read"}. */
    public static final PermissionKey COMPUTE_DOCK_READ =
            new PermissionKey("compute_dock:read", Value.COMPUTE_DOCK_READ);

    /** The value {@code "compute_dock:update"}. */
    public static final PermissionKey COMPUTE_DOCK_UPDATE =
            new PermissionKey("compute_dock:update", Value.COMPUTE_DOCK_UPDATE);

    /** The value {@code "compute_dock:delete"}. */
    public static final PermissionKey COMPUTE_DOCK_DELETE =
            new PermissionKey("compute_dock:delete", Value.COMPUTE_DOCK_DELETE);

    /** The value {@code "nextflow:create"}. */
    public static final PermissionKey NEXTFLOW_CREATE =
            new PermissionKey("nextflow:create", Value.NEXTFLOW_CREATE);

    /** The value {@code "nextflow:read"}. */
    public static final PermissionKey NEXTFLOW_READ =
            new PermissionKey("nextflow:read", Value.NEXTFLOW_READ);

    /** The value {@code "nextflow:update"}. */
    public static final PermissionKey NEXTFLOW_UPDATE =
            new PermissionKey("nextflow:update", Value.NEXTFLOW_UPDATE);

    /** The value {@code "nextflow:delete"}. */
    public static final PermissionKey NEXTFLOW_DELETE =
            new PermissionKey("nextflow:delete", Value.NEXTFLOW_DELETE);

    /** The value {@code "nextflow:run"}. */
    public static final PermissionKey NEXTFLOW_RUN =
            new PermissionKey("nextflow:run", Value.NEXTFLOW_RUN);

    /** The value {@code "app_instance:create"}. */
    public static final PermissionKey APP_INSTANCE_CREATE =
            new PermissionKey("app_instance:create", Value.APP_INSTANCE_CREATE);

    /** The value {@code "app_instance:read"}. */
    public static final PermissionKey APP_INSTANCE_READ =
            new PermissionKey("app_instance:read", Value.APP_INSTANCE_READ);

    /** The value {@code "app_instance:update"}. */
    public static final PermissionKey APP_INSTANCE_UPDATE =
            new PermissionKey("app_instance:update", Value.APP_INSTANCE_UPDATE);

    /** The value {@code "app_instance:delete"}. */
    public static final PermissionKey APP_INSTANCE_DELETE =
            new PermissionKey("app_instance:delete", Value.APP_INSTANCE_DELETE);

    /** The value {@code "domain_verification:create"}. */
    public static final PermissionKey DOMAIN_VERIFICATION_CREATE =
            new PermissionKey("domain_verification:create", Value.DOMAIN_VERIFICATION_CREATE);

    /** The value {@code "domain_verification:read"}. */
    public static final PermissionKey DOMAIN_VERIFICATION_READ =
            new PermissionKey("domain_verification:read", Value.DOMAIN_VERIFICATION_READ);

    /** The value {@code "domain_verification:update"}. */
    public static final PermissionKey DOMAIN_VERIFICATION_UPDATE =
            new PermissionKey("domain_verification:update", Value.DOMAIN_VERIFICATION_UPDATE);

    /** The value {@code "domain_verification:delete"}. */
    public static final PermissionKey DOMAIN_VERIFICATION_DELETE =
            new PermissionKey("domain_verification:delete", Value.DOMAIN_VERIFICATION_DELETE);

    /** The value {@code "workstation_template:create"}. */
    public static final PermissionKey WORKSTATION_TEMPLATE_CREATE =
            new PermissionKey("workstation_template:create", Value.WORKSTATION_TEMPLATE_CREATE);

    /** The value {@code "workstation_template:update"}. */
    public static final PermissionKey WORKSTATION_TEMPLATE_UPDATE =
            new PermissionKey("workstation_template:update", Value.WORKSTATION_TEMPLATE_UPDATE);

    /** The value {@code "workstation_template:delete"}. */
    public static final PermissionKey WORKSTATION_TEMPLATE_DELETE =
            new PermissionKey("workstation_template:delete", Value.WORKSTATION_TEMPLATE_DELETE);

    /** The value {@code "dev_workstation:create"}. */
    public static final PermissionKey DEV_WORKSTATION_CREATE =
            new PermissionKey("dev_workstation:create", Value.DEV_WORKSTATION_CREATE);

    /** The value {@code "dev_workstation:read"}. */
    public static final PermissionKey DEV_WORKSTATION_READ =
            new PermissionKey("dev_workstation:read", Value.DEV_WORKSTATION_READ);

    /** The value {@code "dev_workstation:update"}. */
    public static final PermissionKey DEV_WORKSTATION_UPDATE =
            new PermissionKey("dev_workstation:update", Value.DEV_WORKSTATION_UPDATE);

    /** The value {@code "dev_workstation:delete"}. */
    public static final PermissionKey DEV_WORKSTATION_DELETE =
            new PermissionKey("dev_workstation:delete", Value.DEV_WORKSTATION_DELETE);

    /** The value {@code "dev_workstation:audit_read"}. */
    public static final PermissionKey DEV_WORKSTATION_AUDIT_READ =
            new PermissionKey("dev_workstation:audit_read", Value.DEV_WORKSTATION_AUDIT_READ);

    /** The value {@code "code_session:read"}. */
    public static final PermissionKey CODE_SESSION_READ =
            new PermissionKey("code_session:read", Value.CODE_SESSION_READ);

    /** The value {@code "code_session:create"}. */
    public static final PermissionKey CODE_SESSION_CREATE =
            new PermissionKey("code_session:create", Value.CODE_SESSION_CREATE);

    /** The value {@code "code_session:update"}. */
    public static final PermissionKey CODE_SESSION_UPDATE =
            new PermissionKey("code_session:update", Value.CODE_SESSION_UPDATE);

    /** The value {@code "code_session:delete"}. */
    public static final PermissionKey CODE_SESSION_DELETE =
            new PermissionKey("code_session:delete", Value.CODE_SESSION_DELETE);

    /** The value {@code "code_profile:create"}. */
    public static final PermissionKey CODE_PROFILE_CREATE =
            new PermissionKey("code_profile:create", Value.CODE_PROFILE_CREATE);

    /** The value {@code "code_profile:update"}. */
    public static final PermissionKey CODE_PROFILE_UPDATE =
            new PermissionKey("code_profile:update", Value.CODE_PROFILE_UPDATE);

    /** The value {@code "code_profile:delete"}. */
    public static final PermissionKey CODE_PROFILE_DELETE =
            new PermissionKey("code_profile:delete", Value.CODE_PROFILE_DELETE);

    /** The value {@code "agent_verdicts:read"}. */
    public static final PermissionKey AGENT_VERDICTS_READ =
            new PermissionKey("agent_verdicts:read", Value.AGENT_VERDICTS_READ);

    /** The value {@code "agent_verdicts:lift"}. */
    public static final PermissionKey AGENT_VERDICTS_LIFT =
            new PermissionKey("agent_verdicts:lift", Value.AGENT_VERDICTS_LIFT);

    /** The value {@code "ai_agent:create"}. */
    public static final PermissionKey AI_AGENT_CREATE =
            new PermissionKey("ai_agent:create", Value.AI_AGENT_CREATE);

    /** The value {@code "ai_agent:read"}. */
    public static final PermissionKey AI_AGENT_READ =
            new PermissionKey("ai_agent:read", Value.AI_AGENT_READ);

    /** The value {@code "ai_agent:update"}. */
    public static final PermissionKey AI_AGENT_UPDATE =
            new PermissionKey("ai_agent:update", Value.AI_AGENT_UPDATE);

    /** The value {@code "ai_agent:delete"}. */
    public static final PermissionKey AI_AGENT_DELETE =
            new PermissionKey("ai_agent:delete", Value.AI_AGENT_DELETE);

    /** The value {@code "api_key:create"}. */
    public static final PermissionKey API_KEY_CREATE =
            new PermissionKey("api_key:create", Value.API_KEY_CREATE);

    /** The value {@code "api_key:create_organization_key"}. */
    public static final PermissionKey API_KEY_CREATE_ORGANIZATION_KEY =
            new PermissionKey(
                    "api_key:create_organization_key", Value.API_KEY_CREATE_ORGANIZATION_KEY);

    /** The value {@code "api_key:update_any"}. */
    public static final PermissionKey API_KEY_UPDATE_ANY =
            new PermissionKey("api_key:update_any", Value.API_KEY_UPDATE_ANY);

    /** The value {@code "api_key:read"}. */
    public static final PermissionKey API_KEY_READ =
            new PermissionKey("api_key:read", Value.API_KEY_READ);

    /** The value {@code "api_key:delete"}. */
    public static final PermissionKey API_KEY_DELETE =
            new PermissionKey("api_key:delete", Value.API_KEY_DELETE);

    /** The value {@code "api_key:set_data_tags"}. */
    public static final PermissionKey API_KEY_SET_DATA_TAGS =
            new PermissionKey("api_key:set_data_tags", Value.API_KEY_SET_DATA_TAGS);

    /** The value {@code "llm_async_job:read"}. */
    public static final PermissionKey LLM_ASYNC_JOB_READ =
            new PermissionKey("llm_async_job:read", Value.LLM_ASYNC_JOB_READ);

    /** The value {@code "llm_async_job:cancel"}. */
    public static final PermissionKey LLM_ASYNC_JOB_CANCEL =
            new PermissionKey("llm_async_job:cancel", Value.LLM_ASYNC_JOB_CANCEL);

    /** The value {@code "llm_async_job:set_retention"}. */
    public static final PermissionKey LLM_ASYNC_JOB_SET_RETENTION =
            new PermissionKey("llm_async_job:set_retention", Value.LLM_ASYNC_JOB_SET_RETENTION);

    /** The value {@code "mcp_server:read"}. */
    public static final PermissionKey MCP_SERVER_READ =
            new PermissionKey("mcp_server:read", Value.MCP_SERVER_READ);

    /** The value {@code "mcp_server:manage"}. */
    public static final PermissionKey MCP_SERVER_MANAGE =
            new PermissionKey("mcp_server:manage", Value.MCP_SERVER_MANAGE);

    /** The value {@code "mcp_server:invoke"}. */
    public static final PermissionKey MCP_SERVER_INVOKE =
            new PermissionKey("mcp_server:invoke", Value.MCP_SERVER_INVOKE);

    /** The value {@code "user:invite"}. */
    public static final PermissionKey USER_INVITE =
            new PermissionKey("user:invite", Value.USER_INVITE);

    /** The value {@code "user:read"}. */
    public static final PermissionKey USER_READ = new PermissionKey("user:read", Value.USER_READ);

    /** The value {@code "user:update"}. */
    public static final PermissionKey USER_UPDATE =
            new PermissionKey("user:update", Value.USER_UPDATE);

    /** The value {@code "user:remove"}. */
    public static final PermissionKey USER_REMOVE =
            new PermissionKey("user:remove", Value.USER_REMOVE);

    /** The value {@code "service_account:create"}. */
    public static final PermissionKey SERVICE_ACCOUNT_CREATE =
            new PermissionKey("service_account:create", Value.SERVICE_ACCOUNT_CREATE);

    /** The value {@code "service_account:read"}. */
    public static final PermissionKey SERVICE_ACCOUNT_READ =
            new PermissionKey("service_account:read", Value.SERVICE_ACCOUNT_READ);

    /** The value {@code "service_account:update"}. */
    public static final PermissionKey SERVICE_ACCOUNT_UPDATE =
            new PermissionKey("service_account:update", Value.SERVICE_ACCOUNT_UPDATE);

    /** The value {@code "service_account:delete"}. */
    public static final PermissionKey SERVICE_ACCOUNT_DELETE =
            new PermissionKey("service_account:delete", Value.SERVICE_ACCOUNT_DELETE);

    /** The value {@code "service_account:issue_s3_key"}. */
    public static final PermissionKey SERVICE_ACCOUNT_ISSUE_S3_KEY =
            new PermissionKey("service_account:issue_s3_key", Value.SERVICE_ACCOUNT_ISSUE_S3_KEY);

    /** The value {@code "service_account:manage_credentials"}. */
    public static final PermissionKey SERVICE_ACCOUNT_MANAGE_CREDENTIALS =
            new PermissionKey(
                    "service_account:manage_credentials", Value.SERVICE_ACCOUNT_MANAGE_CREDENTIALS);

    /** The value {@code "group:create"}. */
    public static final PermissionKey GROUP_CREATE =
            new PermissionKey("group:create", Value.GROUP_CREATE);

    /** The value {@code "group:read"}. */
    public static final PermissionKey GROUP_READ =
            new PermissionKey("group:read", Value.GROUP_READ);

    /** The value {@code "group:update"}. */
    public static final PermissionKey GROUP_UPDATE =
            new PermissionKey("group:update", Value.GROUP_UPDATE);

    /** The value {@code "group:delete"}. */
    public static final PermissionKey GROUP_DELETE =
            new PermissionKey("group:delete", Value.GROUP_DELETE);

    /** The value {@code "role:create"}. */
    public static final PermissionKey ROLE_CREATE =
            new PermissionKey("role:create", Value.ROLE_CREATE);

    /** The value {@code "role:read"}. */
    public static final PermissionKey ROLE_READ = new PermissionKey("role:read", Value.ROLE_READ);

    /** The value {@code "role:update"}. */
    public static final PermissionKey ROLE_UPDATE =
            new PermissionKey("role:update", Value.ROLE_UPDATE);

    /** The value {@code "role:delete"}. */
    public static final PermissionKey ROLE_DELETE =
            new PermissionKey("role:delete", Value.ROLE_DELETE);

    /** The value {@code "grant:read"}. */
    public static final PermissionKey GRANT_READ =
            new PermissionKey("grant:read", Value.GRANT_READ);

    /** The value {@code "grant:create"}. */
    public static final PermissionKey GRANT_CREATE =
            new PermissionKey("grant:create", Value.GRANT_CREATE);

    /** The value {@code "grant:delete"}. */
    public static final PermissionKey GRANT_DELETE =
            new PermissionKey("grant:delete", Value.GRANT_DELETE);

    /** The value {@code "organization_policy:read"}. */
    public static final PermissionKey ORGANIZATION_POLICY_READ =
            new PermissionKey("organization_policy:read", Value.ORGANIZATION_POLICY_READ);

    /** The value {@code "organization_policy:create"}. */
    public static final PermissionKey ORGANIZATION_POLICY_CREATE =
            new PermissionKey("organization_policy:create", Value.ORGANIZATION_POLICY_CREATE);

    /** The value {@code "organization_policy:delete"}. */
    public static final PermissionKey ORGANIZATION_POLICY_DELETE =
            new PermissionKey("organization_policy:delete", Value.ORGANIZATION_POLICY_DELETE);

    /** The value {@code "user_attribute:read"}. */
    public static final PermissionKey USER_ATTRIBUTE_READ =
            new PermissionKey("user_attribute:read", Value.USER_ATTRIBUTE_READ);

    /** The value {@code "user_attribute:assign"}. */
    public static final PermissionKey USER_ATTRIBUTE_ASSIGN =
            new PermissionKey("user_attribute:assign", Value.USER_ATTRIBUTE_ASSIGN);

    /** The value {@code "audit_log:read"}. */
    public static final PermissionKey AUDIT_LOG_READ =
            new PermissionKey("audit_log:read", Value.AUDIT_LOG_READ);

    /** The value {@code "vauban_rule:create"}. */
    public static final PermissionKey VAUBAN_RULE_CREATE =
            new PermissionKey("vauban_rule:create", Value.VAUBAN_RULE_CREATE);

    /** The value {@code "vauban_rule:read"}. */
    public static final PermissionKey VAUBAN_RULE_READ =
            new PermissionKey("vauban_rule:read", Value.VAUBAN_RULE_READ);

    /** The value {@code "vauban_rule:update"}. */
    public static final PermissionKey VAUBAN_RULE_UPDATE =
            new PermissionKey("vauban_rule:update", Value.VAUBAN_RULE_UPDATE);

    /** The value {@code "vauban_rule:delete"}. */
    public static final PermissionKey VAUBAN_RULE_DELETE =
            new PermissionKey("vauban_rule:delete", Value.VAUBAN_RULE_DELETE);

    /** The value {@code "label:create"}. */
    public static final PermissionKey LABEL_CREATE =
            new PermissionKey("label:create", Value.LABEL_CREATE);

    /** The value {@code "label:read"}. */
    public static final PermissionKey LABEL_READ =
            new PermissionKey("label:read", Value.LABEL_READ);

    /** The value {@code "label:update"}. */
    public static final PermissionKey LABEL_UPDATE =
            new PermissionKey("label:update", Value.LABEL_UPDATE);

    /** The value {@code "label:delete"}. */
    public static final PermissionKey LABEL_DELETE =
            new PermissionKey("label:delete", Value.LABEL_DELETE);

    /** The value {@code "monitoring:read"}. */
    public static final PermissionKey MONITORING_READ =
            new PermissionKey("monitoring:read", Value.MONITORING_READ);

    /** The value {@code "alerting:read"}. */
    public static final PermissionKey ALERTING_READ =
            new PermissionKey("alerting:read", Value.ALERTING_READ);

    /** The value {@code "alerting:manage"}. */
    public static final PermissionKey ALERTING_MANAGE =
            new PermissionKey("alerting:manage", Value.ALERTING_MANAGE);

    /** The value {@code "support:read"}. */
    public static final PermissionKey SUPPORT_READ =
            new PermissionKey("support:read", Value.SUPPORT_READ);

    /** The value {@code "support:read_all"}. */
    public static final PermissionKey SUPPORT_READ_ALL =
            new PermissionKey("support:read_all", Value.SUPPORT_READ_ALL);

    /** The value {@code "support:write"}. */
    public static final PermissionKey SUPPORT_WRITE =
            new PermissionKey("support:write", Value.SUPPORT_WRITE);

    /** The value {@code "request:read"}. */
    public static final PermissionKey REQUEST_READ =
            new PermissionKey("request:read", Value.REQUEST_READ);

    /** The value {@code "request:write"}. */
    public static final PermissionKey REQUEST_WRITE =
            new PermissionKey("request:write", Value.REQUEST_WRITE);

    /** The value {@code "request:audit"}. */
    public static final PermissionKey REQUEST_AUDIT =
            new PermissionKey("request:audit", Value.REQUEST_AUDIT);

    /** The value {@code "log_investigation:use"}. */
    public static final PermissionKey LOG_INVESTIGATION_USE =
            new PermissionKey("log_investigation:use", Value.LOG_INVESTIGATION_USE);

    /** The value {@code "log_investigation:purge"}. */
    public static final PermissionKey LOG_INVESTIGATION_PURGE =
            new PermissionKey("log_investigation:purge", Value.LOG_INVESTIGATION_PURGE);

    /** The value {@code "docs:read"}. */
    public static final PermissionKey DOCS_READ = new PermissionKey("docs:read", Value.DOCS_READ);

    /** The value {@code "docs:manage"}. */
    public static final PermissionKey DOCS_MANAGE =
            new PermissionKey("docs:manage", Value.DOCS_MANAGE);

    /** The value {@code "yggdrasil:read"}. */
    public static final PermissionKey YGGDRASIL_READ =
            new PermissionKey("yggdrasil:read", Value.YGGDRASIL_READ);

    /** The value {@code "yggdrasil:write"}. */
    public static final PermissionKey YGGDRASIL_WRITE =
            new PermissionKey("yggdrasil:write", Value.YGGDRASIL_WRITE);

    /** The value {@code "registry:pull"}. */
    public static final PermissionKey REGISTRY_PULL =
            new PermissionKey("registry:pull", Value.REGISTRY_PULL);

    /** The value {@code "registry:push"}. */
    public static final PermissionKey REGISTRY_PUSH =
            new PermissionKey("registry:push", Value.REGISTRY_PUSH);

    /** The value {@code "registry:delete"}. */
    public static final PermissionKey REGISTRY_DELETE =
            new PermissionKey("registry:delete", Value.REGISTRY_DELETE);

    /** The value {@code "registry:read"}. */
    public static final PermissionKey REGISTRY_READ =
            new PermissionKey("registry:read", Value.REGISTRY_READ);

    /** The value {@code "registry:manage"}. */
    public static final PermissionKey REGISTRY_MANAGE =
            new PermissionKey("registry:manage", Value.REGISTRY_MANAGE);

    /** The value {@code "registry:admin"}. */
    public static final PermissionKey REGISTRY_ADMIN =
            new PermissionKey("registry:admin", Value.REGISTRY_ADMIN);

    /** The value {@code "forgejo_runner:read"}. */
    public static final PermissionKey FORGEJO_RUNNER_READ =
            new PermissionKey("forgejo_runner:read", Value.FORGEJO_RUNNER_READ);

    /** The value {@code "forgejo_runner:manage"}. */
    public static final PermissionKey FORGEJO_RUNNER_MANAGE =
            new PermissionKey("forgejo_runner:manage", Value.FORGEJO_RUNNER_MANAGE);

    /** The value {@code "hf_key_value_cache:read"}. */
    public static final PermissionKey HF_KEY_VALUE_CACHE_READ =
            new PermissionKey("hf_key_value_cache:read", Value.HF_KEY_VALUE_CACHE_READ);

    /** The value {@code "hf_key_value_cache:manage"}. */
    public static final PermissionKey HF_KEY_VALUE_CACHE_MANAGE =
            new PermissionKey("hf_key_value_cache:manage", Value.HF_KEY_VALUE_CACHE_MANAGE);

    /** The value {@code "hf_key_value_cache:port_forward"}. */
    public static final PermissionKey HF_KEY_VALUE_CACHE_PORT_FORWARD =
            new PermissionKey(
                    "hf_key_value_cache:port_forward", Value.HF_KEY_VALUE_CACHE_PORT_FORWARD);

    /** The value {@code "hf_rabbitmq:read"}. */
    public static final PermissionKey HF_RABBITMQ_READ =
            new PermissionKey("hf_rabbitmq:read", Value.HF_RABBITMQ_READ);

    /** The value {@code "hf_rabbitmq:manage"}. */
    public static final PermissionKey HF_RABBITMQ_MANAGE =
            new PermissionKey("hf_rabbitmq:manage", Value.HF_RABBITMQ_MANAGE);

    /** The value {@code "service_link:read"}. */
    public static final PermissionKey SERVICE_LINK_READ =
            new PermissionKey("service_link:read", Value.SERVICE_LINK_READ);

    /** The value {@code "service_link:manage"}. */
    public static final PermissionKey SERVICE_LINK_MANAGE =
            new PermissionKey("service_link:manage", Value.SERVICE_LINK_MANAGE);

    /** The value {@code "dashboard:read"}. */
    public static final PermissionKey DASHBOARD_READ =
            new PermissionKey("dashboard:read", Value.DASHBOARD_READ);

    /** The value {@code "dashboard:write"}. */
    public static final PermissionKey DASHBOARD_WRITE =
            new PermissionKey("dashboard:write", Value.DASHBOARD_WRITE);

    /** The value {@code "ontology:create"}. */
    public static final PermissionKey ONTOLOGY_CREATE =
            new PermissionKey("ontology:create", Value.ONTOLOGY_CREATE);

    /** The value {@code "ontology:read"}. */
    public static final PermissionKey ONTOLOGY_READ =
            new PermissionKey("ontology:read", Value.ONTOLOGY_READ);

    /** The value {@code "ontology:update"}. */
    public static final PermissionKey ONTOLOGY_UPDATE =
            new PermissionKey("ontology:update", Value.ONTOLOGY_UPDATE);

    /** The value {@code "ontology:delete"}. */
    public static final PermissionKey ONTOLOGY_DELETE =
            new PermissionKey("ontology:delete", Value.ONTOLOGY_DELETE);

    /** The value {@code "ontology:execute"}. */
    public static final PermissionKey ONTOLOGY_EXECUTE =
            new PermissionKey("ontology:execute", Value.ONTOLOGY_EXECUTE);

    /** The value {@code "workload_security:read"}. */
    public static final PermissionKey WORKLOAD_SECURITY_READ =
            new PermissionKey("workload_security:read", Value.WORKLOAD_SECURITY_READ);

    /** The value {@code "workload_security:scan"}. */
    public static final PermissionKey WORKLOAD_SECURITY_SCAN =
            new PermissionKey("workload_security:scan", Value.WORKLOAD_SECURITY_SCAN);

    /** The value {@code "red_team:read"}. */
    public static final PermissionKey RED_TEAM_READ =
            new PermissionKey("red_team:read", Value.RED_TEAM_READ);

    /** The value {@code "red_team:run"}. */
    public static final PermissionKey RED_TEAM_RUN =
            new PermissionKey("red_team:run", Value.RED_TEAM_RUN);

    /** The value {@code "red_team:findings_read"}. */
    public static final PermissionKey RED_TEAM_FINDINGS_READ =
            new PermissionKey("red_team:findings_read", Value.RED_TEAM_FINDINGS_READ);

    /** The value {@code "red_team:triage"}. */
    public static final PermissionKey RED_TEAM_TRIAGE =
            new PermissionKey("red_team:triage", Value.RED_TEAM_TRIAGE);

    /** The value {@code "red_team:manage"}. */
    public static final PermissionKey RED_TEAM_MANAGE =
            new PermissionKey("red_team:manage", Value.RED_TEAM_MANAGE);

    /** The value {@code "helm_conversion:read"}. */
    public static final PermissionKey HELM_CONVERSION_READ =
            new PermissionKey("helm_conversion:read", Value.HELM_CONVERSION_READ);

    /** The value {@code "helm_conversion:run"}. */
    public static final PermissionKey HELM_CONVERSION_RUN =
            new PermissionKey("helm_conversion:run", Value.HELM_CONVERSION_RUN);

    /** The value {@code "helm_conversion:manage"}. */
    public static final PermissionKey HELM_CONVERSION_MANAGE =
            new PermissionKey("helm_conversion:manage", Value.HELM_CONVERSION_MANAGE);

    /** The value {@code "sql_engine_table:describe"}. */
    public static final PermissionKey SQL_ENGINE_TABLE_DESCRIBE =
            new PermissionKey("sql_engine_table:describe", Value.SQL_ENGINE_TABLE_DESCRIBE);

    /** The value {@code "sql_engine_table:select"}. */
    public static final PermissionKey SQL_ENGINE_TABLE_SELECT =
            new PermissionKey("sql_engine_table:select", Value.SQL_ENGINE_TABLE_SELECT);

    /** The value {@code "sql_engine_table:insert"}. */
    public static final PermissionKey SQL_ENGINE_TABLE_INSERT =
            new PermissionKey("sql_engine_table:insert", Value.SQL_ENGINE_TABLE_INSERT);

    /** The value {@code "sql_engine_table:update"}. */
    public static final PermissionKey SQL_ENGINE_TABLE_UPDATE =
            new PermissionKey("sql_engine_table:update", Value.SQL_ENGINE_TABLE_UPDATE);

    /** The value {@code "sql_engine_table:delete"}. */
    public static final PermissionKey SQL_ENGINE_TABLE_DELETE =
            new PermissionKey("sql_engine_table:delete", Value.SQL_ENGINE_TABLE_DELETE);

    /** The value {@code "sql_engine_table:annotate"}. */
    public static final PermissionKey SQL_ENGINE_TABLE_ANNOTATE =
            new PermissionKey("sql_engine_table:annotate", Value.SQL_ENGINE_TABLE_ANNOTATE);

    /** The value {@code "sql_engine_table:alter"}. */
    public static final PermissionKey SQL_ENGINE_TABLE_ALTER =
            new PermissionKey("sql_engine_table:alter", Value.SQL_ENGINE_TABLE_ALTER);

    /** The value {@code "sql_engine_table:create"}. */
    public static final PermissionKey SQL_ENGINE_TABLE_CREATE =
            new PermissionKey("sql_engine_table:create", Value.SQL_ENGINE_TABLE_CREATE);

    /** The value {@code "sql_engine_table:drop"}. */
    public static final PermissionKey SQL_ENGINE_TABLE_DROP =
            new PermissionKey("sql_engine_table:drop", Value.SQL_ENGINE_TABLE_DROP);

    /** The value {@code "argocd:read"}. */
    public static final PermissionKey ARGOCD_READ =
            new PermissionKey("argocd:read", Value.ARGOCD_READ);

    /** The value {@code "argocd:operate"}. */
    public static final PermissionKey ARGOCD_OPERATE =
            new PermissionKey("argocd:operate", Value.ARGOCD_OPERATE);

    /** The value {@code "argocd:delete"}. */
    public static final PermissionKey ARGOCD_DELETE =
            new PermissionKey("argocd:delete", Value.ARGOCD_DELETE);

    /** The value {@code "external_network:attach"}. */
    public static final PermissionKey EXTERNAL_NETWORK_ATTACH =
            new PermissionKey("external_network:attach", Value.EXTERNAL_NETWORK_ATTACH);

    /** The value {@code "egress_policy:read"}. */
    public static final PermissionKey EGRESS_POLICY_READ =
            new PermissionKey("egress_policy:read", Value.EGRESS_POLICY_READ);

    /** The value {@code "egress_policy:manage"}. */
    public static final PermissionKey EGRESS_POLICY_MANAGE =
            new PermissionKey("egress_policy:manage", Value.EGRESS_POLICY_MANAGE);

    /** The value {@code "organization_egress:manage"}. */
    public static final PermissionKey ORGANIZATION_EGRESS_MANAGE =
            new PermissionKey("organization_egress:manage", Value.ORGANIZATION_EGRESS_MANAGE);

    /** The value {@code "organization_egress:review"}. */
    public static final PermissionKey ORGANIZATION_EGRESS_REVIEW =
            new PermissionKey("organization_egress:review", Value.ORGANIZATION_EGRESS_REVIEW);

    private static final Map<String, PermissionKey> constants =
            Map.ofEntries(
                    Map.entry("organization:read", ORGANIZATION_READ),
                    Map.entry("organization:update", ORGANIZATION_UPDATE),
                    Map.entry("organization:delete", ORGANIZATION_DELETE),
                    Map.entry("organization:set_inference_rules", ORGANIZATION_SET_INFERENCE_RULES),
                    Map.entry("harbor:create", HARBOR_CREATE),
                    Map.entry("harbor:read", HARBOR_READ),
                    Map.entry("harbor:delete", HARBOR_DELETE),
                    Map.entry("harbor:network_isolation_update", HARBOR_NETWORK_ISOLATION_UPDATE),
                    Map.entry("data_dock:create", DATA_DOCK_CREATE),
                    Map.entry("data_dock:read", DATA_DOCK_READ),
                    Map.entry("data_dock:update", DATA_DOCK_UPDATE),
                    Map.entry("data_dock:delete", DATA_DOCK_DELETE),
                    Map.entry("data_container:create", DATA_CONTAINER_CREATE),
                    Map.entry("data_container:read", DATA_CONTAINER_READ),
                    Map.entry("data_container:update", DATA_CONTAINER_UPDATE),
                    Map.entry("data_container:delete", DATA_CONTAINER_DELETE),
                    Map.entry("query:read", QUERY_READ),
                    Map.entry("query:execute", QUERY_EXECUTE),
                    Map.entry("query:cancel", QUERY_CANCEL),
                    Map.entry("query:create", QUERY_CREATE),
                    Map.entry("query:update", QUERY_UPDATE),
                    Map.entry("query:delete", QUERY_DELETE),
                    Map.entry("pipeline:create", PIPELINE_CREATE),
                    Map.entry("pipeline:read", PIPELINE_READ),
                    Map.entry("pipeline:update", PIPELINE_UPDATE),
                    Map.entry("pipeline:delete", PIPELINE_DELETE),
                    Map.entry("pipeline:run", PIPELINE_RUN),
                    Map.entry("secret:create", SECRET_CREATE),
                    Map.entry("secret:read", SECRET_READ),
                    Map.entry("secret:access", SECRET_ACCESS),
                    Map.entry("secret:update", SECRET_UPDATE),
                    Map.entry("secret:delete", SECRET_DELETE),
                    Map.entry("inference_service:create", INFERENCE_SERVICE_CREATE),
                    Map.entry("inference_service:read", INFERENCE_SERVICE_READ),
                    Map.entry("inference_service:update", INFERENCE_SERVICE_UPDATE),
                    Map.entry("inference_service:delete", INFERENCE_SERVICE_DELETE),
                    Map.entry("inference_service:invoke", INFERENCE_SERVICE_INVOKE),
                    Map.entry("bucket:create", BUCKET_CREATE),
                    Map.entry("bucket:read", BUCKET_READ),
                    Map.entry("bucket:update", BUCKET_UPDATE),
                    Map.entry("bucket:delete", BUCKET_DELETE),
                    Map.entry("bucket:protection_update", BUCKET_PROTECTION_UPDATE),
                    Map.entry("bucket:object_lock_update", BUCKET_OBJECT_LOCK_UPDATE),
                    Map.entry("bucket:credentials_read", BUCKET_CREDENTIALS_READ),
                    Map.entry("bucket:read_objects", BUCKET_READ_OBJECTS),
                    Map.entry("bucket:list_objects", BUCKET_LIST_OBJECTS),
                    Map.entry("bucket:write_objects", BUCKET_WRITE_OBJECTS),
                    Map.entry("bucket:create_objects", BUCKET_CREATE_OBJECTS),
                    Map.entry("bucket:delete_objects", BUCKET_DELETE_OBJECTS),
                    Map.entry("bucket:delete_object_versions", BUCKET_DELETE_OBJECT_VERSIONS),
                    Map.entry("bucket:write_object_tags", BUCKET_WRITE_OBJECT_TAGS),
                    Map.entry("bucket:write_object_retention", BUCKET_WRITE_OBJECT_RETENTION),
                    Map.entry("bucket:write_object_legal_hold", BUCKET_WRITE_OBJECT_LEGAL_HOLD),
                    Map.entry("org_storage:read", ORG_STORAGE_READ),
                    Map.entry("org_storage:update", ORG_STORAGE_UPDATE),
                    Map.entry("backup_target:create", BACKUP_TARGET_CREATE),
                    Map.entry("backup_target:read", BACKUP_TARGET_READ),
                    Map.entry("backup_target:update", BACKUP_TARGET_UPDATE),
                    Map.entry("backup_target:delete", BACKUP_TARGET_DELETE),
                    Map.entry("kafka_hf_service:create", KAFKA_HF_SERVICE_CREATE),
                    Map.entry("kafka_hf_service:read", KAFKA_HF_SERVICE_READ),
                    Map.entry("kafka_hf_service:update", KAFKA_HF_SERVICE_UPDATE),
                    Map.entry("kafka_hf_service:delete", KAFKA_HF_SERVICE_DELETE),
                    Map.entry("kafka_hf_service:rebalance", KAFKA_HF_SERVICE_REBALANCE),
                    Map.entry("kafka_hf_topic:read_messages", KAFKA_HF_TOPIC_READ_MESSAGES),
                    Map.entry("kafka_hf_topic:produce", KAFKA_HF_TOPIC_PRODUCE),
                    Map.entry("kafka_hf_consumer_group:read", KAFKA_HF_CONSUMER_GROUP_READ),
                    Map.entry(
                            "kafka_hf_consumer_group:reset_offsets",
                            KAFKA_HF_CONSUMER_GROUP_RESET_OFFSETS),
                    Map.entry("kafka_hf_consumer_group:delete", KAFKA_HF_CONSUMER_GROUP_DELETE),
                    Map.entry("kafka_hf_client:read", KAFKA_HF_CLIENT_READ),
                    Map.entry("kafka_hf_client:create", KAFKA_HF_CLIENT_CREATE),
                    Map.entry("kafka_hf_client:update", KAFKA_HF_CLIENT_UPDATE),
                    Map.entry("kafka_hf_client:delete", KAFKA_HF_CLIENT_DELETE),
                    Map.entry("kafka_hf_client:rotate_secret", KAFKA_HF_CLIENT_ROTATE_SECRET),
                    Map.entry("kafka_hf_access:read", KAFKA_HF_ACCESS_READ),
                    Map.entry("kafka_hf_access:create", KAFKA_HF_ACCESS_CREATE),
                    Map.entry("kafka_hf_access:update", KAFKA_HF_ACCESS_UPDATE),
                    Map.entry("kafka_hf_access:delete", KAFKA_HF_ACCESS_DELETE),
                    Map.entry("kafka_hf_schema:read", KAFKA_HF_SCHEMA_READ),
                    Map.entry("kafka_hf_schema:write", KAFKA_HF_SCHEMA_WRITE),
                    Map.entry("kafka_hf_replication:read", KAFKA_HF_REPLICATION_READ),
                    Map.entry("kafka_hf_replication:create", KAFKA_HF_REPLICATION_CREATE),
                    Map.entry("kafka_hf_replication:update", KAFKA_HF_REPLICATION_UPDATE),
                    Map.entry("kafka_hf_replication:delete", KAFKA_HF_REPLICATION_DELETE),
                    Map.entry("stream_connector:read", STREAM_CONNECTOR_READ),
                    Map.entry("stream_connector:create", STREAM_CONNECTOR_CREATE),
                    Map.entry("stream_connector:update", STREAM_CONNECTOR_UPDATE),
                    Map.entry("stream_connector:delete", STREAM_CONNECTOR_DELETE),
                    Map.entry("flink_hf_deployment:read", FLINK_HF_DEPLOYMENT_READ),
                    Map.entry("flink_hf_deployment:create", FLINK_HF_DEPLOYMENT_CREATE),
                    Map.entry("flink_hf_deployment:update", FLINK_HF_DEPLOYMENT_UPDATE),
                    Map.entry("flink_hf_deployment:delete", FLINK_HF_DEPLOYMENT_DELETE),
                    Map.entry("stream_connector:operate", STREAM_CONNECTOR_OPERATE),
                    Map.entry("flink_hf_deployment:operate", FLINK_HF_DEPLOYMENT_OPERATE),
                    Map.entry("flink_hf_deployment:execute_sql", FLINK_HF_DEPLOYMENT_EXECUTE_SQL),
                    Map.entry("flink_artifact:read", FLINK_ARTIFACT_READ),
                    Map.entry("flink_artifact:create", FLINK_ARTIFACT_CREATE),
                    Map.entry("flink_artifact:delete", FLINK_ARTIFACT_DELETE),
                    Map.entry("managed_postgresql:create", MANAGED_POSTGRESQL_CREATE),
                    Map.entry("managed_postgresql:read", MANAGED_POSTGRESQL_READ),
                    Map.entry("managed_postgresql:update", MANAGED_POSTGRESQL_UPDATE),
                    Map.entry("managed_postgresql:delete", MANAGED_POSTGRESQL_DELETE),
                    Map.entry("managed_postgresql:port_forward", MANAGED_POSTGRESQL_PORT_FORWARD),
                    Map.entry("managed_postgresql:sql_read", MANAGED_POSTGRESQL_SQL_READ),
                    Map.entry("managed_postgresql:sql_write", MANAGED_POSTGRESQL_SQL_WRITE),
                    Map.entry("managed_postgresql_user:create", MANAGED_POSTGRESQL_USER_CREATE),
                    Map.entry("managed_postgresql_user:read", MANAGED_POSTGRESQL_USER_READ),
                    Map.entry("managed_postgresql_user:update", MANAGED_POSTGRESQL_USER_UPDATE),
                    Map.entry("managed_postgresql_user:delete", MANAGED_POSTGRESQL_USER_DELETE),
                    Map.entry("managed_postgresql_backup:create", MANAGED_POSTGRESQL_BACKUP_CREATE),
                    Map.entry("managed_postgresql_backup:read", MANAGED_POSTGRESQL_BACKUP_READ),
                    Map.entry("managed_postgresql_backup:delete", MANAGED_POSTGRESQL_BACKUP_DELETE),
                    Map.entry("volume_backup:read", VOLUME_BACKUP_READ),
                    Map.entry("volume_backup:create", VOLUME_BACKUP_CREATE),
                    Map.entry("volume_backup:restore", VOLUME_BACKUP_RESTORE),
                    Map.entry("volume_backup:manage_workspaces", VOLUME_BACKUP_MANAGE_WORKSPACES),
                    Map.entry("managed_postgresql_import:create", MANAGED_POSTGRESQL_IMPORT_CREATE),
                    Map.entry("managed_postgresql_import:read", MANAGED_POSTGRESQL_IMPORT_READ),
                    Map.entry("managed_postgresql_import:delete", MANAGED_POSTGRESQL_IMPORT_DELETE),
                    Map.entry("user_pool:create", USER_POOL_CREATE),
                    Map.entry("user_pool:read", USER_POOL_READ),
                    Map.entry("user_pool:update", USER_POOL_UPDATE),
                    Map.entry("user_pool:delete", USER_POOL_DELETE),
                    Map.entry("user_pool:manage_users", USER_POOL_MANAGE_USERS),
                    Map.entry("virtual_machine:create", VIRTUAL_MACHINE_CREATE),
                    Map.entry("virtual_machine:read", VIRTUAL_MACHINE_READ),
                    Map.entry("virtual_machine:update", VIRTUAL_MACHINE_UPDATE),
                    Map.entry("virtual_machine:delete", VIRTUAL_MACHINE_DELETE),
                    Map.entry("virtual_machine:console", VIRTUAL_MACHINE_CONSOLE),
                    Map.entry("virtual_machine:port_forward", VIRTUAL_MACHINE_PORT_FORWARD),
                    Map.entry("virtual_machine:desktop", VIRTUAL_MACHINE_DESKTOP),
                    Map.entry(
                            "virtual_machine:desktop_break_glass",
                            VIRTUAL_MACHINE_DESKTOP_BREAK_GLASS),
                    Map.entry("virtual_machine_user:create", VIRTUAL_MACHINE_USER_CREATE),
                    Map.entry("virtual_machine_user:read", VIRTUAL_MACHINE_USER_READ),
                    Map.entry("virtual_machine_user:update", VIRTUAL_MACHINE_USER_UPDATE),
                    Map.entry("virtual_machine_user:delete", VIRTUAL_MACHINE_USER_DELETE),
                    Map.entry("volume:create", VOLUME_CREATE),
                    Map.entry("volume:read", VOLUME_READ),
                    Map.entry("volume:update", VOLUME_UPDATE),
                    Map.entry("volume:attach", VOLUME_ATTACH),
                    Map.entry("volume:delete", VOLUME_DELETE),
                    Map.entry("airflow:create", AIRFLOW_CREATE),
                    Map.entry("airflow:read", AIRFLOW_READ),
                    Map.entry("airflow:update", AIRFLOW_UPDATE),
                    Map.entry("airflow:delete", AIRFLOW_DELETE),
                    Map.entry("airflow:operate", AIRFLOW_OPERATE),
                    Map.entry("airflow:dags_write", AIRFLOW_DAGS_WRITE),
                    Map.entry("airflow:connections_manage", AIRFLOW_CONNECTIONS_MANAGE),
                    Map.entry("airflow:environment_logs_read", AIRFLOW_ENVIRONMENT_LOGS_READ),
                    Map.entry("airflow:run_logs_read", AIRFLOW_RUN_LOGS_READ),
                    Map.entry("airflow:ui_access", AIRFLOW_UI_ACCESS),
                    Map.entry("airflow:dag_run", AIRFLOW_DAG_RUN),
                    Map.entry("airflow:ui_operate", AIRFLOW_UI_OPERATE),
                    Map.entry("airflow:ui_admin", AIRFLOW_UI_ADMIN),
                    Map.entry("container_app:create", CONTAINER_APP_CREATE),
                    Map.entry("container_app:read", CONTAINER_APP_READ),
                    Map.entry("container_app:update", CONTAINER_APP_UPDATE),
                    Map.entry("container_app:restart", CONTAINER_APP_RESTART),
                    Map.entry("container_app:delete", CONTAINER_APP_DELETE),
                    Map.entry("container_app:port_forward", CONTAINER_APP_PORT_FORWARD),
                    Map.entry("compute_dock:create", COMPUTE_DOCK_CREATE),
                    Map.entry("compute_dock:read", COMPUTE_DOCK_READ),
                    Map.entry("compute_dock:update", COMPUTE_DOCK_UPDATE),
                    Map.entry("compute_dock:delete", COMPUTE_DOCK_DELETE),
                    Map.entry("nextflow:create", NEXTFLOW_CREATE),
                    Map.entry("nextflow:read", NEXTFLOW_READ),
                    Map.entry("nextflow:update", NEXTFLOW_UPDATE),
                    Map.entry("nextflow:delete", NEXTFLOW_DELETE),
                    Map.entry("nextflow:run", NEXTFLOW_RUN),
                    Map.entry("app_instance:create", APP_INSTANCE_CREATE),
                    Map.entry("app_instance:read", APP_INSTANCE_READ),
                    Map.entry("app_instance:update", APP_INSTANCE_UPDATE),
                    Map.entry("app_instance:delete", APP_INSTANCE_DELETE),
                    Map.entry("domain_verification:create", DOMAIN_VERIFICATION_CREATE),
                    Map.entry("domain_verification:read", DOMAIN_VERIFICATION_READ),
                    Map.entry("domain_verification:update", DOMAIN_VERIFICATION_UPDATE),
                    Map.entry("domain_verification:delete", DOMAIN_VERIFICATION_DELETE),
                    Map.entry("workstation_template:create", WORKSTATION_TEMPLATE_CREATE),
                    Map.entry("workstation_template:update", WORKSTATION_TEMPLATE_UPDATE),
                    Map.entry("workstation_template:delete", WORKSTATION_TEMPLATE_DELETE),
                    Map.entry("dev_workstation:create", DEV_WORKSTATION_CREATE),
                    Map.entry("dev_workstation:read", DEV_WORKSTATION_READ),
                    Map.entry("dev_workstation:update", DEV_WORKSTATION_UPDATE),
                    Map.entry("dev_workstation:delete", DEV_WORKSTATION_DELETE),
                    Map.entry("dev_workstation:audit_read", DEV_WORKSTATION_AUDIT_READ),
                    Map.entry("code_session:read", CODE_SESSION_READ),
                    Map.entry("code_session:create", CODE_SESSION_CREATE),
                    Map.entry("code_session:update", CODE_SESSION_UPDATE),
                    Map.entry("code_session:delete", CODE_SESSION_DELETE),
                    Map.entry("code_profile:create", CODE_PROFILE_CREATE),
                    Map.entry("code_profile:update", CODE_PROFILE_UPDATE),
                    Map.entry("code_profile:delete", CODE_PROFILE_DELETE),
                    Map.entry("agent_verdicts:read", AGENT_VERDICTS_READ),
                    Map.entry("agent_verdicts:lift", AGENT_VERDICTS_LIFT),
                    Map.entry("ai_agent:create", AI_AGENT_CREATE),
                    Map.entry("ai_agent:read", AI_AGENT_READ),
                    Map.entry("ai_agent:update", AI_AGENT_UPDATE),
                    Map.entry("ai_agent:delete", AI_AGENT_DELETE),
                    Map.entry("api_key:create", API_KEY_CREATE),
                    Map.entry("api_key:create_organization_key", API_KEY_CREATE_ORGANIZATION_KEY),
                    Map.entry("api_key:update_any", API_KEY_UPDATE_ANY),
                    Map.entry("api_key:read", API_KEY_READ),
                    Map.entry("api_key:delete", API_KEY_DELETE),
                    Map.entry("api_key:set_data_tags", API_KEY_SET_DATA_TAGS),
                    Map.entry("llm_async_job:read", LLM_ASYNC_JOB_READ),
                    Map.entry("llm_async_job:cancel", LLM_ASYNC_JOB_CANCEL),
                    Map.entry("llm_async_job:set_retention", LLM_ASYNC_JOB_SET_RETENTION),
                    Map.entry("mcp_server:read", MCP_SERVER_READ),
                    Map.entry("mcp_server:manage", MCP_SERVER_MANAGE),
                    Map.entry("mcp_server:invoke", MCP_SERVER_INVOKE),
                    Map.entry("user:invite", USER_INVITE),
                    Map.entry("user:read", USER_READ),
                    Map.entry("user:update", USER_UPDATE),
                    Map.entry("user:remove", USER_REMOVE),
                    Map.entry("service_account:create", SERVICE_ACCOUNT_CREATE),
                    Map.entry("service_account:read", SERVICE_ACCOUNT_READ),
                    Map.entry("service_account:update", SERVICE_ACCOUNT_UPDATE),
                    Map.entry("service_account:delete", SERVICE_ACCOUNT_DELETE),
                    Map.entry("service_account:issue_s3_key", SERVICE_ACCOUNT_ISSUE_S3_KEY),
                    Map.entry(
                            "service_account:manage_credentials",
                            SERVICE_ACCOUNT_MANAGE_CREDENTIALS),
                    Map.entry("group:create", GROUP_CREATE),
                    Map.entry("group:read", GROUP_READ),
                    Map.entry("group:update", GROUP_UPDATE),
                    Map.entry("group:delete", GROUP_DELETE),
                    Map.entry("role:create", ROLE_CREATE),
                    Map.entry("role:read", ROLE_READ),
                    Map.entry("role:update", ROLE_UPDATE),
                    Map.entry("role:delete", ROLE_DELETE),
                    Map.entry("grant:read", GRANT_READ),
                    Map.entry("grant:create", GRANT_CREATE),
                    Map.entry("grant:delete", GRANT_DELETE),
                    Map.entry("organization_policy:read", ORGANIZATION_POLICY_READ),
                    Map.entry("organization_policy:create", ORGANIZATION_POLICY_CREATE),
                    Map.entry("organization_policy:delete", ORGANIZATION_POLICY_DELETE),
                    Map.entry("user_attribute:read", USER_ATTRIBUTE_READ),
                    Map.entry("user_attribute:assign", USER_ATTRIBUTE_ASSIGN),
                    Map.entry("audit_log:read", AUDIT_LOG_READ),
                    Map.entry("vauban_rule:create", VAUBAN_RULE_CREATE),
                    Map.entry("vauban_rule:read", VAUBAN_RULE_READ),
                    Map.entry("vauban_rule:update", VAUBAN_RULE_UPDATE),
                    Map.entry("vauban_rule:delete", VAUBAN_RULE_DELETE),
                    Map.entry("label:create", LABEL_CREATE),
                    Map.entry("label:read", LABEL_READ),
                    Map.entry("label:update", LABEL_UPDATE),
                    Map.entry("label:delete", LABEL_DELETE),
                    Map.entry("monitoring:read", MONITORING_READ),
                    Map.entry("alerting:read", ALERTING_READ),
                    Map.entry("alerting:manage", ALERTING_MANAGE),
                    Map.entry("support:read", SUPPORT_READ),
                    Map.entry("support:read_all", SUPPORT_READ_ALL),
                    Map.entry("support:write", SUPPORT_WRITE),
                    Map.entry("request:read", REQUEST_READ),
                    Map.entry("request:write", REQUEST_WRITE),
                    Map.entry("request:audit", REQUEST_AUDIT),
                    Map.entry("log_investigation:use", LOG_INVESTIGATION_USE),
                    Map.entry("log_investigation:purge", LOG_INVESTIGATION_PURGE),
                    Map.entry("docs:read", DOCS_READ),
                    Map.entry("docs:manage", DOCS_MANAGE),
                    Map.entry("yggdrasil:read", YGGDRASIL_READ),
                    Map.entry("yggdrasil:write", YGGDRASIL_WRITE),
                    Map.entry("registry:pull", REGISTRY_PULL),
                    Map.entry("registry:push", REGISTRY_PUSH),
                    Map.entry("registry:delete", REGISTRY_DELETE),
                    Map.entry("registry:read", REGISTRY_READ),
                    Map.entry("registry:manage", REGISTRY_MANAGE),
                    Map.entry("registry:admin", REGISTRY_ADMIN),
                    Map.entry("forgejo_runner:read", FORGEJO_RUNNER_READ),
                    Map.entry("forgejo_runner:manage", FORGEJO_RUNNER_MANAGE),
                    Map.entry("hf_key_value_cache:read", HF_KEY_VALUE_CACHE_READ),
                    Map.entry("hf_key_value_cache:manage", HF_KEY_VALUE_CACHE_MANAGE),
                    Map.entry("hf_key_value_cache:port_forward", HF_KEY_VALUE_CACHE_PORT_FORWARD),
                    Map.entry("hf_rabbitmq:read", HF_RABBITMQ_READ),
                    Map.entry("hf_rabbitmq:manage", HF_RABBITMQ_MANAGE),
                    Map.entry("service_link:read", SERVICE_LINK_READ),
                    Map.entry("service_link:manage", SERVICE_LINK_MANAGE),
                    Map.entry("dashboard:read", DASHBOARD_READ),
                    Map.entry("dashboard:write", DASHBOARD_WRITE),
                    Map.entry("ontology:create", ONTOLOGY_CREATE),
                    Map.entry("ontology:read", ONTOLOGY_READ),
                    Map.entry("ontology:update", ONTOLOGY_UPDATE),
                    Map.entry("ontology:delete", ONTOLOGY_DELETE),
                    Map.entry("ontology:execute", ONTOLOGY_EXECUTE),
                    Map.entry("workload_security:read", WORKLOAD_SECURITY_READ),
                    Map.entry("workload_security:scan", WORKLOAD_SECURITY_SCAN),
                    Map.entry("red_team:read", RED_TEAM_READ),
                    Map.entry("red_team:run", RED_TEAM_RUN),
                    Map.entry("red_team:findings_read", RED_TEAM_FINDINGS_READ),
                    Map.entry("red_team:triage", RED_TEAM_TRIAGE),
                    Map.entry("red_team:manage", RED_TEAM_MANAGE),
                    Map.entry("helm_conversion:read", HELM_CONVERSION_READ),
                    Map.entry("helm_conversion:run", HELM_CONVERSION_RUN),
                    Map.entry("helm_conversion:manage", HELM_CONVERSION_MANAGE),
                    Map.entry("sql_engine_table:describe", SQL_ENGINE_TABLE_DESCRIBE),
                    Map.entry("sql_engine_table:select", SQL_ENGINE_TABLE_SELECT),
                    Map.entry("sql_engine_table:insert", SQL_ENGINE_TABLE_INSERT),
                    Map.entry("sql_engine_table:update", SQL_ENGINE_TABLE_UPDATE),
                    Map.entry("sql_engine_table:delete", SQL_ENGINE_TABLE_DELETE),
                    Map.entry("sql_engine_table:annotate", SQL_ENGINE_TABLE_ANNOTATE),
                    Map.entry("sql_engine_table:alter", SQL_ENGINE_TABLE_ALTER),
                    Map.entry("sql_engine_table:create", SQL_ENGINE_TABLE_CREATE),
                    Map.entry("sql_engine_table:drop", SQL_ENGINE_TABLE_DROP),
                    Map.entry("argocd:read", ARGOCD_READ),
                    Map.entry("argocd:operate", ARGOCD_OPERATE),
                    Map.entry("argocd:delete", ARGOCD_DELETE),
                    Map.entry("external_network:attach", EXTERNAL_NETWORK_ATTACH),
                    Map.entry("egress_policy:read", EGRESS_POLICY_READ),
                    Map.entry("egress_policy:manage", EGRESS_POLICY_MANAGE),
                    Map.entry("organization_egress:manage", ORGANIZATION_EGRESS_MANAGE),
                    Map.entry("organization_egress:review", ORGANIZATION_EGRESS_REVIEW));

    private final String value;
    private final Value variant;

    private PermissionKey(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PermissionKey holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PermissionKey of(String value) {
        PermissionKey constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PermissionKey(value, Value._UNKNOWN);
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
                    "unknown PermissionKey: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PermissionKey && Objects.equals(value, ((PermissionKey) o).value);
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
        /** The {@code ORGANIZATION_READ} constant. */
        ORGANIZATION_READ,
        /** The {@code ORGANIZATION_UPDATE} constant. */
        ORGANIZATION_UPDATE,
        /** The {@code ORGANIZATION_DELETE} constant. */
        ORGANIZATION_DELETE,
        /** The {@code ORGANIZATION_SET_INFERENCE_RULES} constant. */
        ORGANIZATION_SET_INFERENCE_RULES,
        /** The {@code HARBOR_CREATE} constant. */
        HARBOR_CREATE,
        /** The {@code HARBOR_READ} constant. */
        HARBOR_READ,
        /** The {@code HARBOR_DELETE} constant. */
        HARBOR_DELETE,
        /** The {@code HARBOR_NETWORK_ISOLATION_UPDATE} constant. */
        HARBOR_NETWORK_ISOLATION_UPDATE,
        /** The {@code DATA_DOCK_CREATE} constant. */
        DATA_DOCK_CREATE,
        /** The {@code DATA_DOCK_READ} constant. */
        DATA_DOCK_READ,
        /** The {@code DATA_DOCK_UPDATE} constant. */
        DATA_DOCK_UPDATE,
        /** The {@code DATA_DOCK_DELETE} constant. */
        DATA_DOCK_DELETE,
        /** The {@code DATA_CONTAINER_CREATE} constant. */
        DATA_CONTAINER_CREATE,
        /** The {@code DATA_CONTAINER_READ} constant. */
        DATA_CONTAINER_READ,
        /** The {@code DATA_CONTAINER_UPDATE} constant. */
        DATA_CONTAINER_UPDATE,
        /** The {@code DATA_CONTAINER_DELETE} constant. */
        DATA_CONTAINER_DELETE,
        /** The {@code QUERY_READ} constant. */
        QUERY_READ,
        /** The {@code QUERY_EXECUTE} constant. */
        QUERY_EXECUTE,
        /** The {@code QUERY_CANCEL} constant. */
        QUERY_CANCEL,
        /** The {@code QUERY_CREATE} constant. */
        QUERY_CREATE,
        /** The {@code QUERY_UPDATE} constant. */
        QUERY_UPDATE,
        /** The {@code QUERY_DELETE} constant. */
        QUERY_DELETE,
        /** The {@code PIPELINE_CREATE} constant. */
        PIPELINE_CREATE,
        /** The {@code PIPELINE_READ} constant. */
        PIPELINE_READ,
        /** The {@code PIPELINE_UPDATE} constant. */
        PIPELINE_UPDATE,
        /** The {@code PIPELINE_DELETE} constant. */
        PIPELINE_DELETE,
        /** The {@code PIPELINE_RUN} constant. */
        PIPELINE_RUN,
        /** The {@code SECRET_CREATE} constant. */
        SECRET_CREATE,
        /** The {@code SECRET_READ} constant. */
        SECRET_READ,
        /** The {@code SECRET_ACCESS} constant. */
        SECRET_ACCESS,
        /** The {@code SECRET_UPDATE} constant. */
        SECRET_UPDATE,
        /** The {@code SECRET_DELETE} constant. */
        SECRET_DELETE,
        /** The {@code INFERENCE_SERVICE_CREATE} constant. */
        INFERENCE_SERVICE_CREATE,
        /** The {@code INFERENCE_SERVICE_READ} constant. */
        INFERENCE_SERVICE_READ,
        /** The {@code INFERENCE_SERVICE_UPDATE} constant. */
        INFERENCE_SERVICE_UPDATE,
        /** The {@code INFERENCE_SERVICE_DELETE} constant. */
        INFERENCE_SERVICE_DELETE,
        /** The {@code INFERENCE_SERVICE_INVOKE} constant. */
        INFERENCE_SERVICE_INVOKE,
        /** The {@code BUCKET_CREATE} constant. */
        BUCKET_CREATE,
        /** The {@code BUCKET_READ} constant. */
        BUCKET_READ,
        /** The {@code BUCKET_UPDATE} constant. */
        BUCKET_UPDATE,
        /** The {@code BUCKET_DELETE} constant. */
        BUCKET_DELETE,
        /** The {@code BUCKET_PROTECTION_UPDATE} constant. */
        BUCKET_PROTECTION_UPDATE,
        /** The {@code BUCKET_OBJECT_LOCK_UPDATE} constant. */
        BUCKET_OBJECT_LOCK_UPDATE,
        /** The {@code BUCKET_CREDENTIALS_READ} constant. */
        BUCKET_CREDENTIALS_READ,
        /** The {@code BUCKET_READ_OBJECTS} constant. */
        BUCKET_READ_OBJECTS,
        /** The {@code BUCKET_LIST_OBJECTS} constant. */
        BUCKET_LIST_OBJECTS,
        /** The {@code BUCKET_WRITE_OBJECTS} constant. */
        BUCKET_WRITE_OBJECTS,
        /** The {@code BUCKET_CREATE_OBJECTS} constant. */
        BUCKET_CREATE_OBJECTS,
        /** The {@code BUCKET_DELETE_OBJECTS} constant. */
        BUCKET_DELETE_OBJECTS,
        /** The {@code BUCKET_DELETE_OBJECT_VERSIONS} constant. */
        BUCKET_DELETE_OBJECT_VERSIONS,
        /** The {@code BUCKET_WRITE_OBJECT_TAGS} constant. */
        BUCKET_WRITE_OBJECT_TAGS,
        /** The {@code BUCKET_WRITE_OBJECT_RETENTION} constant. */
        BUCKET_WRITE_OBJECT_RETENTION,
        /** The {@code BUCKET_WRITE_OBJECT_LEGAL_HOLD} constant. */
        BUCKET_WRITE_OBJECT_LEGAL_HOLD,
        /** The {@code ORG_STORAGE_READ} constant. */
        ORG_STORAGE_READ,
        /** The {@code ORG_STORAGE_UPDATE} constant. */
        ORG_STORAGE_UPDATE,
        /** The {@code BACKUP_TARGET_CREATE} constant. */
        BACKUP_TARGET_CREATE,
        /** The {@code BACKUP_TARGET_READ} constant. */
        BACKUP_TARGET_READ,
        /** The {@code BACKUP_TARGET_UPDATE} constant. */
        BACKUP_TARGET_UPDATE,
        /** The {@code BACKUP_TARGET_DELETE} constant. */
        BACKUP_TARGET_DELETE,
        /** The {@code KAFKA_HF_SERVICE_CREATE} constant. */
        KAFKA_HF_SERVICE_CREATE,
        /** The {@code KAFKA_HF_SERVICE_READ} constant. */
        KAFKA_HF_SERVICE_READ,
        /** The {@code KAFKA_HF_SERVICE_UPDATE} constant. */
        KAFKA_HF_SERVICE_UPDATE,
        /** The {@code KAFKA_HF_SERVICE_DELETE} constant. */
        KAFKA_HF_SERVICE_DELETE,
        /** The {@code KAFKA_HF_SERVICE_REBALANCE} constant. */
        KAFKA_HF_SERVICE_REBALANCE,
        /** The {@code KAFKA_HF_TOPIC_READ_MESSAGES} constant. */
        KAFKA_HF_TOPIC_READ_MESSAGES,
        /** The {@code KAFKA_HF_TOPIC_PRODUCE} constant. */
        KAFKA_HF_TOPIC_PRODUCE,
        /** The {@code KAFKA_HF_CONSUMER_GROUP_READ} constant. */
        KAFKA_HF_CONSUMER_GROUP_READ,
        /** The {@code KAFKA_HF_CONSUMER_GROUP_RESET_OFFSETS} constant. */
        KAFKA_HF_CONSUMER_GROUP_RESET_OFFSETS,
        /** The {@code KAFKA_HF_CONSUMER_GROUP_DELETE} constant. */
        KAFKA_HF_CONSUMER_GROUP_DELETE,
        /** The {@code KAFKA_HF_CLIENT_READ} constant. */
        KAFKA_HF_CLIENT_READ,
        /** The {@code KAFKA_HF_CLIENT_CREATE} constant. */
        KAFKA_HF_CLIENT_CREATE,
        /** The {@code KAFKA_HF_CLIENT_UPDATE} constant. */
        KAFKA_HF_CLIENT_UPDATE,
        /** The {@code KAFKA_HF_CLIENT_DELETE} constant. */
        KAFKA_HF_CLIENT_DELETE,
        /** The {@code KAFKA_HF_CLIENT_ROTATE_SECRET} constant. */
        KAFKA_HF_CLIENT_ROTATE_SECRET,
        /** The {@code KAFKA_HF_ACCESS_READ} constant. */
        KAFKA_HF_ACCESS_READ,
        /** The {@code KAFKA_HF_ACCESS_CREATE} constant. */
        KAFKA_HF_ACCESS_CREATE,
        /** The {@code KAFKA_HF_ACCESS_UPDATE} constant. */
        KAFKA_HF_ACCESS_UPDATE,
        /** The {@code KAFKA_HF_ACCESS_DELETE} constant. */
        KAFKA_HF_ACCESS_DELETE,
        /** The {@code KAFKA_HF_SCHEMA_READ} constant. */
        KAFKA_HF_SCHEMA_READ,
        /** The {@code KAFKA_HF_SCHEMA_WRITE} constant. */
        KAFKA_HF_SCHEMA_WRITE,
        /** The {@code KAFKA_HF_REPLICATION_READ} constant. */
        KAFKA_HF_REPLICATION_READ,
        /** The {@code KAFKA_HF_REPLICATION_CREATE} constant. */
        KAFKA_HF_REPLICATION_CREATE,
        /** The {@code KAFKA_HF_REPLICATION_UPDATE} constant. */
        KAFKA_HF_REPLICATION_UPDATE,
        /** The {@code KAFKA_HF_REPLICATION_DELETE} constant. */
        KAFKA_HF_REPLICATION_DELETE,
        /** The {@code STREAM_CONNECTOR_READ} constant. */
        STREAM_CONNECTOR_READ,
        /** The {@code STREAM_CONNECTOR_CREATE} constant. */
        STREAM_CONNECTOR_CREATE,
        /** The {@code STREAM_CONNECTOR_UPDATE} constant. */
        STREAM_CONNECTOR_UPDATE,
        /** The {@code STREAM_CONNECTOR_DELETE} constant. */
        STREAM_CONNECTOR_DELETE,
        /** The {@code FLINK_HF_DEPLOYMENT_READ} constant. */
        FLINK_HF_DEPLOYMENT_READ,
        /** The {@code FLINK_HF_DEPLOYMENT_CREATE} constant. */
        FLINK_HF_DEPLOYMENT_CREATE,
        /** The {@code FLINK_HF_DEPLOYMENT_UPDATE} constant. */
        FLINK_HF_DEPLOYMENT_UPDATE,
        /** The {@code FLINK_HF_DEPLOYMENT_DELETE} constant. */
        FLINK_HF_DEPLOYMENT_DELETE,
        /** The {@code STREAM_CONNECTOR_OPERATE} constant. */
        STREAM_CONNECTOR_OPERATE,
        /** The {@code FLINK_HF_DEPLOYMENT_OPERATE} constant. */
        FLINK_HF_DEPLOYMENT_OPERATE,
        /** The {@code FLINK_HF_DEPLOYMENT_EXECUTE_SQL} constant. */
        FLINK_HF_DEPLOYMENT_EXECUTE_SQL,
        /** The {@code FLINK_ARTIFACT_READ} constant. */
        FLINK_ARTIFACT_READ,
        /** The {@code FLINK_ARTIFACT_CREATE} constant. */
        FLINK_ARTIFACT_CREATE,
        /** The {@code FLINK_ARTIFACT_DELETE} constant. */
        FLINK_ARTIFACT_DELETE,
        /** The {@code MANAGED_POSTGRESQL_CREATE} constant. */
        MANAGED_POSTGRESQL_CREATE,
        /** The {@code MANAGED_POSTGRESQL_READ} constant. */
        MANAGED_POSTGRESQL_READ,
        /** The {@code MANAGED_POSTGRESQL_UPDATE} constant. */
        MANAGED_POSTGRESQL_UPDATE,
        /** The {@code MANAGED_POSTGRESQL_DELETE} constant. */
        MANAGED_POSTGRESQL_DELETE,
        /** The {@code MANAGED_POSTGRESQL_PORT_FORWARD} constant. */
        MANAGED_POSTGRESQL_PORT_FORWARD,
        /** The {@code MANAGED_POSTGRESQL_SQL_READ} constant. */
        MANAGED_POSTGRESQL_SQL_READ,
        /** The {@code MANAGED_POSTGRESQL_SQL_WRITE} constant. */
        MANAGED_POSTGRESQL_SQL_WRITE,
        /** The {@code MANAGED_POSTGRESQL_USER_CREATE} constant. */
        MANAGED_POSTGRESQL_USER_CREATE,
        /** The {@code MANAGED_POSTGRESQL_USER_READ} constant. */
        MANAGED_POSTGRESQL_USER_READ,
        /** The {@code MANAGED_POSTGRESQL_USER_UPDATE} constant. */
        MANAGED_POSTGRESQL_USER_UPDATE,
        /** The {@code MANAGED_POSTGRESQL_USER_DELETE} constant. */
        MANAGED_POSTGRESQL_USER_DELETE,
        /** The {@code MANAGED_POSTGRESQL_BACKUP_CREATE} constant. */
        MANAGED_POSTGRESQL_BACKUP_CREATE,
        /** The {@code MANAGED_POSTGRESQL_BACKUP_READ} constant. */
        MANAGED_POSTGRESQL_BACKUP_READ,
        /** The {@code MANAGED_POSTGRESQL_BACKUP_DELETE} constant. */
        MANAGED_POSTGRESQL_BACKUP_DELETE,
        /** The {@code VOLUME_BACKUP_READ} constant. */
        VOLUME_BACKUP_READ,
        /** The {@code VOLUME_BACKUP_CREATE} constant. */
        VOLUME_BACKUP_CREATE,
        /** The {@code VOLUME_BACKUP_RESTORE} constant. */
        VOLUME_BACKUP_RESTORE,
        /** The {@code VOLUME_BACKUP_MANAGE_WORKSPACES} constant. */
        VOLUME_BACKUP_MANAGE_WORKSPACES,
        /** The {@code MANAGED_POSTGRESQL_IMPORT_CREATE} constant. */
        MANAGED_POSTGRESQL_IMPORT_CREATE,
        /** The {@code MANAGED_POSTGRESQL_IMPORT_READ} constant. */
        MANAGED_POSTGRESQL_IMPORT_READ,
        /** The {@code MANAGED_POSTGRESQL_IMPORT_DELETE} constant. */
        MANAGED_POSTGRESQL_IMPORT_DELETE,
        /** The {@code USER_POOL_CREATE} constant. */
        USER_POOL_CREATE,
        /** The {@code USER_POOL_READ} constant. */
        USER_POOL_READ,
        /** The {@code USER_POOL_UPDATE} constant. */
        USER_POOL_UPDATE,
        /** The {@code USER_POOL_DELETE} constant. */
        USER_POOL_DELETE,
        /** The {@code USER_POOL_MANAGE_USERS} constant. */
        USER_POOL_MANAGE_USERS,
        /** The {@code VIRTUAL_MACHINE_CREATE} constant. */
        VIRTUAL_MACHINE_CREATE,
        /** The {@code VIRTUAL_MACHINE_READ} constant. */
        VIRTUAL_MACHINE_READ,
        /** The {@code VIRTUAL_MACHINE_UPDATE} constant. */
        VIRTUAL_MACHINE_UPDATE,
        /** The {@code VIRTUAL_MACHINE_DELETE} constant. */
        VIRTUAL_MACHINE_DELETE,
        /** The {@code VIRTUAL_MACHINE_CONSOLE} constant. */
        VIRTUAL_MACHINE_CONSOLE,
        /** The {@code VIRTUAL_MACHINE_PORT_FORWARD} constant. */
        VIRTUAL_MACHINE_PORT_FORWARD,
        /** The {@code VIRTUAL_MACHINE_DESKTOP} constant. */
        VIRTUAL_MACHINE_DESKTOP,
        /** The {@code VIRTUAL_MACHINE_DESKTOP_BREAK_GLASS} constant. */
        VIRTUAL_MACHINE_DESKTOP_BREAK_GLASS,
        /** The {@code VIRTUAL_MACHINE_USER_CREATE} constant. */
        VIRTUAL_MACHINE_USER_CREATE,
        /** The {@code VIRTUAL_MACHINE_USER_READ} constant. */
        VIRTUAL_MACHINE_USER_READ,
        /** The {@code VIRTUAL_MACHINE_USER_UPDATE} constant. */
        VIRTUAL_MACHINE_USER_UPDATE,
        /** The {@code VIRTUAL_MACHINE_USER_DELETE} constant. */
        VIRTUAL_MACHINE_USER_DELETE,
        /** The {@code VOLUME_CREATE} constant. */
        VOLUME_CREATE,
        /** The {@code VOLUME_READ} constant. */
        VOLUME_READ,
        /** The {@code VOLUME_UPDATE} constant. */
        VOLUME_UPDATE,
        /** The {@code VOLUME_ATTACH} constant. */
        VOLUME_ATTACH,
        /** The {@code VOLUME_DELETE} constant. */
        VOLUME_DELETE,
        /** The {@code AIRFLOW_CREATE} constant. */
        AIRFLOW_CREATE,
        /** The {@code AIRFLOW_READ} constant. */
        AIRFLOW_READ,
        /** The {@code AIRFLOW_UPDATE} constant. */
        AIRFLOW_UPDATE,
        /** The {@code AIRFLOW_DELETE} constant. */
        AIRFLOW_DELETE,
        /** The {@code AIRFLOW_OPERATE} constant. */
        AIRFLOW_OPERATE,
        /** The {@code AIRFLOW_DAGS_WRITE} constant. */
        AIRFLOW_DAGS_WRITE,
        /** The {@code AIRFLOW_CONNECTIONS_MANAGE} constant. */
        AIRFLOW_CONNECTIONS_MANAGE,
        /** The {@code AIRFLOW_ENVIRONMENT_LOGS_READ} constant. */
        AIRFLOW_ENVIRONMENT_LOGS_READ,
        /** The {@code AIRFLOW_RUN_LOGS_READ} constant. */
        AIRFLOW_RUN_LOGS_READ,
        /** The {@code AIRFLOW_UI_ACCESS} constant. */
        AIRFLOW_UI_ACCESS,
        /** The {@code AIRFLOW_DAG_RUN} constant. */
        AIRFLOW_DAG_RUN,
        /** The {@code AIRFLOW_UI_OPERATE} constant. */
        AIRFLOW_UI_OPERATE,
        /** The {@code AIRFLOW_UI_ADMIN} constant. */
        AIRFLOW_UI_ADMIN,
        /** The {@code CONTAINER_APP_CREATE} constant. */
        CONTAINER_APP_CREATE,
        /** The {@code CONTAINER_APP_READ} constant. */
        CONTAINER_APP_READ,
        /** The {@code CONTAINER_APP_UPDATE} constant. */
        CONTAINER_APP_UPDATE,
        /** The {@code CONTAINER_APP_RESTART} constant. */
        CONTAINER_APP_RESTART,
        /** The {@code CONTAINER_APP_DELETE} constant. */
        CONTAINER_APP_DELETE,
        /** The {@code CONTAINER_APP_PORT_FORWARD} constant. */
        CONTAINER_APP_PORT_FORWARD,
        /** The {@code COMPUTE_DOCK_CREATE} constant. */
        COMPUTE_DOCK_CREATE,
        /** The {@code COMPUTE_DOCK_READ} constant. */
        COMPUTE_DOCK_READ,
        /** The {@code COMPUTE_DOCK_UPDATE} constant. */
        COMPUTE_DOCK_UPDATE,
        /** The {@code COMPUTE_DOCK_DELETE} constant. */
        COMPUTE_DOCK_DELETE,
        /** The {@code NEXTFLOW_CREATE} constant. */
        NEXTFLOW_CREATE,
        /** The {@code NEXTFLOW_READ} constant. */
        NEXTFLOW_READ,
        /** The {@code NEXTFLOW_UPDATE} constant. */
        NEXTFLOW_UPDATE,
        /** The {@code NEXTFLOW_DELETE} constant. */
        NEXTFLOW_DELETE,
        /** The {@code NEXTFLOW_RUN} constant. */
        NEXTFLOW_RUN,
        /** The {@code APP_INSTANCE_CREATE} constant. */
        APP_INSTANCE_CREATE,
        /** The {@code APP_INSTANCE_READ} constant. */
        APP_INSTANCE_READ,
        /** The {@code APP_INSTANCE_UPDATE} constant. */
        APP_INSTANCE_UPDATE,
        /** The {@code APP_INSTANCE_DELETE} constant. */
        APP_INSTANCE_DELETE,
        /** The {@code DOMAIN_VERIFICATION_CREATE} constant. */
        DOMAIN_VERIFICATION_CREATE,
        /** The {@code DOMAIN_VERIFICATION_READ} constant. */
        DOMAIN_VERIFICATION_READ,
        /** The {@code DOMAIN_VERIFICATION_UPDATE} constant. */
        DOMAIN_VERIFICATION_UPDATE,
        /** The {@code DOMAIN_VERIFICATION_DELETE} constant. */
        DOMAIN_VERIFICATION_DELETE,
        /** The {@code WORKSTATION_TEMPLATE_CREATE} constant. */
        WORKSTATION_TEMPLATE_CREATE,
        /** The {@code WORKSTATION_TEMPLATE_UPDATE} constant. */
        WORKSTATION_TEMPLATE_UPDATE,
        /** The {@code WORKSTATION_TEMPLATE_DELETE} constant. */
        WORKSTATION_TEMPLATE_DELETE,
        /** The {@code DEV_WORKSTATION_CREATE} constant. */
        DEV_WORKSTATION_CREATE,
        /** The {@code DEV_WORKSTATION_READ} constant. */
        DEV_WORKSTATION_READ,
        /** The {@code DEV_WORKSTATION_UPDATE} constant. */
        DEV_WORKSTATION_UPDATE,
        /** The {@code DEV_WORKSTATION_DELETE} constant. */
        DEV_WORKSTATION_DELETE,
        /** The {@code DEV_WORKSTATION_AUDIT_READ} constant. */
        DEV_WORKSTATION_AUDIT_READ,
        /** The {@code CODE_SESSION_READ} constant. */
        CODE_SESSION_READ,
        /** The {@code CODE_SESSION_CREATE} constant. */
        CODE_SESSION_CREATE,
        /** The {@code CODE_SESSION_UPDATE} constant. */
        CODE_SESSION_UPDATE,
        /** The {@code CODE_SESSION_DELETE} constant. */
        CODE_SESSION_DELETE,
        /** The {@code CODE_PROFILE_CREATE} constant. */
        CODE_PROFILE_CREATE,
        /** The {@code CODE_PROFILE_UPDATE} constant. */
        CODE_PROFILE_UPDATE,
        /** The {@code CODE_PROFILE_DELETE} constant. */
        CODE_PROFILE_DELETE,
        /** The {@code AGENT_VERDICTS_READ} constant. */
        AGENT_VERDICTS_READ,
        /** The {@code AGENT_VERDICTS_LIFT} constant. */
        AGENT_VERDICTS_LIFT,
        /** The {@code AI_AGENT_CREATE} constant. */
        AI_AGENT_CREATE,
        /** The {@code AI_AGENT_READ} constant. */
        AI_AGENT_READ,
        /** The {@code AI_AGENT_UPDATE} constant. */
        AI_AGENT_UPDATE,
        /** The {@code AI_AGENT_DELETE} constant. */
        AI_AGENT_DELETE,
        /** The {@code API_KEY_CREATE} constant. */
        API_KEY_CREATE,
        /** The {@code API_KEY_CREATE_ORGANIZATION_KEY} constant. */
        API_KEY_CREATE_ORGANIZATION_KEY,
        /** The {@code API_KEY_UPDATE_ANY} constant. */
        API_KEY_UPDATE_ANY,
        /** The {@code API_KEY_READ} constant. */
        API_KEY_READ,
        /** The {@code API_KEY_DELETE} constant. */
        API_KEY_DELETE,
        /** The {@code API_KEY_SET_DATA_TAGS} constant. */
        API_KEY_SET_DATA_TAGS,
        /** The {@code LLM_ASYNC_JOB_READ} constant. */
        LLM_ASYNC_JOB_READ,
        /** The {@code LLM_ASYNC_JOB_CANCEL} constant. */
        LLM_ASYNC_JOB_CANCEL,
        /** The {@code LLM_ASYNC_JOB_SET_RETENTION} constant. */
        LLM_ASYNC_JOB_SET_RETENTION,
        /** The {@code MCP_SERVER_READ} constant. */
        MCP_SERVER_READ,
        /** The {@code MCP_SERVER_MANAGE} constant. */
        MCP_SERVER_MANAGE,
        /** The {@code MCP_SERVER_INVOKE} constant. */
        MCP_SERVER_INVOKE,
        /** The {@code USER_INVITE} constant. */
        USER_INVITE,
        /** The {@code USER_READ} constant. */
        USER_READ,
        /** The {@code USER_UPDATE} constant. */
        USER_UPDATE,
        /** The {@code USER_REMOVE} constant. */
        USER_REMOVE,
        /** The {@code SERVICE_ACCOUNT_CREATE} constant. */
        SERVICE_ACCOUNT_CREATE,
        /** The {@code SERVICE_ACCOUNT_READ} constant. */
        SERVICE_ACCOUNT_READ,
        /** The {@code SERVICE_ACCOUNT_UPDATE} constant. */
        SERVICE_ACCOUNT_UPDATE,
        /** The {@code SERVICE_ACCOUNT_DELETE} constant. */
        SERVICE_ACCOUNT_DELETE,
        /** The {@code SERVICE_ACCOUNT_ISSUE_S3_KEY} constant. */
        SERVICE_ACCOUNT_ISSUE_S3_KEY,
        /** The {@code SERVICE_ACCOUNT_MANAGE_CREDENTIALS} constant. */
        SERVICE_ACCOUNT_MANAGE_CREDENTIALS,
        /** The {@code GROUP_CREATE} constant. */
        GROUP_CREATE,
        /** The {@code GROUP_READ} constant. */
        GROUP_READ,
        /** The {@code GROUP_UPDATE} constant. */
        GROUP_UPDATE,
        /** The {@code GROUP_DELETE} constant. */
        GROUP_DELETE,
        /** The {@code ROLE_CREATE} constant. */
        ROLE_CREATE,
        /** The {@code ROLE_READ} constant. */
        ROLE_READ,
        /** The {@code ROLE_UPDATE} constant. */
        ROLE_UPDATE,
        /** The {@code ROLE_DELETE} constant. */
        ROLE_DELETE,
        /** The {@code GRANT_READ} constant. */
        GRANT_READ,
        /** The {@code GRANT_CREATE} constant. */
        GRANT_CREATE,
        /** The {@code GRANT_DELETE} constant. */
        GRANT_DELETE,
        /** The {@code ORGANIZATION_POLICY_READ} constant. */
        ORGANIZATION_POLICY_READ,
        /** The {@code ORGANIZATION_POLICY_CREATE} constant. */
        ORGANIZATION_POLICY_CREATE,
        /** The {@code ORGANIZATION_POLICY_DELETE} constant. */
        ORGANIZATION_POLICY_DELETE,
        /** The {@code USER_ATTRIBUTE_READ} constant. */
        USER_ATTRIBUTE_READ,
        /** The {@code USER_ATTRIBUTE_ASSIGN} constant. */
        USER_ATTRIBUTE_ASSIGN,
        /** The {@code AUDIT_LOG_READ} constant. */
        AUDIT_LOG_READ,
        /** The {@code VAUBAN_RULE_CREATE} constant. */
        VAUBAN_RULE_CREATE,
        /** The {@code VAUBAN_RULE_READ} constant. */
        VAUBAN_RULE_READ,
        /** The {@code VAUBAN_RULE_UPDATE} constant. */
        VAUBAN_RULE_UPDATE,
        /** The {@code VAUBAN_RULE_DELETE} constant. */
        VAUBAN_RULE_DELETE,
        /** The {@code LABEL_CREATE} constant. */
        LABEL_CREATE,
        /** The {@code LABEL_READ} constant. */
        LABEL_READ,
        /** The {@code LABEL_UPDATE} constant. */
        LABEL_UPDATE,
        /** The {@code LABEL_DELETE} constant. */
        LABEL_DELETE,
        /** The {@code MONITORING_READ} constant. */
        MONITORING_READ,
        /** The {@code ALERTING_READ} constant. */
        ALERTING_READ,
        /** The {@code ALERTING_MANAGE} constant. */
        ALERTING_MANAGE,
        /** The {@code SUPPORT_READ} constant. */
        SUPPORT_READ,
        /** The {@code SUPPORT_READ_ALL} constant. */
        SUPPORT_READ_ALL,
        /** The {@code SUPPORT_WRITE} constant. */
        SUPPORT_WRITE,
        /** The {@code REQUEST_READ} constant. */
        REQUEST_READ,
        /** The {@code REQUEST_WRITE} constant. */
        REQUEST_WRITE,
        /** The {@code REQUEST_AUDIT} constant. */
        REQUEST_AUDIT,
        /** The {@code LOG_INVESTIGATION_USE} constant. */
        LOG_INVESTIGATION_USE,
        /** The {@code LOG_INVESTIGATION_PURGE} constant. */
        LOG_INVESTIGATION_PURGE,
        /** The {@code DOCS_READ} constant. */
        DOCS_READ,
        /** The {@code DOCS_MANAGE} constant. */
        DOCS_MANAGE,
        /** The {@code YGGDRASIL_READ} constant. */
        YGGDRASIL_READ,
        /** The {@code YGGDRASIL_WRITE} constant. */
        YGGDRASIL_WRITE,
        /** The {@code REGISTRY_PULL} constant. */
        REGISTRY_PULL,
        /** The {@code REGISTRY_PUSH} constant. */
        REGISTRY_PUSH,
        /** The {@code REGISTRY_DELETE} constant. */
        REGISTRY_DELETE,
        /** The {@code REGISTRY_READ} constant. */
        REGISTRY_READ,
        /** The {@code REGISTRY_MANAGE} constant. */
        REGISTRY_MANAGE,
        /** The {@code REGISTRY_ADMIN} constant. */
        REGISTRY_ADMIN,
        /** The {@code FORGEJO_RUNNER_READ} constant. */
        FORGEJO_RUNNER_READ,
        /** The {@code FORGEJO_RUNNER_MANAGE} constant. */
        FORGEJO_RUNNER_MANAGE,
        /** The {@code HF_KEY_VALUE_CACHE_READ} constant. */
        HF_KEY_VALUE_CACHE_READ,
        /** The {@code HF_KEY_VALUE_CACHE_MANAGE} constant. */
        HF_KEY_VALUE_CACHE_MANAGE,
        /** The {@code HF_KEY_VALUE_CACHE_PORT_FORWARD} constant. */
        HF_KEY_VALUE_CACHE_PORT_FORWARD,
        /** The {@code HF_RABBITMQ_READ} constant. */
        HF_RABBITMQ_READ,
        /** The {@code HF_RABBITMQ_MANAGE} constant. */
        HF_RABBITMQ_MANAGE,
        /** The {@code SERVICE_LINK_READ} constant. */
        SERVICE_LINK_READ,
        /** The {@code SERVICE_LINK_MANAGE} constant. */
        SERVICE_LINK_MANAGE,
        /** The {@code DASHBOARD_READ} constant. */
        DASHBOARD_READ,
        /** The {@code DASHBOARD_WRITE} constant. */
        DASHBOARD_WRITE,
        /** The {@code ONTOLOGY_CREATE} constant. */
        ONTOLOGY_CREATE,
        /** The {@code ONTOLOGY_READ} constant. */
        ONTOLOGY_READ,
        /** The {@code ONTOLOGY_UPDATE} constant. */
        ONTOLOGY_UPDATE,
        /** The {@code ONTOLOGY_DELETE} constant. */
        ONTOLOGY_DELETE,
        /** The {@code ONTOLOGY_EXECUTE} constant. */
        ONTOLOGY_EXECUTE,
        /** The {@code WORKLOAD_SECURITY_READ} constant. */
        WORKLOAD_SECURITY_READ,
        /** The {@code WORKLOAD_SECURITY_SCAN} constant. */
        WORKLOAD_SECURITY_SCAN,
        /** The {@code RED_TEAM_READ} constant. */
        RED_TEAM_READ,
        /** The {@code RED_TEAM_RUN} constant. */
        RED_TEAM_RUN,
        /** The {@code RED_TEAM_FINDINGS_READ} constant. */
        RED_TEAM_FINDINGS_READ,
        /** The {@code RED_TEAM_TRIAGE} constant. */
        RED_TEAM_TRIAGE,
        /** The {@code RED_TEAM_MANAGE} constant. */
        RED_TEAM_MANAGE,
        /** The {@code HELM_CONVERSION_READ} constant. */
        HELM_CONVERSION_READ,
        /** The {@code HELM_CONVERSION_RUN} constant. */
        HELM_CONVERSION_RUN,
        /** The {@code HELM_CONVERSION_MANAGE} constant. */
        HELM_CONVERSION_MANAGE,
        /** The {@code SQL_ENGINE_TABLE_DESCRIBE} constant. */
        SQL_ENGINE_TABLE_DESCRIBE,
        /** The {@code SQL_ENGINE_TABLE_SELECT} constant. */
        SQL_ENGINE_TABLE_SELECT,
        /** The {@code SQL_ENGINE_TABLE_INSERT} constant. */
        SQL_ENGINE_TABLE_INSERT,
        /** The {@code SQL_ENGINE_TABLE_UPDATE} constant. */
        SQL_ENGINE_TABLE_UPDATE,
        /** The {@code SQL_ENGINE_TABLE_DELETE} constant. */
        SQL_ENGINE_TABLE_DELETE,
        /** The {@code SQL_ENGINE_TABLE_ANNOTATE} constant. */
        SQL_ENGINE_TABLE_ANNOTATE,
        /** The {@code SQL_ENGINE_TABLE_ALTER} constant. */
        SQL_ENGINE_TABLE_ALTER,
        /** The {@code SQL_ENGINE_TABLE_CREATE} constant. */
        SQL_ENGINE_TABLE_CREATE,
        /** The {@code SQL_ENGINE_TABLE_DROP} constant. */
        SQL_ENGINE_TABLE_DROP,
        /** The {@code ARGOCD_READ} constant. */
        ARGOCD_READ,
        /** The {@code ARGOCD_OPERATE} constant. */
        ARGOCD_OPERATE,
        /** The {@code ARGOCD_DELETE} constant. */
        ARGOCD_DELETE,
        /** The {@code EXTERNAL_NETWORK_ATTACH} constant. */
        EXTERNAL_NETWORK_ATTACH,
        /** The {@code EGRESS_POLICY_READ} constant. */
        EGRESS_POLICY_READ,
        /** The {@code EGRESS_POLICY_MANAGE} constant. */
        EGRESS_POLICY_MANAGE,
        /** The {@code ORGANIZATION_EGRESS_MANAGE} constant. */
        ORGANIZATION_EGRESS_MANAGE,
        /** The {@code ORGANIZATION_EGRESS_REVIEW} constant. */
        ORGANIZATION_EGRESS_REVIEW
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ORGANIZATION_READ} constant. */
        ORGANIZATION_READ,
        /** The {@code ORGANIZATION_UPDATE} constant. */
        ORGANIZATION_UPDATE,
        /** The {@code ORGANIZATION_DELETE} constant. */
        ORGANIZATION_DELETE,
        /** The {@code ORGANIZATION_SET_INFERENCE_RULES} constant. */
        ORGANIZATION_SET_INFERENCE_RULES,
        /** The {@code HARBOR_CREATE} constant. */
        HARBOR_CREATE,
        /** The {@code HARBOR_READ} constant. */
        HARBOR_READ,
        /** The {@code HARBOR_DELETE} constant. */
        HARBOR_DELETE,
        /** The {@code HARBOR_NETWORK_ISOLATION_UPDATE} constant. */
        HARBOR_NETWORK_ISOLATION_UPDATE,
        /** The {@code DATA_DOCK_CREATE} constant. */
        DATA_DOCK_CREATE,
        /** The {@code DATA_DOCK_READ} constant. */
        DATA_DOCK_READ,
        /** The {@code DATA_DOCK_UPDATE} constant. */
        DATA_DOCK_UPDATE,
        /** The {@code DATA_DOCK_DELETE} constant. */
        DATA_DOCK_DELETE,
        /** The {@code DATA_CONTAINER_CREATE} constant. */
        DATA_CONTAINER_CREATE,
        /** The {@code DATA_CONTAINER_READ} constant. */
        DATA_CONTAINER_READ,
        /** The {@code DATA_CONTAINER_UPDATE} constant. */
        DATA_CONTAINER_UPDATE,
        /** The {@code DATA_CONTAINER_DELETE} constant. */
        DATA_CONTAINER_DELETE,
        /** The {@code QUERY_READ} constant. */
        QUERY_READ,
        /** The {@code QUERY_EXECUTE} constant. */
        QUERY_EXECUTE,
        /** The {@code QUERY_CANCEL} constant. */
        QUERY_CANCEL,
        /** The {@code QUERY_CREATE} constant. */
        QUERY_CREATE,
        /** The {@code QUERY_UPDATE} constant. */
        QUERY_UPDATE,
        /** The {@code QUERY_DELETE} constant. */
        QUERY_DELETE,
        /** The {@code PIPELINE_CREATE} constant. */
        PIPELINE_CREATE,
        /** The {@code PIPELINE_READ} constant. */
        PIPELINE_READ,
        /** The {@code PIPELINE_UPDATE} constant. */
        PIPELINE_UPDATE,
        /** The {@code PIPELINE_DELETE} constant. */
        PIPELINE_DELETE,
        /** The {@code PIPELINE_RUN} constant. */
        PIPELINE_RUN,
        /** The {@code SECRET_CREATE} constant. */
        SECRET_CREATE,
        /** The {@code SECRET_READ} constant. */
        SECRET_READ,
        /** The {@code SECRET_ACCESS} constant. */
        SECRET_ACCESS,
        /** The {@code SECRET_UPDATE} constant. */
        SECRET_UPDATE,
        /** The {@code SECRET_DELETE} constant. */
        SECRET_DELETE,
        /** The {@code INFERENCE_SERVICE_CREATE} constant. */
        INFERENCE_SERVICE_CREATE,
        /** The {@code INFERENCE_SERVICE_READ} constant. */
        INFERENCE_SERVICE_READ,
        /** The {@code INFERENCE_SERVICE_UPDATE} constant. */
        INFERENCE_SERVICE_UPDATE,
        /** The {@code INFERENCE_SERVICE_DELETE} constant. */
        INFERENCE_SERVICE_DELETE,
        /** The {@code INFERENCE_SERVICE_INVOKE} constant. */
        INFERENCE_SERVICE_INVOKE,
        /** The {@code BUCKET_CREATE} constant. */
        BUCKET_CREATE,
        /** The {@code BUCKET_READ} constant. */
        BUCKET_READ,
        /** The {@code BUCKET_UPDATE} constant. */
        BUCKET_UPDATE,
        /** The {@code BUCKET_DELETE} constant. */
        BUCKET_DELETE,
        /** The {@code BUCKET_PROTECTION_UPDATE} constant. */
        BUCKET_PROTECTION_UPDATE,
        /** The {@code BUCKET_OBJECT_LOCK_UPDATE} constant. */
        BUCKET_OBJECT_LOCK_UPDATE,
        /** The {@code BUCKET_CREDENTIALS_READ} constant. */
        BUCKET_CREDENTIALS_READ,
        /** The {@code BUCKET_READ_OBJECTS} constant. */
        BUCKET_READ_OBJECTS,
        /** The {@code BUCKET_LIST_OBJECTS} constant. */
        BUCKET_LIST_OBJECTS,
        /** The {@code BUCKET_WRITE_OBJECTS} constant. */
        BUCKET_WRITE_OBJECTS,
        /** The {@code BUCKET_CREATE_OBJECTS} constant. */
        BUCKET_CREATE_OBJECTS,
        /** The {@code BUCKET_DELETE_OBJECTS} constant. */
        BUCKET_DELETE_OBJECTS,
        /** The {@code BUCKET_DELETE_OBJECT_VERSIONS} constant. */
        BUCKET_DELETE_OBJECT_VERSIONS,
        /** The {@code BUCKET_WRITE_OBJECT_TAGS} constant. */
        BUCKET_WRITE_OBJECT_TAGS,
        /** The {@code BUCKET_WRITE_OBJECT_RETENTION} constant. */
        BUCKET_WRITE_OBJECT_RETENTION,
        /** The {@code BUCKET_WRITE_OBJECT_LEGAL_HOLD} constant. */
        BUCKET_WRITE_OBJECT_LEGAL_HOLD,
        /** The {@code ORG_STORAGE_READ} constant. */
        ORG_STORAGE_READ,
        /** The {@code ORG_STORAGE_UPDATE} constant. */
        ORG_STORAGE_UPDATE,
        /** The {@code BACKUP_TARGET_CREATE} constant. */
        BACKUP_TARGET_CREATE,
        /** The {@code BACKUP_TARGET_READ} constant. */
        BACKUP_TARGET_READ,
        /** The {@code BACKUP_TARGET_UPDATE} constant. */
        BACKUP_TARGET_UPDATE,
        /** The {@code BACKUP_TARGET_DELETE} constant. */
        BACKUP_TARGET_DELETE,
        /** The {@code KAFKA_HF_SERVICE_CREATE} constant. */
        KAFKA_HF_SERVICE_CREATE,
        /** The {@code KAFKA_HF_SERVICE_READ} constant. */
        KAFKA_HF_SERVICE_READ,
        /** The {@code KAFKA_HF_SERVICE_UPDATE} constant. */
        KAFKA_HF_SERVICE_UPDATE,
        /** The {@code KAFKA_HF_SERVICE_DELETE} constant. */
        KAFKA_HF_SERVICE_DELETE,
        /** The {@code KAFKA_HF_SERVICE_REBALANCE} constant. */
        KAFKA_HF_SERVICE_REBALANCE,
        /** The {@code KAFKA_HF_TOPIC_READ_MESSAGES} constant. */
        KAFKA_HF_TOPIC_READ_MESSAGES,
        /** The {@code KAFKA_HF_TOPIC_PRODUCE} constant. */
        KAFKA_HF_TOPIC_PRODUCE,
        /** The {@code KAFKA_HF_CONSUMER_GROUP_READ} constant. */
        KAFKA_HF_CONSUMER_GROUP_READ,
        /** The {@code KAFKA_HF_CONSUMER_GROUP_RESET_OFFSETS} constant. */
        KAFKA_HF_CONSUMER_GROUP_RESET_OFFSETS,
        /** The {@code KAFKA_HF_CONSUMER_GROUP_DELETE} constant. */
        KAFKA_HF_CONSUMER_GROUP_DELETE,
        /** The {@code KAFKA_HF_CLIENT_READ} constant. */
        KAFKA_HF_CLIENT_READ,
        /** The {@code KAFKA_HF_CLIENT_CREATE} constant. */
        KAFKA_HF_CLIENT_CREATE,
        /** The {@code KAFKA_HF_CLIENT_UPDATE} constant. */
        KAFKA_HF_CLIENT_UPDATE,
        /** The {@code KAFKA_HF_CLIENT_DELETE} constant. */
        KAFKA_HF_CLIENT_DELETE,
        /** The {@code KAFKA_HF_CLIENT_ROTATE_SECRET} constant. */
        KAFKA_HF_CLIENT_ROTATE_SECRET,
        /** The {@code KAFKA_HF_ACCESS_READ} constant. */
        KAFKA_HF_ACCESS_READ,
        /** The {@code KAFKA_HF_ACCESS_CREATE} constant. */
        KAFKA_HF_ACCESS_CREATE,
        /** The {@code KAFKA_HF_ACCESS_UPDATE} constant. */
        KAFKA_HF_ACCESS_UPDATE,
        /** The {@code KAFKA_HF_ACCESS_DELETE} constant. */
        KAFKA_HF_ACCESS_DELETE,
        /** The {@code KAFKA_HF_SCHEMA_READ} constant. */
        KAFKA_HF_SCHEMA_READ,
        /** The {@code KAFKA_HF_SCHEMA_WRITE} constant. */
        KAFKA_HF_SCHEMA_WRITE,
        /** The {@code KAFKA_HF_REPLICATION_READ} constant. */
        KAFKA_HF_REPLICATION_READ,
        /** The {@code KAFKA_HF_REPLICATION_CREATE} constant. */
        KAFKA_HF_REPLICATION_CREATE,
        /** The {@code KAFKA_HF_REPLICATION_UPDATE} constant. */
        KAFKA_HF_REPLICATION_UPDATE,
        /** The {@code KAFKA_HF_REPLICATION_DELETE} constant. */
        KAFKA_HF_REPLICATION_DELETE,
        /** The {@code STREAM_CONNECTOR_READ} constant. */
        STREAM_CONNECTOR_READ,
        /** The {@code STREAM_CONNECTOR_CREATE} constant. */
        STREAM_CONNECTOR_CREATE,
        /** The {@code STREAM_CONNECTOR_UPDATE} constant. */
        STREAM_CONNECTOR_UPDATE,
        /** The {@code STREAM_CONNECTOR_DELETE} constant. */
        STREAM_CONNECTOR_DELETE,
        /** The {@code FLINK_HF_DEPLOYMENT_READ} constant. */
        FLINK_HF_DEPLOYMENT_READ,
        /** The {@code FLINK_HF_DEPLOYMENT_CREATE} constant. */
        FLINK_HF_DEPLOYMENT_CREATE,
        /** The {@code FLINK_HF_DEPLOYMENT_UPDATE} constant. */
        FLINK_HF_DEPLOYMENT_UPDATE,
        /** The {@code FLINK_HF_DEPLOYMENT_DELETE} constant. */
        FLINK_HF_DEPLOYMENT_DELETE,
        /** The {@code STREAM_CONNECTOR_OPERATE} constant. */
        STREAM_CONNECTOR_OPERATE,
        /** The {@code FLINK_HF_DEPLOYMENT_OPERATE} constant. */
        FLINK_HF_DEPLOYMENT_OPERATE,
        /** The {@code FLINK_HF_DEPLOYMENT_EXECUTE_SQL} constant. */
        FLINK_HF_DEPLOYMENT_EXECUTE_SQL,
        /** The {@code FLINK_ARTIFACT_READ} constant. */
        FLINK_ARTIFACT_READ,
        /** The {@code FLINK_ARTIFACT_CREATE} constant. */
        FLINK_ARTIFACT_CREATE,
        /** The {@code FLINK_ARTIFACT_DELETE} constant. */
        FLINK_ARTIFACT_DELETE,
        /** The {@code MANAGED_POSTGRESQL_CREATE} constant. */
        MANAGED_POSTGRESQL_CREATE,
        /** The {@code MANAGED_POSTGRESQL_READ} constant. */
        MANAGED_POSTGRESQL_READ,
        /** The {@code MANAGED_POSTGRESQL_UPDATE} constant. */
        MANAGED_POSTGRESQL_UPDATE,
        /** The {@code MANAGED_POSTGRESQL_DELETE} constant. */
        MANAGED_POSTGRESQL_DELETE,
        /** The {@code MANAGED_POSTGRESQL_PORT_FORWARD} constant. */
        MANAGED_POSTGRESQL_PORT_FORWARD,
        /** The {@code MANAGED_POSTGRESQL_SQL_READ} constant. */
        MANAGED_POSTGRESQL_SQL_READ,
        /** The {@code MANAGED_POSTGRESQL_SQL_WRITE} constant. */
        MANAGED_POSTGRESQL_SQL_WRITE,
        /** The {@code MANAGED_POSTGRESQL_USER_CREATE} constant. */
        MANAGED_POSTGRESQL_USER_CREATE,
        /** The {@code MANAGED_POSTGRESQL_USER_READ} constant. */
        MANAGED_POSTGRESQL_USER_READ,
        /** The {@code MANAGED_POSTGRESQL_USER_UPDATE} constant. */
        MANAGED_POSTGRESQL_USER_UPDATE,
        /** The {@code MANAGED_POSTGRESQL_USER_DELETE} constant. */
        MANAGED_POSTGRESQL_USER_DELETE,
        /** The {@code MANAGED_POSTGRESQL_BACKUP_CREATE} constant. */
        MANAGED_POSTGRESQL_BACKUP_CREATE,
        /** The {@code MANAGED_POSTGRESQL_BACKUP_READ} constant. */
        MANAGED_POSTGRESQL_BACKUP_READ,
        /** The {@code MANAGED_POSTGRESQL_BACKUP_DELETE} constant. */
        MANAGED_POSTGRESQL_BACKUP_DELETE,
        /** The {@code VOLUME_BACKUP_READ} constant. */
        VOLUME_BACKUP_READ,
        /** The {@code VOLUME_BACKUP_CREATE} constant. */
        VOLUME_BACKUP_CREATE,
        /** The {@code VOLUME_BACKUP_RESTORE} constant. */
        VOLUME_BACKUP_RESTORE,
        /** The {@code VOLUME_BACKUP_MANAGE_WORKSPACES} constant. */
        VOLUME_BACKUP_MANAGE_WORKSPACES,
        /** The {@code MANAGED_POSTGRESQL_IMPORT_CREATE} constant. */
        MANAGED_POSTGRESQL_IMPORT_CREATE,
        /** The {@code MANAGED_POSTGRESQL_IMPORT_READ} constant. */
        MANAGED_POSTGRESQL_IMPORT_READ,
        /** The {@code MANAGED_POSTGRESQL_IMPORT_DELETE} constant. */
        MANAGED_POSTGRESQL_IMPORT_DELETE,
        /** The {@code USER_POOL_CREATE} constant. */
        USER_POOL_CREATE,
        /** The {@code USER_POOL_READ} constant. */
        USER_POOL_READ,
        /** The {@code USER_POOL_UPDATE} constant. */
        USER_POOL_UPDATE,
        /** The {@code USER_POOL_DELETE} constant. */
        USER_POOL_DELETE,
        /** The {@code USER_POOL_MANAGE_USERS} constant. */
        USER_POOL_MANAGE_USERS,
        /** The {@code VIRTUAL_MACHINE_CREATE} constant. */
        VIRTUAL_MACHINE_CREATE,
        /** The {@code VIRTUAL_MACHINE_READ} constant. */
        VIRTUAL_MACHINE_READ,
        /** The {@code VIRTUAL_MACHINE_UPDATE} constant. */
        VIRTUAL_MACHINE_UPDATE,
        /** The {@code VIRTUAL_MACHINE_DELETE} constant. */
        VIRTUAL_MACHINE_DELETE,
        /** The {@code VIRTUAL_MACHINE_CONSOLE} constant. */
        VIRTUAL_MACHINE_CONSOLE,
        /** The {@code VIRTUAL_MACHINE_PORT_FORWARD} constant. */
        VIRTUAL_MACHINE_PORT_FORWARD,
        /** The {@code VIRTUAL_MACHINE_DESKTOP} constant. */
        VIRTUAL_MACHINE_DESKTOP,
        /** The {@code VIRTUAL_MACHINE_DESKTOP_BREAK_GLASS} constant. */
        VIRTUAL_MACHINE_DESKTOP_BREAK_GLASS,
        /** The {@code VIRTUAL_MACHINE_USER_CREATE} constant. */
        VIRTUAL_MACHINE_USER_CREATE,
        /** The {@code VIRTUAL_MACHINE_USER_READ} constant. */
        VIRTUAL_MACHINE_USER_READ,
        /** The {@code VIRTUAL_MACHINE_USER_UPDATE} constant. */
        VIRTUAL_MACHINE_USER_UPDATE,
        /** The {@code VIRTUAL_MACHINE_USER_DELETE} constant. */
        VIRTUAL_MACHINE_USER_DELETE,
        /** The {@code VOLUME_CREATE} constant. */
        VOLUME_CREATE,
        /** The {@code VOLUME_READ} constant. */
        VOLUME_READ,
        /** The {@code VOLUME_UPDATE} constant. */
        VOLUME_UPDATE,
        /** The {@code VOLUME_ATTACH} constant. */
        VOLUME_ATTACH,
        /** The {@code VOLUME_DELETE} constant. */
        VOLUME_DELETE,
        /** The {@code AIRFLOW_CREATE} constant. */
        AIRFLOW_CREATE,
        /** The {@code AIRFLOW_READ} constant. */
        AIRFLOW_READ,
        /** The {@code AIRFLOW_UPDATE} constant. */
        AIRFLOW_UPDATE,
        /** The {@code AIRFLOW_DELETE} constant. */
        AIRFLOW_DELETE,
        /** The {@code AIRFLOW_OPERATE} constant. */
        AIRFLOW_OPERATE,
        /** The {@code AIRFLOW_DAGS_WRITE} constant. */
        AIRFLOW_DAGS_WRITE,
        /** The {@code AIRFLOW_CONNECTIONS_MANAGE} constant. */
        AIRFLOW_CONNECTIONS_MANAGE,
        /** The {@code AIRFLOW_ENVIRONMENT_LOGS_READ} constant. */
        AIRFLOW_ENVIRONMENT_LOGS_READ,
        /** The {@code AIRFLOW_RUN_LOGS_READ} constant. */
        AIRFLOW_RUN_LOGS_READ,
        /** The {@code AIRFLOW_UI_ACCESS} constant. */
        AIRFLOW_UI_ACCESS,
        /** The {@code AIRFLOW_DAG_RUN} constant. */
        AIRFLOW_DAG_RUN,
        /** The {@code AIRFLOW_UI_OPERATE} constant. */
        AIRFLOW_UI_OPERATE,
        /** The {@code AIRFLOW_UI_ADMIN} constant. */
        AIRFLOW_UI_ADMIN,
        /** The {@code CONTAINER_APP_CREATE} constant. */
        CONTAINER_APP_CREATE,
        /** The {@code CONTAINER_APP_READ} constant. */
        CONTAINER_APP_READ,
        /** The {@code CONTAINER_APP_UPDATE} constant. */
        CONTAINER_APP_UPDATE,
        /** The {@code CONTAINER_APP_RESTART} constant. */
        CONTAINER_APP_RESTART,
        /** The {@code CONTAINER_APP_DELETE} constant. */
        CONTAINER_APP_DELETE,
        /** The {@code CONTAINER_APP_PORT_FORWARD} constant. */
        CONTAINER_APP_PORT_FORWARD,
        /** The {@code COMPUTE_DOCK_CREATE} constant. */
        COMPUTE_DOCK_CREATE,
        /** The {@code COMPUTE_DOCK_READ} constant. */
        COMPUTE_DOCK_READ,
        /** The {@code COMPUTE_DOCK_UPDATE} constant. */
        COMPUTE_DOCK_UPDATE,
        /** The {@code COMPUTE_DOCK_DELETE} constant. */
        COMPUTE_DOCK_DELETE,
        /** The {@code NEXTFLOW_CREATE} constant. */
        NEXTFLOW_CREATE,
        /** The {@code NEXTFLOW_READ} constant. */
        NEXTFLOW_READ,
        /** The {@code NEXTFLOW_UPDATE} constant. */
        NEXTFLOW_UPDATE,
        /** The {@code NEXTFLOW_DELETE} constant. */
        NEXTFLOW_DELETE,
        /** The {@code NEXTFLOW_RUN} constant. */
        NEXTFLOW_RUN,
        /** The {@code APP_INSTANCE_CREATE} constant. */
        APP_INSTANCE_CREATE,
        /** The {@code APP_INSTANCE_READ} constant. */
        APP_INSTANCE_READ,
        /** The {@code APP_INSTANCE_UPDATE} constant. */
        APP_INSTANCE_UPDATE,
        /** The {@code APP_INSTANCE_DELETE} constant. */
        APP_INSTANCE_DELETE,
        /** The {@code DOMAIN_VERIFICATION_CREATE} constant. */
        DOMAIN_VERIFICATION_CREATE,
        /** The {@code DOMAIN_VERIFICATION_READ} constant. */
        DOMAIN_VERIFICATION_READ,
        /** The {@code DOMAIN_VERIFICATION_UPDATE} constant. */
        DOMAIN_VERIFICATION_UPDATE,
        /** The {@code DOMAIN_VERIFICATION_DELETE} constant. */
        DOMAIN_VERIFICATION_DELETE,
        /** The {@code WORKSTATION_TEMPLATE_CREATE} constant. */
        WORKSTATION_TEMPLATE_CREATE,
        /** The {@code WORKSTATION_TEMPLATE_UPDATE} constant. */
        WORKSTATION_TEMPLATE_UPDATE,
        /** The {@code WORKSTATION_TEMPLATE_DELETE} constant. */
        WORKSTATION_TEMPLATE_DELETE,
        /** The {@code DEV_WORKSTATION_CREATE} constant. */
        DEV_WORKSTATION_CREATE,
        /** The {@code DEV_WORKSTATION_READ} constant. */
        DEV_WORKSTATION_READ,
        /** The {@code DEV_WORKSTATION_UPDATE} constant. */
        DEV_WORKSTATION_UPDATE,
        /** The {@code DEV_WORKSTATION_DELETE} constant. */
        DEV_WORKSTATION_DELETE,
        /** The {@code DEV_WORKSTATION_AUDIT_READ} constant. */
        DEV_WORKSTATION_AUDIT_READ,
        /** The {@code CODE_SESSION_READ} constant. */
        CODE_SESSION_READ,
        /** The {@code CODE_SESSION_CREATE} constant. */
        CODE_SESSION_CREATE,
        /** The {@code CODE_SESSION_UPDATE} constant. */
        CODE_SESSION_UPDATE,
        /** The {@code CODE_SESSION_DELETE} constant. */
        CODE_SESSION_DELETE,
        /** The {@code CODE_PROFILE_CREATE} constant. */
        CODE_PROFILE_CREATE,
        /** The {@code CODE_PROFILE_UPDATE} constant. */
        CODE_PROFILE_UPDATE,
        /** The {@code CODE_PROFILE_DELETE} constant. */
        CODE_PROFILE_DELETE,
        /** The {@code AGENT_VERDICTS_READ} constant. */
        AGENT_VERDICTS_READ,
        /** The {@code AGENT_VERDICTS_LIFT} constant. */
        AGENT_VERDICTS_LIFT,
        /** The {@code AI_AGENT_CREATE} constant. */
        AI_AGENT_CREATE,
        /** The {@code AI_AGENT_READ} constant. */
        AI_AGENT_READ,
        /** The {@code AI_AGENT_UPDATE} constant. */
        AI_AGENT_UPDATE,
        /** The {@code AI_AGENT_DELETE} constant. */
        AI_AGENT_DELETE,
        /** The {@code API_KEY_CREATE} constant. */
        API_KEY_CREATE,
        /** The {@code API_KEY_CREATE_ORGANIZATION_KEY} constant. */
        API_KEY_CREATE_ORGANIZATION_KEY,
        /** The {@code API_KEY_UPDATE_ANY} constant. */
        API_KEY_UPDATE_ANY,
        /** The {@code API_KEY_READ} constant. */
        API_KEY_READ,
        /** The {@code API_KEY_DELETE} constant. */
        API_KEY_DELETE,
        /** The {@code API_KEY_SET_DATA_TAGS} constant. */
        API_KEY_SET_DATA_TAGS,
        /** The {@code LLM_ASYNC_JOB_READ} constant. */
        LLM_ASYNC_JOB_READ,
        /** The {@code LLM_ASYNC_JOB_CANCEL} constant. */
        LLM_ASYNC_JOB_CANCEL,
        /** The {@code LLM_ASYNC_JOB_SET_RETENTION} constant. */
        LLM_ASYNC_JOB_SET_RETENTION,
        /** The {@code MCP_SERVER_READ} constant. */
        MCP_SERVER_READ,
        /** The {@code MCP_SERVER_MANAGE} constant. */
        MCP_SERVER_MANAGE,
        /** The {@code MCP_SERVER_INVOKE} constant. */
        MCP_SERVER_INVOKE,
        /** The {@code USER_INVITE} constant. */
        USER_INVITE,
        /** The {@code USER_READ} constant. */
        USER_READ,
        /** The {@code USER_UPDATE} constant. */
        USER_UPDATE,
        /** The {@code USER_REMOVE} constant. */
        USER_REMOVE,
        /** The {@code SERVICE_ACCOUNT_CREATE} constant. */
        SERVICE_ACCOUNT_CREATE,
        /** The {@code SERVICE_ACCOUNT_READ} constant. */
        SERVICE_ACCOUNT_READ,
        /** The {@code SERVICE_ACCOUNT_UPDATE} constant. */
        SERVICE_ACCOUNT_UPDATE,
        /** The {@code SERVICE_ACCOUNT_DELETE} constant. */
        SERVICE_ACCOUNT_DELETE,
        /** The {@code SERVICE_ACCOUNT_ISSUE_S3_KEY} constant. */
        SERVICE_ACCOUNT_ISSUE_S3_KEY,
        /** The {@code SERVICE_ACCOUNT_MANAGE_CREDENTIALS} constant. */
        SERVICE_ACCOUNT_MANAGE_CREDENTIALS,
        /** The {@code GROUP_CREATE} constant. */
        GROUP_CREATE,
        /** The {@code GROUP_READ} constant. */
        GROUP_READ,
        /** The {@code GROUP_UPDATE} constant. */
        GROUP_UPDATE,
        /** The {@code GROUP_DELETE} constant. */
        GROUP_DELETE,
        /** The {@code ROLE_CREATE} constant. */
        ROLE_CREATE,
        /** The {@code ROLE_READ} constant. */
        ROLE_READ,
        /** The {@code ROLE_UPDATE} constant. */
        ROLE_UPDATE,
        /** The {@code ROLE_DELETE} constant. */
        ROLE_DELETE,
        /** The {@code GRANT_READ} constant. */
        GRANT_READ,
        /** The {@code GRANT_CREATE} constant. */
        GRANT_CREATE,
        /** The {@code GRANT_DELETE} constant. */
        GRANT_DELETE,
        /** The {@code ORGANIZATION_POLICY_READ} constant. */
        ORGANIZATION_POLICY_READ,
        /** The {@code ORGANIZATION_POLICY_CREATE} constant. */
        ORGANIZATION_POLICY_CREATE,
        /** The {@code ORGANIZATION_POLICY_DELETE} constant. */
        ORGANIZATION_POLICY_DELETE,
        /** The {@code USER_ATTRIBUTE_READ} constant. */
        USER_ATTRIBUTE_READ,
        /** The {@code USER_ATTRIBUTE_ASSIGN} constant. */
        USER_ATTRIBUTE_ASSIGN,
        /** The {@code AUDIT_LOG_READ} constant. */
        AUDIT_LOG_READ,
        /** The {@code VAUBAN_RULE_CREATE} constant. */
        VAUBAN_RULE_CREATE,
        /** The {@code VAUBAN_RULE_READ} constant. */
        VAUBAN_RULE_READ,
        /** The {@code VAUBAN_RULE_UPDATE} constant. */
        VAUBAN_RULE_UPDATE,
        /** The {@code VAUBAN_RULE_DELETE} constant. */
        VAUBAN_RULE_DELETE,
        /** The {@code LABEL_CREATE} constant. */
        LABEL_CREATE,
        /** The {@code LABEL_READ} constant. */
        LABEL_READ,
        /** The {@code LABEL_UPDATE} constant. */
        LABEL_UPDATE,
        /** The {@code LABEL_DELETE} constant. */
        LABEL_DELETE,
        /** The {@code MONITORING_READ} constant. */
        MONITORING_READ,
        /** The {@code ALERTING_READ} constant. */
        ALERTING_READ,
        /** The {@code ALERTING_MANAGE} constant. */
        ALERTING_MANAGE,
        /** The {@code SUPPORT_READ} constant. */
        SUPPORT_READ,
        /** The {@code SUPPORT_READ_ALL} constant. */
        SUPPORT_READ_ALL,
        /** The {@code SUPPORT_WRITE} constant. */
        SUPPORT_WRITE,
        /** The {@code REQUEST_READ} constant. */
        REQUEST_READ,
        /** The {@code REQUEST_WRITE} constant. */
        REQUEST_WRITE,
        /** The {@code REQUEST_AUDIT} constant. */
        REQUEST_AUDIT,
        /** The {@code LOG_INVESTIGATION_USE} constant. */
        LOG_INVESTIGATION_USE,
        /** The {@code LOG_INVESTIGATION_PURGE} constant. */
        LOG_INVESTIGATION_PURGE,
        /** The {@code DOCS_READ} constant. */
        DOCS_READ,
        /** The {@code DOCS_MANAGE} constant. */
        DOCS_MANAGE,
        /** The {@code YGGDRASIL_READ} constant. */
        YGGDRASIL_READ,
        /** The {@code YGGDRASIL_WRITE} constant. */
        YGGDRASIL_WRITE,
        /** The {@code REGISTRY_PULL} constant. */
        REGISTRY_PULL,
        /** The {@code REGISTRY_PUSH} constant. */
        REGISTRY_PUSH,
        /** The {@code REGISTRY_DELETE} constant. */
        REGISTRY_DELETE,
        /** The {@code REGISTRY_READ} constant. */
        REGISTRY_READ,
        /** The {@code REGISTRY_MANAGE} constant. */
        REGISTRY_MANAGE,
        /** The {@code REGISTRY_ADMIN} constant. */
        REGISTRY_ADMIN,
        /** The {@code FORGEJO_RUNNER_READ} constant. */
        FORGEJO_RUNNER_READ,
        /** The {@code FORGEJO_RUNNER_MANAGE} constant. */
        FORGEJO_RUNNER_MANAGE,
        /** The {@code HF_KEY_VALUE_CACHE_READ} constant. */
        HF_KEY_VALUE_CACHE_READ,
        /** The {@code HF_KEY_VALUE_CACHE_MANAGE} constant. */
        HF_KEY_VALUE_CACHE_MANAGE,
        /** The {@code HF_KEY_VALUE_CACHE_PORT_FORWARD} constant. */
        HF_KEY_VALUE_CACHE_PORT_FORWARD,
        /** The {@code HF_RABBITMQ_READ} constant. */
        HF_RABBITMQ_READ,
        /** The {@code HF_RABBITMQ_MANAGE} constant. */
        HF_RABBITMQ_MANAGE,
        /** The {@code SERVICE_LINK_READ} constant. */
        SERVICE_LINK_READ,
        /** The {@code SERVICE_LINK_MANAGE} constant. */
        SERVICE_LINK_MANAGE,
        /** The {@code DASHBOARD_READ} constant. */
        DASHBOARD_READ,
        /** The {@code DASHBOARD_WRITE} constant. */
        DASHBOARD_WRITE,
        /** The {@code ONTOLOGY_CREATE} constant. */
        ONTOLOGY_CREATE,
        /** The {@code ONTOLOGY_READ} constant. */
        ONTOLOGY_READ,
        /** The {@code ONTOLOGY_UPDATE} constant. */
        ONTOLOGY_UPDATE,
        /** The {@code ONTOLOGY_DELETE} constant. */
        ONTOLOGY_DELETE,
        /** The {@code ONTOLOGY_EXECUTE} constant. */
        ONTOLOGY_EXECUTE,
        /** The {@code WORKLOAD_SECURITY_READ} constant. */
        WORKLOAD_SECURITY_READ,
        /** The {@code WORKLOAD_SECURITY_SCAN} constant. */
        WORKLOAD_SECURITY_SCAN,
        /** The {@code RED_TEAM_READ} constant. */
        RED_TEAM_READ,
        /** The {@code RED_TEAM_RUN} constant. */
        RED_TEAM_RUN,
        /** The {@code RED_TEAM_FINDINGS_READ} constant. */
        RED_TEAM_FINDINGS_READ,
        /** The {@code RED_TEAM_TRIAGE} constant. */
        RED_TEAM_TRIAGE,
        /** The {@code RED_TEAM_MANAGE} constant. */
        RED_TEAM_MANAGE,
        /** The {@code HELM_CONVERSION_READ} constant. */
        HELM_CONVERSION_READ,
        /** The {@code HELM_CONVERSION_RUN} constant. */
        HELM_CONVERSION_RUN,
        /** The {@code HELM_CONVERSION_MANAGE} constant. */
        HELM_CONVERSION_MANAGE,
        /** The {@code SQL_ENGINE_TABLE_DESCRIBE} constant. */
        SQL_ENGINE_TABLE_DESCRIBE,
        /** The {@code SQL_ENGINE_TABLE_SELECT} constant. */
        SQL_ENGINE_TABLE_SELECT,
        /** The {@code SQL_ENGINE_TABLE_INSERT} constant. */
        SQL_ENGINE_TABLE_INSERT,
        /** The {@code SQL_ENGINE_TABLE_UPDATE} constant. */
        SQL_ENGINE_TABLE_UPDATE,
        /** The {@code SQL_ENGINE_TABLE_DELETE} constant. */
        SQL_ENGINE_TABLE_DELETE,
        /** The {@code SQL_ENGINE_TABLE_ANNOTATE} constant. */
        SQL_ENGINE_TABLE_ANNOTATE,
        /** The {@code SQL_ENGINE_TABLE_ALTER} constant. */
        SQL_ENGINE_TABLE_ALTER,
        /** The {@code SQL_ENGINE_TABLE_CREATE} constant. */
        SQL_ENGINE_TABLE_CREATE,
        /** The {@code SQL_ENGINE_TABLE_DROP} constant. */
        SQL_ENGINE_TABLE_DROP,
        /** The {@code ARGOCD_READ} constant. */
        ARGOCD_READ,
        /** The {@code ARGOCD_OPERATE} constant. */
        ARGOCD_OPERATE,
        /** The {@code ARGOCD_DELETE} constant. */
        ARGOCD_DELETE,
        /** The {@code EXTERNAL_NETWORK_ATTACH} constant. */
        EXTERNAL_NETWORK_ATTACH,
        /** The {@code EGRESS_POLICY_READ} constant. */
        EGRESS_POLICY_READ,
        /** The {@code EGRESS_POLICY_MANAGE} constant. */
        EGRESS_POLICY_MANAGE,
        /** The {@code ORGANIZATION_EGRESS_MANAGE} constant. */
        ORGANIZATION_EGRESS_MANAGE,
        /** The {@code ORGANIZATION_EGRESS_REVIEW} constant. */
        ORGANIZATION_EGRESS_REVIEW,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
