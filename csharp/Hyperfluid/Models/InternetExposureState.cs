// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a Data Dock's Trino stands between the exposure its spec asks for and
/// the one the platform has actually enforced.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InternetExposureState>))]
public readonly partial record struct InternetExposureState(string Value) : IStringEnum<InternetExposureState>
{
    /// <summary><c>exposed</c></summary>
    public static InternetExposureState Exposed { get; } = new("exposed");

    /// <summary><c>private</c></summary>
    public static InternetExposureState Private { get; } = new("private");

    /// <summary><c>publishing</c></summary>
    public static InternetExposureState Publishing { get; } = new("publishing");

    /// <summary><c>removing</c></summary>
    public static InternetExposureState Removing { get; } = new("removing");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "exposed" or "private" or "publishing" or "removing";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>exposed</c></summary>
        public const string Exposed = "exposed";

        /// <summary><c>private</c></summary>
        public const string Private = "private";

        /// <summary><c>publishing</c></summary>
        public const string Publishing = "publishing";

        /// <summary><c>removing</c></summary>
        public const string Removing = "removing";
    }

    static InternetExposureState IStringEnum<InternetExposureState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InternetExposureState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
