// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A kind of resource that carries tags. <c>HFBucket</c> (S3 key/value tags in its
/// spec) and app templates (catalog categories) are deliberately not here.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TaggedKind>))]
public readonly partial record struct TaggedKind(string Value) : IStringEnum<TaggedKind>
{
    /// <summary><c>container_app</c></summary>
    public static TaggedKind ContainerApp { get; } = new("container_app");

    /// <summary><c>managed_postgresql</c></summary>
    public static TaggedKind ManagedPostgresql { get; } = new("managed_postgresql");

    /// <summary><c>kv_cache</c></summary>
    public static TaggedKind KvCache { get; } = new("kv_cache");

    /// <summary><c>rabbitmq</c></summary>
    public static TaggedKind Rabbitmq { get; } = new("rabbitmq");

    /// <summary><c>virtual_machine</c></summary>
    public static TaggedKind VirtualMachine { get; } = new("virtual_machine");

    /// <summary><c>airflow</c></summary>
    public static TaggedKind Airflow { get; } = new("airflow");

    /// <summary><c>nextflow</c></summary>
    public static TaggedKind Nextflow { get; } = new("nextflow");

    /// <summary><c>app_instance</c></summary>
    public static TaggedKind AppInstance { get; } = new("app_instance");

    /// <summary><c>compute_dock</c></summary>
    public static TaggedKind ComputeDock { get; } = new("compute_dock");

    /// <summary><c>backup_target</c></summary>
    public static TaggedKind BackupTarget { get; } = new("backup_target");

    /// <summary><c>saved_query</c></summary>
    public static TaggedKind SavedQuery { get; } = new("saved_query");

    /// <summary><c>secret</c></summary>
    public static TaggedKind Secret { get; } = new("secret");

    /// <summary><c>managed_postgresql_user</c></summary>
    public static TaggedKind ManagedPostgresqlUser { get; } = new("managed_postgresql_user");

    /// <summary><c>virtual_machine_user</c></summary>
    public static TaggedKind VirtualMachineUser { get; } = new("virtual_machine_user");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "container_app"
                or "managed_postgresql"
                or "kv_cache"
                or "rabbitmq"
                or "virtual_machine"
                or "airflow"
                or "nextflow"
                or "app_instance"
                or "compute_dock"
                or "backup_target"
                or "saved_query"
                or "secret"
                or "managed_postgresql_user"
                or "virtual_machine_user";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>container_app</c></summary>
        public const string ContainerApp = "container_app";

        /// <summary><c>managed_postgresql</c></summary>
        public const string ManagedPostgresql = "managed_postgresql";

        /// <summary><c>kv_cache</c></summary>
        public const string KvCache = "kv_cache";

        /// <summary><c>rabbitmq</c></summary>
        public const string Rabbitmq = "rabbitmq";

        /// <summary><c>virtual_machine</c></summary>
        public const string VirtualMachine = "virtual_machine";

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

        /// <summary><c>saved_query</c></summary>
        public const string SavedQuery = "saved_query";

        /// <summary><c>secret</c></summary>
        public const string Secret = "secret";

        /// <summary><c>managed_postgresql_user</c></summary>
        public const string ManagedPostgresqlUser = "managed_postgresql_user";

        /// <summary><c>virtual_machine_user</c></summary>
        public const string VirtualMachineUser = "virtual_machine_user";
    }

    static TaggedKind IStringEnum<TaggedKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TaggedKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
