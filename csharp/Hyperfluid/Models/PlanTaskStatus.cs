// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PlanTaskStatus>))]
public readonly partial record struct PlanTaskStatus(string Value) : IStringEnum<PlanTaskStatus>
{
    /// <summary><c>todo</c></summary>
    public static PlanTaskStatus Todo { get; } = new("todo");

    /// <summary><c>running</c></summary>
    public static PlanTaskStatus Running { get; } = new("running");

    /// <summary><c>done</c></summary>
    public static PlanTaskStatus Done { get; } = new("done");

    /// <summary><c>failed</c></summary>
    public static PlanTaskStatus Failed { get; } = new("failed");

    /// <summary><c>cancelled</c></summary>
    public static PlanTaskStatus Cancelled { get; } = new("cancelled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "todo" or "running" or "done" or "failed" or "cancelled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>todo</c></summary>
        public const string Todo = "todo";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>done</c></summary>
        public const string Done = "done";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>cancelled</c></summary>
        public const string Cancelled = "cancelled";
    }

    static PlanTaskStatus IStringEnum<PlanTaskStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PlanTaskStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
