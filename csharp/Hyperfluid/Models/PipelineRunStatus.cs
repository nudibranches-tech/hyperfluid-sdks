// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PipelineRunStatus>))]
public readonly partial record struct PipelineRunStatus(string Value) : IStringEnum<PipelineRunStatus>
{
    /// <summary><c>pending</c></summary>
    public static PipelineRunStatus Pending { get; } = new("pending");

    /// <summary><c>running</c></summary>
    public static PipelineRunStatus Running { get; } = new("running");

    /// <summary><c>completed</c></summary>
    public static PipelineRunStatus Completed { get; } = new("completed");

    /// <summary><c>failed</c></summary>
    public static PipelineRunStatus Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "running" or "completed" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>completed</c></summary>
        public const string Completed = "completed";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static PipelineRunStatus IStringEnum<PipelineRunStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PipelineRunStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
