// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which monitoring target family a rule watches. One variant per
/// <c>MonitoringTarget</c>, because that is what decides how <c>resource_ref</c> is
/// resolved into a live target at evaluation time.
/// </summary>
/// <remarks>
/// ## <c>resource_ref</c> spellings
/// Every kind but one stores a single identifier: a resource UUID, or — for
/// [<c>ResourceKind::Model</c>] — the ISVC name (its namespace is derived from the
/// org itself). [<c>ResourceKind::GithubRunnerPool</c>] is the exception and stores
/// <c>"{harbor_id}/{pool_name}"</c>, because a CI Farm pool has no row and no id of
/// its own: it is keyed by the harbor that owns it plus its <c>metadata.name</c>,
/// and the pool name alone is not unique across an org's harbors.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ResourceKind>))]
public readonly partial record struct ResourceKind(string Value) : IStringEnum<ResourceKind>
{
    /// <summary><c>postgres</c></summary>
    public static ResourceKind Postgres { get; } = new("postgres");

    /// <summary><c>model</c></summary>
    public static ResourceKind Model { get; } = new("model");

    /// <summary><c>container_app</c></summary>
    public static ResourceKind ContainerApp { get; } = new("container_app");

    /// <summary><c>trino</c></summary>
    public static ResourceKind Trino { get; } = new("trino");

    /// <summary><c>kafka</c></summary>
    public static ResourceKind Kafka { get; } = new("kafka");

    /// <summary><c>hf_key_value_cache</c></summary>
    public static ResourceKind HfKeyValueCache { get; } = new("hf_key_value_cache");

    /// <summary><c>hf_rabbitmq</c></summary>
    public static ResourceKind HfRabbitmq { get; } = new("hf_rabbitmq");

    /// <summary><c>dev_workstation</c></summary>
    public static ResourceKind DevWorkstation { get; } = new("dev_workstation");

    /// <summary><c>github_runner_pool</c></summary>
    public static ResourceKind GithubRunnerPool { get; } = new("github_runner_pool");

    /// <summary><c>scheduled_query</c></summary>
    public static ResourceKind ScheduledQuery { get; } = new("scheduled_query");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "postgres"
                or "model"
                or "container_app"
                or "trino"
                or "kafka"
                or "hf_key_value_cache"
                or "hf_rabbitmq"
                or "dev_workstation"
                or "github_runner_pool"
                or "scheduled_query";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>postgres</c></summary>
        public const string Postgres = "postgres";

        /// <summary><c>model</c></summary>
        public const string Model = "model";

        /// <summary><c>container_app</c></summary>
        public const string ContainerApp = "container_app";

        /// <summary><c>trino</c></summary>
        public const string Trino = "trino";

        /// <summary><c>kafka</c></summary>
        public const string Kafka = "kafka";

        /// <summary><c>hf_key_value_cache</c></summary>
        public const string HfKeyValueCache = "hf_key_value_cache";

        /// <summary><c>hf_rabbitmq</c></summary>
        public const string HfRabbitmq = "hf_rabbitmq";

        /// <summary><c>dev_workstation</c></summary>
        public const string DevWorkstation = "dev_workstation";

        /// <summary><c>github_runner_pool</c></summary>
        public const string GithubRunnerPool = "github_runner_pool";

        /// <summary><c>scheduled_query</c></summary>
        public const string ScheduledQuery = "scheduled_query";
    }

    static ResourceKind IStringEnum<ResourceKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ResourceKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
