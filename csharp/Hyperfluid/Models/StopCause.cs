// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who or what stopped a Preview.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<StopCause>))]
public readonly partial record struct StopCause(string Value) : IStringEnum<StopCause>
{
    /// <summary><c>person</c></summary>
    public static StopCause Person { get; } = new("person");

    /// <summary><c>no_build</c></summary>
    public static StopCause NoBuild { get; } = new("no_build");

    /// <summary><c>outside</c></summary>
    public static StopCause Outside { get; } = new("outside");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "person" or "no_build" or "outside";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>person</c></summary>
        public const string Person = "person";

        /// <summary><c>no_build</c></summary>
        public const string NoBuild = "no_build";

        /// <summary><c>outside</c></summary>
        public const string Outside = "outside";
    }

    static StopCause IStringEnum<StopCause>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator StopCause(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
