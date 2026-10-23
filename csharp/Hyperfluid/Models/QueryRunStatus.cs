// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a run started with <c>POST /api/v1/tiny-query/runs</c> stands.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<QueryRunStatus>))]
public readonly partial record struct QueryRunStatus(string Value) : IStringEnum<QueryRunStatus>
{
    /// <summary><c>running</c></summary>
    public static QueryRunStatus Running { get; } = new("running");

    /// <summary><c>completed</c></summary>
    public static QueryRunStatus Completed { get; } = new("completed");

    /// <summary><c>failed</c></summary>
    public static QueryRunStatus Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "running" or "completed" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>completed</c></summary>
        public const string Completed = "completed";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static QueryRunStatus IStringEnum<QueryRunStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator QueryRunStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
