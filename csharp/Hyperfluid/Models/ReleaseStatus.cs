// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ReleaseStatus>))]
public readonly partial record struct ReleaseStatus(string Value) : IStringEnum<ReleaseStatus>
{
    /// <summary><c>running</c></summary>
    public static ReleaseStatus Running { get; } = new("running");

    /// <summary><c>failed</c></summary>
    public static ReleaseStatus Failed { get; } = new("failed");

    /// <summary><c>released</c></summary>
    public static ReleaseStatus Released { get; } = new("released");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "running" or "failed" or "released";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>released</c></summary>
        public const string Released = "released";
    }

    static ReleaseStatus IStringEnum<ReleaseStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ReleaseStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
