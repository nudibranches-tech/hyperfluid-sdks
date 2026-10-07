// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TestOciLoginVerdict>))]
public readonly partial record struct TestOciLoginVerdict(string Value) : IStringEnum<TestOciLoginVerdict>
{
    /// <summary><c>AUTHENTICATED</c></summary>
    public static TestOciLoginVerdict Authenticated { get; } = new("AUTHENTICATED");

    /// <summary><c>ANONYMOUS_ACCEPTED</c></summary>
    public static TestOciLoginVerdict AnonymousAccepted { get; } = new("ANONYMOUS_ACCEPTED");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "AUTHENTICATED" or "ANONYMOUS_ACCEPTED";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>AUTHENTICATED</c></summary>
        public const string Authenticated = "AUTHENTICATED";

        /// <summary><c>ANONYMOUS_ACCEPTED</c></summary>
        public const string AnonymousAccepted = "ANONYMOUS_ACCEPTED";
    }

    static TestOciLoginVerdict IStringEnum<TestOciLoginVerdict>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TestOciLoginVerdict(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
