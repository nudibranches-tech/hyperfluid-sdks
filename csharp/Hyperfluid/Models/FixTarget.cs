// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A closed list of screens a fix can point at; a fix never carries a command.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FixTarget>))]
public readonly partial record struct FixTarget(string Value) : IStringEnum<FixTarget>
{
    /// <summary><c>app_environment</c></summary>
    public static FixTarget AppEnvironment { get; } = new("app_environment");

    /// <summary><c>app_workload</c></summary>
    public static FixTarget AppWorkload { get; } = new("app_workload");

    /// <summary><c>app_deploys</c></summary>
    public static FixTarget AppDeploys { get; } = new("app_deploys");

    /// <summary><c>database_overview</c></summary>
    public static FixTarget DatabaseOverview { get; } = new("database_overview");

    /// <summary><c>database_metrics</c></summary>
    public static FixTarget DatabaseMetrics { get; } = new("database_metrics");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "app_environment" or "app_workload" or "app_deploys" or "database_overview" or "database_metrics";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>app_environment</c></summary>
        public const string AppEnvironment = "app_environment";

        /// <summary><c>app_workload</c></summary>
        public const string AppWorkload = "app_workload";

        /// <summary><c>app_deploys</c></summary>
        public const string AppDeploys = "app_deploys";

        /// <summary><c>database_overview</c></summary>
        public const string DatabaseOverview = "database_overview";

        /// <summary><c>database_metrics</c></summary>
        public const string DatabaseMetrics = "database_metrics";
    }

    static FixTarget IStringEnum<FixTarget>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FixTarget(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
