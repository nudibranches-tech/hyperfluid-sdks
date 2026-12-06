// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The closed tool set. The two terminal tools end a turn.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ToolName>))]
public readonly partial record struct ToolName(string Value) : IStringEnum<ToolName>
{
    /// <summary><c>search_logs</c></summary>
    public static ToolName SearchLogs { get; } = new("search_logs");

    /// <summary><c>get_metrics</c></summary>
    public static ToolName GetMetrics { get; } = new("get_metrics");

    /// <summary><c>get_app_status</c></summary>
    public static ToolName GetAppStatus { get; } = new("get_app_status");

    /// <summary><c>list_deploys</c></summary>
    public static ToolName ListDeploys { get; } = new("list_deploys");

    /// <summary><c>get_database_status</c></summary>
    public static ToolName GetDatabaseStatus { get; } = new("get_database_status");

    /// <summary><c>map_environment</c></summary>
    public static ToolName MapEnvironment { get; } = new("map_environment");

    /// <summary><c>submit_findings</c></summary>
    public static ToolName SubmitFindings { get; } = new("submit_findings");

    /// <summary><c>submit_inconclusive</c></summary>
    public static ToolName SubmitInconclusive { get; } = new("submit_inconclusive");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "search_logs"
                or "get_metrics"
                or "get_app_status"
                or "list_deploys"
                or "get_database_status"
                or "map_environment"
                or "submit_findings"
                or "submit_inconclusive";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>search_logs</c></summary>
        public const string SearchLogs = "search_logs";

        /// <summary><c>get_metrics</c></summary>
        public const string GetMetrics = "get_metrics";

        /// <summary><c>get_app_status</c></summary>
        public const string GetAppStatus = "get_app_status";

        /// <summary><c>list_deploys</c></summary>
        public const string ListDeploys = "list_deploys";

        /// <summary><c>get_database_status</c></summary>
        public const string GetDatabaseStatus = "get_database_status";

        /// <summary><c>map_environment</c></summary>
        public const string MapEnvironment = "map_environment";

        /// <summary><c>submit_findings</c></summary>
        public const string SubmitFindings = "submit_findings";

        /// <summary><c>submit_inconclusive</c></summary>
        public const string SubmitInconclusive = "submit_inconclusive";
    }

    static ToolName IStringEnum<ToolName>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ToolName(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
