// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<YggRunStatus>))]
public readonly partial record struct YggRunStatus(string Value) : IStringEnum<YggRunStatus>
{
    /// <summary><c>queued</c></summary>
    public static YggRunStatus Queued { get; } = new("queued");

    /// <summary><c>starting</c></summary>
    public static YggRunStatus Starting { get; } = new("starting");

    /// <summary><c>running</c></summary>
    public static YggRunStatus Running { get; } = new("running");

    /// <summary><c>succeeded</c></summary>
    public static YggRunStatus Succeeded { get; } = new("succeeded");

    /// <summary><c>failed</c></summary>
    public static YggRunStatus Failed { get; } = new("failed");

    /// <summary><c>cancelled</c></summary>
    public static YggRunStatus Cancelled { get; } = new("cancelled");

    /// <summary><c>taken_over</c></summary>
    public static YggRunStatus TakenOver { get; } = new("taken_over");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "queued" or "starting" or "running" or "succeeded" or "failed" or "cancelled" or "taken_over";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>queued</c></summary>
        public const string Queued = "queued";

        /// <summary><c>starting</c></summary>
        public const string Starting = "starting";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>succeeded</c></summary>
        public const string Succeeded = "succeeded";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>cancelled</c></summary>
        public const string Cancelled = "cancelled";

        /// <summary><c>taken_over</c></summary>
        public const string TakenOver = "taken_over";
    }

    static YggRunStatus IStringEnum<YggRunStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator YggRunStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
