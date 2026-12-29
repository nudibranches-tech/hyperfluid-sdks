// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A control-plane permission key, <c>&lt;resource_type&gt;:&lt;action&gt;</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PermissionKey>))]
public readonly partial record struct PermissionKey(string Value) : IStringEnum<PermissionKey>
{
    /// <summary><c>organization:read</c></summary>
    public static PermissionKey OrganizationRead { get; } = new("organization:read");

    /// <summary><c>organization:update</c></summary>
    public static PermissionKey OrganizationUpdate { get; } = new("organization:update");

    /// <summary><c>organization:delete</c></summary>
    public static PermissionKey OrganizationDelete { get; } = new("organization:delete");

    /// <summary><c>organization:set_inference_rules</c></summary>
    public static PermissionKey OrganizationSetInferenceRules { get; } = new("organization:set_inference_rules");

    /// <summary><c>harbor:create</c></summary>
    public static PermissionKey HarborCreate { get; } = new("harbor:create");

    /// <summary><c>harbor:read</c></summary>
    public static PermissionKey HarborRead { get; } = new("harbor:read");

    /// <summary><c>harbor:delete</c></summary>
    public static PermissionKey HarborDelete { get; } = new("harbor:delete");

    /// <summary><c>harbor:network_isolation_update</c></summary>
    public static PermissionKey HarborNetworkIsolationUpdate { get; } = new("harbor:network_isolation_update");

    /// <summary><c>data_dock:create</c></summary>
    public static PermissionKey DataDockCreate { get; } = new("data_dock:create");

    /// <summary><c>data_dock:read</c></summary>
    public static PermissionKey DataDockRead { get; } = new("data_dock:read");

    /// <summary><c>data_dock:update</c></summary>
    public static PermissionKey DataDockUpdate { get; } = new("data_dock:update");

    /// <summary><c>data_dock:delete</c></summary>
    public static PermissionKey DataDockDelete { get; } = new("data_dock:delete");

    /// <summary><c>data_container:create</c></summary>
    public static PermissionKey DataContainerCreate { get; } = new("data_container:create");

    /// <summary><c>data_container:read</c></summary>
    public static PermissionKey DataContainerRead { get; } = new("data_container:read");

    /// <summary><c>data_container:update</c></summary>
    public static PermissionKey DataContainerUpdate { get; } = new("data_container:update");

    /// <summary><c>data_container:delete</c></summary>
    public static PermissionKey DataContainerDelete { get; } = new("data_container:delete");

    /// <summary><c>query:read</c></summary>
    public static PermissionKey QueryRead { get; } = new("query:read");

    /// <summary><c>query:execute</c></summary>
    public static PermissionKey QueryExecute { get; } = new("query:execute");

    /// <summary><c>query:cancel</c></summary>
    public static PermissionKey QueryCancel { get; } = new("query:cancel");

    /// <summary><c>query:create</c></summary>
    public static PermissionKey QueryCreate { get; } = new("query:create");

    /// <summary><c>query:update</c></summary>
    public static PermissionKey QueryUpdate { get; } = new("query:update");

    /// <summary><c>query:delete</c></summary>
    public static PermissionKey QueryDelete { get; } = new("query:delete");

    /// <summary><c>pipeline:create</c></summary>
    public static PermissionKey PipelineCreate { get; } = new("pipeline:create");

    /// <summary><c>pipeline:read</c></summary>
    public static PermissionKey PipelineRead { get; } = new("pipeline:read");

    /// <summary><c>pipeline:update</c></summary>
    public static PermissionKey PipelineUpdate { get; } = new("pipeline:update");

    /// <summary><c>pipeline:delete</c></summary>
    public static PermissionKey PipelineDelete { get; } = new("pipeline:delete");

    /// <summary><c>pipeline:run</c></summary>
    public static PermissionKey PipelineRun { get; } = new("pipeline:run");

    /// <summary><c>secret:create</c></summary>
    public static PermissionKey SecretCreate { get; } = new("secret:create");

    /// <summary><c>secret:read</c></summary>
    public static PermissionKey SecretRead { get; } = new("secret:read");

    /// <summary><c>secret:access</c></summary>
    public static PermissionKey SecretAccess { get; } = new("secret:access");

    /// <summary><c>secret:update</c></summary>
    public static PermissionKey SecretUpdate { get; } = new("secret:update");

    /// <summary><c>secret:delete</c></summary>
    public static PermissionKey SecretDelete { get; } = new("secret:delete");

    /// <summary><c>inference_service:create</c></summary>
    public static PermissionKey InferenceServiceCreate { get; } = new("inference_service:create");

    /// <summary><c>inference_service:read</c></summary>
    public static PermissionKey InferenceServiceRead { get; } = new("inference_service:read");

    /// <summary><c>inference_service:update</c></summary>
    public static PermissionKey InferenceServiceUpdate { get; } = new("inference_service:update");

    /// <summary><c>inference_service:delete</c></summary>
    public static PermissionKey InferenceServiceDelete { get; } = new("inference_service:delete");

    /// <summary><c>inference_service:invoke</c></summary>
    public static PermissionKey InferenceServiceInvoke { get; } = new("inference_service:invoke");

    /// <summary><c>bucket:create</c></summary>
    public static PermissionKey BucketCreate { get; } = new("bucket:create");

    /// <summary><c>bucket:read</c></summary>
    public static PermissionKey BucketRead { get; } = new("bucket:read");

    /// <summary><c>bucket:update</c></summary>
    public static PermissionKey BucketUpdate { get; } = new("bucket:update");

    /// <summary><c>bucket:delete</c></summary>
    public static PermissionKey BucketDelete { get; } = new("bucket:delete");

    /// <summary><c>bucket:protection_update</c></summary>
    public static PermissionKey BucketProtectionUpdate { get; } = new("bucket:protection_update");

    /// <summary><c>bucket:object_lock_update</c></summary>
    public static PermissionKey BucketObjectLockUpdate { get; } = new("bucket:object_lock_update");

    /// <summary><c>bucket:credentials_read</c></summary>
    public static PermissionKey BucketCredentialsRead { get; } = new("bucket:credentials_read");

    /// <summary><c>bucket:read_objects</c></summary>
    public static PermissionKey BucketReadObjects { get; } = new("bucket:read_objects");

    /// <summary><c>bucket:list_objects</c></summary>
    public static PermissionKey BucketListObjects { get; } = new("bucket:list_objects");

    /// <summary><c>bucket:write_objects</c></summary>
    public static PermissionKey BucketWriteObjects { get; } = new("bucket:write_objects");

    /// <summary><c>bucket:create_objects</c></summary>
    public static PermissionKey BucketCreateObjects { get; } = new("bucket:create_objects");

    /// <summary><c>bucket:delete_objects</c></summary>
    public static PermissionKey BucketDeleteObjects { get; } = new("bucket:delete_objects");

    /// <summary><c>bucket:delete_object_versions</c></summary>
    public static PermissionKey BucketDeleteObjectVersions { get; } = new("bucket:delete_object_versions");

    /// <summary><c>bucket:write_object_tags</c></summary>
    public static PermissionKey BucketWriteObjectTags { get; } = new("bucket:write_object_tags");

    /// <summary><c>bucket:write_object_retention</c></summary>
    public static PermissionKey BucketWriteObjectRetention { get; } = new("bucket:write_object_retention");

    /// <summary><c>bucket:write_object_legal_hold</c></summary>
    public static PermissionKey BucketWriteObjectLegalHold { get; } = new("bucket:write_object_legal_hold");

    /// <summary><c>org_storage:read</c></summary>
    public static PermissionKey OrgStorageRead { get; } = new("org_storage:read");

    /// <summary><c>org_storage:update</c></summary>
    public static PermissionKey OrgStorageUpdate { get; } = new("org_storage:update");

    /// <summary><c>backup_target:create</c></summary>
    public static PermissionKey BackupTargetCreate { get; } = new("backup_target:create");

    /// <summary><c>backup_target:read</c></summary>
    public static PermissionKey BackupTargetRead { get; } = new("backup_target:read");

    /// <summary><c>backup_target:update</c></summary>
    public static PermissionKey BackupTargetUpdate { get; } = new("backup_target:update");

    /// <summary><c>backup_target:delete</c></summary>
    public static PermissionKey BackupTargetDelete { get; } = new("backup_target:delete");

    /// <summary><c>kafka_hf_service:create</c></summary>
    public static PermissionKey KafkaHfServiceCreate { get; } = new("kafka_hf_service:create");

    /// <summary><c>kafka_hf_service:read</c></summary>
    public static PermissionKey KafkaHfServiceRead { get; } = new("kafka_hf_service:read");

    /// <summary><c>kafka_hf_service:update</c></summary>
    public static PermissionKey KafkaHfServiceUpdate { get; } = new("kafka_hf_service:update");

    /// <summary><c>kafka_hf_service:delete</c></summary>
    public static PermissionKey KafkaHfServiceDelete { get; } = new("kafka_hf_service:delete");

    /// <summary><c>kafka_hf_service:rebalance</c></summary>
    public static PermissionKey KafkaHfServiceRebalance { get; } = new("kafka_hf_service:rebalance");

    /// <summary><c>kafka_hf_topic:read_messages</c></summary>
    public static PermissionKey KafkaHfTopicReadMessages { get; } = new("kafka_hf_topic:read_messages");

    /// <summary><c>kafka_hf_topic:produce</c></summary>
    public static PermissionKey KafkaHfTopicProduce { get; } = new("kafka_hf_topic:produce");

    /// <summary><c>kafka_hf_consumer_group:read</c></summary>
    public static PermissionKey KafkaHfConsumerGroupRead { get; } = new("kafka_hf_consumer_group:read");

    /// <summary><c>kafka_hf_consumer_group:reset_offsets</c></summary>
    public static PermissionKey KafkaHfConsumerGroupResetOffsets { get; } = new("kafka_hf_consumer_group:reset_offsets");

    /// <summary><c>kafka_hf_consumer_group:delete</c></summary>
    public static PermissionKey KafkaHfConsumerGroupDelete { get; } = new("kafka_hf_consumer_group:delete");

    /// <summary><c>kafka_hf_client:read</c></summary>
    public static PermissionKey KafkaHfClientRead { get; } = new("kafka_hf_client:read");

    /// <summary><c>kafka_hf_client:create</c></summary>
    public static PermissionKey KafkaHfClientCreate { get; } = new("kafka_hf_client:create");

    /// <summary><c>kafka_hf_client:update</c></summary>
    public static PermissionKey KafkaHfClientUpdate { get; } = new("kafka_hf_client:update");

    /// <summary><c>kafka_hf_client:delete</c></summary>
    public static PermissionKey KafkaHfClientDelete { get; } = new("kafka_hf_client:delete");

    /// <summary><c>kafka_hf_client:rotate_secret</c></summary>
    public static PermissionKey KafkaHfClientRotateSecret { get; } = new("kafka_hf_client:rotate_secret");

    /// <summary><c>kafka_hf_access:read</c></summary>
    public static PermissionKey KafkaHfAccessRead { get; } = new("kafka_hf_access:read");

    /// <summary><c>kafka_hf_access:create</c></summary>
    public static PermissionKey KafkaHfAccessCreate { get; } = new("kafka_hf_access:create");

    /// <summary><c>kafka_hf_access:update</c></summary>
    public static PermissionKey KafkaHfAccessUpdate { get; } = new("kafka_hf_access:update");

    /// <summary><c>kafka_hf_access:delete</c></summary>
    public static PermissionKey KafkaHfAccessDelete { get; } = new("kafka_hf_access:delete");

    /// <summary><c>kafka_hf_schema:read</c></summary>
    public static PermissionKey KafkaHfSchemaRead { get; } = new("kafka_hf_schema:read");

    /// <summary><c>kafka_hf_schema:write</c></summary>
    public static PermissionKey KafkaHfSchemaWrite { get; } = new("kafka_hf_schema:write");

    /// <summary><c>kafka_hf_replication:read</c></summary>
    public static PermissionKey KafkaHfReplicationRead { get; } = new("kafka_hf_replication:read");

    /// <summary><c>kafka_hf_replication:create</c></summary>
    public static PermissionKey KafkaHfReplicationCreate { get; } = new("kafka_hf_replication:create");

    /// <summary><c>kafka_hf_replication:update</c></summary>
    public static PermissionKey KafkaHfReplicationUpdate { get; } = new("kafka_hf_replication:update");

    /// <summary><c>kafka_hf_replication:delete</c></summary>
    public static PermissionKey KafkaHfReplicationDelete { get; } = new("kafka_hf_replication:delete");

    /// <summary><c>stream_connector:read</c></summary>
    public static PermissionKey StreamConnectorRead { get; } = new("stream_connector:read");

    /// <summary><c>stream_connector:create</c></summary>
    public static PermissionKey StreamConnectorCreate { get; } = new("stream_connector:create");

    /// <summary><c>stream_connector:update</c></summary>
    public static PermissionKey StreamConnectorUpdate { get; } = new("stream_connector:update");

    /// <summary><c>stream_connector:delete</c></summary>
    public static PermissionKey StreamConnectorDelete { get; } = new("stream_connector:delete");

    /// <summary><c>flink_hf_deployment:read</c></summary>
    public static PermissionKey FlinkHfDeploymentRead { get; } = new("flink_hf_deployment:read");

    /// <summary><c>flink_hf_deployment:create</c></summary>
    public static PermissionKey FlinkHfDeploymentCreate { get; } = new("flink_hf_deployment:create");

    /// <summary><c>flink_hf_deployment:update</c></summary>
    public static PermissionKey FlinkHfDeploymentUpdate { get; } = new("flink_hf_deployment:update");

    /// <summary><c>flink_hf_deployment:delete</c></summary>
    public static PermissionKey FlinkHfDeploymentDelete { get; } = new("flink_hf_deployment:delete");

    /// <summary><c>stream_connector:operate</c></summary>
    public static PermissionKey StreamConnectorOperate { get; } = new("stream_connector:operate");

    /// <summary><c>flink_hf_deployment:operate</c></summary>
    public static PermissionKey FlinkHfDeploymentOperate { get; } = new("flink_hf_deployment:operate");

    /// <summary><c>flink_hf_deployment:execute_sql</c></summary>
    public static PermissionKey FlinkHfDeploymentExecuteSql { get; } = new("flink_hf_deployment:execute_sql");

    /// <summary><c>flink_artifact:read</c></summary>
    public static PermissionKey FlinkArtifactRead { get; } = new("flink_artifact:read");

    /// <summary><c>flink_artifact:create</c></summary>
    public static PermissionKey FlinkArtifactCreate { get; } = new("flink_artifact:create");

    /// <summary><c>flink_artifact:delete</c></summary>
    public static PermissionKey FlinkArtifactDelete { get; } = new("flink_artifact:delete");

    /// <summary><c>managed_postgresql:create</c></summary>
    public static PermissionKey ManagedPostgresqlCreate { get; } = new("managed_postgresql:create");

    /// <summary><c>managed_postgresql:read</c></summary>
    public static PermissionKey ManagedPostgresqlRead { get; } = new("managed_postgresql:read");

    /// <summary><c>managed_postgresql:update</c></summary>
    public static PermissionKey ManagedPostgresqlUpdate { get; } = new("managed_postgresql:update");

    /// <summary><c>managed_postgresql:delete</c></summary>
    public static PermissionKey ManagedPostgresqlDelete { get; } = new("managed_postgresql:delete");

    /// <summary><c>managed_postgresql:port_forward</c></summary>
    public static PermissionKey ManagedPostgresqlPortForward { get; } = new("managed_postgresql:port_forward");

    /// <summary><c>managed_postgresql:sql_read</c></summary>
    public static PermissionKey ManagedPostgresqlSqlRead { get; } = new("managed_postgresql:sql_read");

    /// <summary><c>managed_postgresql:sql_write</c></summary>
    public static PermissionKey ManagedPostgresqlSqlWrite { get; } = new("managed_postgresql:sql_write");

    /// <summary><c>managed_postgresql_user:create</c></summary>
    public static PermissionKey ManagedPostgresqlUserCreate { get; } = new("managed_postgresql_user:create");

    /// <summary><c>managed_postgresql_user:read</c></summary>
    public static PermissionKey ManagedPostgresqlUserRead { get; } = new("managed_postgresql_user:read");

    /// <summary><c>managed_postgresql_user:update</c></summary>
    public static PermissionKey ManagedPostgresqlUserUpdate { get; } = new("managed_postgresql_user:update");

    /// <summary><c>managed_postgresql_user:delete</c></summary>
    public static PermissionKey ManagedPostgresqlUserDelete { get; } = new("managed_postgresql_user:delete");

    /// <summary><c>managed_postgresql_backup:create</c></summary>
    public static PermissionKey ManagedPostgresqlBackupCreate { get; } = new("managed_postgresql_backup:create");

    /// <summary><c>managed_postgresql_backup:read</c></summary>
    public static PermissionKey ManagedPostgresqlBackupRead { get; } = new("managed_postgresql_backup:read");

    /// <summary><c>managed_postgresql_backup:delete</c></summary>
    public static PermissionKey ManagedPostgresqlBackupDelete { get; } = new("managed_postgresql_backup:delete");

    /// <summary><c>volume_backup:read</c></summary>
    public static PermissionKey VolumeBackupRead { get; } = new("volume_backup:read");

    /// <summary><c>volume_backup:create</c></summary>
    public static PermissionKey VolumeBackupCreate { get; } = new("volume_backup:create");

    /// <summary><c>volume_backup:restore</c></summary>
    public static PermissionKey VolumeBackupRestore { get; } = new("volume_backup:restore");

    /// <summary><c>volume_backup:manage_workspaces</c></summary>
    public static PermissionKey VolumeBackupManageWorkspaces { get; } = new("volume_backup:manage_workspaces");

    /// <summary><c>managed_postgresql_import:create</c></summary>
    public static PermissionKey ManagedPostgresqlImportCreate { get; } = new("managed_postgresql_import:create");

    /// <summary><c>managed_postgresql_import:read</c></summary>
    public static PermissionKey ManagedPostgresqlImportRead { get; } = new("managed_postgresql_import:read");

    /// <summary><c>managed_postgresql_import:delete</c></summary>
    public static PermissionKey ManagedPostgresqlImportDelete { get; } = new("managed_postgresql_import:delete");

    /// <summary><c>user_pool:create</c></summary>
    public static PermissionKey UserPoolCreate { get; } = new("user_pool:create");

    /// <summary><c>user_pool:read</c></summary>
    public static PermissionKey UserPoolRead { get; } = new("user_pool:read");

    /// <summary><c>user_pool:update</c></summary>
    public static PermissionKey UserPoolUpdate { get; } = new("user_pool:update");

    /// <summary><c>user_pool:delete</c></summary>
    public static PermissionKey UserPoolDelete { get; } = new("user_pool:delete");

    /// <summary><c>user_pool:manage_users</c></summary>
    public static PermissionKey UserPoolManageUsers { get; } = new("user_pool:manage_users");

    /// <summary><c>virtual_machine:create</c></summary>
    public static PermissionKey VirtualMachineCreate { get; } = new("virtual_machine:create");

    /// <summary><c>virtual_machine:read</c></summary>
    public static PermissionKey VirtualMachineRead { get; } = new("virtual_machine:read");

    /// <summary><c>virtual_machine:update</c></summary>
    public static PermissionKey VirtualMachineUpdate { get; } = new("virtual_machine:update");

    /// <summary><c>virtual_machine:delete</c></summary>
    public static PermissionKey VirtualMachineDelete { get; } = new("virtual_machine:delete");

    /// <summary><c>virtual_machine:console</c></summary>
    public static PermissionKey VirtualMachineConsole { get; } = new("virtual_machine:console");

    /// <summary><c>virtual_machine:port_forward</c></summary>
    public static PermissionKey VirtualMachinePortForward { get; } = new("virtual_machine:port_forward");

    /// <summary><c>virtual_machine:desktop</c></summary>
    public static PermissionKey VirtualMachineDesktop { get; } = new("virtual_machine:desktop");

    /// <summary><c>virtual_machine:desktop_break_glass</c></summary>
    public static PermissionKey VirtualMachineDesktopBreakGlass { get; } = new("virtual_machine:desktop_break_glass");

    /// <summary><c>virtual_machine_user:create</c></summary>
    public static PermissionKey VirtualMachineUserCreate { get; } = new("virtual_machine_user:create");

    /// <summary><c>virtual_machine_user:read</c></summary>
    public static PermissionKey VirtualMachineUserRead { get; } = new("virtual_machine_user:read");

    /// <summary><c>virtual_machine_user:update</c></summary>
    public static PermissionKey VirtualMachineUserUpdate { get; } = new("virtual_machine_user:update");

    /// <summary><c>virtual_machine_user:delete</c></summary>
    public static PermissionKey VirtualMachineUserDelete { get; } = new("virtual_machine_user:delete");

    /// <summary><c>volume:create</c></summary>
    public static PermissionKey VolumeCreate { get; } = new("volume:create");

    /// <summary><c>volume:read</c></summary>
    public static PermissionKey VolumeRead { get; } = new("volume:read");

    /// <summary><c>volume:update</c></summary>
    public static PermissionKey VolumeUpdate { get; } = new("volume:update");

    /// <summary><c>volume:attach</c></summary>
    public static PermissionKey VolumeAttach { get; } = new("volume:attach");

    /// <summary><c>volume:delete</c></summary>
    public static PermissionKey VolumeDelete { get; } = new("volume:delete");

    /// <summary><c>airflow:create</c></summary>
    public static PermissionKey AirflowCreate { get; } = new("airflow:create");

    /// <summary><c>airflow:read</c></summary>
    public static PermissionKey AirflowRead { get; } = new("airflow:read");

    /// <summary><c>airflow:update</c></summary>
    public static PermissionKey AirflowUpdate { get; } = new("airflow:update");

    /// <summary><c>airflow:delete</c></summary>
    public static PermissionKey AirflowDelete { get; } = new("airflow:delete");

    /// <summary><c>airflow:operate</c></summary>
    public static PermissionKey AirflowOperate { get; } = new("airflow:operate");

    /// <summary><c>airflow:dags_write</c></summary>
    public static PermissionKey AirflowDagsWrite { get; } = new("airflow:dags_write");

    /// <summary><c>airflow:connections_manage</c></summary>
    public static PermissionKey AirflowConnectionsManage { get; } = new("airflow:connections_manage");

    /// <summary><c>airflow:environment_logs_read</c></summary>
    public static PermissionKey AirflowEnvironmentLogsRead { get; } = new("airflow:environment_logs_read");

    /// <summary><c>airflow:run_logs_read</c></summary>
    public static PermissionKey AirflowRunLogsRead { get; } = new("airflow:run_logs_read");

    /// <summary><c>airflow:ui_access</c></summary>
    public static PermissionKey AirflowUiAccess { get; } = new("airflow:ui_access");

    /// <summary><c>airflow:dag_run</c></summary>
    public static PermissionKey AirflowDagRun { get; } = new("airflow:dag_run");

    /// <summary><c>airflow:ui_operate</c></summary>
    public static PermissionKey AirflowUiOperate { get; } = new("airflow:ui_operate");

    /// <summary><c>airflow:ui_admin</c></summary>
    public static PermissionKey AirflowUiAdmin { get; } = new("airflow:ui_admin");

    /// <summary><c>container_app:create</c></summary>
    public static PermissionKey ContainerAppCreate { get; } = new("container_app:create");

    /// <summary><c>container_app:read</c></summary>
    public static PermissionKey ContainerAppRead { get; } = new("container_app:read");

    /// <summary><c>container_app:update</c></summary>
    public static PermissionKey ContainerAppUpdate { get; } = new("container_app:update");

    /// <summary><c>container_app:restart</c></summary>
    public static PermissionKey ContainerAppRestart { get; } = new("container_app:restart");

    /// <summary><c>container_app:delete</c></summary>
    public static PermissionKey ContainerAppDelete { get; } = new("container_app:delete");

    /// <summary><c>container_app:port_forward</c></summary>
    public static PermissionKey ContainerAppPortForward { get; } = new("container_app:port_forward");

    /// <summary><c>compute_dock:create</c></summary>
    public static PermissionKey ComputeDockCreate { get; } = new("compute_dock:create");

    /// <summary><c>compute_dock:read</c></summary>
    public static PermissionKey ComputeDockRead { get; } = new("compute_dock:read");

    /// <summary><c>compute_dock:update</c></summary>
    public static PermissionKey ComputeDockUpdate { get; } = new("compute_dock:update");

    /// <summary><c>compute_dock:delete</c></summary>
    public static PermissionKey ComputeDockDelete { get; } = new("compute_dock:delete");

    /// <summary><c>nextflow:create</c></summary>
    public static PermissionKey NextflowCreate { get; } = new("nextflow:create");

    /// <summary><c>nextflow:read</c></summary>
    public static PermissionKey NextflowRead { get; } = new("nextflow:read");

    /// <summary><c>nextflow:update</c></summary>
    public static PermissionKey NextflowUpdate { get; } = new("nextflow:update");

    /// <summary><c>nextflow:delete</c></summary>
    public static PermissionKey NextflowDelete { get; } = new("nextflow:delete");

    /// <summary><c>nextflow:run</c></summary>
    public static PermissionKey NextflowRun { get; } = new("nextflow:run");

    /// <summary><c>app_instance:create</c></summary>
    public static PermissionKey AppInstanceCreate { get; } = new("app_instance:create");

    /// <summary><c>app_instance:read</c></summary>
    public static PermissionKey AppInstanceRead { get; } = new("app_instance:read");

    /// <summary><c>app_instance:update</c></summary>
    public static PermissionKey AppInstanceUpdate { get; } = new("app_instance:update");

    /// <summary><c>app_instance:delete</c></summary>
    public static PermissionKey AppInstanceDelete { get; } = new("app_instance:delete");

    /// <summary><c>domain_verification:create</c></summary>
    public static PermissionKey DomainVerificationCreate { get; } = new("domain_verification:create");

    /// <summary><c>domain_verification:read</c></summary>
    public static PermissionKey DomainVerificationRead { get; } = new("domain_verification:read");

    /// <summary><c>domain_verification:update</c></summary>
    public static PermissionKey DomainVerificationUpdate { get; } = new("domain_verification:update");

    /// <summary><c>domain_verification:delete</c></summary>
    public static PermissionKey DomainVerificationDelete { get; } = new("domain_verification:delete");

    /// <summary><c>workstation_template:create</c></summary>
    public static PermissionKey WorkstationTemplateCreate { get; } = new("workstation_template:create");

    /// <summary><c>workstation_template:update</c></summary>
    public static PermissionKey WorkstationTemplateUpdate { get; } = new("workstation_template:update");

    /// <summary><c>workstation_template:delete</c></summary>
    public static PermissionKey WorkstationTemplateDelete { get; } = new("workstation_template:delete");

    /// <summary><c>dev_workstation:create</c></summary>
    public static PermissionKey DevWorkstationCreate { get; } = new("dev_workstation:create");

    /// <summary><c>dev_workstation:read</c></summary>
    public static PermissionKey DevWorkstationRead { get; } = new("dev_workstation:read");

    /// <summary><c>dev_workstation:update</c></summary>
    public static PermissionKey DevWorkstationUpdate { get; } = new("dev_workstation:update");

    /// <summary><c>dev_workstation:delete</c></summary>
    public static PermissionKey DevWorkstationDelete { get; } = new("dev_workstation:delete");

    /// <summary><c>dev_workstation:audit_read</c></summary>
    public static PermissionKey DevWorkstationAuditRead { get; } = new("dev_workstation:audit_read");

    /// <summary><c>code_session:read</c></summary>
    public static PermissionKey CodeSessionRead { get; } = new("code_session:read");

    /// <summary><c>code_session:create</c></summary>
    public static PermissionKey CodeSessionCreate { get; } = new("code_session:create");

    /// <summary><c>code_session:update</c></summary>
    public static PermissionKey CodeSessionUpdate { get; } = new("code_session:update");

    /// <summary><c>code_session:delete</c></summary>
    public static PermissionKey CodeSessionDelete { get; } = new("code_session:delete");

    /// <summary><c>code_profile:create</c></summary>
    public static PermissionKey CodeProfileCreate { get; } = new("code_profile:create");

    /// <summary><c>code_profile:update</c></summary>
    public static PermissionKey CodeProfileUpdate { get; } = new("code_profile:update");

    /// <summary><c>code_profile:delete</c></summary>
    public static PermissionKey CodeProfileDelete { get; } = new("code_profile:delete");

    /// <summary><c>agent_verdicts:read</c></summary>
    public static PermissionKey AgentVerdictsRead { get; } = new("agent_verdicts:read");

    /// <summary><c>agent_verdicts:lift</c></summary>
    public static PermissionKey AgentVerdictsLift { get; } = new("agent_verdicts:lift");

    /// <summary><c>ai_agent:create</c></summary>
    public static PermissionKey AiAgentCreate { get; } = new("ai_agent:create");

    /// <summary><c>ai_agent:read</c></summary>
    public static PermissionKey AiAgentRead { get; } = new("ai_agent:read");

    /// <summary><c>ai_agent:update</c></summary>
    public static PermissionKey AiAgentUpdate { get; } = new("ai_agent:update");

    /// <summary><c>ai_agent:delete</c></summary>
    public static PermissionKey AiAgentDelete { get; } = new("ai_agent:delete");

    /// <summary><c>api_key:create</c></summary>
    public static PermissionKey ApiKeyCreate { get; } = new("api_key:create");

    /// <summary><c>api_key:create_organization_key</c></summary>
    public static PermissionKey ApiKeyCreateOrganizationKey { get; } = new("api_key:create_organization_key");

    /// <summary><c>api_key:update_any</c></summary>
    public static PermissionKey ApiKeyUpdateAny { get; } = new("api_key:update_any");

    /// <summary><c>api_key:read</c></summary>
    public static PermissionKey ApiKeyRead { get; } = new("api_key:read");

    /// <summary><c>api_key:delete</c></summary>
    public static PermissionKey ApiKeyDelete { get; } = new("api_key:delete");

    /// <summary><c>api_key:set_data_tags</c></summary>
    public static PermissionKey ApiKeySetDataTags { get; } = new("api_key:set_data_tags");

    /// <summary><c>llm_async_job:read</c></summary>
    public static PermissionKey LlmAsyncJobRead { get; } = new("llm_async_job:read");

    /// <summary><c>llm_async_job:cancel</c></summary>
    public static PermissionKey LlmAsyncJobCancel { get; } = new("llm_async_job:cancel");

    /// <summary><c>llm_async_job:set_retention</c></summary>
    public static PermissionKey LlmAsyncJobSetRetention { get; } = new("llm_async_job:set_retention");

    /// <summary><c>mcp_server:read</c></summary>
    public static PermissionKey McpServerRead { get; } = new("mcp_server:read");

    /// <summary><c>mcp_server:manage</c></summary>
    public static PermissionKey McpServerManage { get; } = new("mcp_server:manage");

    /// <summary><c>mcp_server:invoke</c></summary>
    public static PermissionKey McpServerInvoke { get; } = new("mcp_server:invoke");

    /// <summary><c>user:invite</c></summary>
    public static PermissionKey UserInvite { get; } = new("user:invite");

    /// <summary><c>user:read</c></summary>
    public static PermissionKey UserRead { get; } = new("user:read");

    /// <summary><c>user:update</c></summary>
    public static PermissionKey UserUpdate { get; } = new("user:update");

    /// <summary><c>user:remove</c></summary>
    public static PermissionKey UserRemove { get; } = new("user:remove");

    /// <summary><c>service_account:create</c></summary>
    public static PermissionKey ServiceAccountCreate { get; } = new("service_account:create");

    /// <summary><c>service_account:read</c></summary>
    public static PermissionKey ServiceAccountRead { get; } = new("service_account:read");

    /// <summary><c>service_account:update</c></summary>
    public static PermissionKey ServiceAccountUpdate { get; } = new("service_account:update");

    /// <summary><c>service_account:delete</c></summary>
    public static PermissionKey ServiceAccountDelete { get; } = new("service_account:delete");

    /// <summary><c>service_account:issue_s3_key</c></summary>
    public static PermissionKey ServiceAccountIssueS3Key { get; } = new("service_account:issue_s3_key");

    /// <summary><c>service_account:manage_credentials</c></summary>
    public static PermissionKey ServiceAccountManageCredentials { get; } = new("service_account:manage_credentials");

    /// <summary><c>group:create</c></summary>
    public static PermissionKey GroupCreate { get; } = new("group:create");

    /// <summary><c>group:read</c></summary>
    public static PermissionKey GroupRead { get; } = new("group:read");

    /// <summary><c>group:update</c></summary>
    public static PermissionKey GroupUpdate { get; } = new("group:update");

    /// <summary><c>group:delete</c></summary>
    public static PermissionKey GroupDelete { get; } = new("group:delete");

    /// <summary><c>role:create</c></summary>
    public static PermissionKey RoleCreate { get; } = new("role:create");

    /// <summary><c>role:read</c></summary>
    public static PermissionKey RoleRead { get; } = new("role:read");

    /// <summary><c>role:update</c></summary>
    public static PermissionKey RoleUpdate { get; } = new("role:update");

    /// <summary><c>role:delete</c></summary>
    public static PermissionKey RoleDelete { get; } = new("role:delete");

    /// <summary><c>grant:read</c></summary>
    public static PermissionKey GrantRead { get; } = new("grant:read");

    /// <summary><c>grant:create</c></summary>
    public static PermissionKey GrantCreate { get; } = new("grant:create");

    /// <summary><c>grant:delete</c></summary>
    public static PermissionKey GrantDelete { get; } = new("grant:delete");

    /// <summary><c>organization_policy:read</c></summary>
    public static PermissionKey OrganizationPolicyRead { get; } = new("organization_policy:read");

    /// <summary><c>organization_policy:create</c></summary>
    public static PermissionKey OrganizationPolicyCreate { get; } = new("organization_policy:create");

    /// <summary><c>organization_policy:delete</c></summary>
    public static PermissionKey OrganizationPolicyDelete { get; } = new("organization_policy:delete");

    /// <summary><c>user_attribute:read</c></summary>
    public static PermissionKey UserAttributeRead { get; } = new("user_attribute:read");

    /// <summary><c>user_attribute:assign</c></summary>
    public static PermissionKey UserAttributeAssign { get; } = new("user_attribute:assign");

    /// <summary><c>audit_log:read</c></summary>
    public static PermissionKey AuditLogRead { get; } = new("audit_log:read");

    /// <summary><c>vauban_rule:create</c></summary>
    public static PermissionKey VaubanRuleCreate { get; } = new("vauban_rule:create");

    /// <summary><c>vauban_rule:read</c></summary>
    public static PermissionKey VaubanRuleRead { get; } = new("vauban_rule:read");

    /// <summary><c>vauban_rule:update</c></summary>
    public static PermissionKey VaubanRuleUpdate { get; } = new("vauban_rule:update");

    /// <summary><c>vauban_rule:delete</c></summary>
    public static PermissionKey VaubanRuleDelete { get; } = new("vauban_rule:delete");

    /// <summary><c>label:create</c></summary>
    public static PermissionKey LabelCreate { get; } = new("label:create");

    /// <summary><c>label:read</c></summary>
    public static PermissionKey LabelRead { get; } = new("label:read");

    /// <summary><c>label:update</c></summary>
    public static PermissionKey LabelUpdate { get; } = new("label:update");

    /// <summary><c>label:delete</c></summary>
    public static PermissionKey LabelDelete { get; } = new("label:delete");

    /// <summary><c>monitoring:read</c></summary>
    public static PermissionKey MonitoringRead { get; } = new("monitoring:read");

    /// <summary><c>alerting:read</c></summary>
    public static PermissionKey AlertingRead { get; } = new("alerting:read");

    /// <summary><c>alerting:manage</c></summary>
    public static PermissionKey AlertingManage { get; } = new("alerting:manage");

    /// <summary><c>support:read</c></summary>
    public static PermissionKey SupportRead { get; } = new("support:read");

    /// <summary><c>support:read_all</c></summary>
    public static PermissionKey SupportReadAll { get; } = new("support:read_all");

    /// <summary><c>support:write</c></summary>
    public static PermissionKey SupportWrite { get; } = new("support:write");

    /// <summary><c>request:read</c></summary>
    public static PermissionKey RequestRead { get; } = new("request:read");

    /// <summary><c>request:write</c></summary>
    public static PermissionKey RequestWrite { get; } = new("request:write");

    /// <summary><c>request:audit</c></summary>
    public static PermissionKey RequestAudit { get; } = new("request:audit");

    /// <summary><c>log_investigation:use</c></summary>
    public static PermissionKey LogInvestigationUse { get; } = new("log_investigation:use");

    /// <summary><c>log_investigation:purge</c></summary>
    public static PermissionKey LogInvestigationPurge { get; } = new("log_investigation:purge");

    /// <summary><c>docs:read</c></summary>
    public static PermissionKey DocsRead { get; } = new("docs:read");

    /// <summary><c>docs:manage</c></summary>
    public static PermissionKey DocsManage { get; } = new("docs:manage");

    /// <summary><c>yggdrasil:read</c></summary>
    public static PermissionKey YggdrasilRead { get; } = new("yggdrasil:read");

    /// <summary><c>yggdrasil:write</c></summary>
    public static PermissionKey YggdrasilWrite { get; } = new("yggdrasil:write");

    /// <summary><c>registry:pull</c></summary>
    public static PermissionKey RegistryPull { get; } = new("registry:pull");

    /// <summary><c>registry:push</c></summary>
    public static PermissionKey RegistryPush { get; } = new("registry:push");

    /// <summary><c>registry:delete</c></summary>
    public static PermissionKey RegistryDelete { get; } = new("registry:delete");

    /// <summary><c>registry:read</c></summary>
    public static PermissionKey RegistryRead { get; } = new("registry:read");

    /// <summary><c>registry:manage</c></summary>
    public static PermissionKey RegistryManage { get; } = new("registry:manage");

    /// <summary><c>registry:admin</c></summary>
    public static PermissionKey RegistryAdmin { get; } = new("registry:admin");

    /// <summary><c>forgejo_runner:read</c></summary>
    public static PermissionKey ForgejoRunnerRead { get; } = new("forgejo_runner:read");

    /// <summary><c>forgejo_runner:manage</c></summary>
    public static PermissionKey ForgejoRunnerManage { get; } = new("forgejo_runner:manage");

    /// <summary><c>hf_key_value_cache:read</c></summary>
    public static PermissionKey HfKeyValueCacheRead { get; } = new("hf_key_value_cache:read");

    /// <summary><c>hf_key_value_cache:manage</c></summary>
    public static PermissionKey HfKeyValueCacheManage { get; } = new("hf_key_value_cache:manage");

    /// <summary><c>hf_key_value_cache:port_forward</c></summary>
    public static PermissionKey HfKeyValueCachePortForward { get; } = new("hf_key_value_cache:port_forward");

    /// <summary><c>hf_rabbitmq:read</c></summary>
    public static PermissionKey HfRabbitmqRead { get; } = new("hf_rabbitmq:read");

    /// <summary><c>hf_rabbitmq:manage</c></summary>
    public static PermissionKey HfRabbitmqManage { get; } = new("hf_rabbitmq:manage");

    /// <summary><c>service_link:read</c></summary>
    public static PermissionKey ServiceLinkRead { get; } = new("service_link:read");

    /// <summary><c>service_link:manage</c></summary>
    public static PermissionKey ServiceLinkManage { get; } = new("service_link:manage");

    /// <summary><c>dashboard:read</c></summary>
    public static PermissionKey DashboardRead { get; } = new("dashboard:read");

    /// <summary><c>dashboard:write</c></summary>
    public static PermissionKey DashboardWrite { get; } = new("dashboard:write");

    /// <summary><c>ontology:create</c></summary>
    public static PermissionKey OntologyCreate { get; } = new("ontology:create");

    /// <summary><c>ontology:read</c></summary>
    public static PermissionKey OntologyRead { get; } = new("ontology:read");

    /// <summary><c>ontology:update</c></summary>
    public static PermissionKey OntologyUpdate { get; } = new("ontology:update");

    /// <summary><c>ontology:delete</c></summary>
    public static PermissionKey OntologyDelete { get; } = new("ontology:delete");

    /// <summary><c>ontology:execute</c></summary>
    public static PermissionKey OntologyExecute { get; } = new("ontology:execute");

    /// <summary><c>workload_security:read</c></summary>
    public static PermissionKey WorkloadSecurityRead { get; } = new("workload_security:read");

    /// <summary><c>workload_security:scan</c></summary>
    public static PermissionKey WorkloadSecurityScan { get; } = new("workload_security:scan");

    /// <summary><c>red_team:read</c></summary>
    public static PermissionKey RedTeamRead { get; } = new("red_team:read");

    /// <summary><c>red_team:run</c></summary>
    public static PermissionKey RedTeamRun { get; } = new("red_team:run");

    /// <summary><c>red_team:findings_read</c></summary>
    public static PermissionKey RedTeamFindingsRead { get; } = new("red_team:findings_read");

    /// <summary><c>red_team:triage</c></summary>
    public static PermissionKey RedTeamTriage { get; } = new("red_team:triage");

    /// <summary><c>red_team:manage</c></summary>
    public static PermissionKey RedTeamManage { get; } = new("red_team:manage");

    /// <summary><c>helm_conversion:read</c></summary>
    public static PermissionKey HelmConversionRead { get; } = new("helm_conversion:read");

    /// <summary><c>helm_conversion:run</c></summary>
    public static PermissionKey HelmConversionRun { get; } = new("helm_conversion:run");

    /// <summary><c>helm_conversion:manage</c></summary>
    public static PermissionKey HelmConversionManage { get; } = new("helm_conversion:manage");

    /// <summary><c>sql_engine_table:describe</c></summary>
    public static PermissionKey SqlEngineTableDescribe { get; } = new("sql_engine_table:describe");

    /// <summary><c>sql_engine_table:select</c></summary>
    public static PermissionKey SqlEngineTableSelect { get; } = new("sql_engine_table:select");

    /// <summary><c>sql_engine_table:insert</c></summary>
    public static PermissionKey SqlEngineTableInsert { get; } = new("sql_engine_table:insert");

    /// <summary><c>sql_engine_table:update</c></summary>
    public static PermissionKey SqlEngineTableUpdate { get; } = new("sql_engine_table:update");

    /// <summary><c>sql_engine_table:delete</c></summary>
    public static PermissionKey SqlEngineTableDelete { get; } = new("sql_engine_table:delete");

    /// <summary><c>sql_engine_table:annotate</c></summary>
    public static PermissionKey SqlEngineTableAnnotate { get; } = new("sql_engine_table:annotate");

    /// <summary><c>sql_engine_table:alter</c></summary>
    public static PermissionKey SqlEngineTableAlter { get; } = new("sql_engine_table:alter");

    /// <summary><c>sql_engine_table:create</c></summary>
    public static PermissionKey SqlEngineTableCreate { get; } = new("sql_engine_table:create");

    /// <summary><c>sql_engine_table:drop</c></summary>
    public static PermissionKey SqlEngineTableDrop { get; } = new("sql_engine_table:drop");

    /// <summary><c>argocd:read</c></summary>
    public static PermissionKey ArgocdRead { get; } = new("argocd:read");

    /// <summary><c>argocd:operate</c></summary>
    public static PermissionKey ArgocdOperate { get; } = new("argocd:operate");

    /// <summary><c>argocd:delete</c></summary>
    public static PermissionKey ArgocdDelete { get; } = new("argocd:delete");

    /// <summary><c>external_network:attach</c></summary>
    public static PermissionKey ExternalNetworkAttach { get; } = new("external_network:attach");

    /// <summary><c>egress_policy:read</c></summary>
    public static PermissionKey EgressPolicyRead { get; } = new("egress_policy:read");

    /// <summary><c>egress_policy:manage</c></summary>
    public static PermissionKey EgressPolicyManage { get; } = new("egress_policy:manage");

    /// <summary><c>organization_egress:manage</c></summary>
    public static PermissionKey OrganizationEgressManage { get; } = new("organization_egress:manage");

    /// <summary><c>organization_egress:review</c></summary>
    public static PermissionKey OrganizationEgressReview { get; } = new("organization_egress:review");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "organization:read" or "organization:update" or "organization:delete" or "organization:set_inference_rules" or "harbor:create" or "harbor:read" or "harbor:delete" or "harbor:network_isolation_update" or "data_dock:create" or "data_dock:read" or "data_dock:update" or "data_dock:delete" or "data_container:create" or "data_container:read" or "data_container:update" or "data_container:delete" or "query:read" or "query:execute" or "query:cancel" or "query:create" or "query:update" or "query:delete" or "pipeline:create" or "pipeline:read" or "pipeline:update" or "pipeline:delete" or "pipeline:run" or "secret:create" or "secret:read" or "secret:access" or "secret:update" or "secret:delete" or "inference_service:create" or "inference_service:read" or "inference_service:update" or "inference_service:delete" or "inference_service:invoke" or "bucket:create" or "bucket:read" or "bucket:update" or "bucket:delete" or "bucket:protection_update" or "bucket:object_lock_update" or "bucket:credentials_read" or "bucket:read_objects" or "bucket:list_objects" or "bucket:write_objects" or "bucket:create_objects" or "bucket:delete_objects" or "bucket:delete_object_versions" or "bucket:write_object_tags" or "bucket:write_object_retention" or "bucket:write_object_legal_hold" or "org_storage:read" or "org_storage:update" or "backup_target:create" or "backup_target:read" or "backup_target:update" or "backup_target:delete" or "kafka_hf_service:create" or "kafka_hf_service:read" or "kafka_hf_service:update" or "kafka_hf_service:delete" or "kafka_hf_service:rebalance" or "kafka_hf_topic:read_messages" or "kafka_hf_topic:produce" or "kafka_hf_consumer_group:read" or "kafka_hf_consumer_group:reset_offsets" or "kafka_hf_consumer_group:delete" or "kafka_hf_client:read" or "kafka_hf_client:create" or "kafka_hf_client:update" or "kafka_hf_client:delete" or "kafka_hf_client:rotate_secret" or "kafka_hf_access:read" or "kafka_hf_access:create" or "kafka_hf_access:update" or "kafka_hf_access:delete" or "kafka_hf_schema:read" or "kafka_hf_schema:write" or "kafka_hf_replication:read" or "kafka_hf_replication:create" or "kafka_hf_replication:update" or "kafka_hf_replication:delete" or "stream_connector:read" or "stream_connector:create" or "stream_connector:update" or "stream_connector:delete" or "flink_hf_deployment:read" or "flink_hf_deployment:create" or "flink_hf_deployment:update" or "flink_hf_deployment:delete" or "stream_connector:operate" or "flink_hf_deployment:operate" or "flink_hf_deployment:execute_sql" or "flink_artifact:read" or "flink_artifact:create" or "flink_artifact:delete" or "managed_postgresql:create" or "managed_postgresql:read" or "managed_postgresql:update" or "managed_postgresql:delete" or "managed_postgresql:port_forward" or "managed_postgresql:sql_read" or "managed_postgresql:sql_write" or "managed_postgresql_user:create" or "managed_postgresql_user:read" or "managed_postgresql_user:update" or "managed_postgresql_user:delete" or "managed_postgresql_backup:create" or "managed_postgresql_backup:read" or "managed_postgresql_backup:delete" or "volume_backup:read" or "volume_backup:create" or "volume_backup:restore" or "volume_backup:manage_workspaces" or "managed_postgresql_import:create" or "managed_postgresql_import:read" or "managed_postgresql_import:delete" or "user_pool:create" or "user_pool:read" or "user_pool:update" or "user_pool:delete" or "user_pool:manage_users" or "virtual_machine:create" or "virtual_machine:read" or "virtual_machine:update" or "virtual_machine:delete" or "virtual_machine:console" or "virtual_machine:port_forward" or "virtual_machine:desktop" or "virtual_machine:desktop_break_glass" or "virtual_machine_user:create" or "virtual_machine_user:read" or "virtual_machine_user:update" or "virtual_machine_user:delete" or "volume:create" or "volume:read" or "volume:update" or "volume:attach" or "volume:delete" or "airflow:create" or "airflow:read" or "airflow:update" or "airflow:delete" or "airflow:operate" or "airflow:dags_write" or "airflow:connections_manage" or "airflow:environment_logs_read" or "airflow:run_logs_read" or "airflow:ui_access" or "airflow:dag_run" or "airflow:ui_operate" or "airflow:ui_admin" or "container_app:create" or "container_app:read" or "container_app:update" or "container_app:restart" or "container_app:delete" or "container_app:port_forward" or "compute_dock:create" or "compute_dock:read" or "compute_dock:update" or "compute_dock:delete" or "nextflow:create" or "nextflow:read" or "nextflow:update" or "nextflow:delete" or "nextflow:run" or "app_instance:create" or "app_instance:read" or "app_instance:update" or "app_instance:delete" or "domain_verification:create" or "domain_verification:read" or "domain_verification:update" or "domain_verification:delete" or "workstation_template:create" or "workstation_template:update" or "workstation_template:delete" or "dev_workstation:create" or "dev_workstation:read" or "dev_workstation:update" or "dev_workstation:delete" or "dev_workstation:audit_read" or "code_session:read" or "code_session:create" or "code_session:update" or "code_session:delete" or "code_profile:create" or "code_profile:update" or "code_profile:delete" or "agent_verdicts:read" or "agent_verdicts:lift" or "ai_agent:create" or "ai_agent:read" or "ai_agent:update" or "ai_agent:delete" or "api_key:create" or "api_key:create_organization_key" or "api_key:update_any" or "api_key:read" or "api_key:delete" or "api_key:set_data_tags" or "llm_async_job:read" or "llm_async_job:cancel" or "llm_async_job:set_retention" or "mcp_server:read" or "mcp_server:manage" or "mcp_server:invoke" or "user:invite" or "user:read" or "user:update" or "user:remove" or "service_account:create" or "service_account:read" or "service_account:update" or "service_account:delete" or "service_account:issue_s3_key" or "service_account:manage_credentials" or "group:create" or "group:read" or "group:update" or "group:delete" or "role:create" or "role:read" or "role:update" or "role:delete" or "grant:read" or "grant:create" or "grant:delete" or "organization_policy:read" or "organization_policy:create" or "organization_policy:delete" or "user_attribute:read" or "user_attribute:assign" or "audit_log:read" or "vauban_rule:create" or "vauban_rule:read" or "vauban_rule:update" or "vauban_rule:delete" or "label:create" or "label:read" or "label:update" or "label:delete" or "monitoring:read" or "alerting:read" or "alerting:manage" or "support:read" or "support:read_all" or "support:write" or "request:read" or "request:write" or "request:audit" or "log_investigation:use" or "log_investigation:purge" or "docs:read" or "docs:manage" or "yggdrasil:read" or "yggdrasil:write" or "registry:pull" or "registry:push" or "registry:delete" or "registry:read" or "registry:manage" or "registry:admin" or "forgejo_runner:read" or "forgejo_runner:manage" or "hf_key_value_cache:read" or "hf_key_value_cache:manage" or "hf_key_value_cache:port_forward" or "hf_rabbitmq:read" or "hf_rabbitmq:manage" or "service_link:read" or "service_link:manage" or "dashboard:read" or "dashboard:write" or "ontology:create" or "ontology:read" or "ontology:update" or "ontology:delete" or "ontology:execute" or "workload_security:read" or "workload_security:scan" or "red_team:read" or "red_team:run" or "red_team:findings_read" or "red_team:triage" or "red_team:manage" or "helm_conversion:read" or "helm_conversion:run" or "helm_conversion:manage" or "sql_engine_table:describe" or "sql_engine_table:select" or "sql_engine_table:insert" or "sql_engine_table:update" or "sql_engine_table:delete" or "sql_engine_table:annotate" or "sql_engine_table:alter" or "sql_engine_table:create" or "sql_engine_table:drop" or "argocd:read" or "argocd:operate" or "argocd:delete" or "external_network:attach" or "egress_policy:read" or "egress_policy:manage" or "organization_egress:manage" or "organization_egress:review";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>organization:read</c></summary>
        public const string OrganizationRead = "organization:read";

        /// <summary><c>organization:update</c></summary>
        public const string OrganizationUpdate = "organization:update";

        /// <summary><c>organization:delete</c></summary>
        public const string OrganizationDelete = "organization:delete";

        /// <summary><c>organization:set_inference_rules</c></summary>
        public const string OrganizationSetInferenceRules = "organization:set_inference_rules";

        /// <summary><c>harbor:create</c></summary>
        public const string HarborCreate = "harbor:create";

        /// <summary><c>harbor:read</c></summary>
        public const string HarborRead = "harbor:read";

        /// <summary><c>harbor:delete</c></summary>
        public const string HarborDelete = "harbor:delete";

        /// <summary><c>harbor:network_isolation_update</c></summary>
        public const string HarborNetworkIsolationUpdate = "harbor:network_isolation_update";

        /// <summary><c>data_dock:create</c></summary>
        public const string DataDockCreate = "data_dock:create";

        /// <summary><c>data_dock:read</c></summary>
        public const string DataDockRead = "data_dock:read";

        /// <summary><c>data_dock:update</c></summary>
        public const string DataDockUpdate = "data_dock:update";

        /// <summary><c>data_dock:delete</c></summary>
        public const string DataDockDelete = "data_dock:delete";

        /// <summary><c>data_container:create</c></summary>
        public const string DataContainerCreate = "data_container:create";

        /// <summary><c>data_container:read</c></summary>
        public const string DataContainerRead = "data_container:read";

        /// <summary><c>data_container:update</c></summary>
        public const string DataContainerUpdate = "data_container:update";

        /// <summary><c>data_container:delete</c></summary>
        public const string DataContainerDelete = "data_container:delete";

        /// <summary><c>query:read</c></summary>
        public const string QueryRead = "query:read";

        /// <summary><c>query:execute</c></summary>
        public const string QueryExecute = "query:execute";

        /// <summary><c>query:cancel</c></summary>
        public const string QueryCancel = "query:cancel";

        /// <summary><c>query:create</c></summary>
        public const string QueryCreate = "query:create";

        /// <summary><c>query:update</c></summary>
        public const string QueryUpdate = "query:update";

        /// <summary><c>query:delete</c></summary>
        public const string QueryDelete = "query:delete";

        /// <summary><c>pipeline:create</c></summary>
        public const string PipelineCreate = "pipeline:create";

        /// <summary><c>pipeline:read</c></summary>
        public const string PipelineRead = "pipeline:read";

        /// <summary><c>pipeline:update</c></summary>
        public const string PipelineUpdate = "pipeline:update";

        /// <summary><c>pipeline:delete</c></summary>
        public const string PipelineDelete = "pipeline:delete";

        /// <summary><c>pipeline:run</c></summary>
        public const string PipelineRun = "pipeline:run";

        /// <summary><c>secret:create</c></summary>
        public const string SecretCreate = "secret:create";

        /// <summary><c>secret:read</c></summary>
        public const string SecretRead = "secret:read";

        /// <summary><c>secret:access</c></summary>
        public const string SecretAccess = "secret:access";

        /// <summary><c>secret:update</c></summary>
        public const string SecretUpdate = "secret:update";

        /// <summary><c>secret:delete</c></summary>
        public const string SecretDelete = "secret:delete";

        /// <summary><c>inference_service:create</c></summary>
        public const string InferenceServiceCreate = "inference_service:create";

        /// <summary><c>inference_service:read</c></summary>
        public const string InferenceServiceRead = "inference_service:read";

        /// <summary><c>inference_service:update</c></summary>
        public const string InferenceServiceUpdate = "inference_service:update";

        /// <summary><c>inference_service:delete</c></summary>
        public const string InferenceServiceDelete = "inference_service:delete";

        /// <summary><c>inference_service:invoke</c></summary>
        public const string InferenceServiceInvoke = "inference_service:invoke";

        /// <summary><c>bucket:create</c></summary>
        public const string BucketCreate = "bucket:create";

        /// <summary><c>bucket:read</c></summary>
        public const string BucketRead = "bucket:read";

        /// <summary><c>bucket:update</c></summary>
        public const string BucketUpdate = "bucket:update";

        /// <summary><c>bucket:delete</c></summary>
        public const string BucketDelete = "bucket:delete";

        /// <summary><c>bucket:protection_update</c></summary>
        public const string BucketProtectionUpdate = "bucket:protection_update";

        /// <summary><c>bucket:object_lock_update</c></summary>
        public const string BucketObjectLockUpdate = "bucket:object_lock_update";

        /// <summary><c>bucket:credentials_read</c></summary>
        public const string BucketCredentialsRead = "bucket:credentials_read";

        /// <summary><c>bucket:read_objects</c></summary>
        public const string BucketReadObjects = "bucket:read_objects";

        /// <summary><c>bucket:list_objects</c></summary>
        public const string BucketListObjects = "bucket:list_objects";

        /// <summary><c>bucket:write_objects</c></summary>
        public const string BucketWriteObjects = "bucket:write_objects";

        /// <summary><c>bucket:create_objects</c></summary>
        public const string BucketCreateObjects = "bucket:create_objects";

        /// <summary><c>bucket:delete_objects</c></summary>
        public const string BucketDeleteObjects = "bucket:delete_objects";

        /// <summary><c>bucket:delete_object_versions</c></summary>
        public const string BucketDeleteObjectVersions = "bucket:delete_object_versions";

        /// <summary><c>bucket:write_object_tags</c></summary>
        public const string BucketWriteObjectTags = "bucket:write_object_tags";

        /// <summary><c>bucket:write_object_retention</c></summary>
        public const string BucketWriteObjectRetention = "bucket:write_object_retention";

        /// <summary><c>bucket:write_object_legal_hold</c></summary>
        public const string BucketWriteObjectLegalHold = "bucket:write_object_legal_hold";

        /// <summary><c>org_storage:read</c></summary>
        public const string OrgStorageRead = "org_storage:read";

        /// <summary><c>org_storage:update</c></summary>
        public const string OrgStorageUpdate = "org_storage:update";

        /// <summary><c>backup_target:create</c></summary>
        public const string BackupTargetCreate = "backup_target:create";

        /// <summary><c>backup_target:read</c></summary>
        public const string BackupTargetRead = "backup_target:read";

        /// <summary><c>backup_target:update</c></summary>
        public const string BackupTargetUpdate = "backup_target:update";

        /// <summary><c>backup_target:delete</c></summary>
        public const string BackupTargetDelete = "backup_target:delete";

        /// <summary><c>kafka_hf_service:create</c></summary>
        public const string KafkaHfServiceCreate = "kafka_hf_service:create";

        /// <summary><c>kafka_hf_service:read</c></summary>
        public const string KafkaHfServiceRead = "kafka_hf_service:read";

        /// <summary><c>kafka_hf_service:update</c></summary>
        public const string KafkaHfServiceUpdate = "kafka_hf_service:update";

        /// <summary><c>kafka_hf_service:delete</c></summary>
        public const string KafkaHfServiceDelete = "kafka_hf_service:delete";

        /// <summary><c>kafka_hf_service:rebalance</c></summary>
        public const string KafkaHfServiceRebalance = "kafka_hf_service:rebalance";

        /// <summary><c>kafka_hf_topic:read_messages</c></summary>
        public const string KafkaHfTopicReadMessages = "kafka_hf_topic:read_messages";

        /// <summary><c>kafka_hf_topic:produce</c></summary>
        public const string KafkaHfTopicProduce = "kafka_hf_topic:produce";

        /// <summary><c>kafka_hf_consumer_group:read</c></summary>
        public const string KafkaHfConsumerGroupRead = "kafka_hf_consumer_group:read";

        /// <summary><c>kafka_hf_consumer_group:reset_offsets</c></summary>
        public const string KafkaHfConsumerGroupResetOffsets = "kafka_hf_consumer_group:reset_offsets";

        /// <summary><c>kafka_hf_consumer_group:delete</c></summary>
        public const string KafkaHfConsumerGroupDelete = "kafka_hf_consumer_group:delete";

        /// <summary><c>kafka_hf_client:read</c></summary>
        public const string KafkaHfClientRead = "kafka_hf_client:read";

        /// <summary><c>kafka_hf_client:create</c></summary>
        public const string KafkaHfClientCreate = "kafka_hf_client:create";

        /// <summary><c>kafka_hf_client:update</c></summary>
        public const string KafkaHfClientUpdate = "kafka_hf_client:update";

        /// <summary><c>kafka_hf_client:delete</c></summary>
        public const string KafkaHfClientDelete = "kafka_hf_client:delete";

        /// <summary><c>kafka_hf_client:rotate_secret</c></summary>
        public const string KafkaHfClientRotateSecret = "kafka_hf_client:rotate_secret";

        /// <summary><c>kafka_hf_access:read</c></summary>
        public const string KafkaHfAccessRead = "kafka_hf_access:read";

        /// <summary><c>kafka_hf_access:create</c></summary>
        public const string KafkaHfAccessCreate = "kafka_hf_access:create";

        /// <summary><c>kafka_hf_access:update</c></summary>
        public const string KafkaHfAccessUpdate = "kafka_hf_access:update";

        /// <summary><c>kafka_hf_access:delete</c></summary>
        public const string KafkaHfAccessDelete = "kafka_hf_access:delete";

        /// <summary><c>kafka_hf_schema:read</c></summary>
        public const string KafkaHfSchemaRead = "kafka_hf_schema:read";

        /// <summary><c>kafka_hf_schema:write</c></summary>
        public const string KafkaHfSchemaWrite = "kafka_hf_schema:write";

        /// <summary><c>kafka_hf_replication:read</c></summary>
        public const string KafkaHfReplicationRead = "kafka_hf_replication:read";

        /// <summary><c>kafka_hf_replication:create</c></summary>
        public const string KafkaHfReplicationCreate = "kafka_hf_replication:create";

        /// <summary><c>kafka_hf_replication:update</c></summary>
        public const string KafkaHfReplicationUpdate = "kafka_hf_replication:update";

        /// <summary><c>kafka_hf_replication:delete</c></summary>
        public const string KafkaHfReplicationDelete = "kafka_hf_replication:delete";

        /// <summary><c>stream_connector:read</c></summary>
        public const string StreamConnectorRead = "stream_connector:read";

        /// <summary><c>stream_connector:create</c></summary>
        public const string StreamConnectorCreate = "stream_connector:create";

        /// <summary><c>stream_connector:update</c></summary>
        public const string StreamConnectorUpdate = "stream_connector:update";

        /// <summary><c>stream_connector:delete</c></summary>
        public const string StreamConnectorDelete = "stream_connector:delete";

        /// <summary><c>flink_hf_deployment:read</c></summary>
        public const string FlinkHfDeploymentRead = "flink_hf_deployment:read";

        /// <summary><c>flink_hf_deployment:create</c></summary>
        public const string FlinkHfDeploymentCreate = "flink_hf_deployment:create";

        /// <summary><c>flink_hf_deployment:update</c></summary>
        public const string FlinkHfDeploymentUpdate = "flink_hf_deployment:update";

        /// <summary><c>flink_hf_deployment:delete</c></summary>
        public const string FlinkHfDeploymentDelete = "flink_hf_deployment:delete";

        /// <summary><c>stream_connector:operate</c></summary>
        public const string StreamConnectorOperate = "stream_connector:operate";

        /// <summary><c>flink_hf_deployment:operate</c></summary>
        public const string FlinkHfDeploymentOperate = "flink_hf_deployment:operate";

        /// <summary><c>flink_hf_deployment:execute_sql</c></summary>
        public const string FlinkHfDeploymentExecuteSql = "flink_hf_deployment:execute_sql";

        /// <summary><c>flink_artifact:read</c></summary>
        public const string FlinkArtifactRead = "flink_artifact:read";

        /// <summary><c>flink_artifact:create</c></summary>
        public const string FlinkArtifactCreate = "flink_artifact:create";

        /// <summary><c>flink_artifact:delete</c></summary>
        public const string FlinkArtifactDelete = "flink_artifact:delete";

        /// <summary><c>managed_postgresql:create</c></summary>
        public const string ManagedPostgresqlCreate = "managed_postgresql:create";

        /// <summary><c>managed_postgresql:read</c></summary>
        public const string ManagedPostgresqlRead = "managed_postgresql:read";

        /// <summary><c>managed_postgresql:update</c></summary>
        public const string ManagedPostgresqlUpdate = "managed_postgresql:update";

        /// <summary><c>managed_postgresql:delete</c></summary>
        public const string ManagedPostgresqlDelete = "managed_postgresql:delete";

        /// <summary><c>managed_postgresql:port_forward</c></summary>
        public const string ManagedPostgresqlPortForward = "managed_postgresql:port_forward";

        /// <summary><c>managed_postgresql:sql_read</c></summary>
        public const string ManagedPostgresqlSqlRead = "managed_postgresql:sql_read";

        /// <summary><c>managed_postgresql:sql_write</c></summary>
        public const string ManagedPostgresqlSqlWrite = "managed_postgresql:sql_write";

        /// <summary><c>managed_postgresql_user:create</c></summary>
        public const string ManagedPostgresqlUserCreate = "managed_postgresql_user:create";

        /// <summary><c>managed_postgresql_user:read</c></summary>
        public const string ManagedPostgresqlUserRead = "managed_postgresql_user:read";

        /// <summary><c>managed_postgresql_user:update</c></summary>
        public const string ManagedPostgresqlUserUpdate = "managed_postgresql_user:update";

        /// <summary><c>managed_postgresql_user:delete</c></summary>
        public const string ManagedPostgresqlUserDelete = "managed_postgresql_user:delete";

        /// <summary><c>managed_postgresql_backup:create</c></summary>
        public const string ManagedPostgresqlBackupCreate = "managed_postgresql_backup:create";

        /// <summary><c>managed_postgresql_backup:read</c></summary>
        public const string ManagedPostgresqlBackupRead = "managed_postgresql_backup:read";

        /// <summary><c>managed_postgresql_backup:delete</c></summary>
        public const string ManagedPostgresqlBackupDelete = "managed_postgresql_backup:delete";

        /// <summary><c>volume_backup:read</c></summary>
        public const string VolumeBackupRead = "volume_backup:read";

        /// <summary><c>volume_backup:create</c></summary>
        public const string VolumeBackupCreate = "volume_backup:create";

        /// <summary><c>volume_backup:restore</c></summary>
        public const string VolumeBackupRestore = "volume_backup:restore";

        /// <summary><c>volume_backup:manage_workspaces</c></summary>
        public const string VolumeBackupManageWorkspaces = "volume_backup:manage_workspaces";

        /// <summary><c>managed_postgresql_import:create</c></summary>
        public const string ManagedPostgresqlImportCreate = "managed_postgresql_import:create";

        /// <summary><c>managed_postgresql_import:read</c></summary>
        public const string ManagedPostgresqlImportRead = "managed_postgresql_import:read";

        /// <summary><c>managed_postgresql_import:delete</c></summary>
        public const string ManagedPostgresqlImportDelete = "managed_postgresql_import:delete";

        /// <summary><c>user_pool:create</c></summary>
        public const string UserPoolCreate = "user_pool:create";

        /// <summary><c>user_pool:read</c></summary>
        public const string UserPoolRead = "user_pool:read";

        /// <summary><c>user_pool:update</c></summary>
        public const string UserPoolUpdate = "user_pool:update";

        /// <summary><c>user_pool:delete</c></summary>
        public const string UserPoolDelete = "user_pool:delete";

        /// <summary><c>user_pool:manage_users</c></summary>
        public const string UserPoolManageUsers = "user_pool:manage_users";

        /// <summary><c>virtual_machine:create</c></summary>
        public const string VirtualMachineCreate = "virtual_machine:create";

        /// <summary><c>virtual_machine:read</c></summary>
        public const string VirtualMachineRead = "virtual_machine:read";

        /// <summary><c>virtual_machine:update</c></summary>
        public const string VirtualMachineUpdate = "virtual_machine:update";

        /// <summary><c>virtual_machine:delete</c></summary>
        public const string VirtualMachineDelete = "virtual_machine:delete";

        /// <summary><c>virtual_machine:console</c></summary>
        public const string VirtualMachineConsole = "virtual_machine:console";

        /// <summary><c>virtual_machine:port_forward</c></summary>
        public const string VirtualMachinePortForward = "virtual_machine:port_forward";

        /// <summary><c>virtual_machine:desktop</c></summary>
        public const string VirtualMachineDesktop = "virtual_machine:desktop";

        /// <summary><c>virtual_machine:desktop_break_glass</c></summary>
        public const string VirtualMachineDesktopBreakGlass = "virtual_machine:desktop_break_glass";

        /// <summary><c>virtual_machine_user:create</c></summary>
        public const string VirtualMachineUserCreate = "virtual_machine_user:create";

        /// <summary><c>virtual_machine_user:read</c></summary>
        public const string VirtualMachineUserRead = "virtual_machine_user:read";

        /// <summary><c>virtual_machine_user:update</c></summary>
        public const string VirtualMachineUserUpdate = "virtual_machine_user:update";

        /// <summary><c>virtual_machine_user:delete</c></summary>
        public const string VirtualMachineUserDelete = "virtual_machine_user:delete";

        /// <summary><c>volume:create</c></summary>
        public const string VolumeCreate = "volume:create";

        /// <summary><c>volume:read</c></summary>
        public const string VolumeRead = "volume:read";

        /// <summary><c>volume:update</c></summary>
        public const string VolumeUpdate = "volume:update";

        /// <summary><c>volume:attach</c></summary>
        public const string VolumeAttach = "volume:attach";

        /// <summary><c>volume:delete</c></summary>
        public const string VolumeDelete = "volume:delete";

        /// <summary><c>airflow:create</c></summary>
        public const string AirflowCreate = "airflow:create";

        /// <summary><c>airflow:read</c></summary>
        public const string AirflowRead = "airflow:read";

        /// <summary><c>airflow:update</c></summary>
        public const string AirflowUpdate = "airflow:update";

        /// <summary><c>airflow:delete</c></summary>
        public const string AirflowDelete = "airflow:delete";

        /// <summary><c>airflow:operate</c></summary>
        public const string AirflowOperate = "airflow:operate";

        /// <summary><c>airflow:dags_write</c></summary>
        public const string AirflowDagsWrite = "airflow:dags_write";

        /// <summary><c>airflow:connections_manage</c></summary>
        public const string AirflowConnectionsManage = "airflow:connections_manage";

        /// <summary><c>airflow:environment_logs_read</c></summary>
        public const string AirflowEnvironmentLogsRead = "airflow:environment_logs_read";

        /// <summary><c>airflow:run_logs_read</c></summary>
        public const string AirflowRunLogsRead = "airflow:run_logs_read";

        /// <summary><c>airflow:ui_access</c></summary>
        public const string AirflowUiAccess = "airflow:ui_access";

        /// <summary><c>airflow:dag_run</c></summary>
        public const string AirflowDagRun = "airflow:dag_run";

        /// <summary><c>airflow:ui_operate</c></summary>
        public const string AirflowUiOperate = "airflow:ui_operate";

        /// <summary><c>airflow:ui_admin</c></summary>
        public const string AirflowUiAdmin = "airflow:ui_admin";

        /// <summary><c>container_app:create</c></summary>
        public const string ContainerAppCreate = "container_app:create";

        /// <summary><c>container_app:read</c></summary>
        public const string ContainerAppRead = "container_app:read";

        /// <summary><c>container_app:update</c></summary>
        public const string ContainerAppUpdate = "container_app:update";

        /// <summary><c>container_app:restart</c></summary>
        public const string ContainerAppRestart = "container_app:restart";

        /// <summary><c>container_app:delete</c></summary>
        public const string ContainerAppDelete = "container_app:delete";

        /// <summary><c>container_app:port_forward</c></summary>
        public const string ContainerAppPortForward = "container_app:port_forward";

        /// <summary><c>compute_dock:create</c></summary>
        public const string ComputeDockCreate = "compute_dock:create";

        /// <summary><c>compute_dock:read</c></summary>
        public const string ComputeDockRead = "compute_dock:read";

        /// <summary><c>compute_dock:update</c></summary>
        public const string ComputeDockUpdate = "compute_dock:update";

        /// <summary><c>compute_dock:delete</c></summary>
        public const string ComputeDockDelete = "compute_dock:delete";

        /// <summary><c>nextflow:create</c></summary>
        public const string NextflowCreate = "nextflow:create";

        /// <summary><c>nextflow:read</c></summary>
        public const string NextflowRead = "nextflow:read";

        /// <summary><c>nextflow:update</c></summary>
        public const string NextflowUpdate = "nextflow:update";

        /// <summary><c>nextflow:delete</c></summary>
        public const string NextflowDelete = "nextflow:delete";

        /// <summary><c>nextflow:run</c></summary>
        public const string NextflowRun = "nextflow:run";

        /// <summary><c>app_instance:create</c></summary>
        public const string AppInstanceCreate = "app_instance:create";

        /// <summary><c>app_instance:read</c></summary>
        public const string AppInstanceRead = "app_instance:read";

        /// <summary><c>app_instance:update</c></summary>
        public const string AppInstanceUpdate = "app_instance:update";

        /// <summary><c>app_instance:delete</c></summary>
        public const string AppInstanceDelete = "app_instance:delete";

        /// <summary><c>domain_verification:create</c></summary>
        public const string DomainVerificationCreate = "domain_verification:create";

        /// <summary><c>domain_verification:read</c></summary>
        public const string DomainVerificationRead = "domain_verification:read";

        /// <summary><c>domain_verification:update</c></summary>
        public const string DomainVerificationUpdate = "domain_verification:update";

        /// <summary><c>domain_verification:delete</c></summary>
        public const string DomainVerificationDelete = "domain_verification:delete";

        /// <summary><c>workstation_template:create</c></summary>
        public const string WorkstationTemplateCreate = "workstation_template:create";

        /// <summary><c>workstation_template:update</c></summary>
        public const string WorkstationTemplateUpdate = "workstation_template:update";

        /// <summary><c>workstation_template:delete</c></summary>
        public const string WorkstationTemplateDelete = "workstation_template:delete";

        /// <summary><c>dev_workstation:create</c></summary>
        public const string DevWorkstationCreate = "dev_workstation:create";

        /// <summary><c>dev_workstation:read</c></summary>
        public const string DevWorkstationRead = "dev_workstation:read";

        /// <summary><c>dev_workstation:update</c></summary>
        public const string DevWorkstationUpdate = "dev_workstation:update";

        /// <summary><c>dev_workstation:delete</c></summary>
        public const string DevWorkstationDelete = "dev_workstation:delete";

        /// <summary><c>dev_workstation:audit_read</c></summary>
        public const string DevWorkstationAuditRead = "dev_workstation:audit_read";

        /// <summary><c>code_session:read</c></summary>
        public const string CodeSessionRead = "code_session:read";

        /// <summary><c>code_session:create</c></summary>
        public const string CodeSessionCreate = "code_session:create";

        /// <summary><c>code_session:update</c></summary>
        public const string CodeSessionUpdate = "code_session:update";

        /// <summary><c>code_session:delete</c></summary>
        public const string CodeSessionDelete = "code_session:delete";

        /// <summary><c>code_profile:create</c></summary>
        public const string CodeProfileCreate = "code_profile:create";

        /// <summary><c>code_profile:update</c></summary>
        public const string CodeProfileUpdate = "code_profile:update";

        /// <summary><c>code_profile:delete</c></summary>
        public const string CodeProfileDelete = "code_profile:delete";

        /// <summary><c>agent_verdicts:read</c></summary>
        public const string AgentVerdictsRead = "agent_verdicts:read";

        /// <summary><c>agent_verdicts:lift</c></summary>
        public const string AgentVerdictsLift = "agent_verdicts:lift";

        /// <summary><c>ai_agent:create</c></summary>
        public const string AiAgentCreate = "ai_agent:create";

        /// <summary><c>ai_agent:read</c></summary>
        public const string AiAgentRead = "ai_agent:read";

        /// <summary><c>ai_agent:update</c></summary>
        public const string AiAgentUpdate = "ai_agent:update";

        /// <summary><c>ai_agent:delete</c></summary>
        public const string AiAgentDelete = "ai_agent:delete";

        /// <summary><c>api_key:create</c></summary>
        public const string ApiKeyCreate = "api_key:create";

        /// <summary><c>api_key:create_organization_key</c></summary>
        public const string ApiKeyCreateOrganizationKey = "api_key:create_organization_key";

        /// <summary><c>api_key:update_any</c></summary>
        public const string ApiKeyUpdateAny = "api_key:update_any";

        /// <summary><c>api_key:read</c></summary>
        public const string ApiKeyRead = "api_key:read";

        /// <summary><c>api_key:delete</c></summary>
        public const string ApiKeyDelete = "api_key:delete";

        /// <summary><c>api_key:set_data_tags</c></summary>
        public const string ApiKeySetDataTags = "api_key:set_data_tags";

        /// <summary><c>llm_async_job:read</c></summary>
        public const string LlmAsyncJobRead = "llm_async_job:read";

        /// <summary><c>llm_async_job:cancel</c></summary>
        public const string LlmAsyncJobCancel = "llm_async_job:cancel";

        /// <summary><c>llm_async_job:set_retention</c></summary>
        public const string LlmAsyncJobSetRetention = "llm_async_job:set_retention";

        /// <summary><c>mcp_server:read</c></summary>
        public const string McpServerRead = "mcp_server:read";

        /// <summary><c>mcp_server:manage</c></summary>
        public const string McpServerManage = "mcp_server:manage";

        /// <summary><c>mcp_server:invoke</c></summary>
        public const string McpServerInvoke = "mcp_server:invoke";

        /// <summary><c>user:invite</c></summary>
        public const string UserInvite = "user:invite";

        /// <summary><c>user:read</c></summary>
        public const string UserRead = "user:read";

        /// <summary><c>user:update</c></summary>
        public const string UserUpdate = "user:update";

        /// <summary><c>user:remove</c></summary>
        public const string UserRemove = "user:remove";

        /// <summary><c>service_account:create</c></summary>
        public const string ServiceAccountCreate = "service_account:create";

        /// <summary><c>service_account:read</c></summary>
        public const string ServiceAccountRead = "service_account:read";

        /// <summary><c>service_account:update</c></summary>
        public const string ServiceAccountUpdate = "service_account:update";

        /// <summary><c>service_account:delete</c></summary>
        public const string ServiceAccountDelete = "service_account:delete";

        /// <summary><c>service_account:issue_s3_key</c></summary>
        public const string ServiceAccountIssueS3Key = "service_account:issue_s3_key";

        /// <summary><c>service_account:manage_credentials</c></summary>
        public const string ServiceAccountManageCredentials = "service_account:manage_credentials";

        /// <summary><c>group:create</c></summary>
        public const string GroupCreate = "group:create";

        /// <summary><c>group:read</c></summary>
        public const string GroupRead = "group:read";

        /// <summary><c>group:update</c></summary>
        public const string GroupUpdate = "group:update";

        /// <summary><c>group:delete</c></summary>
        public const string GroupDelete = "group:delete";

        /// <summary><c>role:create</c></summary>
        public const string RoleCreate = "role:create";

        /// <summary><c>role:read</c></summary>
        public const string RoleRead = "role:read";

        /// <summary><c>role:update</c></summary>
        public const string RoleUpdate = "role:update";

        /// <summary><c>role:delete</c></summary>
        public const string RoleDelete = "role:delete";

        /// <summary><c>grant:read</c></summary>
        public const string GrantRead = "grant:read";

        /// <summary><c>grant:create</c></summary>
        public const string GrantCreate = "grant:create";

        /// <summary><c>grant:delete</c></summary>
        public const string GrantDelete = "grant:delete";

        /// <summary><c>organization_policy:read</c></summary>
        public const string OrganizationPolicyRead = "organization_policy:read";

        /// <summary><c>organization_policy:create</c></summary>
        public const string OrganizationPolicyCreate = "organization_policy:create";

        /// <summary><c>organization_policy:delete</c></summary>
        public const string OrganizationPolicyDelete = "organization_policy:delete";

        /// <summary><c>user_attribute:read</c></summary>
        public const string UserAttributeRead = "user_attribute:read";

        /// <summary><c>user_attribute:assign</c></summary>
        public const string UserAttributeAssign = "user_attribute:assign";

        /// <summary><c>audit_log:read</c></summary>
        public const string AuditLogRead = "audit_log:read";

        /// <summary><c>vauban_rule:create</c></summary>
        public const string VaubanRuleCreate = "vauban_rule:create";

        /// <summary><c>vauban_rule:read</c></summary>
        public const string VaubanRuleRead = "vauban_rule:read";

        /// <summary><c>vauban_rule:update</c></summary>
        public const string VaubanRuleUpdate = "vauban_rule:update";

        /// <summary><c>vauban_rule:delete</c></summary>
        public const string VaubanRuleDelete = "vauban_rule:delete";

        /// <summary><c>label:create</c></summary>
        public const string LabelCreate = "label:create";

        /// <summary><c>label:read</c></summary>
        public const string LabelRead = "label:read";

        /// <summary><c>label:update</c></summary>
        public const string LabelUpdate = "label:update";

        /// <summary><c>label:delete</c></summary>
        public const string LabelDelete = "label:delete";

        /// <summary><c>monitoring:read</c></summary>
        public const string MonitoringRead = "monitoring:read";

        /// <summary><c>alerting:read</c></summary>
        public const string AlertingRead = "alerting:read";

        /// <summary><c>alerting:manage</c></summary>
        public const string AlertingManage = "alerting:manage";

        /// <summary><c>support:read</c></summary>
        public const string SupportRead = "support:read";

        /// <summary><c>support:read_all</c></summary>
        public const string SupportReadAll = "support:read_all";

        /// <summary><c>support:write</c></summary>
        public const string SupportWrite = "support:write";

        /// <summary><c>request:read</c></summary>
        public const string RequestRead = "request:read";

        /// <summary><c>request:write</c></summary>
        public const string RequestWrite = "request:write";

        /// <summary><c>request:audit</c></summary>
        public const string RequestAudit = "request:audit";

        /// <summary><c>log_investigation:use</c></summary>
        public const string LogInvestigationUse = "log_investigation:use";

        /// <summary><c>log_investigation:purge</c></summary>
        public const string LogInvestigationPurge = "log_investigation:purge";

        /// <summary><c>docs:read</c></summary>
        public const string DocsRead = "docs:read";

        /// <summary><c>docs:manage</c></summary>
        public const string DocsManage = "docs:manage";

        /// <summary><c>yggdrasil:read</c></summary>
        public const string YggdrasilRead = "yggdrasil:read";

        /// <summary><c>yggdrasil:write</c></summary>
        public const string YggdrasilWrite = "yggdrasil:write";

        /// <summary><c>registry:pull</c></summary>
        public const string RegistryPull = "registry:pull";

        /// <summary><c>registry:push</c></summary>
        public const string RegistryPush = "registry:push";

        /// <summary><c>registry:delete</c></summary>
        public const string RegistryDelete = "registry:delete";

        /// <summary><c>registry:read</c></summary>
        public const string RegistryRead = "registry:read";

        /// <summary><c>registry:manage</c></summary>
        public const string RegistryManage = "registry:manage";

        /// <summary><c>registry:admin</c></summary>
        public const string RegistryAdmin = "registry:admin";

        /// <summary><c>forgejo_runner:read</c></summary>
        public const string ForgejoRunnerRead = "forgejo_runner:read";

        /// <summary><c>forgejo_runner:manage</c></summary>
        public const string ForgejoRunnerManage = "forgejo_runner:manage";

        /// <summary><c>hf_key_value_cache:read</c></summary>
        public const string HfKeyValueCacheRead = "hf_key_value_cache:read";

        /// <summary><c>hf_key_value_cache:manage</c></summary>
        public const string HfKeyValueCacheManage = "hf_key_value_cache:manage";

        /// <summary><c>hf_key_value_cache:port_forward</c></summary>
        public const string HfKeyValueCachePortForward = "hf_key_value_cache:port_forward";

        /// <summary><c>hf_rabbitmq:read</c></summary>
        public const string HfRabbitmqRead = "hf_rabbitmq:read";

        /// <summary><c>hf_rabbitmq:manage</c></summary>
        public const string HfRabbitmqManage = "hf_rabbitmq:manage";

        /// <summary><c>service_link:read</c></summary>
        public const string ServiceLinkRead = "service_link:read";

        /// <summary><c>service_link:manage</c></summary>
        public const string ServiceLinkManage = "service_link:manage";

        /// <summary><c>dashboard:read</c></summary>
        public const string DashboardRead = "dashboard:read";

        /// <summary><c>dashboard:write</c></summary>
        public const string DashboardWrite = "dashboard:write";

        /// <summary><c>ontology:create</c></summary>
        public const string OntologyCreate = "ontology:create";

        /// <summary><c>ontology:read</c></summary>
        public const string OntologyRead = "ontology:read";

        /// <summary><c>ontology:update</c></summary>
        public const string OntologyUpdate = "ontology:update";

        /// <summary><c>ontology:delete</c></summary>
        public const string OntologyDelete = "ontology:delete";

        /// <summary><c>ontology:execute</c></summary>
        public const string OntologyExecute = "ontology:execute";

        /// <summary><c>workload_security:read</c></summary>
        public const string WorkloadSecurityRead = "workload_security:read";

        /// <summary><c>workload_security:scan</c></summary>
        public const string WorkloadSecurityScan = "workload_security:scan";

        /// <summary><c>red_team:read</c></summary>
        public const string RedTeamRead = "red_team:read";

        /// <summary><c>red_team:run</c></summary>
        public const string RedTeamRun = "red_team:run";

        /// <summary><c>red_team:findings_read</c></summary>
        public const string RedTeamFindingsRead = "red_team:findings_read";

        /// <summary><c>red_team:triage</c></summary>
        public const string RedTeamTriage = "red_team:triage";

        /// <summary><c>red_team:manage</c></summary>
        public const string RedTeamManage = "red_team:manage";

        /// <summary><c>helm_conversion:read</c></summary>
        public const string HelmConversionRead = "helm_conversion:read";

        /// <summary><c>helm_conversion:run</c></summary>
        public const string HelmConversionRun = "helm_conversion:run";

        /// <summary><c>helm_conversion:manage</c></summary>
        public const string HelmConversionManage = "helm_conversion:manage";

        /// <summary><c>sql_engine_table:describe</c></summary>
        public const string SqlEngineTableDescribe = "sql_engine_table:describe";

        /// <summary><c>sql_engine_table:select</c></summary>
        public const string SqlEngineTableSelect = "sql_engine_table:select";

        /// <summary><c>sql_engine_table:insert</c></summary>
        public const string SqlEngineTableInsert = "sql_engine_table:insert";

        /// <summary><c>sql_engine_table:update</c></summary>
        public const string SqlEngineTableUpdate = "sql_engine_table:update";

        /// <summary><c>sql_engine_table:delete</c></summary>
        public const string SqlEngineTableDelete = "sql_engine_table:delete";

        /// <summary><c>sql_engine_table:annotate</c></summary>
        public const string SqlEngineTableAnnotate = "sql_engine_table:annotate";

        /// <summary><c>sql_engine_table:alter</c></summary>
        public const string SqlEngineTableAlter = "sql_engine_table:alter";

        /// <summary><c>sql_engine_table:create</c></summary>
        public const string SqlEngineTableCreate = "sql_engine_table:create";

        /// <summary><c>sql_engine_table:drop</c></summary>
        public const string SqlEngineTableDrop = "sql_engine_table:drop";

        /// <summary><c>argocd:read</c></summary>
        public const string ArgocdRead = "argocd:read";

        /// <summary><c>argocd:operate</c></summary>
        public const string ArgocdOperate = "argocd:operate";

        /// <summary><c>argocd:delete</c></summary>
        public const string ArgocdDelete = "argocd:delete";

        /// <summary><c>external_network:attach</c></summary>
        public const string ExternalNetworkAttach = "external_network:attach";

        /// <summary><c>egress_policy:read</c></summary>
        public const string EgressPolicyRead = "egress_policy:read";

        /// <summary><c>egress_policy:manage</c></summary>
        public const string EgressPolicyManage = "egress_policy:manage";

        /// <summary><c>organization_egress:manage</c></summary>
        public const string OrganizationEgressManage = "organization_egress:manage";

        /// <summary><c>organization_egress:review</c></summary>
        public const string OrganizationEgressReview = "organization_egress:review";
    }

    static PermissionKey IStringEnum<PermissionKey>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PermissionKey(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
