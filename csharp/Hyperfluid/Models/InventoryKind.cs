// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InventoryKind>))]
public readonly partial record struct InventoryKind(string Value) : IStringEnum<InventoryKind>
{
    /// <summary><c>container_app</c></summary>
    public static InventoryKind ContainerApp { get; } = new("container_app");

    /// <summary><c>managed_postgresql</c></summary>
    public static InventoryKind ManagedPostgresql { get; } = new("managed_postgresql");

    /// <summary><c>kafka</c></summary>
    public static InventoryKind Kafka { get; } = new("kafka");

    /// <summary><c>kv_cache</c></summary>
    public static InventoryKind KvCache { get; } = new("kv_cache");

    /// <summary><c>rabbitmq</c></summary>
    public static InventoryKind Rabbitmq { get; } = new("rabbitmq");

    /// <summary><c>virtual_machine</c></summary>
    public static InventoryKind VirtualMachine { get; } = new("virtual_machine");

    /// <summary><c>volume</c></summary>
    public static InventoryKind Volume { get; } = new("volume");

    /// <summary><c>airflow</c></summary>
    public static InventoryKind Airflow { get; } = new("airflow");

    /// <summary><c>nextflow</c></summary>
    public static InventoryKind Nextflow { get; } = new("nextflow");

    /// <summary><c>app_instance</c></summary>
    public static InventoryKind AppInstance { get; } = new("app_instance");

    /// <summary><c>compute_dock</c></summary>
    public static InventoryKind ComputeDock { get; } = new("compute_dock");

    /// <summary><c>backup_target</c></summary>
    public static InventoryKind BackupTarget { get; } = new("backup_target");

    /// <summary><c>sql_engine</c></summary>
    public static InventoryKind SqlEngine { get; } = new("sql_engine");

    /// <summary><c>catalog</c></summary>
    public static InventoryKind Catalog { get; } = new("catalog");

    /// <summary><c>registry_project</c></summary>
    public static InventoryKind RegistryProject { get; } = new("registry_project");

    /// <summary><c>pipeline</c></summary>
    public static InventoryKind Pipeline { get; } = new("pipeline");

    /// <summary><c>scheduled_query</c></summary>
    public static InventoryKind ScheduledQuery { get; } = new("scheduled_query");

    /// <summary><c>dashboard</c></summary>
    public static InventoryKind Dashboard { get; } = new("dashboard");

    /// <summary><c>ai_agent</c></summary>
    public static InventoryKind AiAgent { get; } = new("ai_agent");

    /// <summary><c>dev_workstation</c></summary>
    public static InventoryKind DevWorkstation { get; } = new("dev_workstation");

    /// <summary><c>code_session</c></summary>
    public static InventoryKind CodeSession { get; } = new("code_session");

    /// <summary><c>model_serving</c></summary>
    public static InventoryKind ModelServing { get; } = new("model_serving");

    /// <summary><c>hf_bucket</c></summary>
    public static InventoryKind HfBucket { get; } = new("hf_bucket");

    /// <summary><c>volume_backup_schedule</c></summary>
    public static InventoryKind VolumeBackupSchedule { get; } = new("volume_backup_schedule");

    /// <summary><c>github_runner</c></summary>
    public static InventoryKind GithubRunner { get; } = new("github_runner");

    /// <summary><c>forgejo_runner</c></summary>
    public static InventoryKind ForgejoRunner { get; } = new("forgejo_runner");

    /// <summary><c>user_pool</c></summary>
    public static InventoryKind UserPool { get; } = new("user_pool");

    /// <summary><c>flink_deployment</c></summary>
    public static InventoryKind FlinkDeployment { get; } = new("flink_deployment");

    /// <summary><c>stream_connector</c></summary>
    public static InventoryKind StreamConnector { get; } = new("stream_connector");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "container_app"
                or "managed_postgresql"
                or "kafka"
                or "kv_cache"
                or "rabbitmq"
                or "virtual_machine"
                or "volume"
                or "airflow"
                or "nextflow"
                or "app_instance"
                or "compute_dock"
                or "backup_target"
                or "sql_engine"
                or "catalog"
                or "registry_project"
                or "pipeline"
                or "scheduled_query"
                or "dashboard"
                or "ai_agent"
                or "dev_workstation"
                or "code_session"
                or "model_serving"
                or "hf_bucket"
                or "volume_backup_schedule"
                or "github_runner"
                or "forgejo_runner"
                or "user_pool"
                or "flink_deployment"
                or "stream_connector";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>container_app</c></summary>
        public const string ContainerApp = "container_app";

        /// <summary><c>managed_postgresql</c></summary>
        public const string ManagedPostgresql = "managed_postgresql";

        /// <summary><c>kafka</c></summary>
        public const string Kafka = "kafka";

        /// <summary><c>kv_cache</c></summary>
        public const string KvCache = "kv_cache";

        /// <summary><c>rabbitmq</c></summary>
        public const string Rabbitmq = "rabbitmq";

        /// <summary><c>virtual_machine</c></summary>
        public const string VirtualMachine = "virtual_machine";

        /// <summary><c>volume</c></summary>
        public const string Volume = "volume";

        /// <summary><c>airflow</c></summary>
        public const string Airflow = "airflow";

        /// <summary><c>nextflow</c></summary>
        public const string Nextflow = "nextflow";

        /// <summary><c>app_instance</c></summary>
        public const string AppInstance = "app_instance";

        /// <summary><c>compute_dock</c></summary>
        public const string ComputeDock = "compute_dock";

        /// <summary><c>backup_target</c></summary>
        public const string BackupTarget = "backup_target";

        /// <summary><c>sql_engine</c></summary>
        public const string SqlEngine = "sql_engine";

        /// <summary><c>catalog</c></summary>
        public const string Catalog = "catalog";

        /// <summary><c>registry_project</c></summary>
        public const string RegistryProject = "registry_project";

        /// <summary><c>pipeline</c></summary>
        public const string Pipeline = "pipeline";

        /// <summary><c>scheduled_query</c></summary>
        public const string ScheduledQuery = "scheduled_query";

        /// <summary><c>dashboard</c></summary>
        public const string Dashboard = "dashboard";

        /// <summary><c>ai_agent</c></summary>
        public const string AiAgent = "ai_agent";

        /// <summary><c>dev_workstation</c></summary>
        public const string DevWorkstation = "dev_workstation";

        /// <summary><c>code_session</c></summary>
        public const string CodeSession = "code_session";

        /// <summary><c>model_serving</c></summary>
        public const string ModelServing = "model_serving";

        /// <summary><c>hf_bucket</c></summary>
        public const string HfBucket = "hf_bucket";

        /// <summary><c>volume_backup_schedule</c></summary>
        public const string VolumeBackupSchedule = "volume_backup_schedule";

        /// <summary><c>github_runner</c></summary>
        public const string GithubRunner = "github_runner";

        /// <summary><c>forgejo_runner</c></summary>
        public const string ForgejoRunner = "forgejo_runner";

        /// <summary><c>user_pool</c></summary>
        public const string UserPool = "user_pool";

        /// <summary><c>flink_deployment</c></summary>
        public const string FlinkDeployment = "flink_deployment";

        /// <summary><c>stream_connector</c></summary>
        public const string StreamConnector = "stream_connector";
    }

    static InventoryKind IStringEnum<InventoryKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InventoryKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
