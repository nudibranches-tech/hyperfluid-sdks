// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BuildStatus>))]
public readonly partial record struct BuildStatus(string Value) : IStringEnum<BuildStatus>
{
    /// <summary><c>queued</c></summary>
    public static BuildStatus Queued { get; } = new("queued");

    /// <summary><c>waiting</c></summary>
    public static BuildStatus Waiting { get; } = new("waiting");

    /// <summary><c>running</c></summary>
    public static BuildStatus Running { get; } = new("running");

    /// <summary><c>succeeded</c></summary>
    public static BuildStatus Succeeded { get; } = new("succeeded");

    /// <summary><c>failed</c></summary>
    public static BuildStatus Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "queued" or "waiting" or "running" or "succeeded" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>queued</c></summary>
        public const string Queued = "queued";

        /// <summary><c>waiting</c></summary>
        public const string Waiting = "waiting";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>succeeded</c></summary>
        public const string Succeeded = "succeeded";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static BuildStatus IStringEnum<BuildStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BuildStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
