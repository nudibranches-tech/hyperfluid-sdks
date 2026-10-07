// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Configuration>))]
public readonly partial record struct Configuration(string Value) : IStringEnum<Configuration>
{
    /// <summary><c>standalone</c></summary>
    public static Configuration Standalone { get; } = new("standalone");

    /// <summary><c>high-availability</c></summary>
    public static Configuration HighAvailability { get; } = new("high-availability");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "standalone" or "high-availability";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>standalone</c></summary>
        public const string Standalone = "standalone";

        /// <summary><c>high-availability</c></summary>
        public const string HighAvailability = "high-availability";
    }

    static Configuration IStringEnum<Configuration>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Configuration(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
